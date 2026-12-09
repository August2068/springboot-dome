package fr.simplon.domedespuys.controller;

import com.fasterxml.jackson.annotation.JsonView;
import fr.simplon.domedespuys.dto.PurchasePostDTO;
import fr.simplon.domedespuys.dto.PurchasePutDTO;
import fr.simplon.domedespuys.entity.Purchase;
import fr.simplon.domedespuys.entity.User;
import fr.simplon.domedespuys.service.interfaces.IPurchaseProductService;
import fr.simplon.domedespuys.service.interfaces.IPurchaseService;
import fr.simplon.domedespuys.view.PurchaseView;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/api")
public class PurchaseController {
    private final IPurchaseService purchaseService;

    @GetMapping("/purchase")
    @JsonView(PurchaseView.PurchaseViewList.class)
    public List<Purchase> getPurchases(@AuthenticationPrincipal User user){
        return
        purchaseService.getCollection(user);
    }

    @GetMapping("/purchase/{id}")
    @PreAuthorize("@purchaseVoter.canEdit(#id, authentication)")
    @JsonView(PurchaseView.PurchaseDetail.class)
    public Purchase getPurchaseById(@PathVariable String id){
        return purchaseService.getById(id);
    }

    @PostMapping("/purchase")
    @ResponseStatus(HttpStatus.CREATED)
    @JsonView(PurchaseView.PurchaseDetail.class)
    public Purchase createPurchase(@Valid @RequestBody PurchasePostDTO dto, @AuthenticationPrincipal User user){ return purchaseService.create(dto, user);}

    @PutMapping("/admin/purchase/{id}")
    @PreAuthorize("@purchaseVoter.canEdit(#id, authentication)")
    @JsonView(PurchaseView.PurchaseDetail.class)
    public Purchase updatePurchase(@PathVariable String id, @Valid @RequestBody PurchasePutDTO dto){ return purchaseService.update(id, dto);}
}

