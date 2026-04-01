CREATE DATABASE  IF NOT EXISTS `db_dam` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `db_dam`;
-- MySQL dump 10.13  Distrib 8.0.38, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: db_dam
-- ------------------------------------------------------
-- Server version	8.0.39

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
-- Table structure for table `fotografias`
--

DROP TABLE IF EXISTS `fotografias`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `fotografias` (
  `id_fotografia` int NOT NULL AUTO_INCREMENT,
  `enlace` varchar(255) NOT NULL,
  `producto` int NOT NULL,
  PRIMARY KEY (`id_fotografia`),
  KEY `fk_productofoto_idx` (`producto`),
  CONSTRAINT `fk_productofoto` FOREIGN KEY (`producto`) REFERENCES `productos` (`id_producto`)
) ENGINE=InnoDB AUTO_INCREMENT=55 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `fotografias`
--

LOCK TABLES `fotografias` WRITE;
/*!40000 ALTER TABLE `fotografias` DISABLE KEYS */;
INSERT INTO `fotografias` VALUES (1,'.\\\\src\\\\Recursos\\\\Cars\\\\Coche_ejemplo1.png',1),(2,'.\\\\src\\\\Recursos\\\\Cars\\\\Coche_ejemplo2.png',2),(3,'.\\\\src\\\\Recursos\\\\Cars\\\\Coche_ejemplo3.png',3),(4,'.\\\\src\\\\Recursos\\\\Cars\\\\Coche_ejemplo4.png',4),(5,'.\\\\src\\\\Recursos\\\\Cars\\\\Coche_ejemplo5.png',5),(6,'.\\\\src\\\\Recursos\\\\Cars\\\\Coche_ejemplo6.png',6),(7,'.\\\\src\\\\Recursos\\\\Cars\\\\Coche_ejemplo7.png',7),(8,'.\\\\src\\\\Recursos\\\\Cars\\\\Coche_ejemplo8.png',8),(9,'.\\\\src\\\\Recursos\\\\Cars\\\\Coche_ejemplo9.png',9),(10,'.\\\\src\\\\Recursos\\\\Cars\\\\Coche_ejemplo10.png',10),(11,'.\\\\src\\\\Recursos\\\\Cars\\\\Coche_ejemplo11.png',11),(12,'.\\\\src\\\\Recursos\\\\Cars\\\\Coche_ejemplo12.png',12),(13,'.\\\\src\\\\Recursos\\\\Cars\\\\Coche_ejemplo13.png',13),(14,'.\\\\src\\\\Recursos\\\\Cars\\\\Coche_ejemplo14.png',14),(15,'.\\\\src\\\\Recursos\\\\Cars\\\\Coche_ejemplo15.png',15),(16,'.\\\\src\\\\Recursos\\\\Cars\\\\Coche_ejemplo16.png',16),(17,'.\\\\src\\\\Recursos\\\\Cars\\\\Coche_ejemplo17.png',17),(18,'.\\\\src\\\\Recursos\\\\Cars\\\\Coche_ejemplo18.png',18),(19,'.\\\\src\\\\Recursos\\\\Cars\\\\Coche_ejemplo19.png',19),(20,'.\\\\src\\\\Recursos\\\\Cars\\\\Coche_ejemplo20.png',20),(21,'.\\\\src\\\\Recursos\\\\Cars\\\\Coche_ejemplo21.png',21),(22,'.\\\\src\\\\Recursos\\\\Cars\\\\Coche_ejemplo22.png',22),(23,'.\\\\src\\\\Recursos\\\\Cars\\\\Coche_ejemplo23.png',23),(24,'.\\\\src\\\\Recursos\\\\Cars\\\\Coche_ejemplo24.png',24),(25,'.\\\\src\\\\Recursos\\\\Cars\\\\Coche_ejemplo25.png',25),(26,'.\\\\src\\\\Recursos\\\\Cars\\\\Coche_ejemplo26.png',26),(27,'.\\\\src\\\\Recursos\\\\Cars\\\\Coche_ejemplo27.png',27),(28,'.\\\\src\\\\Recursos\\\\Cars\\\\1_details.png',1),(29,'.\\\\src\\\\Recursos\\\\Cars\\\\2_details.png',2),(30,'.\\\\src\\\\Recursos\\\\Cars\\\\3_details.png',3),(31,'.\\\\src\\\\Recursos\\\\Cars\\\\4_details.png',4),(32,'.\\\\src\\\\Recursos\\\\Cars\\\\5_details.png',5),(33,'.\\\\src\\\\Recursos\\\\Cars\\\\6_details.png',6),(34,'.\\\\src\\\\Recursos\\\\Cars\\\\7_details.png',7),(35,'.\\\\src\\\\Recursos\\\\Cars\\\\8_details.png',8),(36,'.\\\\src\\\\Recursos\\\\Cars\\\\9_details.png',9),(37,'.\\\\src\\\\Recursos\\\\Cars\\\\10_details.png',10),(38,'.\\\\src\\\\Recursos\\\\Cars\\\\11_details.png',11),(39,'.\\\\src\\\\Recursos\\\\Cars\\\\12_details.png',12),(40,'.\\\\src\\\\Recursos\\\\Cars\\\\13_details.png',13),(41,'.\\\\src\\\\Recursos\\\\Cars\\\\14_details.png',14),(42,'.\\\\src\\\\Recursos\\\\Cars\\\\15_details.png',15),(43,'.\\\\src\\\\Recursos\\\\Cars\\\\16_details.png',16),(44,'.\\\\src\\\\Recursos\\\\Cars\\\\17_details.png',17),(45,'.\\\\src\\\\Recursos\\\\Cars\\\\18_details.png',18),(46,'.\\\\src\\\\Recursos\\\\Cars\\\\19_details.png',19),(47,'.\\\\src\\\\Recursos\\\\Cars\\\\20_details.png',20),(48,'.\\\\src\\\\Recursos\\\\Cars\\\\21_details.png',21),(49,'.\\\\src\\\\Recursos\\\\Cars\\\\22_details.png',22),(50,'.\\\\src\\\\Recursos\\\\Cars\\\\23_details.png',23),(51,'.\\\\src\\\\Recursos\\\\Cars\\\\24_details.png',24),(52,'.\\\\src\\\\Recursos\\\\Cars\\\\25_details.png',25),(53,'.\\\\src\\\\Recursos\\\\Cars\\\\26_details.png',26),(54,'.\\\\src\\\\Recursos\\\\Cars\\\\27_details.png',27);
/*!40000 ALTER TABLE `fotografias` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `pedidos`
--

DROP TABLE IF EXISTS `pedidos`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `pedidos` (
  `id_pedido` int NOT NULL AUTO_INCREMENT,
  `usuario` int NOT NULL,
  `producto` int NOT NULL,
  `fecha de compra` date NOT NULL,
  `fecha de entrega` date NOT NULL,
  `lugar de entrega` varchar(90) NOT NULL,
  `entregado` tinyint NOT NULL,
  PRIMARY KEY (`id_pedido`),
  KEY `fk_usuariopedido_idx` (`usuario`),
  KEY `fk_productopedido_idx` (`producto`),
  CONSTRAINT `fk_productopedido` FOREIGN KEY (`producto`) REFERENCES `productos` (`id_producto`),
  CONSTRAINT `fk_usuariopedido` FOREIGN KEY (`usuario`) REFERENCES `usuarios` (`id_usuario`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `pedidos`
--

LOCK TABLES `pedidos` WRITE;
/*!40000 ALTER TABLE `pedidos` DISABLE KEYS */;
/*!40000 ALTER TABLE `pedidos` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Temporary view structure for view `producto_armado`
--

DROP TABLE IF EXISTS `producto_armado`;
/*!50001 DROP VIEW IF EXISTS `producto_armado`*/;
SET @saved_cs_client     = @@character_set_client;
/*!50503 SET character_set_client = utf8mb4 */;
/*!50001 CREATE VIEW `producto_armado` AS SELECT 
 1 AS `nombre`,
 1 AS `precio`,
 1 AS `kilometraje`,
 1 AS `año`,
 1 AS `descripcion`,
 1 AS `Prod_foto`,
 1 AS `id_producto`*/;
