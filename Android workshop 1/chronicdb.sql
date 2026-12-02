-- phpMyAdmin SQL Dump
-- version 4.8.3
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1:3306
-- Generation Time: Dec 04, 2019 at 02:12 PM
-- Server version: 5.7.23
-- PHP Version: 7.2.10

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
SET AUTOCOMMIT = 0;
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `chronicdb`
--

-- --------------------------------------------------------

--
-- Table structure for table `measurement`
--

DROP TABLE IF EXISTS `measurement`;
CREATE TABLE IF NOT EXISTS `measurement` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `userid` varchar(20) NOT NULL,
  `measur` int(11) NOT NULL,
  `datetime` timestamp NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=MyISAM AUTO_INCREMENT=24 DEFAULT CHARSET=latin1;

--
-- Dumping data for table `measurement`
--

INSERT INTO `measurement` (`id`, `userid`, `measur`, `datetime`) VALUES
(2, 'John', 111, '2018-10-23 19:11:00'),
(5, 'John', 111, '2018-10-25 19:04:00'),
(6, 'John', 111, '2018-10-25 19:04:00'),
(13, 'Smith', 111, '2018-10-25 18:26:47'),
(14, 'Smith', 111, '2018-10-25 18:40:12'),
(16, 'John', 454, '2018-10-25 21:00:45'),
(17, 'John', 282, '2018-10-25 21:03:14'),
(18, 'John', 9999, '2018-10-25 21:06:00'),
(19, 'John', 1234, '2018-10-29 16:14:38'),
(20, 'John', 3456, '2018-10-30 10:40:57'),
(21, 'John', 454, '2019-12-02 18:37:05'),
(22, 'John', 232, '2019-12-02 19:20:49'),
(23, 'John', 70, '2019-12-04 10:14:18');
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
