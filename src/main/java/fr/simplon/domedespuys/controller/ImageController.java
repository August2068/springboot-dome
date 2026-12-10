package fr.simplon.domedespuys.controller;

import com.fasterxml.jackson.annotation.JsonView;
import fr.simplon.domedespuys.entity.Image;
import fr.simplon.domedespuys.entity.Product;
import fr.simplon.domedespuys.service.interfaces.IImageService;
import fr.simplon.domedespuys.service.interfaces.IProductService;
import fr.simplon.domedespuys.view.ImageView;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

@AllArgsConstructor
@RestController
@RequestMapping("/api/admin/image")
public class ImageController {
    private final IImageService imageService;
    private final IProductService productService;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    @JsonView(ImageView.imageDetails.class)
    public Image uploadImage(@RequestParam String productId,
                             @RequestParam(defaultValue = "false") boolean isDefault,
                             @RequestParam("file")MultipartFile file){
        Product product = productService.getById(productId);
        if(product == null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Produit introuvable");
        }
        return imageService.uploadImage(product, file, isDefault);
    }

    @DeleteMapping("/{id}")
    public boolean deleteImage(@PathVariable String id){ return imageService.delete(id);}
}