SET character_set_client = @saved_cs_client;

--
-- Temporary view structure for view `producto_armado_vendedor`
--

DROP TABLE IF EXISTS `producto_armado_vendedor`;
/*!50001 DROP VIEW IF EXISTS `producto_armado_vendedor`*/;
SET @saved_cs_client     = @@character_set_client;
/*!50503 SET character_set_client = utf8mb4 */;
/*!50001 CREATE VIEW `producto_armado_vendedor` AS SELECT 
 1 AS `nombre`,
 1 AS `precio`,
 1 AS `localizacion`,
 1 AS `kilometraje`,
 1 AS `año`,
 1 AS `vendedor`,
 1 AS `descripcion`,
 1 AS `Prod_foto`,
 1 AS `id_producto`*/;
SET character_set_client = @saved_cs_client;

--
-- Table structure for table `productos`
--

DROP TABLE IF EXISTS `productos`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `productos` (
  `id_producto` int NOT NULL AUTO_INCREMENT,
  `nombre` varchar(45) NOT NULL,
  `precio` int NOT NULL,
  `vendedor` int NOT NULL,
  `localizacion` varchar(45) NOT NULL,
  `matricula` varchar(20) NOT NULL,
  `kilometraje` int NOT NULL,
  `año` int NOT NULL,
  `descripcion` varchar(255) NOT NULL,
  PRIMARY KEY (`id_producto`),
  KEY `fk_vendedor_idx` (`vendedor`),
  CONSTRAINT `fk_vendedor` FOREIGN KEY (`vendedor`) REFERENCES `usuarios` (`id_usuario`)
) ENGINE=InnoDB AUTO_INCREMENT=28 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `productos`
--

