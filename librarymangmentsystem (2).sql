-- phpMyAdmin SQL Dump
-- version 5.2.0
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1:3306
-- Generation Time: Jan 12, 2025 at 11:50 AM
-- Server version: 5.7.40
-- PHP Version: 8.0.26

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `librarymangmentsystem`
--

-- --------------------------------------------------------

--
-- Table structure for table `book`
--

DROP TABLE IF EXISTS `book`;
CREATE TABLE IF NOT EXISTS `book` (
  `id` int(2) NOT NULL AUTO_INCREMENT,
  `Title` varchar(255) DEFAULT NULL,
  `Author` varchar(255) DEFAULT NULL,
  `Catgeory` varchar(255) DEFAULT NULL,
  `Isban` varchar(255) DEFAULT NULL,
  `PublidhDate` varchar(255) DEFAULT NULL,
  `language` varchar(255) DEFAULT NULL,
  `PageCount` int(10) DEFAULT NULL,
  `CopyCount` int(10) DEFAULT NULL,
  `publisher` varchar(255) DEFAULT NULL,
  `BookImagePath` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=MyISAM AUTO_INCREMENT=15 DEFAULT CHARSET=utf8;

--
-- Dumping data for table `book`
--

INSERT INTO `book` (`id`, `Title`, `Author`, `Catgeory`, `Isban`, `PublidhDate`, `language`, `PageCount`, `CopyCount`, `publisher`, `BookImagePath`) VALUES
(1, 'Java', 'Jion', 'Story', '123', '10-2-2024', 'AR', 90, 9, 'Mansor', '/images/IMG-20220806-WA0022.jpg'),
(2, 'Php', 'Micle', 'lang', '1234', '15-5-2021', 'EN', 80, 8, 'Mansor', '/images/IMG-20220806-WA0021.jpg'),
(3, 'Laravel', 'Linikin', 'Story', '12345', '8-11-2021', 'AR', 70, 7, 'Mansor', '/images/IMG-20220806-WA0027.jpg'),
(4, 'kotlen', 'jack', 'lang', '123456', '12-12', 'EN', 11, 12, 'grgeh', '/images/IMG-20220806-WA0037.jpg'),
(5, 'm', 'm', 'Story', 'm', 'm', 'AR', 20, 0, 'rty45y', '/images/IMG-20220806-WA0007.jpg');

-- --------------------------------------------------------

--
-- Table structure for table `borrowdetaiels`
--

DROP TABLE IF EXISTS `borrowdetaiels`;
CREATE TABLE IF NOT EXISTS `borrowdetaiels` (
  `userId` int(2) NOT NULL,
  `userName` varchar(255) NOT NULL,
  `userImage` varchar(255) DEFAULT NULL,
  `BookId` int(2) NOT NULL,
  `bookTitle` varchar(255) DEFAULT NULL,
  `bookImage` varchar(255) DEFAULT NULL,
  `status` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`userId`,`BookId`)
) ENGINE=MyISAM DEFAULT CHARSET=utf8;

--
-- Dumping data for table `borrowdetaiels`
--

INSERT INTO `borrowdetaiels` (`userId`, `userName`, `userImage`, `BookId`, `bookTitle`, `bookImage`, `status`) VALUES
(3, 'user', '/images/IMG-20220806-WA0010.jpg', 2, 'Php', '/images/IMG-20220806-WA0021.jpg', 'Approved'),
(3, 'user', '/images/IMG-20220806-WA0010.jpg', 3, 'Laravel', '/images/IMG-20220806-WA0027.jpg', 'Approved'),
(3, 'user', '/images/IMG-20220806-WA0010.jpg', 5, 'm', '/images/IMG-20220806-WA0007.jpg', 'pending'),
(3, 'user', '/images/IMG-20220806-WA0010.jpg', 4, 'kotlen', '/images/IMG-20220806-WA0037.jpg', 'pending');

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

DROP TABLE IF EXISTS `users`;
CREATE TABLE IF NOT EXISTS `users` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `fullName` text,
  `username` text,
  `password` text,
  `email` text,
  `phone` text,
  `role` text,
  `profileImagePath` text NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `username` (`username`(100))
) ENGINE=MyISAM AUTO_INCREMENT=21 DEFAULT CHARSET=utf8;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`id`, `fullName`, `username`, `password`, `email`, `phone`, `role`, `profileImagePath`) VALUES
(1, 'Firs Foad Aliila', 'admin', 'admin1234', 'f@gmail.com', '0594974451', 'Admin', '/images/IMG-20240821-WA0007.jpg'),
(2, ' Foad Aliila', 'lib', 'lib123', 'a@gmail.com', '0594974451', 'Librinin', '/images/IMG-20220806-WA0009.jpg'),
(3, 'shady Foad Aliila', 'user', 'user123', 's@gmail.com', '0594974451', 'User', '/images/IMG-20220806-WA0010.jpg'),
(19, 'mostafa', 'mahel', '456', 'm', '059', 'Admin', '/images/img1.jpg'),
(20, 'mostafa', 'lib2', 'lib2', 'm', '059', 'Librinin', '/images/img1.jpg');
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
