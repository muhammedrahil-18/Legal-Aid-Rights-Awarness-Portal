package com.legalaid.portal.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class PublicApiControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void publicEndpointsReturnSeededData() throws Exception {
        mockMvc.perform(get("/api/categories"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.success").value(true))
            .andExpect(jsonPath("$.data.items").isArray());

        mockMvc.perform(get("/api/search").param("q", "What is NALSA?"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.data.disclaimer").exists())
            .andExpect(jsonPath("$.data.totalResults").isNumber());

        mockMvc.perform(post("/api/chatbot/message")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"message\":\"How can I get free legal aid?\"}"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.data.disclaimer").exists())
            .andExpect(jsonPath("$.data.response").isNotEmpty());
    }

    @Test
    void validationRejectsBlankChatbotMessage() throws Exception {
        mockMvc.perform(post("/api/chatbot/message")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"message\":\"\"}"))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.validationErrors.message").exists());
    }

    @Test
    void adminEndpointRequiresValidJwtAndAllowsAfterLogin() throws Exception {
        mockMvc.perform(post("/api/admin/categories")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"Test\",\"slug\":\"test\",\"description\":\"Desc\",\"icon\":\"shield\"}"))
            .andExpect(status().isUnauthorized());

        MvcResult loginResult = mockMvc.perform(post("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"username\":\"admin\",\"password\":\"TestAdminPass123!\"}"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.data.token").isNotEmpty())
            .andReturn();

        String body = loginResult.getResponse().getContentAsString();
        String token = com.jayway.jsonpath.JsonPath.read(body, "$.data.token");

        mockMvc.perform(post("/api/admin/categories")
                .header("Authorization", "Bearer " + token)
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"Digital Rights\",\"slug\":\"digital-rights\",\"description\":\"Online citizen safeguards\",\"icon\":\"shield\"}"))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.data.slug").value("digital-rights"));
    }
}
