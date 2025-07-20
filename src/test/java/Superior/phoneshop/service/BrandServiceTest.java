//package Superior.phoneshop.service;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.mockito.Mockito.times;
//import static org.mockito.Mockito.verify;
//import static org.mockito.Mockito.when; // Import the `when` method
//
//import java.util.Optional;
//
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.Mock;
//import org.mockito.junit.jupiter.MockitoExtension;
//
//import Superior.phoneshop.entity.Brand;
//import Superior.phoneshop.repository.BrandRepository;
//import Superior.phoneshop.serviceImpl.BrandServiceImpl;
//
//@ExtendWith(MockitoExtension.class)
//public class BrandServiceTest {
//
//    @Mock
//    private BrandRepository brandRepository;
//    private BrandService brandService;
//
//    @BeforeEach
//    public void setUp() {
//        brandService = new BrandServiceImpl(brandRepository);
//    }
//
//    @Test
//    public void testCreate() {
//        // Given
//        Brand brand = new Brand();
//        brand.setName("Apple");
//
//        // When
//        brandService.create(brand);
//
//        // Then
//        verify(brandRepository, times(1)).save(brand);
//    }
//    
//    @Test
//    public void testGetById() {
//        // Given
//        Brand brand = new Brand();
//        brand.setName("Apple");
//        brand.setId(1);
//        // When
//        when(brandRepository.findById(1)).thenReturn(Optional.of(brand));
//        Brand brandReturn = brandService.getById(1);
//        // Then
//        assertEquals(1, brandReturn.getId());
//        assertEquals("Apple", brandReturn.getName());
//    }
//}
