package br.com.renanschmitt.medium.antlr1;

import br.com.renanschmitt.medium.antlr1.filter.FilterExecutor;
import br.com.renanschmitt.medium.antlr1.repository.ProductRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.jdbc.Sql;

@DataJpaTest
@Sql(scripts = {"/schema.sql", "/data.sql"})
@Import({ProductRepository.class, FilterExecutor.class})
class ProductRepositoryTest {

  @Autowired private ProductRepository productRepository;

  @Test
  void nameEqLaptopTest() {
    final var result = productRepository.findByFilter("name eq 'Laptop'");

    Assertions.assertEquals(1, result.size());
    Assertions.assertEquals("Laptop", result.get(0).getName());
  }

  @Test
  void nameNeLaptopTest() {
    final var result = productRepository.findByFilter("name ne 'Laptop'");

    Assertions.assertEquals(9, result.size());
    Assertions.assertTrue(result.stream().noneMatch(product -> product.getName().equals("Laptop")));
  }

  @Test
  void priceGt120Test() {
    final var result = productRepository.findByFilter("price gt 120");

    Assertions.assertEquals(5, result.size());
    Assertions.assertTrue(result.stream().allMatch(product -> product.getPrice() > 120));
  }

  @Test
  void priceGe120Test() {
    final var result = productRepository.findByFilter("price ge 120");

    Assertions.assertEquals(6, result.size());
    Assertions.assertTrue(result.stream().allMatch(product -> product.getPrice() >= 120));
  }

  @Test
  void priceLt100Test() {
    final var result = productRepository.findByFilter("price lt 100");

    Assertions.assertEquals(4, result.size());
    Assertions.assertTrue(result.stream().allMatch(product -> product.getPrice() < 100));
  }

  @Test
  void priceLe75Test() {
    final var result = productRepository.findByFilter("price le 75");

    Assertions.assertEquals(4, result.size());
    Assertions.assertTrue(result.stream().allMatch(product -> product.getPrice() <= 75));
  }

  @Test
  void categoryEqElectronicsAndPriceLe1000Test() {
    final var result =
        productRepository.findByFilter("category eq 'Electronics' and price le 1000");

    Assertions.assertEquals(3, result.size());
    Assertions.assertTrue(
        result.stream()
            .allMatch(
                product ->
                    product.getPrice() <= 1000 && product.getCategory().equals("Electronics")));
  }

  @Test
  void categoryEqAccessoriesOrCategoryEqElectronics() {
    final var result =
        productRepository.findByFilter("category eq 'Accessories' or category eq 'Electronics'");

    Assertions.assertEquals(6, result.size());
    Assertions.assertTrue(
        result.stream()
            .anyMatch(
                product ->
                    product.getCategory().equals("Accessories")
                        || product.getCategory().equals("Electronics")));
  }
}
