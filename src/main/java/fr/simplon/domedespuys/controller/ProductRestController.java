package fr.simplon.domedespuys.controller;

import com.fasterxml.jackson.annotation.JsonView;
import fr.simplon.domedespuys.dto.PageResponse;
import fr.simplon.domedespuys.dto.ProductDTO;
import fr.simplon.domedespuys.entity.Product;
import fr.simplon.domedespuys.service.interfaces.IProductService;
import fr.simplon.domedespuys.view.ProductView;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api")
public class ProductRestController {

    private final IProductService productService;

//    @GetMapping("/product")
//    @JsonView(ProductView.ProductListView.class)
//    public List<Product> getProducts() {
//        return productService.getCollection();
//    }

    @GetMapping("/product")
    @JsonView(ProductView.ProductListView.class)
    public PageResponse<Product> getProducts(
            @PageableDefault(size = 20, sort = "label") Pageable pageable
    ) {
        return PageResponse.of(productService.getPages(pageable));
    }

    @GetMapping("/product/{id}")
    @JsonView(ProductView.ProductDetailView.class)
    public Product getProductById(@PathVariable String id) {
        return productService.getById(id);
    }

    @PostMapping(path = "/{id}/image", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    @JsonView(ProductView.ProductDetailView.class)
    public Product uploadImage(
            @PathVariable String id,
            @RequestParam("file") MultipartFile file,
            @RequestParam(defaultValue = "false") boolean isDefault
    ) {
        return productService.addImage(id, file, isDefault);
    }

    @PostMapping("/admin/product")
    @ResponseStatus(HttpStatus.CREATED)
    @JsonView(ProductView.ProductDetailView.class)
    public Product createProduct(@Valid @RequestBody ProductDTO dto){
        return productService.create(dto);
    }

    @PutMapping("/admin/product/{id}")
    @JsonView(ProductView.ProductDetailView.class)
    public Product updateProduct(@PathVariable String id,@Valid @RequestBody ProductDTO dto){
        return productService.update(id, dto);
    }

}
