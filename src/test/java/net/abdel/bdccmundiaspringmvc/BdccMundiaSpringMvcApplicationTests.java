package net.abdel.bdccmundiaspringmvc;

import net.abdel.bdccmundiaspringmvc.entities.Product;
import net.abdel.bdccmundiaspringmvc.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class BdccMundiaSpringMvcApplicationTests {

    @Autowired
    private ProductRepository productRepository;

    @Test
    void contextLoadsAndRepositorySearchAndEditWork() {
        List<Product> initial = productRepository.findByNameContainsIgnoreCase("smart");
        assertThat(initial).isNotEmpty();

        Product created = productRepository.save(Product.builder()
                .name("Keyboard")
                .price(350)
                .quantity(5)
                .build());
        assertThat(created.getId()).isNotNull();

        created.setPrice(399);
        productRepository.save(created);
        assertThat(productRepository.findById(created.getId()))
                .isPresent()
                .get()
                .extracting(Product::getPrice)
                .isEqualTo(399.0);

        productRepository.deleteById(created.getId());
        assertThat(productRepository.findById(created.getId())).isEmpty();
    }
}
