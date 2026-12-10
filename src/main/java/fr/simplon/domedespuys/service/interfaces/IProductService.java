package fr.simplon.domedespuys.service.interfaces;

import fr.simplon.domedespuys.dto.ProductDTO;
import fr.simplon.domedespuys.entity.Product;
import fr.simplon.domedespuys.service.interfaces.dao.*;
import org.springframework.data.domain.Page;

public interface IProductService extends
       ICollection<Product>,
        IPageable<Product>,
        IGetItem<Product>,
        ICreate<Product, ProductDTO>,
        IUpdate<Product, ProductDTO>
{
}
