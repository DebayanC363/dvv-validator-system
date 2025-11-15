CREATE TABLE institutions (
  code VARCHAR(10) PRIMARY KEY,
  name VARCHAR(255) NOT NULL
);

CREATE TABLE metrics (
  id INT PRIMARY KEY,
  description VARCHAR(255) NOT NULL
);

CREATE TABLE metric_values (
  institution_code VARCHAR(10),
  metric_id INT,
  value INT,
  PRIMARY KEY (institution_code, metric_id),
  FOREIGN KEY (institution_code) REFERENCES institutions(code),
  FOREIGN KEY (metric_id) REFERENCES metrics(id)
);

CREATE TABLE validation_rules (
  id INT AUTO_INCREMENT PRIMARY KEY,
  field VARCHAR(50),
  expected_value VARCHAR(50),
  validation_condition VARCHAR(10)
);

CREATE TABLE dvv_results (
  id INT AUTO_INCREMENT PRIMARY KEY,
  institution_code VARCHAR(10),
  field VARCHAR(50),
  message TEXT
);
