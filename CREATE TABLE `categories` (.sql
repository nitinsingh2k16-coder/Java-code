CREATE TABLE `categories` (
  `categories_id` int NOT NULL AUTO_INCREMENT,
  `categories_name` varchar(50) NOT NULL,
  `description` text,
  PRIMARY KEY (`categories_id`),
  UNIQUE KEY `categories_name` (`categories_name`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci