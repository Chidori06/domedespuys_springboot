package fr.simplon.domedespuys.controller;

import com.fasterxml.jackson.annotation.JsonView;
import fr.simplon.domedespuys.dto.PurchasePostDTO;
import fr.simplon.domedespuys.dto.PurchasePutDTO;
import fr.simplon.domedespuys.entity.Purchase;
import fr.simplon.domedespuys.service.interfaces.IPurchaseService;
import fr.simplon.domedespuys.view.PurchaseView;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api")
public class PurchaseRestController {

    public final IPurchaseService purchaseService;

    @GetMapping("/user/purchase")
    @JsonView(PurchaseView.PurchaseListView.class)
    public List<Purchase> getPurchases(){
        return purchaseService.getCollection();
    }

    @GetMapping("/user/purchase/{id}")
    @JsonView(PurchaseView.PurchaseDetailView.class)
    public Purchase getPurchaseById(@PathVariable String id){
        return purchaseService.getById(id);
    }

    @PostMapping("/admin/purchase")
    @ResponseStatus(HttpStatus.CREATED)
    @JsonView(PurchaseView.PurchaseDetailView.class)
    public Purchase createPurchase(@Valid @RequestBody PurchasePostDTO dto){
        return purchaseService.create(dto);
    }

    @PutMapping("/admin/purchase/{id}")
    @JsonView(PurchaseView.PurchaseDetailView.class)
    public Purchase updatePurchase(@PathVariable String id,@Valid @RequestBody PurchasePutDTO dto){
        return purchaseService.update(id, dto);
    }

}
