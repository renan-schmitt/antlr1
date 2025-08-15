package br.com.renanschmitt.medium.antlr1.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Product {
  @Id private Long id;
  private String name;
  private Double price;
  private String description;
  private String category;
}
