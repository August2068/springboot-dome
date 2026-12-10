package fr.simplon.domedespuys.controller;

import com.fasterxml.jackson.annotation.JsonView;
import fr.simplon.domedespuys.dto.PageResponse;
import fr.simplon.domedespuys.dto.ProductPostDTO;
import fr.simplon.domedespuys.dto.ProductPutDTO;
import fr.simplon.domedespuys.entity.Product;
import fr.simplon.domedespuys.service.interfaces.IProductService;
import fr.simplon.domedespuys.view.ProductView;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@AllArgsConstructor
@RestController
@RequestMapping("/api")
public class ProductController {

    private final IProductService productService;

    @GetMapping("/noauth/product")
    @JsonView(ProductView.ProductListView.class)
    public List<Product> getProducts(){
        return productService.getCollection();
    }

    @GetMapping("/noauth/product/all")
    @JsonView(ProductView.ProductListView.class)
    public PageResponse<Product> getProductsPagination(
            @PageableDefault(
                    size = 10,// nb Element par page
                    sort = "label", // order by
                    direction = Sort.Direction.ASC
            ) Pageable pageable
    ){
        return PageResponse.of(productService.getCollectionPage(pageable));
    }

    @GetMapping("/noauth/product/label/{label}")
    @JsonView(ProductView.ProductListView.class)
    public List<Product> getProductsSearch(@PathVariable String label){
        return productService.getProductWhereLabelLike(label);
    }

    @GetMapping("/noauth/product/{id}")
    @JsonView(ProductView.ProductDetailView.class)
    public Product getProductById(@PathVariable String id){
        return productService.getById(id);
    }
    // faire en sorte qu'il ne renvoie pas de 500 si {id} n'est pas un long

    @PostMapping("/admin/product")
    @ResponseStatus(HttpStatus.CREATED)
    @JsonView(ProductView.ProductPostView.class)
    public Product createProduct(@Valid @RequestBody ProductPostDTO dto){ return productService.create(dto);}

    @PutMapping("/admin/product/{id}")
    @JsonView(ProductView.ProductDetailView.class)
    public Product updateProduct(@PathVariable String id, @Valid @RequestBody ProductPutDTO dto){ return productService.update(id, dto);}

}
