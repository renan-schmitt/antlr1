package br.com.renanschmitt.medium.antlr1.repository;

import br.com.renanschmitt.medium.antlr1.filter.FilterExecutor;
import br.com.renanschmitt.medium.antlr1.filter.FilterResponse;
import br.com.renanschmitt.medium.antlr1.model.Product;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Log4j2
public class ProductRepository {

  private final FilterExecutor filterExecutor;
  private final EntityManager entityManager;

  public List<Product> findByFilter(String filter) {
    FilterResponse filterResponse = filterExecutor.execute(filter);

    String sql = "SELECT product FROM Product product WHERE " + filterResponse.where();

    log.info("SQL: {}", sql);
    log.info("Parameters: {}", filterResponse.parameters());

    TypedQuery<Product> query = entityManager.createQuery(sql, Product.class);

    filterResponse.parameters().forEach(query::setParameter);

    return query.getResultList();
  }
}
