package com.legalaid.portal.config;

import com.legalaid.portal.entity.*;
import com.legalaid.portal.repository.*;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

/**
 * Seeds initial verified awareness records when the database tables are empty.
 */
@Component
@Order(2)
public class PortalDataSeeder implements CommandLineRunner {

    private final CategoryRepository categoryRepo;
    private final RightsTopicRepository rightsRepo;
    private final LegalAidInfoRepository legalAidRepo;
    private final ResourceRepository resourceRepo;
    private final FaqRepository faqRepo;
    private final ChatbotIntentRepository intentRepo;
    private final QuizQuestionRepository quizRepo;

    public PortalDataSeeder(
        CategoryRepository categoryRepo, RightsTopicRepository rightsRepo,
        LegalAidInfoRepository legalAidRepo, ResourceRepository resourceRepo,
        FaqRepository faqRepo, ChatbotIntentRepository intentRepo, QuizQuestionRepository quizRepo
    ) {
        this.categoryRepo = categoryRepo;
        this.rightsRepo = rightsRepo;
        this.legalAidRepo = legalAidRepo;
        this.resourceRepo = resourceRepo;
        this.faqRepo = faqRepo;
        this.intentRepo = intentRepo;
        this.quizRepo = quizRepo;
    }

    @Override
    @Transactional
    public void run(String... args) {
        if (categoryRepo.count() == 0) seedCategoriesAndRights();
        if (legalAidRepo.count() == 0) seedLegalAid();
        if (resourceRepo.count() == 0) seedResources();
        if (faqRepo.count() == 0) seedFaqs();
        if (intentRepo.count() == 0) seedIntents();
        if (quizRepo.count() == 0) seedQuiz();
    }

    private void seedCategoriesAndRights() {
        List<Category> cats = categoryRepo.saveAll(List.of(
            cat("Fundamental Rights", "fundamental-rights", "Constitutional rights under Part III.", "shield", "Articles 14-32"),
            cat("Consumer Rights", "consumer-rights", "Protections for buyers and online shoppers.", "shopping-bag", "CPA 2019"),
            cat("Rights of Women", "womens-rights", "Safeguards for dignity and domestic safety.", "users", "PWDVA & POSH"),
            cat("Children's Rights", "childrens-rights", "Free elementary schooling and child safety.", "book-open", "Article 21A & RTE"),
            cat("Labour and Employment Rights", "labour-rights", "Fair wages and ban on forced labour.", "briefcase", "Article 23 & Wage Acts"),
            cat("Rights of Senior Citizens", "senior-citizens", "Maintenance tribunals for elderly parents.", "heart-handshake", "Senior Citizens Act 2007"),
            cat("Right to Information", "rti", "Access to public authority records.", "file-text", "RTI Act 2005"),
            cat("Other Citizen Rights", "other-rights", "Free legal aid and arrest safeguards.", "scale", "Articles 39A & 22")
        ));

        rightsRepo.saveAll(List.of(
            topic(cats.get(0), "Right to Equality", "fr-equality", "Equal treatment before law.", "Prohibits unlawful discrimination and untouchability.", "Articles 14-18", "India Code", "https://www.indiacode.nic.in/", "equality,article 14,fundamental rights", true),
            topic(cats.get(0), "Right to Life & Personal Liberty", "fr-life-liberty", "Protection of life and fair procedure.", "Liberty cannot be curtailed without lawful due process.", "Articles 19 & 21", "India Code", "https://www.indiacode.nic.in/", "life,liberty,article 21,freedom", true),
            topic(cats.get(1), "Consumer Protection Safeguards", "cr-act-2019", "Redressal for defective goods and services.", "Covers retail and e-commerce buyers against unfair practices.", "Consumer Protection Act, 2019", "Consumer Helpline", "https://consumerhelpline.gov.in/", "consumer,refund,ecommerce", true),
            topic(cats.get(2), "Protection Against Domestic Violence", "wr-domestic-violence", "Protection orders for aggrieved women.", "Covers physical, emotional, verbal, and economic abuse.", "Domestic Violence Act, 2005", "NCW", "https://www.ncw.gov.in/", "women,domestic violence,pwdva", true),
            topic(cats.get(3), "Right to Free Education", "ch-education", "Free elementary schooling for ages 6-14.", "Guarantees neighbourhood schooling without capitation fees.", "Article 21A & RTE Act, 2009", "NCPCR", "https://ncpcr.gov.in/", "child,education,rte,school", false),
            topic(cats.get(4), "Fair Wages & Forced Labour Ban", "lb-wages", "Statutory minimum wages and ban on begar.", "Protects timely wages and prohibits forced labour.", "Article 23 & Minimum Wages Act, 1948", "India Code", "https://www.indiacode.nic.in/", "wages,labour,salary,article 23", true),
            topic(cats.get(5), "Senior Citizens Maintenance", "sc-maintenance", "Maintenance tribunals for elderly parents.", "Allows parents to claim maintenance and property protection.", "Senior Citizens Act, 2007", "India Code", "https://www.indiacode.nic.in/", "senior citizen,parents,maintenance", false),
            topic(cats.get(6), "Right to Information (RTI)", "rti-filing", "Request official records from public bodies.", "PIOs ordinarily reply within 30 days (48h for life/liberty).", "RTI Act, 2005", "RTI Online", "https://rtionline.gov.in/", "rti,information,pio,30 days", true),
            topic(cats.get(7), "Equal Justice & Free Legal Aid", "ot-legal-aid", "Free legal services for eligible citizens.", "NALSA, KSLSA, and DLSAs provide legal aid under the 1987 Act.", "Article 39A & LSA Act, 1987", "NALSA", "https://nalsa.gov.in/", "legal aid,nalsa,kslsa,15100", true)
        ));
    }

