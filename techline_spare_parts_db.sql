-- MySQL dump 10.13  Distrib 8.0.43, for Win64 (x86_64)
--
-- Host: localhost    Database: techline_spare_parts_db
-- ------------------------------------------------------
-- Server version	8.0.43

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `app_users`
--

DROP TABLE IF EXISTS `app_users`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `app_users` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `password` varchar(255) NOT NULL,
  `role` varchar(50) NOT NULL,
  `username` varchar(100) NOT NULL,
  `address` varchar(500) DEFAULT NULL,
  `email` varchar(150) DEFAULT NULL,
  `first_name` varchar(100) DEFAULT NULL,
  `last_name` varchar(100) DEFAULT NULL,
  `contact_number` varchar(10) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UKspsnwr241e9k9c8p5xl4k45ih` (`username`)
) ENGINE=InnoDB AUTO_INCREMENT=14 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `app_users`
--

LOCK TABLES `app_users` WRITE;
/*!40000 ALTER TABLE `app_users` DISABLE KEYS */;
INSERT INTO `app_users` VALUES (1,'$2a$10$upbJtu.6XqsU2lZ/NzJ7JeYStc8u8ZOc27544f6lLpKT0cBwee7wi','ROLE_ADMIN','admin',NULL,NULL,NULL,NULL,NULL),(2,'$2a$10$T8lUit.ESeMWVLN7dRmfsOaPjNoBFGYw86cqVDnIcodcfnpS/y7eG','ROLE_INVENTORY_MANAGER','senuri',NULL,NULL,NULL,NULL,NULL),(3,'$2a$10$w6BMxU7ZTrW.apy9bQH5du/lXs4lhXFl0DQ51Ku3CfdAKH7heBsIK','ROLE_SALES_OFFICER','navindu',NULL,NULL,NULL,NULL,NULL),(4,'$2a$10$vX1S0onvgN.WDRoay6sJ1ew34syRLpDvhiXowe3fcGRriGHn9K6Ka','ROLE_CUSTOMER_SERVICE_REP','thirath',NULL,NULL,NULL,NULL,NULL),(5,'$2a$10$p/PGrm0n7N7qigjOb6MxTeWeOkW.1o8OI37rh22jb149JLVG72xza','ROLE_PROCUREMENT_OFFICER','pahan',NULL,NULL,NULL,NULL,NULL),(6,'$2a$10$vv/0UScoptCiXbWimH4dVOe3JWtC7B2hZiKZZAYdSQ9daZ45xP.LS','ROLE_USER','Nimal',NULL,NULL,NULL,NULL,NULL),(7,'$2a$10$EUtyaBGxH9E8CQQmZDRwJOhVutyLGA1N9K5q7r3FV4OzpSVaDPEdO','ROLE_USER','Pahan2003','247/64,Deegala Estate,first lane, Jalthara, Ranala','pahansrr@gmail.com','Pahan','Ranasinghe',NULL),(8,'$2a$10$GQsO/kqpIRrDFSUYL0J9y.PMwO8Inj96A3VGPTsj1BvQK0Ec7.cs2','ROLE_USER','Isuru','153, Panagoda, Homagama.','isuru@gmail.com','Isuru ','Rathnayake','0777123456'),(9,'$2a$10$KHG9NJY2IiSwOYNF7hyJ1eiwQcoUNz7O556joc.K4eIDM3IA4HtA6','ROLE_USER','Heshan Silva','21, Joseph\'s Ln, Colombo 4.','pahansrr@gmail.com','Heshan','De Silva','0774567891'),(10,'$2a$10$0suf.4dTsDlNOWuJTd1LG.3kEJsgA3Fnm3usnC5JrufdWq/cddPQS','ROLE_USER','testcustomer','123 Test St','test@example.com','Test','Customer','0771234567'),(11,'$2a$10$XzJKIfM/uZNxVMnJLxwkI.DPTmWBRHnWSle7eQSSeODLMbk.pVH6m','ROLE_USER','chamath','51, Nonagama Road, Pallegama, Embilipitiya','chamaths@gmail.com','Chamath ','Senevirathna','0716549872'),(12,'$2a$10$T0xF9F1GdcD3Pq8ISAISzeJreqqqyOMVwpyBcr.ofV/iYPmv1ZWr.','ROLE_USER','savinda','129, 1 High Level Rd, Pannipitiya ','savindap@gmail.com','Savinda','Perera','0777871931'),(13,'$2a$10$w3RG.4NHBsJ2sbHaA0WJU.SzR9JJF3sAVxkwtiwWuZY1v8xlC/UlO','ROLE_USER','hasitha','11B gampaha','hasithsilva@gmail.com','hasith','silva','0776785658');
/*!40000 ALTER TABLE `app_users` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `categories`
--

DROP TABLE IF EXISTS `categories`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `categories` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `description` varchar(255) DEFAULT NULL,
  `name` varchar(255) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UKt8o6pivur7nn124jehx7cygw5` (`name`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `categories`
--

LOCK TABLES `categories` WRITE;
/*!40000 ALTER TABLE `categories` DISABLE KEYS */;
INSERT INTO `categories` VALUES (1,'General spare parts','General'),(2,'Memory modules','RAM'),(3,'Solid state drives','SSD'),(4,'Motherboards','Motherboard'),(5,'Processors','CPU'),(6,'Graphics cards','GPU'),(7,'Power supply units','PSU'),(8,'liquid cooler','cooling');
/*!40000 ALTER TABLE `categories` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `customers`
--

DROP TABLE IF EXISTS `customers`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `customers` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `address` varchar(500) DEFAULT NULL,
  `email` varchar(255) DEFAULT NULL,
  `name` varchar(255) NOT NULL,
  `phone` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `customers`
--

LOCK TABLES `customers` WRITE;
/*!40000 ALTER TABLE `customers` DISABLE KEYS */;
INSERT INTO `customers` VALUES (1,'21, Joseph\'s Ln, Colombo 4.','pahansrr@gmail.com','Heshan De Silva','0774567891'),(2,'247/64 colombo 8','saman1@gmail.com','Saman','0777871952'),(3,'','online@techline.com','Online Shopper','0712343215'),(4,'247/64,Deegala Estate,first lane, Jalthara, Ranala','pahansrr@gmail.com','Pahan Ranasinghe',NULL),(5,'129, 1 High Level Rd, Pannipitiya ','isuru@gmail.com','Savinda Perera','0777871931'),(6,'21, Joseph\'s Ln, Colombo 4.','pahansrr@gmail.com','Heshan De SIlva','0774567891'),(7,'123 Test St','test@example.com','Test Customer','0771234567'),(8,'51, Nonagama Road, Pallegama, Embilipitiya','chamaths@gmail.com','Chamath  Senevirathna','0716549872'),(9,'129, 1 High Level Rd, Pannipitiya ','isuru@gmail.com','Savinda Perera','0777871931'),(10,'11B gampaha','hasithsilva@gmail.com','hasith silva','0776785658');
/*!40000 ALTER TABLE `customers` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `notifications`
--

DROP TABLE IF EXISTS `notifications`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `notifications` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `created_at` datetime(6) NOT NULL,
  `link` varchar(500) DEFAULT NULL,
  `message` varchar(1000) NOT NULL,
  `is_read` bit(1) NOT NULL,
  `recipient_username` varchar(100) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `notifications`
--

LOCK TABLES `notifications` WRITE;
/*!40000 ALTER TABLE `notifications` DISABLE KEYS */;
INSERT INTO `notifications` VALUES (1,'2026-03-29 09:23:34.989691','/warranty/claims/4/update','New warranty claim #4 submitted by Isuru Rathnayake.',_binary '','admin'),(2,'2026-03-29 10:44:06.671654','/notifications','Your warranty claim #5 has been submitted successfully. We\'ll review it shortly.',_binary '\0','testcustomer'),(3,'2026-03-29 10:44:06.902666','/warranty/claims/5/update','New warranty claim #5 submitted by Test Customer.',_binary '','admin'),(4,'2026-03-29 11:17:29.215744','/warranty/claims/6/update','New warranty claim #6 submitted by Test User.',_binary '','admin'),(5,'2026-03-29 12:06:54.460633','/notifications','Your warranty claim #7 has been submitted successfully. We\'ll review it shortly.',_binary '','Isuru'),(6,'2026-03-29 12:06:54.483842','/warranty/claims/7/update','New warranty claim #7 submitted by Isuru Rathnayake.',_binary '\0','admin'),(7,'2026-03-29 12:07:57.915331','/notifications','Your warranty claim #7 status has been updated to APPROVED.',_binary '','Isuru'),(8,'2026-03-30 08:51:53.190855','/notifications','Your warranty claim #7 status has been updated to UNDER_REVIEW.',_binary '','Isuru'),(9,'2026-04-02 03:56:21.467640','/notifications','Your warranty claim #8 has been submitted successfully. We\'ll review it shortly.',_binary '','Isuru'),(10,'2026-04-02 03:56:21.714011','/warranty/claims/8/update','New warranty claim #8 submitted by Isuru Rathnayake.',_binary '\0','admin'),(11,'2026-04-02 05:06:07.692885','/notifications','Your warranty claim #9 has been submitted successfully. We\'ll review it shortly.',_binary '\0','hasitha'),(12,'2026-04-02 05:06:07.723569','/warranty/claims/9/update','New warranty claim #9 submitted by hsaitha.',_binary '\0','admin');
/*!40000 ALTER TABLE `notifications` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `products`
--

DROP TABLE IF EXISTS `products`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `products` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `code` varchar(255) NOT NULL,
  `description` varchar(2000) DEFAULT NULL,
  `min_stock_level` int NOT NULL,
  `name` varchar(255) NOT NULL,
  `quantity_in_stock` int NOT NULL,
  `specifications` varchar(1000) DEFAULT NULL,
  `unit_price` decimal(12,2) NOT NULL,
  `warranty_months` int DEFAULT NULL,
  `category_id` bigint NOT NULL,
  `image_url` varchar(2000) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UK57ivhy5aj3qfmdvl6vxdfjs4p` (`code`),
  KEY `FKog2rp4qthbtt2lfyhfo32lsw9` (`category_id`),
  CONSTRAINT `FKog2rp4qthbtt2lfyhfo32lsw9` FOREIGN KEY (`category_id`) REFERENCES `categories` (`id`),
  CONSTRAINT `products_chk_1` CHECK ((`min_stock_level` >= 0)),
  CONSTRAINT `products_chk_2` CHECK ((`quantity_in_stock` >= 0))
) ENGINE=InnoDB AUTO_INCREMENT=17 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `products`
--

LOCK TABLES `products` WRITE;
/*!40000 ALTER TABLE `products` DISABLE KEYS */;
INSERT INTO `products` VALUES (1,'R1','Memory Type - 16GB\r\nTested Voltage - 1.25\r\nColor - BLACK ',20,'CORSAIR VENGEANCE',136,'DDR5 5200MHz',119500.00,36,2,'https://www.nanotek.lk/storage/products/2035/jVEXpYKAR0LZFXI8AJxGN6KUaOXeQKJSIHvFujTn.webp'),(2,'C1','4.2Ghz 6-cores 12-threads\r\nSocket Type - Socket AM4\r\nOperating Frequency - 3.6 GHz\r\nManufacturing Tech - 7nm\r\nThermal Design Power - 65W',20,'AMD Ryzen 5 5500',118,'AM4, 3.6Ghz, 65W',34500.00,60,5,'https://www.nanotek.lk/storage/products/1933/DWgd0BFBL2FtUghfUgHlh5gNw6U682mHrNwN0Icd.webp'),(3,'G1','NVIDIA® GeForce RTX™ 5050\r\nExtreme Performance: 2617 MHz\r\nMemory 8GB GDDR6\r\nPower consumption 130 W',20,'MSI GeForce RTX 5050 8G VENTUS 2X OC',15,'Model - G5050-8S2C, GDDR6',127500.00,48,6,'https://www.nanotek.lk/storage/products/1584/QhnEK4btgjlQmTNxZqCtxWVOdBlxgoUK36dUhER9.webp'),(4,'M1','Intel® Z790 Chipset\r\n128GB DDR4\r\nDual Channel Memory Architecture',50,'ASUS ROG STRIX Z790-A GAMING WIFI D4',163,'Refer to www.asus.com for CPU support list.',122500.00,36,4,'https://www.nanotek.lk/storage/products/1956/LZ2esXk4KfNYa1aa4G8y5DAiT3OTw3pJszzCqgeD.webp'),(5,'PS1','Input Voltage 100V-240V\r\nInput Current	12A-6A\r\nInput Frequency Range 60Hz-50Hz',30,'ANTEC SF850X 850W ATX3.1 80+ GOLD',14,'850W',45000.00,84,7,'https://www.nanotek.lk/storage/products/1442/jHGtdi1IHWuBgR3y3kkH0InHmZKrUJEOF3thhkFD.webp'),(9,'R2','Speed\r\nDDR5-5600\r\n\r\nForm Factor\r\n288-pin DIMM (DDR5)\r\n\r\nModules\r\n1 x 16GB',50,'TEAM TFORCE VULCAN',111,'Voltage: 1.2 V',77100.00,24,2,'https://www.nanotek.lk/storage/products/378/JHKqIhPltAbnj6GMGWOiq836qLn7nQUe0JFAdkSC.webp'),(12,'C2','Total Cores - 6 (6 Performance Cores, 0 Efficiency Cores) \r\nTotal Threads - 12\r\nMax Memory Size (dependent on memory type) - 128 GB\r\nMemory Types Up to DDR5 4800 MT/s',10,'INTEL CORE I5-12400F (18M CACHE, UP TO 4.40 GHZ)',34,'Processor Base Power 65 W\r\nMaximum Turbo Power 117 W',44000.00,36,5,'https://www.nanotek.lk/storage/products/65/b1Pk52jXOU3wCN0m6RN0O8uL05DXYU1B228EwPZy.webp'),(14,'G2','Powered by the NVIDIA Blackwell architecture and DLSS 4\r\n8-Pin PCIe power connector\r\nSFF-Ready Graphics Card\r\nCompact dual-fan form factor\r\nBladeLink Fans\r\nMetal Backplate',20,'ZOTAC GAMING GeForce RTX 5050 Twin Edge 8GB',41,'8GB GDDR6\r\nEngine Clock - 2572 MHz\r\nMemory Clock - 20 Gbps',127500.00,36,6,'https://www.nanotek.lk/storage/products/1562/dVdqrv6iHDx8ifHPiwFy6fUGDyAVLEOGm0EeSF4N.webp'),(15,'M2','CPU - Intel® Socket LGA1700 for 13th Gen Intel® Core™ & 12th Gen Intel® Core™, Pentium® Gold and Celeron® Processors\r\n\r\nSupports Intel® Turbo Boost Technology 2.0 and Intel® Turbo Boost Max Technology 3.0\r\n\r\nMemory - 4 x DIMM, Max. 128GB, DDR4\r\n\r\nDual Channel Memory Architecture',25,'ASUS TUF GAMING H670-PRO WIFI D4',45,'Bluetooth v5.2\r\n1 x 24-pin Main Power connector\r\n1 x 8-pin +12V Power connector\r\n1 x 4-pin +12V Power connector',79000.00,36,4,'https://www.nanotek.lk/storage/products/1954/grQEVUN3OMRmzzwcQZwvuteaOpX7gDtJbH7nxati.webp');
/*!40000 ALTER TABLE `products` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `purchase_order_items`
--

DROP TABLE IF EXISTS `purchase_order_items`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `purchase_order_items` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `quantity` int NOT NULL,
  `unit_price` decimal(12,2) NOT NULL,
  `product_id` bigint NOT NULL,
  `purchase_order_id` bigint NOT NULL,
  PRIMARY KEY (`id`),
  KEY `FKs16e5vrvsp8alu0xp8m3a2ol5` (`product_id`),
  KEY `FKo3yj8ocbw2kav38548t22hgh8` (`purchase_order_id`),
  CONSTRAINT `FKo3yj8ocbw2kav38548t22hgh8` FOREIGN KEY (`purchase_order_id`) REFERENCES `purchase_orders` (`id`),
  CONSTRAINT `FKs16e5vrvsp8alu0xp8m3a2ol5` FOREIGN KEY (`product_id`) REFERENCES `products` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `purchase_order_items`
--

LOCK TABLES `purchase_order_items` WRITE;
/*!40000 ALTER TABLE `purchase_order_items` DISABLE KEYS */;
INSERT INTO `purchase_order_items` VALUES (5,1,119500.00,1,5),(7,1,34500.00,2,7),(8,1,77100.00,9,8),(9,2,127500.00,3,9),(10,2,77100.00,9,10),(11,1,34500.00,2,11);
/*!40000 ALTER TABLE `purchase_order_items` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `purchase_orders`
--

DROP TABLE IF EXISTS `purchase_orders`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `purchase_orders` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `order_date` datetime(6) NOT NULL,
  `status` enum('APPROVED','DELIVERED','PENDING') NOT NULL,
  `total_amount` decimal(12,2) NOT NULL,
  `supplier_id` bigint NOT NULL,
  PRIMARY KEY (`id`),
  KEY `FKrpdasmb8y8xs5tiy4369xpinq` (`supplier_id`),
  CONSTRAINT `FKrpdasmb8y8xs5tiy4369xpinq` FOREIGN KEY (`supplier_id`) REFERENCES `suppliers` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `purchase_orders`
--

LOCK TABLES `purchase_orders` WRITE;
/*!40000 ALTER TABLE `purchase_orders` DISABLE KEYS */;
INSERT INTO `purchase_orders` VALUES (5,'2026-04-02 05:27:21.401370','DELIVERED',119500.00,2),(7,'2026-04-11 13:31:12.812549','DELIVERED',34500.00,2),(8,'2026-04-11 13:33:04.490056','DELIVERED',77100.00,3),(9,'2026-04-11 18:06:51.993582','DELIVERED',255000.00,1),(10,'2026-04-11 18:08:19.495082','DELIVERED',154200.00,2),(11,'2026-04-11 18:45:06.249541','APPROVED',34500.00,1);
/*!40000 ALTER TABLE `purchase_orders` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sale_items`
--

DROP TABLE IF EXISTS `sale_items`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `sale_items` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `quantity` int NOT NULL,
  `total_price` decimal(12,2) NOT NULL,
  `unit_price` decimal(12,2) NOT NULL,
  `product_id` bigint NOT NULL,
  `sale_id` bigint NOT NULL,
  PRIMARY KEY (`id`),
  KEY `FK8g0sjiqs7tg055o06p6wawu39` (`product_id`),
  KEY `FK7tcpbc5c5mpnm8fl2phl8ep7l` (`sale_id`),
  CONSTRAINT `FK7tcpbc5c5mpnm8fl2phl8ep7l` FOREIGN KEY (`sale_id`) REFERENCES `sales` (`id`),
  CONSTRAINT `FK8g0sjiqs7tg055o06p6wawu39` FOREIGN KEY (`product_id`) REFERENCES `products` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=25 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sale_items`
--

LOCK TABLES `sale_items` WRITE;
/*!40000 ALTER TABLE `sale_items` DISABLE KEYS */;
INSERT INTO `sale_items` VALUES (17,1,122500.00,122500.00,4,16),(18,1,119500.00,119500.00,1,17),(20,1,34500.00,34500.00,2,18),(22,1,34500.00,34500.00,2,20),(23,1,34500.00,34500.00,2,21),(24,1,127500.00,127500.00,3,21);
/*!40000 ALTER TABLE `sale_items` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sales`
--

DROP TABLE IF EXISTS `sales`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `sales` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `sale_date` datetime(6) NOT NULL,
  `total_amount` decimal(12,2) NOT NULL,
  `customer_id` bigint DEFAULT NULL,
  `delivery_method` varchar(255) DEFAULT NULL,
  `payment_method` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKd94vrikapjd2ews1k4lb71sfg` (`customer_id`),
  CONSTRAINT `FKd94vrikapjd2ews1k4lb71sfg` FOREIGN KEY (`customer_id`) REFERENCES `customers` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=22 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sales`
--

LOCK TABLES `sales` WRITE;
/*!40000 ALTER TABLE `sales` DISABLE KEYS */;
INSERT INTO `sales` VALUES (1,'2026-03-01 05:34:41.783205',34500.00,NULL,NULL,NULL),(2,'2026-03-04 09:05:06.583940',250000.00,NULL,NULL,NULL),(6,'2026-03-22 22:07:41.673145',119500.00,1,NULL,NULL),(7,'2026-03-22 22:08:14.869065',34500.00,1,NULL,NULL),(8,'2026-03-22 22:14:53.685400',119500.00,1,NULL,NULL),(12,'2026-03-26 17:00:00.971012',77100.00,5,'Home Delivery','Pay online'),(13,'2026-03-29 07:09:45.096410',122500.00,1,'Home Delivery','Bank Transfer'),(14,'2026-03-29 09:13:54.460270',127500.00,5,'Home Delivery','Pay online'),(15,'2026-03-29 12:05:35.640272',119500.00,5,'Home Delivery','Bank Transfer'),(16,'2026-03-31 18:11:13.737943',122500.00,5,'Home Delivery','Pay online'),(17,'2026-04-01 04:34:50.811861',119500.00,1,'Home Delivery','Bank Transfer'),(18,'2026-04-01 05:01:49.743308',162000.00,5,'Home Delivery','Bank Transfer'),(19,'2026-04-01 17:13:29.193924',44000.00,8,'Home Delivery','Bank Transfer'),(20,'2026-04-02 05:03:18.857178',34500.00,10,'Home Delivery','Bank Transfer'),(21,'2026-04-02 05:20:43.187933',162000.00,5,'Home Delivery','Bank Transfer');
/*!40000 ALTER TABLE `sales` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `search_history`
--

DROP TABLE IF EXISTS `search_history`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `search_history` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `search_term` varchar(500) NOT NULL,
  `searched_at` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `search_history`
--

LOCK TABLES `search_history` WRITE;
/*!40000 ALTER TABLE `search_history` DISABLE KEYS */;
INSERT INTO `search_history` VALUES (1,'R1','2026-04-02 05:15:04.160127');
/*!40000 ALTER TABLE `search_history` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `service_tickets`
--

DROP TABLE IF EXISTS `service_tickets`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `service_tickets` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `created_at` datetime(6) DEFAULT NULL,
  `description` varchar(2000) NOT NULL,
  `due_date` datetime(6) DEFAULT NULL,
  `service_type` enum('OTHER','REPAIR','RETURN','WARRANTY_CLAIM') DEFAULT NULL,
  `status` enum('CANCELLED','COMPLETED','IN_PROGRESS','OPEN') NOT NULL,
  `customer_id` bigint NOT NULL,
  `product_id` bigint DEFAULT NULL,
  `sale_id` bigint DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKa5el3l9t5poqckruqhc5ci7ig` (`customer_id`),
  KEY `FK9xkm32tfm2f5vcjbdu3mtm42x` (`product_id`),
  KEY `FK1jl1n6x339cnx8vh078xjw5ou` (`sale_id`),
  CONSTRAINT `FK1jl1n6x339cnx8vh078xjw5ou` FOREIGN KEY (`sale_id`) REFERENCES `sales` (`id`),
  CONSTRAINT `FK9xkm32tfm2f5vcjbdu3mtm42x` FOREIGN KEY (`product_id`) REFERENCES `products` (`id`),
  CONSTRAINT `FKa5el3l9t5poqckruqhc5ci7ig` FOREIGN KEY (`customer_id`) REFERENCES `customers` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `service_tickets`
--

LOCK TABLES `service_tickets` WRITE;
/*!40000 ALTER TABLE `service_tickets` DISABLE KEYS */;
INSERT INTO `service_tickets` VALUES (1,'2026-03-30 07:03:34.362918','Faulty unit.\r\nWarranty claim expected.',NULL,NULL,'IN_PROGRESS',1,1,1),(2,'2026-03-29 07:14:57.202046','[ASUS ROG STRIX Z790-A GAMING WIFI D4 (M1)] Possible water Ingestion.',NULL,'WARRANTY_CLAIM','OPEN',1,NULL,NULL);
/*!40000 ALTER TABLE `service_tickets` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `supplier_payments`
--

DROP TABLE IF EXISTS `supplier_payments`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `supplier_payments` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `amount` decimal(12,2) NOT NULL,
  `payment_date` datetime(6) NOT NULL,
  `reference` varchar(500) DEFAULT NULL,
  `purchase_order_id` bigint DEFAULT NULL,
  `supplier_id` bigint NOT NULL,
  PRIMARY KEY (`id`),
  KEY `FKcpo2xp1u6l72dwah3g42lvm2y` (`purchase_order_id`),
  KEY `FKdwv3fhnvnbuvd6h2ri8iuiw2q` (`supplier_id`),
  CONSTRAINT `FKcpo2xp1u6l72dwah3g42lvm2y` FOREIGN KEY (`purchase_order_id`) REFERENCES `purchase_orders` (`id`),
  CONSTRAINT `FKdwv3fhnvnbuvd6h2ri8iuiw2q` FOREIGN KEY (`supplier_id`) REFERENCES `suppliers` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `supplier_payments`
--

LOCK TABLES `supplier_payments` WRITE;
/*!40000 ALTER TABLE `supplier_payments` DISABLE KEYS */;
/*!40000 ALTER TABLE `supplier_payments` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `supplier_products`
--

DROP TABLE IF EXISTS `supplier_products`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `supplier_products` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `supplier_price` decimal(12,2) NOT NULL,
  `supplier_product_code` varchar(255) DEFAULT NULL,
  `product_id` bigint NOT NULL,
  `supplier_id` bigint NOT NULL,
  PRIMARY KEY (`id`),
  KEY `FK9hkf1oec6mv7lwo4ai3c0uv2c` (`product_id`),
  KEY `FK16e0uqyscot6pd4fqdw0uwlhf` (`supplier_id`),
  CONSTRAINT `FK16e0uqyscot6pd4fqdw0uwlhf` FOREIGN KEY (`supplier_id`) REFERENCES `suppliers` (`id`),
  CONSTRAINT `FK9hkf1oec6mv7lwo4ai3c0uv2c` FOREIGN KEY (`product_id`) REFERENCES `products` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `supplier_products`
--

LOCK TABLES `supplier_products` WRITE;
/*!40000 ALTER TABLE `supplier_products` DISABLE KEYS */;
/*!40000 ALTER TABLE `supplier_products` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `suppliers`
--

DROP TABLE IF EXISTS `suppliers`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `suppliers` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `address` varchar(500) DEFAULT NULL,
  `contact_person` varchar(255) DEFAULT NULL,
  `email` varchar(255) DEFAULT NULL,
  `name` varchar(255) NOT NULL,
  `phone` varchar(255) DEFAULT NULL,
  `delivery_reliability_score` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `suppliers`
--

LOCK TABLES `suppliers` WRITE;
/*!40000 ALTER TABLE `suppliers` DISABLE KEYS */;
INSERT INTO `suppliers` VALUES (1,'110A Galle Rd, Dehiwala-Mount Lavinia.','Mr. Nalinda Perera ','nalinda97@gmail.com','NanoTek Solutions','0760346214',''),(2,'21 Joseph\'s Ln, Colombo.','Mr. Chamara De Silva','chamarads@gmail.com','RedLine Technologies','0777875935',NULL),(3,'No.100, Galle Road,\r\nBambalapitiya, Colombo 04.','Ayesh Samarasinghe','ayeshsm@gmail.com','Games Street PVT (LTD)','0777435697','');
/*!40000 ALTER TABLE `suppliers` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `warranty_claims`
--

DROP TABLE IF EXISTS `warranty_claims`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `warranty_claims` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `claim_date` datetime(6) NOT NULL,
  `documentation_ref` varchar(1000) DEFAULT NULL,
  `notes` varchar(2000) DEFAULT NULL,
  `status` enum('APPROVED','REJECTED','RESOLVED','SUBMITTED','UNDER_REVIEW') NOT NULL,
  `sale_item_id` bigint DEFAULT NULL,
  `service_ticket_id` bigint DEFAULT NULL,
  `customer_email` varchar(255) DEFAULT NULL,
  `customer_name` varchar(255) DEFAULT NULL,
  `issue_description` varchar(2000) DEFAULT NULL,
  `product_code` varchar(100) DEFAULT NULL,
  `estimated_finish_date` date DEFAULT NULL,
  `rejection_reason` varchar(2000) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKdyq3ob7nwsqilx9e1qk9uiryf` (`sale_item_id`),
  KEY `FK1qvo5kxe11h1l6n38aywfci2f` (`service_ticket_id`),
  CONSTRAINT `FK1qvo5kxe11h1l6n38aywfci2f` FOREIGN KEY (`service_ticket_id`) REFERENCES `service_tickets` (`id`),
  CONSTRAINT `FKdyq3ob7nwsqilx9e1qk9uiryf` FOREIGN KEY (`sale_item_id`) REFERENCES `sale_items` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `warranty_claims`
--

LOCK TABLES `warranty_claims` WRITE;
/*!40000 ALTER TABLE `warranty_claims` DISABLE KEYS */;
INSERT INTO `warranty_claims` VALUES (1,'2026-03-05 03:45:01.038168',NULL,NULL,'SUBMITTED',NULL,NULL,'nimal@gmail.com','Nimal','Faulty product','R1',NULL,NULL),(2,'2026-03-05 05:36:50.069004',NULL,NULL,'SUBMITTED',NULL,NULL,'thirath@gmail.com','thirath','description','P2',NULL,NULL),(3,'2026-03-26 17:07:11.753079',NULL,NULL,'UNDER_REVIEW',NULL,NULL,'isuru@gmai.com','Isuru Rathnayake','Card Not Detected: The GPU fails to output an image','R2 (TEAM TFORCE VULCAN)',NULL,NULL),(4,'2026-03-29 09:23:32.680135',NULL,NULL,'UNDER_REVIEW',NULL,NULL,'isuru@gmai.com','Isuru Rathnayake','Got a black screen - The monitor lost signal, GPU fans started running at maximum speed.','MSI GeForce RTX 5050 (Code: G1)',NULL,NULL),(5,'2026-03-29 10:44:06.566403',NULL,NULL,'SUBMITTED',NULL,NULL,'test@example.com','Test Customer','Testing notification system. My email is test@example.com.','CPU-123',NULL,NULL),(6,'2026-03-29 11:17:27.317218',NULL,NULL,'UNDER_REVIEW',NULL,NULL,'test@test.com','Test User','Testing notification system','CPU-001',NULL,NULL),(7,'2026-03-29 12:06:54.434763',NULL,NULL,'UNDER_REVIEW',NULL,NULL,'isuru@gmail.com','Isuru Rathnayake','Notification Test.',' CORSAIR VENGEANCE Code: R1','2026-04-01',NULL),(8,'2026-04-02 03:56:20.868036',NULL,NULL,'SUBMITTED',NULL,NULL,'isuru@gmail.com','Isuru Rathnayake','Description','R2',NULL,NULL),(9,'2026-04-02 05:06:07.656338',NULL,NULL,'REJECTED',NULL,NULL,'hasitha@gmail.com','hsaitha','over clock issue','R1',NULL,NULL);
/*!40000 ALTER TABLE `warranty_claims` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-04-20 11:26:07