LOCK TABLES `productos` WRITE;
/*!40000 ALTER TABLE `productos` DISABLE KEYS */;
INSERT INTO `productos` VALUES (1,'Zenthor XR',976,1,'Figueres','V5391HG',340247,1996,'ejemplo de descripción'),(2,'Quantar Z',2431,1,'Figueres','V5391HG',198253,2013,'ejemplo de descripción'),(3,'Aurelia 5X',2956,1,'Figueres','A5391HN',138731,2011,'ejemplo de descripción'),(4,'Mistral V8',1545,2,'Madrid','M5391LY',265231,1990,'ejemplo de descripción'),(5,'Veltron GT',4560,3,'Elche','S5391RL',169664,2009,'ejemplo de descripción'),(6,'Nebula S',5175,3,'Elche','C5391FG',87671,1996,'ejemplo de descripción'),(7,'Phantom 3',7400,4,'Murcia','S5391NG',98771,2006,'ejemplo de descripción'),(8,'Astron Elite',8540,4,'Murcia','T5391BN',221924,2014,'ejemplo de descripción'),(9,'Xenon Z3',9137,5,'Teruel','V5391NQ',168705,2018,'ejemplo de descripción'),(10,'Lumina R',8996,6,'Sevilla','F5391EO',93596,2020,'ejemplo de descripción'),(11,'Dyno Pro',11443,6,'Sevilla','X5391RD',259821,2024,'ejemplo de descripción'),(12,'Orion 2',13847,6,'Sevilla','Y5391QN',233054,2017,'ejemplo de descripción'),(13,'Celestra 9',12759,7,'Burgos','P5391OT',249662,2002,'ejemplo de descripción'),(14,'Zenthor XR',15000,8,'Palencia','T5391RP',287810,1997,'ejemplo de descripción'),(15,'Pulsar GT',18343,9,'Salamanca','T5391QZ',102501,1994,'ejemplo de descripción'),(16,'Eclipse RS',16788,10,'Lerida','M5391SS',188625,2006,'ejemplo de descripción'),(17,'Mirage XR',19846,11,'Castellon','F5391XU',259481,2021,'ejemplo de descripción'),(18,'Quantum X',24500,11,'Castellon','H5391VJ',174346,2019,'ejemplo de descripción'),(19,'Infinity L',28820,11,'Castellon','H5391ZI',98464,2015,'ejemplo de descripción'),(20,'Spectra V',30123,12,'Caceres','Y5391AG',98712,2017,'ejemplo de descripción'),(21,'Titanium S',45770,12,'Caceres','G5391LI',261382,1999,'ejemplo de descripción'),(22,'Vortex 4',78990,13,'Alicante','U5391KU',288427,2000,'ejemplo de descripción'),(23,'Nebula M',96128,13,'Alicante','W5391NN',258173,2023,'ejemplo de descripción'),(24,'Galactic R',99886,13,'Alicante','A5391QM',124254,2007,'ejemplo de descripción'),(25,'Zypher 1',103350,14,'Cordoba','T5391YT',199210,1998,'ejemplo de descripción'),(26,'Vectrus XI',118663,14,'Cordoba','I5391OE',70926,1996,'ejemplo de descripción'),(27,'Nexus Q',840,15,'Malaga','Z5391CF',132651,2008,'ejemplo de descripción');
/*!40000 ALTER TABLE `productos` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `usuarios`
--

DROP TABLE IF EXISTS `usuarios`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `usuarios` (
  `id_usuario` int NOT NULL AUTO_INCREMENT,
  `nombre` varchar(45) NOT NULL,
  `apellido` varchar(45) NOT NULL,
  `usuario` varchar(45) NOT NULL,
  `email` varchar(50) NOT NULL,
  `contraseña` varchar(45) NOT NULL,
  PRIMARY KEY (`id_usuario`)
) ENGINE=InnoDB AUTO_INCREMENT=17 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `usuarios`
--

LOCK TABLES `usuarios` WRITE;
/*!40000 ALTER TABLE `usuarios` DISABLE KEYS */;
INSERT INTO `usuarios` VALUES (1,'Silvia','Suarez','clecroissant','UhazALhH@gmail.com','passwordsample'),(2,'Horacio','Acosta','mirbread','UhazALhH@gmail.com','passwordsample'),(3,'Víctor','Ruiz','mirabloom','UhazALhH@gmail.com','passwordsample'),(4,'Pedro','Romero','mirmustard','UhazALhH@gmail.com','passwordsample'),(5,'Miguel','Gutierrez','mircoffee','UhazALhH@gmail.com','passwordsample'),(6,'Oscar','Rodriguez','rollbull','UhazALhH@gmail.com','passwordsample'),(7,'Martín','Garcia','rolloctopus','UhazALhH@gmail.com','passwordsample'),(8,'María','Gimenez','rollsamurai','UhazALhH@gmail.com','passwordsample'),(9,'Alicia','Flores','rollratpeace','UhazALhH@gmail.com','passwordsample'),(10,'Horacio','Herrera','rollmoon','UhazALhH@gmail.com','passwordsample'),(11,'Natalia','Herrera','applecat','UhazALhH@gmail.com','passwordsample'),(12,'Nicolás','Arnedo','apple1987v','UhazALhH@gmail.com','passwordsample'),(13,'Ramón','Artiga','applepump','UhazALhH@gmail.com','passwordsample'),(14,'Ricardo','Medina','appleskin','UhazALhH@gmail.com','passwordsample'),(15,'Mónica','Cretu','skinne23r','UhazALhH@gmail.com','passwordsample'),(16,'Alexander','Cerda','Chocochoco','aessaneh@gmail.com','ithinkican');
/*!40000 ALTER TABLE `usuarios` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `wishlist`
--

DROP TABLE IF EXISTS `wishlist`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `wishlist` (
  `id_wishlist` int NOT NULL AUTO_INCREMENT,
  `producto` int NOT NULL,
  `usuario` int NOT NULL,
  PRIMARY KEY (`id_wishlist`),
  KEY `fk_usuariowishlist_idx` (`usuario`),
  KEY `fk_productowishlist_idx` (`producto`),
  CONSTRAINT `fk_productowishlist` FOREIGN KEY (`producto`) REFERENCES `productos` (`id_producto`),
  CONSTRAINT `fk_usuariowishlist` FOREIGN KEY (`usuario`) REFERENCES `usuarios` (`id_usuario`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `wishlist`
--

LOCK TABLES `wishlist` WRITE;
/*!40000 ALTER TABLE `wishlist` DISABLE KEYS */;
INSERT INTO `wishlist` VALUES (2,2,16),(3,16,16);
/*!40000 ALTER TABLE `wishlist` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping events for database 'db_dam'
--

--
-- Dumping routines for database 'db_dam'
--

--
-- Final view structure for view `producto_armado`
--

/*!50001 DROP VIEW IF EXISTS `producto_armado`*/;
/*!50001 SET @saved_cs_client          = @@character_set_client */;
/*!50001 SET @saved_cs_results         = @@character_set_results */;
/*!50001 SET @saved_col_connection     = @@collation_connection */;
/*!50001 SET character_set_client      = utf8mb4 */;
/*!50001 SET character_set_results     = utf8mb4 */;
/*!50001 SET collation_connection      = utf8mb4_0900_ai_ci */;
/*!50001 CREATE ALGORITHM=UNDEFINED */
/*!50013 DEFINER=`acceso`@`%` SQL SECURITY DEFINER */
/*!50001 VIEW `producto_armado` AS select `productos`.`nombre` AS `nombre`,`productos`.`precio` AS `precio`,`productos`.`kilometraje` AS `kilometraje`,`productos`.`año` AS `año`,`productos`.`descripcion` AS `descripcion`,(select `fotografias`.`enlace` from `fotografias` where (`fotografias`.`producto` = `productos`.`id_producto`) limit 1) AS `Prod_foto`,`productos`.`id_producto` AS `id_producto` from `productos` */;
/*!50001 SET character_set_client      = @saved_cs_client */;
/*!50001 SET character_set_results     = @saved_cs_results */;
/*!50001 SET collation_connection      = @saved_col_connection */;