    private void seedLegalAid() {
        legalAidRepo.saveAll(List.of(
            aid("What Free Legal Aid Means", "Free legal counsel and court-fee support under Article 39A and the LSA Act, 1987.", "what is", 1),
            aid("Why Free Legal Aid Matters", "Ensures equal access to justice regardless of economic or social barriers.", "why important", 2),
            aid("Legal Counsel Representation", "Appointing a legal aid advocate in courts and tribunals.", "service covered", 1),
            aid("Court Fees & Certified Copies", "Payment of court fees, drafting charges, and certified order copies.", "service covered", 2),
            aid("Women, Children & SC/ST Citizens", "Covered under Section 12(a) and 12(c) of the LSA Act, 1987.", "eligibility", 1),
            aid("Low Annual Income Threshold", "Covered under Section 12(h); official eligibility is decided solely by Legal Services Authorities.", "eligibility", 2),
            aid("Approach TLSC, DLSA, KSLSA or Call 15100", "Contact your local Legal Services Authority front office or call 15100.", "how to apply", 1),
            aid("Authority Review", "Submit an application for Section 13 prima facie review by the authority.", "how to apply", 2)
        ));
    }

    private void seedResources() {
        resourceRepo.saveAll(List.of(
            res("National Legal Services Authority (NALSA)", "Apex national body for free legal aid and Lok Adalats.", "https://nalsa.gov.in/", "Helpline: 15100 | Email: nalsa-dla@nic.in | Phone: 011-23382778", "national", "Legal Services Authorities"),
            res("Karnataka State Legal Services Authority (KSLSA)", "State Legal Services Authority for Karnataka.", "https://karnataka.nalsa.gov.in/", "Email: mskar-slsa@hck.gov.in | Phone: 080-22111730", "state", "Legal Services Authorities"),
            res("Department of Justice", "Ministry of Law & Justice portal (Tele-Law & Nyaya Bandhu).", "https://doj.gov.in/", null, "government", "Ministry & Justice Portals"),
            res("India Code", "Official national repository of Central and State Acts.", "https://www.indiacode.nic.in/", null, "government", "Legislation & Courts"),
            res("e-Courts India Services", "Official portal for case status and court orders.", "https://ecourts.gov.in/", null, "government", "Legislation & Courts"),
            res("National Consumer Helpline", "Official consumer grievance portal.", "https://consumerhelpline.gov.in/", null, "government", "Citizen Helplines"),
            res("RTI Online Portal", "Central Government online RTI filing portal.", "https://rtionline.gov.in/", null, "government", "Citizen Helplines")
        ));
    }

    private void seedFaqs() {
        faqRepo.saveAll(List.of(
            faq("What is legal aid?", "Free legal services provided under the LSA Act, 1987 to eligible citizens.", "legal-aid-basics", "Legal Aid Basics", true, 1),
            faq("Who can apply for free legal aid?", "Section 12 covers SC/ST, women, children, disabilities, workmen, detainees, and low-income citizens. Official eligibility is decided by Legal Services Authorities.", "eligibility-process", "Eligibility & Process", true, 2),
            faq("Where can I find legal-aid services in India?", "Visit your local DLSA, SLSA (such as KSLSA), nalsa.gov.in, or call 15100.", "eligibility-process", "Eligibility & Process", true, 3),
            faq("What is NALSA?", "National Legal Services Authority constituted under the 1987 Act.", "legal-aid-basics", "Legal Aid Basics", true, 4),
            faq("What is the difference between legal information and legal advice?", "Legal information explains general laws; legal advice applies law to personal facts and requires qualified counsel.", "about-portal", "About This Portal", false, 5),
            faq("How can I find official legal resources?", "Use verified .gov.in and .nic.in portals such as India Code, NALSA, KSLSA, and DoJ.", "rights-portals", "Rights & Portals", false, 6)
        ));
    }

