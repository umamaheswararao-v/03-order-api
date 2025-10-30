package in.infy.repo;

import in.infy.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepo extends JpaRepository<ProductEntity,Integer> {

    public List<ProductEntity> findByCategoryCategoryId(Long categoryId);
    public List<ProductEntity> findByNameContainingIgnoreCase(String productName);

}