--
-- Final view structure for view `producto_armado_vendedor`
--

/*!50001 DROP VIEW IF EXISTS `producto_armado_vendedor`*/;
/*!50001 SET @saved_cs_client          = @@character_set_client */;
/*!50001 SET @saved_cs_results         = @@character_set_results */;
/*!50001 SET @saved_col_connection     = @@collation_connection */;
/*!50001 SET character_set_client      = utf8mb4 */;
/*!50001 SET character_set_results     = utf8mb4 */;
/*!50001 SET collation_connection      = utf8mb4_0900_ai_ci */;
/*!50001 CREATE ALGORITHM=UNDEFINED */
/*!50013 DEFINER=`acceso`@`%` SQL SECURITY DEFINER */
/*!50001 VIEW `producto_armado_vendedor` AS select `productos`.`nombre` AS `nombre`,`productos`.`precio` AS `precio`,`productos`.`localizacion` AS `localizacion`,`productos`.`kilometraje` AS `kilometraje`,`productos`.`año` AS `año`,(select `usuarios`.`usuario` from `usuarios` where (`productos`.`vendedor` = `usuarios`.`id_usuario`)) AS `vendedor`,`productos`.`descripcion` AS `descripcion`,(select `fotografias`.`enlace` from `fotografias` where (`fotografias`.`producto` = `productos`.`id_producto`) limit 1) AS `Prod_foto`,`productos`.`id_producto` AS `id_producto` from `productos` */;
/*!50001 SET character_set_client      = @saved_cs_client */;
/*!50001 SET character_set_results     = @saved_cs_results */;
/*!50001 SET collation_connection      = @saved_col_connection */;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2024-08-26 19:37:06
