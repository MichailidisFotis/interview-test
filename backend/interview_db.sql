-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Feb 03, 2026 at 06:29 PM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `interview_db`
--

-- --------------------------------------------------------

--
-- Table structure for table `home_addresses`
--

CREATE TABLE `home_addresses` (
  `ID` varchar(255) NOT NULL,
  `ROAD` varchar(255) DEFAULT NULL,
  `NUMBER` int(11) DEFAULT NULL,
  `CITY` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `home_addresses`
--

INSERT INTO `home_addresses` (`ID`, `ROAD`, `NUMBER`, `CITY`) VALUES
('6d52850c-f09c-4c00-952d-341fc519e01d', 'Chiou', 1, 'Veria'),
('8f2c01ee-5525-44bc-9c45-dcb243695060', 'Dimarxou Kuriakou', 5, 'Samos'),
('ff972e97-2918-4348-8b22-5f936a5fe506', 'Gamvetta', 115, 'Thessaloniki');

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

CREATE TABLE `users` (
  `ID` varchar(255) NOT NULL,
  `NAME` varchar(255) NOT NULL,
  `SURNAME` varchar(255) NOT NULL,
  `GENDER` varchar(255) DEFAULT NULL,
  `Birthdate` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`ID`, `NAME`, `SURNAME`, `GENDER`, `Birthdate`) VALUES
('2757c6e2-235c-482d-9b61-4d2a01726abb', 'Fotis', 'Michailidis', 'male', '11/01/2001'),
('5f5a3e66-a3c9-4eb0-92a2-a114a6e3b053', 'Dimitris', 'Michailidis', 'male', '20/07/2004');

-- --------------------------------------------------------

--
-- Table structure for table `users_home_addresses`
--

CREATE TABLE `users_home_addresses` (
  `USER_ID` varchar(255) DEFAULT NULL,
  `HOME_ADDRESS_ID` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Table structure for table `users_work_addresses`
--

CREATE TABLE `users_work_addresses` (
  `USER_ID` varchar(255) DEFAULT NULL,
  `WORK_ADDRESS_ID` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Table structure for table `work_addresses`
--

CREATE TABLE `work_addresses` (
  `ID` varchar(255) NOT NULL,
  `ROAD` varchar(255) DEFAULT NULL,
  `NUMBER` int(11) DEFAULT NULL,
  `CITY` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `work_addresses`
--

INSERT INTO `work_addresses` (`ID`, `ROAD`, `NUMBER`, `CITY`) VALUES
('01985eb4-c368-4b22-bf7e-d40c3d0aaf55', 'Main Street', 101, 'New York'),
('0624e44d-0faa-4cae-9fba-0a86f9834bc8', 'Oak Avenue', 404, 'Houston'),
('72032f59-1003-4755-b3db-95f62e86f5de', 'Elm Street', 303, 'Chicago'),
('8a70ea5f-276d-4e92-adc8-330ac433f216', 'Pine Lane', 505, 'Philadelphia'),
('95176cde-bdbd-458c-a0f5-456eb0a9c0eb', 'Broadway', 202, 'Los Angeles');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `home_addresses`
--
ALTER TABLE `home_addresses`
  ADD PRIMARY KEY (`ID`);

--
-- Indexes for table `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`ID`);

--
-- Indexes for table `users_home_addresses`
--
ALTER TABLE `users_home_addresses`
  ADD KEY `USER_ID` (`USER_ID`),
  ADD KEY `HOME_ADDRESS_ID` (`HOME_ADDRESS_ID`);

--
-- Indexes for table `users_work_addresses`
--
ALTER TABLE `users_work_addresses`
  ADD KEY `USER_ID` (`USER_ID`),
  ADD KEY `WORK_ADDRESS_ID` (`WORK_ADDRESS_ID`);

--
-- Indexes for table `work_addresses`
--
ALTER TABLE `work_addresses`
  ADD PRIMARY KEY (`ID`);

--
-- Constraints for dumped tables
--

--
-- Constraints for table `users_home_addresses`
--
ALTER TABLE `users_home_addresses`
  ADD CONSTRAINT `users_home_addresses_ibfk_1` FOREIGN KEY (`USER_ID`) REFERENCES `users` (`ID`),
  ADD CONSTRAINT `users_home_addresses_ibfk_2` FOREIGN KEY (`HOME_ADDRESS_ID`) REFERENCES `home_addresses` (`ID`);

--
-- Constraints for table `users_work_addresses`
--
ALTER TABLE `users_work_addresses`
  ADD CONSTRAINT `users_work_addresses_ibfk_1` FOREIGN KEY (`USER_ID`) REFERENCES `users` (`ID`),
  ADD CONSTRAINT `users_work_addresses_ibfk_2` FOREIGN KEY (`WORK_ADDRESS_ID`) REFERENCES `work_addresses` (`ID`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
