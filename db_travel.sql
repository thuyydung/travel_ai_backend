-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Jul 29, 2026 at 04:16 PM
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
-- Database: `db_travel`
--

-- --------------------------------------------------------

--
-- Table structure for table `bookings`
--

CREATE TABLE `bookings` (
  `id` bigint(20) NOT NULL,
  `booking_code` varchar(255) NOT NULL,
  `booking_type` varchar(255) DEFAULT NULL,
  `user_id` bigint(20) DEFAULT NULL,
  `tour_name` varchar(255) NOT NULL,
  `booking_date` varchar(255) DEFAULT NULL,
  `check_out_date` varchar(255) DEFAULT NULL,
  `booking_time` varchar(255) DEFAULT NULL,
  `guests` varchar(255) DEFAULT NULL,
  `total_amount` decimal(38,2) NOT NULL,
  `status` varchar(255) NOT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp(),
  `booking_date_time` time DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `bookings`
--

INSERT INTO `bookings` (`id`, `booking_code`, `booking_type`, `user_id`, `tour_name`, `booking_date`, `check_out_date`, `booking_time`, `guests`, `total_amount`, `status`, `created_at`, `booking_date_time`) VALUES
(6, 'BK-1784797215779', 'TOUR', 1, 'Tour Đảo Phú Quốc', NULL, NULL, NULL, NULL, 161.00, 'PAID', '2026-07-23 02:00:16', NULL),
(7, 'BK-1784877086499', 'TOUR', 1, 'Food Tour Hà Nội', NULL, NULL, NULL, NULL, 91.00, 'PAID', '2026-07-24 00:11:30', NULL),
(8, 'BK-1784877350466', 'TOUR', 1, 'Vinpearl Resort Hạ Long (1 đêm)', NULL, NULL, NULL, NULL, 322.00, 'PAID', '2026-07-24 00:15:50', NULL),
(9, 'BK-1784877621364', 'TOUR', 1, 'Sườn BBQ', NULL, NULL, NULL, NULL, 36.00, 'PAID', '2026-07-24 00:20:21', NULL),
(10, 'FOOD-292966', 'TOUR', 1, 'Sườn BBQ', NULL, NULL, NULL, NULL, 36.00, 'PAID', '2026-07-24 00:31:48', NULL),
(11, 'FOOD-528043', 'TOUR', 1, 'Hải Sản Hạ Long - Mực Nướng Than', NULL, NULL, NULL, NULL, 24.00, 'PAID', '2026-07-24 00:35:44', NULL),
(12, 'FOOD-697823', 'FOOD', 1, 'Ẩm Thực Sài Gòn - Bún Bò', NULL, NULL, NULL, NULL, 16.00, 'PAID', '2026-07-24 00:38:34', NULL),
(13, 'TOUR-386946', 'TOUR', 1, 'Du Thuyền Sông Sài Gòn', NULL, NULL, NULL, NULL, 112.00, 'PAID', '2026-07-24 00:50:04', NULL),
(14, 'HTL-513510', 'HOTEL', 1, 'Vinpearl Resort Hạ Long (2 đêm)', '2026-07-25', '2026-07-27', NULL, '2 người / 2 đêm', 642.00, 'PAID', '2026-07-24 00:52:09', NULL),
(15, 'HTL-014984', 'HOTEL', 1, 'Rex Hotel Sài Gòn (1 đêm)', '2026-07-25', '2026-07-26', NULL, '2 người / 1 đêm', 252.00, 'PAID', '2026-07-24 01:00:31', NULL),
(16, 'TOUR-074649', 'TOUR', 1, 'Tour Bà Nà Hills', '2026-07-25', NULL, NULL, '1 người', 131.00, 'PAID', '2026-07-24 01:01:27', NULL),
(17, 'FOOD-113063', 'FOOD', 1, 'Hải Sản Hạ Long - Cua Hoàng Đế', NULL, NULL, NULL, '2 người', 54.00, 'PAID', '2026-07-24 01:02:09', NULL),
(18, 'FOOD-179247', 'FOOD', 1, 'Trọn gói Thực đơn Bò Bít Tết Hà Nội', NULL, NULL, NULL, '2 người', 100.00, 'PAID', '2026-07-24 01:03:17', NULL),
(19, 'FOOD-404013', 'FOOD', 1, 'Trọn gói Thực đơn Bò Bít Tết Hà Nội', '2026-07-25', NULL, '19:00:00', '4 người', 100.00, 'PAID', '2026-07-24 01:07:00', NULL),
(20, 'HT491076', 'HOTEL', 1, 'Vinpearl Resort Hạ Long', NULL, NULL, NULL, NULL, 3220000.00, 'PAID', '2026-07-24 01:25:14', NULL),
(21, 'FOOD-911209', 'FOOD', 1, 'Trọn gói Thực đơn Bà Nà Hills Grand Buffet', '2026-07-25', NULL, '19:30:00', '4 người', 2570000.00, 'PAID', '2026-07-24 01:32:06', NULL),
(22, 'HTL-446098', 'HOTEL', 1, 'Peal Hồ Chí Minh (2 đêm)', '2026-07-28', '2026-07-30', NULL, '2 người / 2 đêm', 5020000.00, 'COMPLETED', '2026-07-27 01:21:00', NULL),
(23, 'HTL-083160', 'HOTEL', 1, 'Lotte Hotel Hà Nội (1 đêm)', '2026-07-28', '2026-07-29', NULL, '2 người / 1 đêm', 2800000.00, 'PENDING', '2026-07-27 01:31:23', NULL),
(24, 'HTL-288105', 'HOTEL', 1, 'Hotel de la Coupole (1 đêm)', '2026-07-28', '2026-07-29', NULL, '2 người / 1 đêm', 3400000.00, 'PENDING', '2026-07-27 01:51:28', NULL),
(25, 'HTL-485559', 'HOTEL', 1, 'Hoi An Ancient Hotel (1 đêm)', '2026-07-28', '2026-07-29', NULL, '2 người / 1 đêm', 1900000.00, 'PENDING', '2026-07-27 01:54:45', NULL),
(26, 'HTL-688606', 'HOTEL', 1, 'Hotel de la Coupole (1 đêm)', '2026-07-28', '2026-07-29', NULL, '1 đêm / 2 người', 3400000.00, 'PENDING', '2026-07-27 01:58:08', NULL),
(27, 'HTL-943037', 'HOTEL', 1, 'Mercure Bana Hills (1 đêm)', '2026-07-28', '2026-07-29', NULL, '1 đêm / 2 người', 3000000.00, 'PENDING', '2026-07-27 02:02:23', NULL),
(28, 'HTL-012598', 'HOTEL', 1, 'Hoi An Ancient Hotel (1 đêm)', '2026-07-28', '2026-07-29', NULL, '1 đêm / 2 người', 1900000.00, 'APPROVED', '2026-07-27 02:03:32', NULL),
(29, 'HTL-948124', 'HOTEL', 1, 'Peal Hồ Chí Minh (1 đêm)', '2026-07-28', '2026-07-29', NULL, '1 đêm / 2 người', 2520000.00, 'PAID', '2026-07-27 07:52:44', NULL),
(30, 'FOOD-168536', 'FOOD', 1, 'Trọn gói Thực đơn Nhà hàng Bánh Ngọt Sài Gòn', '2026-07-28', NULL, NULL, '2 người', 2570000.00, 'PAID', '2026-07-27 08:29:43', NULL),
(31, 'FOOD-221732', 'FOOD', 1, 'Nhà hàng Bánh Ngọt Sài Gòn - Bánh chesse dâu', '2026-07-28', NULL, NULL, '2 người', 320000.00, 'PAID', '2026-07-27 08:30:35', NULL),
(32, 'FOOD-640489', 'FOOD', 1, 'Trọn gói Thực đơn Nhà hàng Bánh Ngọt Sài Gòn', '2026-07-28', NULL, '22:30', '2 người', 2570000.00, 'PAID', '2026-07-27 08:45:31', NULL),
(33, 'FOOD-312305', 'FOOD', 1, 'Trọn gói Thực đơn Hội An Riverside Heritage', '2026-07-28', NULL, '22:00', '2 người', 900000.00, 'PAID', '2026-07-27 08:48:43', NULL),
(34, 'FOOD-486476', 'FOOD', 1, 'Trọn gói Thực đơn Bà Nà Hills Grand Buffet', '2026-07-28', NULL, '22:30', '2 người', 2570000.00, 'PAID', '2026-07-27 08:51:37', NULL),
(35, 'FOOD-630261', 'FOOD', 1, 'Trọn gói Thực đơn Hội An Riverside Heritage', '2026-07-28', NULL, '22:00', '2 người', 900000.00, 'PAID', '2026-07-27 08:54:03', NULL),
(36, 'FOOD-790888', 'FOOD', 1, 'Nhà hàng Bánh Ngọt Sài Gòn - Bánh kem dâu', '2026-07-28', NULL, '22:00', '2 người', 220000.00, 'PAID', '2026-07-27 08:56:42', NULL);

-- --------------------------------------------------------

--
-- Table structure for table `hotels`
--

CREATE TABLE `hotels` (
  `id` bigint(20) NOT NULL,
  `name` varchar(255) NOT NULL,
  `location` varchar(255) NOT NULL,
  `price` decimal(38,2) NOT NULL,
  `rating` double DEFAULT 4.5,
  `reviews` int(11) DEFAULT 0,
  `stars` int(11) DEFAULT 4,
  `tags` varchar(255) DEFAULT NULL,
  `image` text DEFAULT NULL,
  `description` text DEFAULT NULL,
  `created_at` datetime DEFAULT current_timestamp(),
  `rooms_available` int(11) DEFAULT 10
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `hotels`
--

INSERT INTO `hotels` (`id`, `name`, `location`, `price`, `rating`, `reviews`, `stars`, `tags`, `image`, `description`, `created_at`, `rooms_available`) VALUES
(1, 'Vinpearl Resort Hạ Long', 'Hạ Long', 3200000.00, 4.9, 1240, 5, 'Vịnh biển,Buffet sáng', 'https://images.unsplash.com/photo-1506744038136-46273834b3fb', 'Khu nghỉ dưỡng 5 sao sang trọng giữa lòng Vịnh Hạ Long với tầm nhìn 360 độ ra vịnh biển.', '2026-07-27 15:12:46', 0),
(2, 'Lotte Hotel Hà Nội', 'Hà Nội', 2800000.00, 4.8, 980, 5, 'View thành phố,Spa', 'https://images.unsplash.com/photo-1566073771259-6a8506099945', 'Khách sạn cao cấp tọa lạc tại vị trí đắc địa trung tâm Hà Nội với thiết kế hiện đại.', '2026-07-27 15:12:46', 10),
(3, 'Rex Hotel Sài Gòn', 'Hồ Chí Minh', 2500000.00, 4.7, 1400, 5, 'Trung tâm,Hồ bơi', 'https://images.unsplash.com/photo-1520250497591-112f2f40a3f4', 'Khách sạn mang tính biểu tượng lịch sử ngay tại đường Nguyễn Huệ, TP. Hồ Chí Minh.', '2026-07-27 15:12:46', 10),
(4, 'JW Marriott Phú Quốc', 'Phú Quốc', 4500000.00, 4.9, 1800, 5, 'Biển riêng,Resort', 'https://images.unsplash.com/photo-1542314831-068cd1dbfeeb', 'Khu nghỉ dưỡng đẳng cấp quốc tế bãi Kem Phú Quốc thiết kế theo phong cách trường đại học kiến trúc.', '2026-07-27 15:12:46', 10),
(5, 'Mercure Bana Hills', 'Bà Nà Hills', 3000000.00, 4.6, 760, 4, 'Núi,Cáp treo', 'https://images.unsplash.com/photo-1512918728675-ed5a9ecdebfd', 'Nằm trên đỉnh Bà Nà Hills với phong cách làng Pháp cổ kính và thời tiết 4 mùa trong ngày.', '2026-07-27 15:12:46', 10),
(6, 'Hotel de la Coupole', 'Fansipan', 3400000.00, 4.8, 920, 5, 'Sapa,View núi', 'https://images.unsplash.com/photo-1551882547-ff40c63fe5fa', 'Khách sạn MGallery tuyệt đẹp tại Sa Pa, kết hợp giữa thời trang Pháp và văn hóa vùng cao.', '2026-07-27 15:12:46', 10),
(7, 'Hoi An Ancient Hotel', 'Hội An', 1900000.00, 4.7, 860, 4, 'Phố cổ,Đèn lồng', 'https://images.unsplash.com/photo-1522708323590-d24dbb6b0267', 'Không gian yên bình mang đậm nét kiến trúc truyền thống gần trung tâm Phố cổ Hội An.', '2026-07-27 15:12:46', 10),
(8, 'Peal Hồ Chí Minh', 'Hồ Chí Minh', 2500000.00, 4.8, 100, 5, 'Vịnh biển, Buffet sáng', 'http://localhost:8081/uploads/hotels/1f93c5a4-d5b1-445c-9fd4-61d30c4f2546_images (1).jpg', 'Đây là khách sạn 5 sao ở HCM', '2026-07-27 15:15:02', 10),
(9, 'Resort Bà Nà Hill', 'Bà Nà Hills', 2800000.00, 4.8, 100, 5, 'Vịnh biển, Buffet sáng', 'http://localhost:8081/uploads/hotels/3b796546-8947-4036-bcfe-b5a2b8283ef0_images (3).jpg', 'Đây là 1 khách sạn rất tốt', '2026-07-27 21:54:15', 4);

-- --------------------------------------------------------

--
-- Table structure for table `payments`
--

CREATE TABLE `payments` (
  `id` bigint(20) NOT NULL,
  `booking_id` bigint(20) NOT NULL,
  `payment_method` varchar(255) NOT NULL,
  `amount` decimal(38,2) NOT NULL,
  `transaction_id` varchar(255) DEFAULT NULL,
  `status` varchar(255) NOT NULL,
  `payment_date` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `payments`
--

INSERT INTO `payments` (`id`, `booking_id`, `payment_method`, `amount`, `transaction_id`, `status`, `payment_date`) VALUES
(4, 6, 'CARD', 161.00, 'TXN-07C3755B', 'SUCCESS', '2026-07-23 02:00:16'),
(5, 7, 'CARD', 91.00, 'TXN-2A38AAEC', 'SUCCESS', '2026-07-24 00:11:30'),
(6, 8, 'CARD', 322.00, 'TXN-8BEC552A', 'SUCCESS', '2026-07-24 00:15:50'),
(7, 9, 'CARD', 36.00, 'TXN-615BEC92', 'SUCCESS', '2026-07-24 00:20:21'),
(8, 10, 'CARD', 36.00, 'TXN-82B842CF', 'SUCCESS', '2026-07-24 00:31:48'),
(9, 11, 'CARD', 24.00, 'TXN-FD2DFBA8', 'SUCCESS', '2026-07-24 00:35:44'),
(10, 12, 'CARD', 16.00, 'TXN-5F8E2376', 'SUCCESS', '2026-07-24 00:38:34'),
(11, 13, 'CARD', 112.00, 'TXN-7ED69A7C', 'SUCCESS', '2026-07-24 00:50:04'),
(12, 14, 'CARD', 642.00, 'TXN-DC83C856', 'SUCCESS', '2026-07-24 00:52:09'),
(13, 15, 'CARD', 252.00, 'TXN-6A9FD85A', 'SUCCESS', '2026-07-24 01:00:31'),
(14, 16, 'CARD', 131.00, 'TXN-8220A393', 'SUCCESS', '2026-07-24 01:01:33'),
(15, 17, 'CARD', 54.00, 'TXN-078D53E3', 'SUCCESS', '2026-07-24 01:02:09'),
(16, 18, 'CARD', 100.00, 'TXN-9FA1DD41', 'SUCCESS', '2026-07-24 01:03:17'),
(17, 19, 'CARD', 100.00, 'TXN-BCDD154C', 'SUCCESS', '2026-07-24 01:07:00'),
(18, 20, 'CARD', 3220000.00, 'TXN-35404FB7', 'SUCCESS', '2026-07-24 01:25:14'),
(19, 21, 'CARD', 2570000.00, 'TXN-8071AF48', 'SUCCESS', '2026-07-24 01:32:06'),
(20, 22, 'CARD', 5020000.00, 'TXN-1BFC2D9F', 'SUCCESS', '2026-07-27 01:21:01');

-- --------------------------------------------------------

--
-- Table structure for table `posts`
--

CREATE TABLE `posts` (
  `id` bigint(20) NOT NULL,
  `user` varchar(255) DEFAULT 'User Demo',
  `avatar` varchar(255) DEFAULT NULL,
  `time` varchar(255) DEFAULT NULL,
  `content` text DEFAULT NULL,
  `image` varchar(255) DEFAULT NULL,
  `likes` int(11) DEFAULT 0,
  `shares` int(11) DEFAULT 0,
  `created_at` datetime DEFAULT current_timestamp(),
  `status` varchar(255) NOT NULL,
  `author` varchar(255) DEFAULT NULL,
  `category` varchar(255) DEFAULT NULL,
  `date` varchar(255) DEFAULT NULL,
  `title` varchar(255) DEFAULT NULL,
  `views` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `posts`
--

INSERT INTO `posts` (`id`, `user`, `avatar`, `time`, `content`, `image`, `likes`, `shares`, `created_at`, `status`, `author`, `category`, `date`, `title`, `views`) VALUES
(3, 'Người dùng Demo', 'https://i.pravatar.cc/150?u=user_demo', 'Vừa xong', 'phansipang rất dễ chịu và thoải mái', 'http://localhost:8081/uploads/posts/a5025d3f-4dfd-43a5-883d-44a769d934d1_images (3).jpg', 1, 0, '2026-07-23 04:08:49', 'APPROVED', 'Người dùng Demo', NULL, NULL, NULL, NULL),
(4, 'Người dùng Demo', 'https://i.pravatar.cc/150?u=user_demo', 'Vừa xong', 'Bà Nà Hill là một địa điểm rất tuyệt vời', 'http://localhost:8081/uploads/posts/1f66e1f8-e422-4e0b-9614-ab120e2a2c70_images.jpg', 0, 0, '2026-07-23 04:15:47', 'APPROVED', 'Người dùng Demo', NULL, NULL, NULL, NULL),
(5, 'Người dùng Demo', 'https://i.pravatar.cc/150?u=user_demo', 'Vừa xong', 'Hoàn Kiếm cũng rất tuyệt', 'http://localhost:8081/uploads/posts/78522c7e-72b0-41f7-926b-216509eef1f7_pexels-h-ng-quang-official-647624701-33740950.jpg', 0, 0, '2026-07-23 11:22:15', 'APPROVED', 'Người dùng Demo', 'Cẩm nang du lịch', NULL, 'Hoàn Kiếm cũng rất tuyệt', 0),
(7, 'Người dùng Demo', 'https://i.pravatar.cc/150?u=user_demo', 'Vừa xong', 'đây cũng rất đẹp', 'http://localhost:8081/uploads/posts/0ce3befb-3cec-4305-8780-e3c36d359ebb_pexels-vu-hoang-long-3616991-12394173.jpg', 0, 0, '2026-07-23 14:45:23', 'REJECTED', 'Người dùng Demo', 'Cẩm nang du lịch', NULL, 'đây cũng rất đẹp', 0),
(9, 'Thuy Dung', 'https://i.pravatar.cc/150?u=dung@gmail.com', 'Vừa xong', '...', 'http://localhost:8081/uploads/posts/2dac031a-49af-4c0f-b5e4-5d5918ea7cc9_pexels-kirandeepsingh-33683038.jpg', 0, 0, '2026-07-23 14:49:36', 'APPROVED', 'Thuy Dung', 'Cẩm nang du lịch', NULL, '...', 0),
(10, 'Thuy Dung', 'https://i.pravatar.cc/150?u=dung@gmail.com', 'Vừa xong', 'cảnh đêm thật thơ mộng', 'http://localhost:8081/uploads/posts/3bfecc56-e556-40b2-bf9d-be88728e57a3_pexels-nguyen-ngoc-tien-1321490019-35253225.jpg', 0, 0, '2026-07-26 15:40:39', 'APPROVED', 'Thuy Dung', 'Cẩm nang du lịch', NULL, 'cảnh đêm thật thơ mộng', 0),
(12, NULL, 'https://i.pravatar.cc/150?u=admin', 'Vừa xong', 'cảnh ở Hạ Long đẹp tuyệt', 'http://localhost:8081/uploads/posts/e4bb16d1-2f2a-4970-bcfc-d15eb6ec34e3_pexels-jordan-coleman-811018869-35222851.jpg', 0, 0, '2026-07-26 15:56:17', 'APPROVED', 'admin', 'Du lịch', NULL, 'Vịnh Hạ Long', 0);

-- --------------------------------------------------------

--
-- Table structure for table `post_comments`
--

CREATE TABLE `post_comments` (
  `post_id` bigint(20) NOT NULL,
  `comment_text` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `post_comments`
--

INSERT INTO `post_comments` (`post_id`, `comment_text`) VALUES
(3, 'tôi đã đi và rất đồng ý');

-- --------------------------------------------------------

--
-- Table structure for table `restaurants`
--

CREATE TABLE `restaurants` (
  `id` bigint(20) NOT NULL,
  `name` varchar(255) NOT NULL,
  `location` varchar(255) NOT NULL,
  `type` varchar(255) NOT NULL,
  `price` decimal(38,2) DEFAULT NULL,
  `rating` double DEFAULT 4.5,
  `reviews` int(11) DEFAULT 0,
  `stars` int(11) DEFAULT 5,
  `time` varchar(255) DEFAULT NULL,
  `image` text DEFAULT NULL,
  `description` text DEFAULT NULL,
  `available_tables` int(11) DEFAULT 10,
  `created_at` datetime DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `restaurants`
--

INSERT INTO `restaurants` (`id`, `name`, `location`, `type`, `price`, `rating`, `reviews`, `stars`, `time`, `image`, `description`, `available_tables`, `created_at`) VALUES
(1, 'Nhà Hàng Hải Sản Hạ Long', 'Hạ Long', 'Hải sản', 4980000.00, 4.9, 1200, 5, '09:00 - 22:00', 'https://images.unsplash.com/photo-1559339352-11d035aa65de?q=80&w=1400&auto=format&fit=crop', 'Nhà hàng hải sản nổi tiếng với view vịnh Hạ Long tuyệt đẹp và thực đơn tươi sống cao cấp.', 10, '2026-07-27 22:09:57'),
(2, 'Bò Bít Tết Hà Nội Premium', 'Hà Nội', 'Món Việt', 3780000.00, 4.8, 980, 5, '06:00 - 21:00', 'https://images.unsplash.com/photo-1552566626-52f8b828add9?q=80&w=1400&auto=format&fit=crop', 'Không gian sang trọng giữa trung tâm Hà Nội với các món steak chuẩn Âu cao cấp.', 0, '2026-07-27 22:09:57'),
(3, 'Saigon Rooftop BBQ & Lounge', 'TP. Hồ Chí Minh', 'BBQ', 1350000.00, 4.7, 1500, 4, '16:00 - 23:30', 'https://images.unsplash.com/photo-1514933651103-005eec06c04b?q=80&w=1400&auto=format&fit=crop', 'Thiên đường món Việt nổi tiếng với không gian ngắm trọn toàn cảnh TP.HCM về đêm.', 8, '2026-07-27 22:09:57'),
(4, 'Ẩm Thực Phú Quốc Seafront', 'Phú Quốc', 'Hải sản', 3220000.00, 4.8, 720, 5, '10:00 - 22:00', 'https://images.unsplash.com/photo-1504674900247-0877df9cc836?q=80&w=1400&auto=format&fit=crop', 'Thưởng thức hải sản phong vị đảo Ngọc ngay sát bờ biển sóng vỗ rì rào.', 12, '2026-07-27 22:09:57'),
(5, 'Bà Nà Hills Grand Buffet', 'Bà Nà Hills', 'Buffet', 2550000.00, 4.6, 860, 4, '08:00 - 21:00', 'https://images.unsplash.com/photo-1414235077428-338989a2e8c0?q=80&w=1400&auto=format&fit=crop', 'Đại tiệc ẩm thực Á - Âu tại không gian đỉnh núi Bà Nà mây mờ che phủ.', 14, '2026-07-27 22:09:57'),
(6, 'Hội An Riverside Heritage', 'Hội An', 'Cafe', 880000.00, 4.9, 640, 5, '07:00 - 23:00', 'https://images.unsplash.com/photo-1552566626-52f8b828add9?q=80&w=1400&auto=format&fit=crop', 'Không gian cổ kính thơ mộng bên dòng sông Hoài cùng hương vị đặc sản xứ Quảng.', 4, '2026-07-27 22:09:57'),
(7, 'Nhà hàng Bánh Ngọt Sài Gòn', 'TP. Hồ Chí Minh', 'Món Việt', 2550000.00, 4.8, 100, 5, '08:00 - 22:00', 'http://localhost:8081/uploads/restaurants/218a4d48-aab9-4e7a-b458-8fa535dd7b13_c06802016ce2a4ce77baceabeb5245e5.jpg', 'Đây là nhà hàng rất nổi tiếng', 6, '2026-07-27 22:28:27');

-- --------------------------------------------------------

--
-- Table structure for table `restaurant_dishes`
--

CREATE TABLE `restaurant_dishes` (
  `id` bigint(20) NOT NULL,
  `restaurant_id` bigint(20) NOT NULL,
  `name` varchar(255) NOT NULL,
  `price` decimal(38,2) NOT NULL,
  `image` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `restaurant_dishes`
--

INSERT INTO `restaurant_dishes` (`id`, `restaurant_id`, `name`, `price`, `image`) VALUES
(1, 1, 'Tôm Hùm Nướng Bơ Tỏi', 1850000.00, 'https://images.unsplash.com/photo-1559847844-d721426d6edc?q=80&w=1200&auto=format&fit=crop'),
(2, 1, 'Cua Hoàng Đế Sốt Bơ', 2450000.00, 'https://images.unsplash.com/photo-1467003909585-2f8a72700288?q=80&w=1200&auto=format&fit=crop'),
(3, 1, 'Mực Nướng Than Hoa', 680000.00, 'https://images.unsplash.com/photo-1559847844-5315695dadae?q=80&w=1200&auto=format&fit=crop'),
(4, 2, 'Bò Wagyu A5 Steak', 1950000.00, 'https://images.unsplash.com/photo-1544025162-d76694265947?q=80&w=1200&auto=format&fit=crop'),
(5, 2, 'Sườn Bò BBQ Sốt Rượu Vang', 1250000.00, 'https://images.unsplash.com/photo-1529692236671-f1f6cf9683ba?q=80&w=1200&auto=format&fit=crop'),
(6, 2, 'Burger Phô Mai Trát Nấm Truffle', 580000.00, 'https://images.unsplash.com/photo-1568901346375-23c9450c58cd?q=80&w=1200&auto=format&fit=crop'),
(7, 3, 'Cơm Tấm Sườn Cốt Lết Khổng Lồ', 450000.00, 'https://images.unsplash.com/photo-1512058564366-18510be2db19?q=80&w=1200&auto=format&fit=crop'),
(8, 3, 'Bún Bò Huế Đặc Biệt', 520000.00, 'https://images.unsplash.com/photo-1547592180-85f173990554?q=80&w=1200&auto=format&fit=crop'),
(9, 3, 'Gỏi Cuốn Tôm Thịt', 380000.00, 'https://images.unsplash.com/photo-1604908554027-5fbc65b846d4?q=80&w=1200&auto=format&fit=crop'),
(10, 4, 'Gỏi Cá Trích Phú Quốc', 680000.00, 'https://images.unsplash.com/photo-1519708227418-c8fd9a32b7a2?q=80&w=1200&auto=format&fit=crop'),
(11, 4, 'Nhum Biển Nướng Mỡ Hành', 890000.00, 'https://images.unsplash.com/photo-1559847844-5315695dadae?q=80&w=1200&auto=format&fit=crop'),
(12, 4, 'Lẩu Hải Sản Hoàng Gia', 1650000.00, 'https://images.unsplash.com/photo-1547592180-85f173990554?q=80&w=1200&auto=format&fit=crop'),
(13, 5, 'Buffet Hải Sản Cao Cấp', 1150000.00, 'https://images.unsplash.com/photo-1559339352-11d035aa65de?q=80&w=1200&auto=format&fit=crop'),
(14, 5, 'Bò Nướng Tảng Tây Bắc', 980000.00, 'https://images.unsplash.com/photo-1544025162-d76694265947?q=80&w=1200&auto=format&fit=crop'),
(15, 5, 'Set Bánh Ngọt Pháp Premium', 420000.00, 'https://images.unsplash.com/photo-1578985545062-69928b1d9587?q=80&w=1200&auto=format&fit=crop'),
(16, 6, 'Cao Lầu Phố Cổ Tôm Hùm', 380000.00, 'https://images.unsplash.com/photo-1512058564366-18510be2db19?q=80&w=1200&auto=format&fit=crop'),
(17, 6, 'Mì Quảng Sườn Cừu', 320000.00, 'https://images.unsplash.com/photo-1604908554027-5fbc65b846d4?q=80&w=1200&auto=format&fit=crop'),
(18, 6, 'Set Cà Phê Trứng & Quẩy Vàng', 180000.00, 'https://images.unsplash.com/photo-1495474472287-4d71bcdd2085?q=80&w=1200&auto=format&fit=crop'),
(19, 7, 'Bánh chesse dâu', 300000.00, 'http://localhost:8081/uploads/dishes/16ef7887-5cd4-4f4f-be5d-1c577275406b_03f39dbb71440fb9766838b5b4866747.jpg'),
(20, 7, 'Bánh kem dâu', 200000.00, 'http://localhost:8081/uploads/dishes/b4cbb4e8-bf71-4cf7-9e2c-0814214a4967_7890792759e93f6256916021c6f3ec10.jpg'),
(21, 7, 'Bánh mứt', 2050000.00, 'http://localhost:8081/uploads/dishes/158260d9-b6ed-477d-8b39-86029e8a8613_mousse-dau-mem-mai.jpg');

-- --------------------------------------------------------

--
-- Table structure for table `tours`
--

CREATE TABLE `tours` (
  `id` bigint(20) NOT NULL,
  `name` varchar(255) NOT NULL,
  `location` varchar(255) NOT NULL,
  `price` decimal(38,2) DEFAULT NULL,
  `rating` double DEFAULT 4.8,
  `reviews` int(11) DEFAULT 0,
  `duration` varchar(255) DEFAULT NULL,
  `image` varchar(255) DEFAULT NULL,
  `description` text DEFAULT NULL,
  `includes` text DEFAULT NULL,
  `available_tours` int(11) DEFAULT 10,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `tours`
--

INSERT INTO `tours` (`id`, `name`, `location`, `price`, `rating`, `reviews`, `duration`, `image`, `description`, `includes`, `available_tours`, `created_at`) VALUES
(1, 'Khám Phá Vịnh Hạ Long', 'Hạ Long, Quảng Ninh', 3690000.00, 4.9, 534, '1 ngày', 'https://images.unsplash.com/photo-1528127269322-539801943592', 'Trải nghiệm du thuyền khám phá Vịnh Hạ Long với phong cảnh thiên nhiên tuyệt đẹp.', 'Xe đưa đón, Du thuyền tham quan, Ăn trưa hải sản, Hướng dẫn viên', 8, '2026-07-27 16:09:30'),
(2, 'Food Tour Hà Nội', 'Hà Nội', 2190000.00, 4.8, 320, '4 giờ', 'https://images.unsplash.com/photo-1503899036084-c55cdd92da26', 'Khám phá ẩm thực Hà Nội với các món nổi tiếng như phở, bún chả và cà phê trứng.', 'Hướng dẫn viên, Đồ ăn địa phương, Nước uống, Chụp ảnh', 15, '2026-07-27 16:09:30'),
(3, 'Khám Phá Nhà Thờ Đức Bà', 'TP. Hồ Chí Minh', 1450000.00, 4.7, 210, '3 giờ', 'https://images.unsplash.com/photo-1583417319070-4a69db38a482', 'Tour tham quan các địa điểm nổi tiếng tại trung tâm Sài Gòn.', 'Vé tham quan, Hướng dẫn viên, Nước uống, Xe di chuyển', 0, '2026-07-27 16:09:30'),
(4, 'Tour Bà Nà Hills', 'Đà Nẵng', 3190000.00, 4.9, 720, '1 ngày', 'https://images.unsplash.com/photo-1597149833265-60c372daea22', 'Trải nghiệm cáp treo Bà Nà Hills và check-in Cầu Vàng nổi tiếng.', 'Vé cáp treo, Buffet trưa, Xe đưa đón, Hướng dẫn viên', 5, '2026-07-27 16:09:30'),
(5, 'Trải Nghiệm Fansipan', 'Sa Pa, Lào Cai', 3450000.00, 4.8, 412, '8 giờ', 'https://images.unsplash.com/photo-1527631746610-bca00a040d60', 'Khám phá đỉnh Fansipan với hệ thống cáp treo hiện đại và cảnh núi non hùng vĩ.', 'Vé cáp treo, Ăn trưa, Hướng dẫn viên, Xe đưa đón', 12, '2026-07-27 16:09:30'),
(6, 'Khám Phá Phố Cổ Hội An', 'Hội An, Quảng Nam', 2450000.00, 4.9, 580, '5 giờ', 'https://images.unsplash.com/photo-1559592413-7cec4d0cae2b', 'Dạo quanh phố cổ Hội An, thả đèn hoa đăng và thưởng thức đặc sản địa phương.', 'Vé tham quan, Ẩm thực địa phương, Đèn hoa đăng, Hướng dẫn viên', 4, '2026-07-27 16:09:30'),
(7, 'Tour Đảo Phú Quốc', 'Phú Quốc, Kiên Giang', 3890000.00, 4.8, 470, '1 ngày', 'https://images.unsplash.com/photo-1507525428034-b723cf961d3e', 'Khám phá biển xanh Phú Quốc với hoạt động lặn ngắm san hô và tham quan đảo.', 'Tàu tham quan, Ăn trưa, Lặn ngắm san hô, Hướng dẫn viên', 10, '2026-07-27 16:09:30'),
(8, 'Du Thuyền Sông Sài Gòn', 'TP. Hồ Chí Minh', 2690000.00, 4.7, 198, '2 giờ', 'https://images.unsplash.com/photo-1512453979798-5ea266f8880c', 'Ngắm nhìn thành phố Hồ Chí Minh lung linh về đêm trên du thuyền sang trọng.', 'Buffet tối, Biểu diễn nhạc sống, Du thuyền, Nước uống', 6, '2026-07-27 16:09:30'),
(9, 'Tour Khám phá Hội An', 'Hội An, Quảng Nam', 5000000.00, 4.8, 100, '1 ngày', 'https://images.unsplash.com/photo-1528127269322-539801943592', 'Phong cảnh đẹp', 'Xe đưa đón, Hướng dẫn viên, Vé tham quan, Ăn uống trọn gói', 10, '2026-07-27 16:25:07'),
(11, 'Tour Khám phá Hạ Long', 'Hạ Long, Quảng Ninh', 2000000.00, 4.8, 100, '1 ngày', 'http://localhost:8081/uploads/tours/8f6b3799-1fd6-4953-bc66-cbba795b9e7a_pexels-quang-nguyen-vinh-222549-5041963.jpg', 'Tour Khám phá Hạ Long', 'Xe đưa đón, Hướng dẫn viên, Vé tham quan', 7, '2026-07-28 15:57:00');

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

CREATE TABLE `users` (
  `id` bigint(20) NOT NULL,
  `full_name` varchar(255) NOT NULL,
  `email` varchar(255) NOT NULL,
  `password` varchar(255) NOT NULL,
  `phone` varchar(255) DEFAULT NULL,
  `role` varchar(255) DEFAULT NULL,
  `avatar` varchar(255) DEFAULT NULL,
  `created_at` datetime DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`id`, `full_name`, `email`, `password`, `phone`, `role`, `avatar`, `created_at`) VALUES
(1, 'Thuy Dung', 'dung@gmail.com', '$2a$10$bqc9PbYSFG2bffkE0s9Ho.y3n6QQLSm1kAy051ZcaFCkLDfAh8kNe', '0338754376', 'USER', 'https://i.pravatar.cc/150?u=dung@gmail.com', '2026-07-23 07:38:52'),
(2, 'admin', 'admin@gmail.com', '$2a$10$/QirxU/R7xbgyC2n5Avmke9MCiaDtO6CMfZvK1bSCiEIi3l4uYCuG', '0987644321', 'ADMIN', 'https://i.pravatar.cc/150?u=admin@gmail.com', '2026-07-26 08:25:21'),
(3, 'chi', 'chi@gmail.com', '$2a$10$lFwWW5ItAygiMbkGeuNomuZYcUCbYuO5fG2d993nMo6GfCnQ3pJWW', '0234567895', 'USER', 'https://i.pravatar.cc/150?u=chi@gmail.com', '2026-07-26 08:39:33');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `bookings`
--
ALTER TABLE `bookings`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `booking_code` (`booking_code`);

--
-- Indexes for table `hotels`
--
ALTER TABLE `hotels`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `payments`
--
ALTER TABLE `payments`
  ADD PRIMARY KEY (`id`),
  ADD KEY `booking_id` (`booking_id`);

--
-- Indexes for table `posts`
--
ALTER TABLE `posts`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `post_comments`
--
ALTER TABLE `post_comments`
  ADD KEY `post_id` (`post_id`);

--
-- Indexes for table `restaurants`
--
ALTER TABLE `restaurants`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `restaurant_dishes`
--
ALTER TABLE `restaurant_dishes`
  ADD PRIMARY KEY (`id`),
  ADD KEY `restaurant_id` (`restaurant_id`);

--
-- Indexes for table `tours`
--
ALTER TABLE `tours`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `email` (`email`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `bookings`
--
ALTER TABLE `bookings`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=37;

--
-- AUTO_INCREMENT for table `hotels`
--
ALTER TABLE `hotels`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=10;

--
-- AUTO_INCREMENT for table `payments`
--
ALTER TABLE `payments`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=21;

--
-- AUTO_INCREMENT for table `posts`
--
ALTER TABLE `posts`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=13;

--
-- AUTO_INCREMENT for table `restaurants`
--
ALTER TABLE `restaurants`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- AUTO_INCREMENT for table `restaurant_dishes`
--
ALTER TABLE `restaurant_dishes`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=22;

--
-- AUTO_INCREMENT for table `tours`
--
ALTER TABLE `tours`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=12;

--
-- AUTO_INCREMENT for table `users`
--
ALTER TABLE `users`
  MODIFY `id` bigint(20) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `payments`
--
ALTER TABLE `payments`
  ADD CONSTRAINT `payments_ibfk_1` FOREIGN KEY (`booking_id`) REFERENCES `bookings` (`id`) ON DELETE CASCADE;

--
-- Constraints for table `post_comments`
--
ALTER TABLE `post_comments`
  ADD CONSTRAINT `post_comments_ibfk_1` FOREIGN KEY (`post_id`) REFERENCES `posts` (`id`) ON DELETE CASCADE;

--
-- Constraints for table `restaurant_dishes`
--
ALTER TABLE `restaurant_dishes`
  ADD CONSTRAINT `restaurant_dishes_ibfk_1` FOREIGN KEY (`restaurant_id`) REFERENCES `restaurants` (`id`) ON DELETE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
