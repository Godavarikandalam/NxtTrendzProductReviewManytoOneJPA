CREATE TABLE if not exists product(
    productId INT PRIMARY KEY AUTO_INCREMENT,
    productName	varchar(250),
    price DOUBLE
);

CREATE TABLE if not exists review(
    reviewId INT PRIMARY KEY AUTO_INCREMENT,
    reviewContent varchar(500),
    rating INT,
    productId INT,
    FOREIGN KEY (productId) REFERENCES product(productId)
);
