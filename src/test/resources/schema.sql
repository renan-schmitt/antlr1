  DROP TABLE IF EXISTS Product;

  CREATE TABLE Product (
      id BIGINT PRIMARY KEY,
      name VARCHAR(255),
      price DOUBLE,
      description VARCHAR(255),
      category VARCHAR(255)
  );