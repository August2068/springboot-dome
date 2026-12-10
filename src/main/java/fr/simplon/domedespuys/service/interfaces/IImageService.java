package fr.simplon.domedespuys.service.interfaces;

import fr.simplon.domedespuys.dto.ImageDTO;
import fr.simplon.domedespuys.entity.Image;
import fr.simplon.domedespuys.entity.Product;
import org.springframework.web.multipart.MultipartFile;

public interface IImageService extends
        IDelete
{
    Image create(ImageDTO dto, Product product);
    void flush();
    Image uploadImage(Product product, MultipartFile file, boolean isDefault);
}
