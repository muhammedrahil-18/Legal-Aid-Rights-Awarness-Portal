package com.legalaid.portal.service;

import com.legalaid.portal.dto.CategoryDto;
import com.legalaid.portal.dto.CategoryRequest;
import com.legalaid.portal.dto.PagedResponse;
import com.legalaid.portal.entity.Category;
import com.legalaid.portal.exception.DuplicateResourceException;
import com.legalaid.portal.exception.ResourceNotFoundException;
import com.legalaid.portal.repository.CategoryRepository;
import com.legalaid.portal.util.DtoMapper;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Transactional(readOnly = true)
    public PagedResponse<CategoryDto> getCategories(int page, int size) {
        Page<Category> pageData = categoryRepository.findAll(PageRequest.of(page, size, Sort.by("id").ascending()));
        List<CategoryDto> items = pageData.getContent().stream()
            .map(DtoMapper::toCategoryDto)
            .collect(Collectors.toList());
        return PagedResponse.fromPage(pageData, items);
    }

    @Transactional
    public CategoryDto createCategory(CategoryRequest request) {
        if (categoryRepository.existsBySlug(request.getSlug())) {
            throw new DuplicateResourceException("Category slug already exists: " + request.getSlug());
        }
        Category category = new Category();
        category.setName(request.getName().trim());
        category.setSlug(request.getSlug().trim());
        category.setDescription(request.getDescription().trim());
        category.setIcon(request.getIcon().trim());
        category.setArticleRange(request.getArticleRange() != null ? request.getArticleRange().trim() : null);
        return DtoMapper.toCategoryDto(categoryRepository.save(category));
    }

    @Transactional
    public CategoryDto updateCategory(Long id, CategoryRequest request) {
        Category existing = categoryRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));

        if (!existing.getSlug().equals(request.getSlug()) && categoryRepository.existsBySlug(request.getSlug())) {
            throw new DuplicateResourceException("Category slug already exists: " + request.getSlug());
        }
        existing.setName(request.getName().trim());
        existing.setSlug(request.getSlug().trim());
        existing.setDescription(request.getDescription().trim());
        existing.setIcon(request.getIcon().trim());
        existing.setArticleRange(request.getArticleRange() != null ? request.getArticleRange().trim() : null);
        return DtoMapper.toCategoryDto(categoryRepository.save(existing));
    }

    @Transactional
    public void deleteCategory(Long id) {
        if (!categoryRepository.existsById(id)) {
            throw new ResourceNotFoundException("Category not found with id: " + id);
        }
        categoryRepository.deleteById(id);
    }
}