    private void seedIntents() {
        intentRepo.saveAll(List.of(
            intent("greeting", "hello,hi,hey,namaste,help", "Hello! Ask about Fundamental Rights, Free Legal Aid, NALSA, Consumer Rights, or RTI.", "Know Your Rights", "rights.html", false),
            intent("free_legal_aid", "legal aid,free legal,eligibility,section 12,lok adalat", "Free legal aid is provided under Article 39A and Section 12 of the LSA Act, 1987. Call 15100 for NALSA.", "Visit NALSA", "https://nalsa.gov.in/", true),
            intent("nalsa_kslsa", "nalsa,kslsa,karnataka,15100", "NALSA helpline is 15100 (nalsa.gov.in). Karnataka SLSA is at karnataka.nalsa.gov.in.", "Visit KSLSA", "https://karnataka.nalsa.gov.in/", true),
            intent("fundamental_rights", "fundamental,constitution,article 14,article 21,article 32", "Fundamental Rights (Articles 14-32) protect equality, liberty, and constitutional remedies.", "India Code", "https://www.indiacode.nic.in/", true),
            intent("consumer_rights", "consumer,refund,defective,ecommerce", "Consumer Protection Act, 2019 covers defective goods, poor services, and e-commerce.", "Consumer Helpline", "https://consumerhelpline.gov.in/", true),
            intent("rti_act", "rti,information,pio", "Under the RTI Act, 2005, citizens can request public records from government authorities.", "RTI Online", "https://rtionline.gov.in/", true)
        ));
    }

    private void seedQuiz() {
        QuizQuestion q = new QuizQuestion();
        q.setQuestion("Which Constitutional Article directs the State to provide free legal aid?");
        q.setExplanation("Article 39A promotes equal justice and free legal aid.");
        q.setCategory("Free Legal Aid");
        List<String> opts = List.of("Article 39A", "Article 370", "Article 356", "Article 110");
        for (int i = 0; i < opts.size(); i++) {
            QuizOption o = new QuizOption();
            o.setOptionText(opts.get(i));
            o.setCorrect(i == 0);
            q.addOption(o);
        }
        quizRepo.save(q);
    }

    private Category cat(String name, String slug, String desc, String icon, String range) {
        Category c = new Category();
        c.setName(name); c.setSlug(slug); c.setDescription(desc); c.setIcon(icon); c.setArticleRange(range);
        return c;
    }

    private RightsTopic topic(Category cat, String title, String slug, String summary, String exp, String prov, String srcName, String srcUrl, String kw, boolean feat) {
        RightsTopic t = new RightsTopic();
        t.setCategory(cat); t.setTitle(title); t.setSlug(slug); t.setSummary(summary);
        t.setSimpleExplanation(exp); t.setLegalProvision(prov);
        t.setAwarenessInfo("Refer to the official source for complete statutory text.\nThis portal provides general awareness only.");
        t.setOfficialSourceName(srcName); t.setSourceUrl(srcUrl); t.setKeywords(kw);
        t.setFeatured(feat); t.setVerified(srcUrl != null);
        return t;
    }

    private LegalAidInfo aid(String title, String content, String type, int order) {
        LegalAidInfo l = new LegalAidInfo();
        l.setTitle(title); l.setContent(content); l.setSectionType(type);
        l.setDisplayOrder(order); l.setSourceUrl("https://nalsa.gov.in/"); l.setVerified(true);
        return l;
    }

    private Resource res(String name, String desc, String url, String contact, String type, String label) {
        Resource r = new Resource();
        r.setOrganisationName(name); r.setDescription(desc); r.setWebsiteUrl(url);
        r.setContactDetails(contact); r.setResourceType(type); r.setCategoryLabel(label); r.setVerified(true);
        return r;
    }

    private Faq faq(String q, String a, String cat, String label, boolean feat, int order) {
        Faq f = new Faq();
        f.setQuestion(q); f.setAnswer(a); f.setCategory(cat); f.setCategoryLabel(label);
        f.setFeatured(feat); f.setDisplayOrder(order);
        return f;
    }

    private ChatbotIntent intent(String name, String kw, String resp, String label, String url, boolean ext) {
        ChatbotIntent i = new ChatbotIntent();
        i.setIntentName(name); i.setKeywords(kw); i.setResponseText(resp);
        i.setRelatedLinkLabel(label); i.setRelatedLinkUrl(url); i.setExternalLink(ext);
        return i;
    }
}
