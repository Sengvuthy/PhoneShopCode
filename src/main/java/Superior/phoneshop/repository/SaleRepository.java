package Superior.phoneshop.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import Superior.phoneshop.entity.Sale;
import Superior.phoneshop.projection.ProductSold;

public interface SaleRepository extends JpaRepository<Sale, Long>{

	Optional<Sale> findById(Long id);
	
	@Query(value = "SELECT p.id as productId, p.name productName, sum(sd.unit) unit, sum(sd.unit * sd.sold_amount) totalAmount\r\n"
			+ "FROM sale_detail sd \r\n"
			+ "INNER JOIN sales s ON sd.sale_id = s.sale_id\r\n"
			+ "INNER JOIN products p ON p.id = sd.product_id\r\n"
			+ "WHERE date(s.sold_date) >= :startDate AND date(s.sold_date) <= endDate\r\n"
			+ "GROUP BY p.id, p.name\r\n"
			+ "", nativeQuery = true)
	List<ProductSold> findProductSold(LocalDate startDate, LocalDate endDate);
}
