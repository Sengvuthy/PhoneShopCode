package Superior.phoneshop.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import Superior.phoneshop.entity.Sale;

public interface SaleRepository extends JpaRepository<Sale, Long>{

	Optional<Sale> findById(Long id);
}
