package com.zosh.service.impl;

import com.zosh.dto.ProductCreateRequest;
import com.zosh.entity.Category;
import com.zosh.entity.Product;
import com.zosh.entity.Seller;
import com.zosh.exceptions.NotFoundException;
import com.zosh.repository.CategoryRepository;
import com.zosh.repository.ProductRepository;
import com.zosh.service.ProductService;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Predicate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;


    @Override
    public Product create(ProductCreateRequest request, Seller seller) {

        Category category1 = categoryRepository.findByCategoryId(request.getCategory());

        if (category1 == null){

            Category category = new Category();
            category.setCategoryId(request.getCategory());
            category.setLevel(1);
            category1 = categoryRepository.save(category);
        }

        Category category2 = categoryRepository.findByCategoryId(request.getCategory2());

        if (category2 == null){

            Category category = new Category();
            category.setCategoryId(request.getCategory2());
            category.setLevel(2);
            category.setPercentCategory(category1);
            category2 = categoryRepository.save(category);
        }

        Category category3 = categoryRepository.findByCategoryId(request.getCategory3());

        if (category3 == null){

            Category category = new Category();
            category.setCategoryId(request.getCategory3());
            category.setLevel(3);
            category.setPercentCategory(category2);
            category3 = categoryRepository.save(category);
        }

        Integer discountPercentage = calculateDiscountPercentage(request.getMrpPrice(), request.getSellingPrice());

        Product product = new Product();

        product.setSeller(seller);
        product.setCategory(category3);
        product.setDescription(request.getDescription());
        product.setTitle(request.getTitle());
        product.setColor(request.getColor());
        product.setSellingPrice(request.getSellingPrice());
        product.setImages(request.getImages());
        product.setMrpPrice(request.getMrpPrice());
        product.setSizes(request.getSizes());
        product.setDiscountPercent(discountPercentage);

        return productRepository.save(product);
    }

    private Integer calculateDiscountPercentage(Integer mrpPrice, Integer sellingPrice) {

        if (mrpPrice <= 0) throw new IllegalArgumentException("Actual price must greater than 0");

        double discount = mrpPrice - sellingPrice;
        double discountPercentage = (discount / mrpPrice) * 100;
        return (int)discountPercentage;
    }

    @Override
    public void deleteProduct(Long productId) {

        Product product = findByProductId(productId);
        productRepository.delete(product);
    }

    @Override
    public Product updateProduct(Long productId, Product product) {
        return null;
    }

    @Override
    public Product findByProductId(Long productId) {

        return productRepository.findById(productId).orElseThrow(() -> new NotFoundException("product not found"));
    }

    @Override
    public List<Product> searchProducts(String query) {
        return productRepository.searchProducts(query);
    }

    @Override
    public Page<Product> getAllProducts(String category, String brands, String color, String sizes, Integer minPrice, Integer maxPrice, Integer minDiscount, String sort, String stock, Integer pageNumber) {

        Specification<Product> spec = (root, query, criteriaBuilder) -> {

            List<Predicate> predicates = new ArrayList<>();

            if (category != null){

                Join<Product, Category> categoryJoin = root.join("category");
                predicates.add(criteriaBuilder.equal(categoryJoin.get("categoryId"), category));
            }

            if (color != null && !color.isEmpty()){

                System.out.println("color : " + color);
                predicates.add(criteriaBuilder.equal(root.get("color"), color));
            }

            if (sizes != null && !sizes.isEmpty()){

                predicates.add(criteriaBuilder.equal(root.get("sizes"), sizes));
            }

            if (minPrice != null){

                predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("sellingPrice"), minPrice));
            }

            if (maxPrice != null){

                predicates.add(criteriaBuilder.lessThanOrEqualTo(root.get("sellingPrice"), maxPrice));
            }

            if (minDiscount != null){

                predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("discountPercent"), minDiscount));
            }

            if (stock != null){

                predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("stock"), stock));
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };


        Pageable pageable;

        if (sort != null && !sort.isEmpty()){

            switch (sort){

                case "price_low":
                    pageable = PageRequest.of(pageNumber!=pageNumber ? pageNumber : 0, 10, Sort.by("sellingPrice").ascending());
                    break;

                case "price_high":
                    pageable = PageRequest.of(pageNumber!=pageNumber ? pageNumber : 0, 10, Sort.by("sellingPrice").descending());
                    break;


                default:
                    pageable = PageRequest.of(pageNumber!=pageNumber ? pageNumber : 0, 10, Sort.unsorted());
                    break;
            }
        }

        else {
            pageable = PageRequest.of(pageNumber!=null ? pageNumber : 0, 10, Sort.unsorted());
        }

        return productRepository.findAll(spec, pageable);

    }

    @Override
    public List<Product> getProductsBySellerId(Long sellerId) {

        List<Product> products = productRepository.findBySeller_Id(sellerId);
        return products;
    }
}
