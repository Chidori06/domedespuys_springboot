package fr.simplon.domedespuys.controller;

import com.fasterxml.jackson.annotation.JsonView;
import fr.simplon.domedespuys.dto.BrandDTO;
import fr.simplon.domedespuys.dto.PageResponse;
import fr.simplon.domedespuys.entity.Brand;
import fr.simplon.domedespuys.entity.Product;
import fr.simplon.domedespuys.service.interfaces.IBrandService;
import fr.simplon.domedespuys.view.BrandView;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api")
public class BrandRestController {

  private final IBrandService brandService;

//    @GetMapping("/brand")
//    @JsonView(BrandView.BrandListView.class)
//    public List<Brand> getBrands() {
//        return brandService.getCollection();
//    }

  @GetMapping("/brand")
  @JsonView(BrandView.BrandListView.class)
  public PageResponse<Brand> getBrands(
          @PageableDefault(size = 20, sort = "label") Pageable pageable
  ) {
    return PageResponse.of(brandService.getPages(pageable));
  }

  @GetMapping("/brand/{id}")
    @JsonView(BrandView.BrandDetailView.class)
    public Brand getBrandById(@PathVariable String id) {
        return brandService.getById(id);
    }

    @PostMapping("/admin/brand")
    @ResponseStatus(HttpStatus.CREATED)
    @JsonView(BrandView.BrandDetailView.class)
    public Brand createBrand(@Valid @RequestBody BrandDTO dto) {
        return brandService.create(dto);
    }

    @PutMapping("/admin/brand/{id}")
    @JsonView(BrandView.BrandDetailView.class)
    public Brand updateBrand(@PathVariable String id, @Valid @RequestBody BrandDTO dto) {
      return brandService.update(id,dto);
    }

    @DeleteMapping("/admin/brand/{id}")
    @JsonView(BrandView.BrandDetailView.class)
    public boolean deleteBrand(@PathVariable String id) {
    return brandService.delete(id);
  }

}
