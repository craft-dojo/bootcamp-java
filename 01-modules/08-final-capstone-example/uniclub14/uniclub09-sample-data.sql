-- Sample data cho schema uniclub09.sql
-- Mật khẩu của tất cả user: 123456 (đã hash BCrypt)

SET NAMES utf8mb4;
USE uniclub;

START TRANSACTION;

-- role (2)
INSERT INTO role (id, name) VALUES
(1, 'ADMIN'),
(2, 'USER');

-- user (10)
INSERT INTO user (id, email, password, full_name, role_id) VALUES
(1, 'admin@uniclub.test', '$2a$10$VCBT28mIPTFCcMsxQSHcW.eQ24TuIXDXFnO01FxCzArgwcv.E/8t2', 'Nguyễn Văn An', 1),
(2, 'binh.tran@uniclub.test', '$2a$10$VCBT28mIPTFCcMsxQSHcW.eQ24TuIXDXFnO01FxCzArgwcv.E/8t2', 'Trần Thị Bình', 2),
(3, 'cuong.le@uniclub.test', '$2a$10$VCBT28mIPTFCcMsxQSHcW.eQ24TuIXDXFnO01FxCzArgwcv.E/8t2', 'Lê Hoàng Cường', 2),
(4, 'dung.pham@uniclub.test', '$2a$10$VCBT28mIPTFCcMsxQSHcW.eQ24TuIXDXFnO01FxCzArgwcv.E/8t2', 'Phạm Thu Dung', 2),
(5, 'duc.hoang@uniclub.test', '$2a$10$VCBT28mIPTFCcMsxQSHcW.eQ24TuIXDXFnO01FxCzArgwcv.E/8t2', 'Hoàng Minh Đức', 2),
(6, 'ha.vo@uniclub.test', '$2a$10$VCBT28mIPTFCcMsxQSHcW.eQ24TuIXDXFnO01FxCzArgwcv.E/8t2', 'Võ Ngọc Hà', 2),
(7, 'huy.dang@uniclub.test', '$2a$10$VCBT28mIPTFCcMsxQSHcW.eQ24TuIXDXFnO01FxCzArgwcv.E/8t2', 'Đặng Quốc Huy', 2),
(8, 'lan.bui@uniclub.test', '$2a$10$VCBT28mIPTFCcMsxQSHcW.eQ24TuIXDXFnO01FxCzArgwcv.E/8t2', 'Bùi Thanh Lan', 2),
(9, 'long.do@uniclub.test', '$2a$10$VCBT28mIPTFCcMsxQSHcW.eQ24TuIXDXFnO01FxCzArgwcv.E/8t2', 'Đỗ Gia Long', 2),
(10, 'mai.ngo@uniclub.test', '$2a$10$VCBT28mIPTFCcMsxQSHcW.eQ24TuIXDXFnO01FxCzArgwcv.E/8t2', 'Ngô Phương Mai', 2);

-- country (6)
INSERT INTO country (id, name) VALUES
(1, 'Việt Nam'),
(2, 'Thái Lan'),
(3, 'Singapore'),
(4, 'Nhật Bản'),
(5, 'Hàn Quốc'),
(6, 'Hoa Kỳ');

-- payment_method (4)
INSERT INTO payment_method (id, name, description) VALUES
(1, 'COD', 'Thanh toán tiền mặt khi nhận hàng'),
(2, 'Chuyển khoản', 'Chuyển khoản qua ngân hàng'),
(3, 'MoMo', 'Thanh toán qua ví MoMo'),
(4, 'Thẻ tín dụng', 'Thanh toán bằng thẻ Visa hoặc Mastercard');

-- color (7)
INSERT INTO color (id, name) VALUES
(1, 'Đen'),
(2, 'Trắng'),
(3, 'Xám'),
(4, 'Xanh navy'),
(5, 'Đỏ'),
(6, 'Be'),
(7, 'Xanh lá');

-- size (10)
INSERT INTO size (id, name) VALUES
(1, 'S'),
(2, 'M'),
(3, 'L'),
(4, 'XL'),
(5, 'XXL'),
(6, '39'),
(7, '40'),
(8, '41'),
(9, '42'),
(10, 'Free size');

-- brand (5)
INSERT INTO brand (id, name) VALUES
(1, 'UniClub Basic'),
(2, 'Saigon Street'),
(3, 'Mekong Denim'),
(4, 'Lotus Wear'),
(5, 'Hanoi Sport');

-- category (8)
INSERT INTO category (id, name) VALUES
(1, 'Áo'),
(2, 'Quần'),
(3, 'Váy đầm'),
(4, 'Giày'),
(5, 'Phụ kiện'),
(6, 'Xu hướng'),
(7, 'Mẹo phối đồ'),
(8, 'Khuyến mãi');

-- tag (8)
INSERT INTO tag (id, name) VALUES
(1, 'new'),
(2, 'best-seller'),
(3, 'sale'),
(4, 'unisex'),
(5, 'cotton'),
(6, 'summer'),
(7, 'winter'),
(8, 'streetwear');

-- product (20)
INSERT INTO product (id, name, description, information, price, id_brand, create_date) VALUES
(1, 'Áo thun cổ tròn Basic', 'Áo thun cổ tròn Basic của thương hiệu UniClub Basic, thiết kế dễ phối, phù hợp mặc hằng ngày.', 'Xuất xứ: Việt Nam. Bảo quản: giặt nhẹ, không dùng thuốc tẩy, phơi nơi thoáng mát.', 149000, 1, '2026-06-04 09:00:00'),
(2, 'Áo thun oversize in chữ', 'Áo thun oversize in chữ của thương hiệu Saigon Street, thiết kế dễ phối, phù hợp mặc hằng ngày.', 'Xuất xứ: Việt Nam. Bảo quản: giặt nhẹ, không dùng thuốc tẩy, phơi nơi thoáng mát.', 229000, 2, '2026-06-07 09:00:00'),
(3, 'Áo polo pique', 'Áo polo pique của thương hiệu UniClub Basic, thiết kế dễ phối, phù hợp mặc hằng ngày.', 'Xuất xứ: Việt Nam. Bảo quản: giặt nhẹ, không dùng thuốc tẩy, phơi nơi thoáng mát.', 299000, 1, '2026-06-10 09:00:00'),
(4, 'Áo sơ mi linen tay ngắn', 'Áo sơ mi linen tay ngắn của thương hiệu Lotus Wear, thiết kế dễ phối, phù hợp mặc hằng ngày.', 'Xuất xứ: Việt Nam. Bảo quản: giặt nhẹ, không dùng thuốc tẩy, phơi nơi thoáng mát.', 359000, 4, '2026-06-13 09:00:00'),
(5, 'Áo hoodie nỉ bông', 'Áo hoodie nỉ bông của thương hiệu Saigon Street, thiết kế dễ phối, phù hợp mặc hằng ngày.', 'Xuất xứ: Việt Nam. Bảo quản: giặt nhẹ, không dùng thuốc tẩy, phơi nơi thoáng mát.', 449000, 2, '2026-06-16 09:00:00'),
(6, 'Áo khoác gió chống nước', 'Áo khoác gió chống nước của thương hiệu Hanoi Sport, thiết kế dễ phối, phù hợp mặc hằng ngày.', 'Xuất xứ: Việt Nam. Bảo quản: giặt nhẹ, không dùng thuốc tẩy, phơi nơi thoáng mát.', 529000, 5, '2026-07-19 09:00:00'),
(7, 'Quần jeans slim fit', 'Quần jeans slim fit của thương hiệu Mekong Denim, thiết kế dễ phối, phù hợp mặc hằng ngày.', 'Xuất xứ: Việt Nam. Bảo quản: giặt nhẹ, không dùng thuốc tẩy, phơi nơi thoáng mát.', 499000, 3, '2026-07-22 09:00:00'),
(8, 'Quần jeans ống rộng', 'Quần jeans ống rộng của thương hiệu Mekong Denim, thiết kế dễ phối, phù hợp mặc hằng ngày.', 'Xuất xứ: Việt Nam. Bảo quản: giặt nhẹ, không dùng thuốc tẩy, phơi nơi thoáng mát.', 549000, 3, '2026-07-25 09:00:00'),
(9, 'Quần kaki chinos', 'Quần kaki chinos của thương hiệu UniClub Basic, thiết kế dễ phối, phù hợp mặc hằng ngày.', 'Xuất xứ: Việt Nam. Bảo quản: giặt nhẹ, không dùng thuốc tẩy, phơi nơi thoáng mát.', 399000, 1, '2026-07-01 09:00:00'),
(10, 'Quần short thể thao', 'Quần short thể thao của thương hiệu Hanoi Sport, thiết kế dễ phối, phù hợp mặc hằng ngày.', 'Xuất xứ: Việt Nam. Bảo quản: giặt nhẹ, không dùng thuốc tẩy, phơi nơi thoáng mát.', 199000, 5, '2026-07-04 09:00:00'),
(11, 'Quần jogger nỉ', 'Quần jogger nỉ của thương hiệu Hanoi Sport, thiết kế dễ phối, phù hợp mặc hằng ngày.', 'Xuất xứ: Việt Nam. Bảo quản: giặt nhẹ, không dùng thuốc tẩy, phơi nơi thoáng mát.', 329000, 5, '2026-08-07 09:00:00'),
(12, 'Chân váy chữ A', 'Chân váy chữ A của thương hiệu Lotus Wear, thiết kế dễ phối, phù hợp mặc hằng ngày.', 'Xuất xứ: Việt Nam. Bảo quản: giặt nhẹ, không dùng thuốc tẩy, phơi nơi thoáng mát.', 279000, 4, '2026-08-10 09:00:00'),
(13, 'Đầm maxi hoa nhí', 'Đầm maxi hoa nhí của thương hiệu Lotus Wear, thiết kế dễ phối, phù hợp mặc hằng ngày.', 'Xuất xứ: Việt Nam. Bảo quản: giặt nhẹ, không dùng thuốc tẩy, phơi nơi thoáng mát.', 459000, 4, '2026-08-13 09:00:00'),
(14, 'Đầm sơ mi thắt eo', 'Đầm sơ mi thắt eo của thương hiệu Lotus Wear, thiết kế dễ phối, phù hợp mặc hằng ngày.', 'Xuất xứ: Việt Nam. Bảo quản: giặt nhẹ, không dùng thuốc tẩy, phơi nơi thoáng mát.', 429000, 4, '2026-08-16 09:00:00'),
(15, 'Giày sneaker canvas', 'Giày sneaker canvas của thương hiệu Saigon Street, thiết kế dễ phối, phù hợp mặc hằng ngày.', 'Xuất xứ: Việt Nam. Bảo quản: giặt nhẹ, không dùng thuốc tẩy, phơi nơi thoáng mát.', 590000, 2, '2026-08-19 09:00:00'),
(16, 'Giày chạy bộ lưới thoáng khí', 'Giày chạy bộ lưới thoáng khí của thương hiệu Hanoi Sport, thiết kế dễ phối, phù hợp mặc hằng ngày.', 'Xuất xứ: Việt Nam. Bảo quản: giặt nhẹ, không dùng thuốc tẩy, phơi nơi thoáng mát.', 890000, 5, '2026-09-22 09:00:00'),
(17, 'Nón lưỡi trai thêu logo', 'Nón lưỡi trai thêu logo của thương hiệu Saigon Street, thiết kế dễ phối, phù hợp mặc hằng ngày.', 'Xuất xứ: Việt Nam. Bảo quản: giặt nhẹ, không dùng thuốc tẩy, phơi nơi thoáng mát.', 129000, 2, '2026-09-25 09:00:00'),
(18, 'Túi tote vải canvas', 'Túi tote vải canvas của thương hiệu UniClub Basic, thiết kế dễ phối, phù hợp mặc hằng ngày.', 'Xuất xứ: Việt Nam. Bảo quản: giặt nhẹ, không dùng thuốc tẩy, phơi nơi thoáng mát.', 99000, 1, '2026-09-01 09:00:00'),
(19, 'Thắt lưng da', 'Thắt lưng da của thương hiệu Mekong Denim, thiết kế dễ phối, phù hợp mặc hằng ngày.', 'Xuất xứ: Việt Nam. Bảo quản: giặt nhẹ, không dùng thuốc tẩy, phơi nơi thoáng mát.', 249000, 3, '2026-09-04 09:00:00'),
(20, 'Khăn len quàng cổ', 'Khăn len quàng cổ của thương hiệu Lotus Wear, thiết kế dễ phối, phù hợp mặc hằng ngày.', 'Xuất xứ: Việt Nam. Bảo quản: giặt nhẹ, không dùng thuốc tẩy, phơi nơi thoáng mát.', 179000, 4, '2026-09-07 09:00:00');

-- product_brand (20)
INSERT INTO product_brand (id_brand, id_product) VALUES
(1, 1),
(2, 2),
(1, 3),
(4, 4),
(2, 5),
(5, 6),
(3, 7),
(3, 8),
(1, 9),
(5, 10),
(5, 11),
(4, 12),
(4, 13),
(4, 14),
(2, 15),
(5, 16),
(2, 17),
(1, 18),
(3, 19),
(4, 20);

-- product_category (20)
INSERT INTO product_category (id_category, id_product) VALUES
(1, 1),
(1, 2),
(1, 3),
(1, 4),
(1, 5),
(1, 6),
(2, 7),
(2, 8),
(2, 9),
(2, 10),
(2, 11),
(3, 12),
(3, 13),
(3, 14),
(4, 15),
(4, 16),
(5, 17),
(5, 18),
(5, 19),
(5, 20);

-- product_tag (34)
INSERT INTO product_tag (id_tag, id_product) VALUES
(2, 1),
(4, 1),
(5, 1),
(1, 2),
(4, 2),
(8, 2),
(2, 3),
(5, 3),
(6, 4),
(4, 5),
(7, 5),
(8, 5),
(4, 6),
(2, 7),
(1, 8),
(8, 8),
(5, 9),
(3, 10),
(6, 10),
(4, 11),
(7, 11),
(1, 12),
(6, 13),
(3, 14),
(2, 15),
(4, 15),
(1, 16),
(6, 16),
(4, 17),
(8, 17),
(3, 18),
(4, 18),
(3, 20),
(7, 20);

-- variant (130)
INSERT INTO variant (sku, id_product, id_color, id_size, images, quantity, price, create_date) VALUES
(1, 1, 4, 1, 'product-01-color-4-1.jpg,product-01-color-4-2.jpg', 52, 149000, '2026-06-04 09:00:00'),
(2, 1, 4, 2, 'product-01-color-4-1.jpg,product-01-color-4-2.jpg', 39, 149000, '2026-06-04 09:00:00'),
(3, 1, 4, 3, 'product-01-color-4-1.jpg,product-01-color-4-2.jpg', 22, 149000, '2026-06-04 09:00:00'),
(4, 1, 4, 4, 'product-01-color-4-1.jpg,product-01-color-4-2.jpg', 28, 149000, '2026-06-04 09:00:00'),
(5, 1, 5, 1, 'product-01-color-5-1.jpg,product-01-color-5-2.jpg', 5, 149000, '2026-06-04 09:00:00'),
(6, 1, 5, 2, 'product-01-color-5-1.jpg,product-01-color-5-2.jpg', 48, 149000, '2026-06-04 09:00:00'),
(7, 1, 5, 3, 'product-01-color-5-1.jpg,product-01-color-5-2.jpg', 69, 149000, '2026-06-04 09:00:00'),
(8, 1, 5, 4, 'product-01-color-5-1.jpg,product-01-color-5-2.jpg', 64, 149000, '2026-06-04 09:00:00'),
(9, 2, 1, 1, 'product-02-color-1-1.jpg,product-02-color-1-2.jpg', 47, 229000, '2026-06-07 09:00:00'),
(10, 2, 1, 2, 'product-02-color-1-1.jpg,product-02-color-1-2.jpg', 75, 229000, '2026-06-07 09:00:00'),
(11, 2, 1, 3, 'product-02-color-1-1.jpg,product-02-color-1-2.jpg', 10, 229000, '2026-06-07 09:00:00'),
(12, 2, 1, 4, 'product-02-color-1-1.jpg,product-02-color-1-2.jpg', 53, 229000, '2026-06-07 09:00:00'),
(13, 2, 5, 1, 'product-02-color-5-1.jpg,product-02-color-5-2.jpg', 26, 229000, '2026-06-07 09:00:00'),
(14, 2, 5, 2, 'product-02-color-5-1.jpg,product-02-color-5-2.jpg', 62, 229000, '2026-06-07 09:00:00'),
(15, 2, 5, 3, 'product-02-color-5-1.jpg,product-02-color-5-2.jpg', 59, 229000, '2026-06-07 09:00:00'),
(16, 2, 5, 4, 'product-02-color-5-1.jpg,product-02-color-5-2.jpg', 25, 229000, '2026-06-07 09:00:00'),
(17, 3, 2, 2, 'product-03-color-2-1.jpg,product-03-color-2-2.jpg', 11, 299000, '2026-06-10 09:00:00'),
(18, 3, 2, 3, 'product-03-color-2-1.jpg,product-03-color-2-2.jpg', 19, 299000, '2026-06-10 09:00:00'),
(19, 3, 2, 4, 'product-03-color-2-1.jpg,product-03-color-2-2.jpg', 21, 299000, '2026-06-10 09:00:00'),
(20, 3, 2, 5, 'product-03-color-2-1.jpg,product-03-color-2-2.jpg', 69, 319000, '2026-06-10 09:00:00'),
(21, 3, 7, 2, 'product-03-color-7-1.jpg,product-03-color-7-2.jpg', 80, 299000, '2026-06-10 09:00:00'),
(22, 3, 7, 3, 'product-03-color-7-1.jpg,product-03-color-7-2.jpg', 13, 299000, '2026-06-10 09:00:00'),
(23, 3, 7, 4, 'product-03-color-7-1.jpg,product-03-color-7-2.jpg', 0, 299000, '2026-06-10 09:00:00'),
(24, 3, 7, 5, 'product-03-color-7-1.jpg,product-03-color-7-2.jpg', 54, 319000, '2026-06-10 09:00:00'),
(25, 4, 6, 1, 'product-04-color-6-1.jpg,product-04-color-6-2.jpg', 18, 359000, '2026-06-13 09:00:00'),
(26, 4, 6, 2, 'product-04-color-6-1.jpg,product-04-color-6-2.jpg', 42, 359000, '2026-06-13 09:00:00'),
(27, 4, 6, 3, 'product-04-color-6-1.jpg,product-04-color-6-2.jpg', 31, 359000, '2026-06-13 09:00:00'),
(28, 4, 6, 4, 'product-04-color-6-1.jpg,product-04-color-6-2.jpg', 33, 359000, '2026-06-13 09:00:00'),
(29, 4, 7, 1, 'product-04-color-7-1.jpg,product-04-color-7-2.jpg', 58, 359000, '2026-06-13 09:00:00'),
(30, 4, 7, 2, 'product-04-color-7-1.jpg,product-04-color-7-2.jpg', 16, 359000, '2026-06-13 09:00:00'),
(31, 4, 7, 3, 'product-04-color-7-1.jpg,product-04-color-7-2.jpg', 39, 359000, '2026-06-13 09:00:00'),
(32, 4, 7, 4, 'product-04-color-7-1.jpg,product-04-color-7-2.jpg', 31, 359000, '2026-06-13 09:00:00'),
(33, 5, 3, 1, 'product-05-color-3-1.jpg,product-05-color-3-2.jpg', 48, 449000, '2026-06-16 09:00:00'),
(34, 5, 3, 2, 'product-05-color-3-1.jpg,product-05-color-3-2.jpg', 10, 449000, '2026-06-16 09:00:00'),
(35, 5, 3, 3, 'product-05-color-3-1.jpg,product-05-color-3-2.jpg', 30, 449000, '2026-06-16 09:00:00'),
(36, 5, 3, 4, 'product-05-color-3-1.jpg,product-05-color-3-2.jpg', 5, 449000, '2026-06-16 09:00:00'),
(37, 5, 4, 1, 'product-05-color-4-1.jpg,product-05-color-4-2.jpg', 57, 449000, '2026-06-16 09:00:00'),
(38, 5, 4, 2, 'product-05-color-4-1.jpg,product-05-color-4-2.jpg', 12, 449000, '2026-06-16 09:00:00'),
(39, 5, 4, 3, 'product-05-color-4-1.jpg,product-05-color-4-2.jpg', 53, 449000, '2026-06-16 09:00:00'),
(40, 5, 4, 4, 'product-05-color-4-1.jpg,product-05-color-4-2.jpg', 67, 449000, '2026-06-16 09:00:00'),
(41, 6, 1, 1, 'product-06-color-1-1.jpg,product-06-color-1-2.jpg', 35, 529000, '2026-07-19 09:00:00'),
(42, 6, 1, 2, 'product-06-color-1-1.jpg,product-06-color-1-2.jpg', 59, 529000, '2026-07-19 09:00:00'),
(43, 6, 1, 3, 'product-06-color-1-1.jpg,product-06-color-1-2.jpg', 19, 529000, '2026-07-19 09:00:00'),
(44, 6, 1, 4, 'product-06-color-1-1.jpg,product-06-color-1-2.jpg', 5, 529000, '2026-07-19 09:00:00'),
(45, 6, 2, 1, 'product-06-color-2-1.jpg,product-06-color-2-2.jpg', 20, 529000, '2026-07-19 09:00:00'),
(46, 6, 2, 2, 'product-06-color-2-1.jpg,product-06-color-2-2.jpg', 0, 529000, '2026-07-19 09:00:00'),
(47, 6, 2, 3, 'product-06-color-2-1.jpg,product-06-color-2-2.jpg', 79, 529000, '2026-07-19 09:00:00'),
(48, 6, 2, 4, 'product-06-color-2-1.jpg,product-06-color-2-2.jpg', 30, 529000, '2026-07-19 09:00:00'),
(49, 7, 2, 1, 'product-07-color-2-1.jpg,product-07-color-2-2.jpg', 47, 499000, '2026-07-22 09:00:00'),
(50, 7, 2, 2, 'product-07-color-2-1.jpg,product-07-color-2-2.jpg', 6, 499000, '2026-07-22 09:00:00'),
(51, 7, 2, 3, 'product-07-color-2-1.jpg,product-07-color-2-2.jpg', 15, 499000, '2026-07-22 09:00:00'),
(52, 7, 2, 4, 'product-07-color-2-1.jpg,product-07-color-2-2.jpg', 22, 499000, '2026-07-22 09:00:00'),
(53, 7, 7, 1, 'product-07-color-7-1.jpg,product-07-color-7-2.jpg', 74, 499000, '2026-07-22 09:00:00'),
(54, 7, 7, 2, 'product-07-color-7-1.jpg,product-07-color-7-2.jpg', 7, 499000, '2026-07-22 09:00:00'),
(55, 7, 7, 3, 'product-07-color-7-1.jpg,product-07-color-7-2.jpg', 69, 499000, '2026-07-22 09:00:00'),
(56, 7, 7, 4, 'product-07-color-7-1.jpg,product-07-color-7-2.jpg', 15, 499000, '2026-07-22 09:00:00'),
(57, 8, 4, 1, 'product-08-color-4-1.jpg,product-08-color-4-2.jpg', 73, 549000, '2026-07-25 09:00:00'),
(58, 8, 4, 2, 'product-08-color-4-1.jpg,product-08-color-4-2.jpg', 30, 549000, '2026-07-25 09:00:00'),
(59, 8, 4, 3, 'product-08-color-4-1.jpg,product-08-color-4-2.jpg', 58, 549000, '2026-07-25 09:00:00'),
(60, 8, 4, 4, 'product-08-color-4-1.jpg,product-08-color-4-2.jpg', 13, 549000, '2026-07-25 09:00:00'),
(61, 8, 5, 1, 'product-08-color-5-1.jpg,product-08-color-5-2.jpg', 55, 549000, '2026-07-25 09:00:00'),
(62, 8, 5, 2, 'product-08-color-5-1.jpg,product-08-color-5-2.jpg', 29, 549000, '2026-07-25 09:00:00'),
(63, 8, 5, 3, 'product-08-color-5-1.jpg,product-08-color-5-2.jpg', 16, 549000, '2026-07-25 09:00:00'),
(64, 8, 5, 4, 'product-08-color-5-1.jpg,product-08-color-5-2.jpg', 79, 549000, '2026-07-25 09:00:00'),
(65, 9, 2, 1, 'product-09-color-2-1.jpg,product-09-color-2-2.jpg', 10, 399000, '2026-07-01 09:00:00'),
(66, 9, 2, 2, 'product-09-color-2-1.jpg,product-09-color-2-2.jpg', 11, 399000, '2026-07-01 09:00:00'),
(67, 9, 2, 3, 'product-09-color-2-1.jpg,product-09-color-2-2.jpg', 39, 399000, '2026-07-01 09:00:00'),
(68, 9, 2, 4, 'product-09-color-2-1.jpg,product-09-color-2-2.jpg', 76, 399000, '2026-07-01 09:00:00'),
(69, 9, 7, 1, 'product-09-color-7-1.jpg,product-09-color-7-2.jpg', 0, 399000, '2026-07-01 09:00:00'),
(70, 9, 7, 2, 'product-09-color-7-1.jpg,product-09-color-7-2.jpg', 24, 399000, '2026-07-01 09:00:00'),
(71, 9, 7, 3, 'product-09-color-7-1.jpg,product-09-color-7-2.jpg', 39, 399000, '2026-07-01 09:00:00'),
(72, 9, 7, 4, 'product-09-color-7-1.jpg,product-09-color-7-2.jpg', 78, 399000, '2026-07-01 09:00:00'),
(73, 10, 1, 1, 'product-10-color-1-1.jpg,product-10-color-1-2.jpg', 56, 199000, '2026-07-04 09:00:00'),
(74, 10, 1, 2, 'product-10-color-1-1.jpg,product-10-color-1-2.jpg', 35, 199000, '2026-07-04 09:00:00'),
(75, 10, 1, 3, 'product-10-color-1-1.jpg,product-10-color-1-2.jpg', 25, 199000, '2026-07-04 09:00:00'),
(76, 10, 1, 4, 'product-10-color-1-1.jpg,product-10-color-1-2.jpg', 69, 199000, '2026-07-04 09:00:00'),
(77, 10, 7, 1, 'product-10-color-7-1.jpg,product-10-color-7-2.jpg', 10, 199000, '2026-07-04 09:00:00'),
(78, 10, 7, 2, 'product-10-color-7-1.jpg,product-10-color-7-2.jpg', 51, 199000, '2026-07-04 09:00:00'),
(79, 10, 7, 3, 'product-10-color-7-1.jpg,product-10-color-7-2.jpg', 71, 199000, '2026-07-04 09:00:00'),
(80, 10, 7, 4, 'product-10-color-7-1.jpg,product-10-color-7-2.jpg', 80, 199000, '2026-07-04 09:00:00'),
(81, 11, 5, 1, 'product-11-color-5-1.jpg,product-11-color-5-2.jpg', 16, 329000, '2026-08-07 09:00:00'),
(82, 11, 5, 2, 'product-11-color-5-1.jpg,product-11-color-5-2.jpg', 49, 329000, '2026-08-07 09:00:00'),
(83, 11, 5, 3, 'product-11-color-5-1.jpg,product-11-color-5-2.jpg', 19, 329000, '2026-08-07 09:00:00'),
(84, 11, 5, 4, 'product-11-color-5-1.jpg,product-11-color-5-2.jpg', 79, 329000, '2026-08-07 09:00:00'),
(85, 11, 6, 1, 'product-11-color-6-1.jpg,product-11-color-6-2.jpg', 51, 329000, '2026-08-07 09:00:00'),
(86, 11, 6, 2, 'product-11-color-6-1.jpg,product-11-color-6-2.jpg', 62, 329000, '2026-08-07 09:00:00'),
(87, 11, 6, 3, 'product-11-color-6-1.jpg,product-11-color-6-2.jpg', 31, 329000, '2026-08-07 09:00:00'),
(88, 11, 6, 4, 'product-11-color-6-1.jpg,product-11-color-6-2.jpg', 56, 329000, '2026-08-07 09:00:00'),
(89, 12, 2, 1, 'product-12-color-2-1.jpg,product-12-color-2-2.jpg', 7, 279000, '2026-08-10 09:00:00'),
(90, 12, 2, 2, 'product-12-color-2-1.jpg,product-12-color-2-2.jpg', 53, 279000, '2026-08-10 09:00:00'),
(91, 12, 2, 3, 'product-12-color-2-1.jpg,product-12-color-2-2.jpg', 47, 279000, '2026-08-10 09:00:00'),
(92, 12, 5, 1, 'product-12-color-5-1.jpg,product-12-color-5-2.jpg', 0, 279000, '2026-08-10 09:00:00'),
(93, 12, 5, 2, 'product-12-color-5-1.jpg,product-12-color-5-2.jpg', 5, 279000, '2026-08-10 09:00:00'),
(94, 12, 5, 3, 'product-12-color-5-1.jpg,product-12-color-5-2.jpg', 60, 279000, '2026-08-10 09:00:00'),
(95, 13, 1, 1, 'product-13-color-1-1.jpg,product-13-color-1-2.jpg', 33, 459000, '2026-08-13 09:00:00'),
(96, 13, 1, 2, 'product-13-color-1-1.jpg,product-13-color-1-2.jpg', 61, 459000, '2026-08-13 09:00:00'),
(97, 13, 1, 3, 'product-13-color-1-1.jpg,product-13-color-1-2.jpg', 39, 459000, '2026-08-13 09:00:00'),
(98, 13, 2, 1, 'product-13-color-2-1.jpg,product-13-color-2-2.jpg', 46, 459000, '2026-08-13 09:00:00'),
(99, 13, 2, 2, 'product-13-color-2-1.jpg,product-13-color-2-2.jpg', 16, 459000, '2026-08-13 09:00:00'),
(100, 13, 2, 3, 'product-13-color-2-1.jpg,product-13-color-2-2.jpg', 44, 459000, '2026-08-13 09:00:00'),
(101, 14, 3, 1, 'product-14-color-3-1.jpg,product-14-color-3-2.jpg', 18, 429000, '2026-08-16 09:00:00'),
(102, 14, 3, 2, 'product-14-color-3-1.jpg,product-14-color-3-2.jpg', 71, 429000, '2026-08-16 09:00:00'),
(103, 14, 3, 3, 'product-14-color-3-1.jpg,product-14-color-3-2.jpg', 12, 429000, '2026-08-16 09:00:00'),
(104, 14, 6, 1, 'product-14-color-6-1.jpg,product-14-color-6-2.jpg', 8, 429000, '2026-08-16 09:00:00'),
(105, 14, 6, 2, 'product-14-color-6-1.jpg,product-14-color-6-2.jpg', 53, 429000, '2026-08-16 09:00:00'),
(106, 14, 6, 3, 'product-14-color-6-1.jpg,product-14-color-6-2.jpg', 76, 429000, '2026-08-16 09:00:00'),
(107, 15, 4, 6, 'product-15-color-4-1.jpg,product-15-color-4-2.jpg', 68, 590000, '2026-08-19 09:00:00'),
(108, 15, 4, 7, 'product-15-color-4-1.jpg,product-15-color-4-2.jpg', 49, 590000, '2026-08-19 09:00:00'),
(109, 15, 4, 8, 'product-15-color-4-1.jpg,product-15-color-4-2.jpg', 36, 590000, '2026-08-19 09:00:00'),
(110, 15, 4, 9, 'product-15-color-4-1.jpg,product-15-color-4-2.jpg', 77, 590000, '2026-08-19 09:00:00'),
(111, 15, 7, 6, 'product-15-color-7-1.jpg,product-15-color-7-2.jpg', 13, 590000, '2026-08-19 09:00:00'),
(112, 15, 7, 7, 'product-15-color-7-1.jpg,product-15-color-7-2.jpg', 59, 590000, '2026-08-19 09:00:00'),
(113, 15, 7, 8, 'product-15-color-7-1.jpg,product-15-color-7-2.jpg', 34, 590000, '2026-08-19 09:00:00'),
(114, 15, 7, 9, 'product-15-color-7-1.jpg,product-15-color-7-2.jpg', 17, 590000, '2026-08-19 09:00:00'),
(115, 16, 4, 6, 'product-16-color-4-1.jpg,product-16-color-4-2.jpg', 0, 890000, '2026-09-22 09:00:00'),
(116, 16, 4, 7, 'product-16-color-4-1.jpg,product-16-color-4-2.jpg', 70, 890000, '2026-09-22 09:00:00'),
(117, 16, 4, 8, 'product-16-color-4-1.jpg,product-16-color-4-2.jpg', 52, 890000, '2026-09-22 09:00:00'),
(118, 16, 4, 9, 'product-16-color-4-1.jpg,product-16-color-4-2.jpg', 76, 890000, '2026-09-22 09:00:00'),
(119, 16, 7, 6, 'product-16-color-7-1.jpg,product-16-color-7-2.jpg', 52, 890000, '2026-09-22 09:00:00'),
(120, 16, 7, 7, 'product-16-color-7-1.jpg,product-16-color-7-2.jpg', 22, 890000, '2026-09-22 09:00:00'),
(121, 16, 7, 8, 'product-16-color-7-1.jpg,product-16-color-7-2.jpg', 42, 890000, '2026-09-22 09:00:00'),
(122, 16, 7, 9, 'product-16-color-7-1.jpg,product-16-color-7-2.jpg', 26, 890000, '2026-09-22 09:00:00'),
(123, 17, 3, 10, 'product-17-color-3-1.jpg,product-17-color-3-2.jpg', 8, 129000, '2026-09-25 09:00:00'),
(124, 17, 6, 10, 'product-17-color-6-1.jpg,product-17-color-6-2.jpg', 11, 129000, '2026-09-25 09:00:00'),
(125, 18, 2, 10, 'product-18-color-2-1.jpg,product-18-color-2-2.jpg', 38, 99000, '2026-09-01 09:00:00'),
(126, 18, 7, 10, 'product-18-color-7-1.jpg,product-18-color-7-2.jpg', 26, 99000, '2026-09-01 09:00:00'),
(127, 19, 1, 10, 'product-19-color-1-1.jpg,product-19-color-1-2.jpg', 23, 249000, '2026-09-04 09:00:00'),
(128, 19, 5, 10, 'product-19-color-5-1.jpg,product-19-color-5-2.jpg', 6, 249000, '2026-09-04 09:00:00'),
(129, 20, 1, 10, 'product-20-color-1-1.jpg,product-20-color-1-2.jpg', 62, 179000, '2026-09-07 09:00:00'),
(130, 20, 7, 10, 'product-20-color-7-1.jpg,product-20-color-7-2.jpg', 31, 179000, '2026-09-07 09:00:00');

-- billing_details (12)
INSERT INTO billing_details (id, id_user, first_name, last_name, company_name, id_country, address, town, state, zip_code, phone, email, create_date) VALUES
(1, 2, 'Bình', 'Trần Thị', NULL, 1, '12 Nguyễn Huệ', 'Quận 1', 'TP. Hồ Chí Minh', '700000', '0900000002', 'binh.tran@uniclub.test', '2026-09-15 08:00:00'),
(2, 3, 'Cường', 'Lê Hoàng', NULL, 1, '45 Lê Lợi', 'Hải Châu', 'Đà Nẵng', '550000', '0900000003', 'cuong.le@uniclub.test', '2026-09-15 08:00:00'),
(3, 4, 'Dung', 'Phạm Thu', NULL, 1, '8 Tràng Tiền', 'Hoàn Kiếm', 'Hà Nội', '100000', '0900000004', 'dung.pham@uniclub.test', '2026-09-15 08:00:00'),
(4, 5, 'Đức', 'Hoàng Minh', NULL, 1, '102 Trần Phú', 'Nha Trang', 'Khánh Hòa', '650000', '0900000005', 'duc.hoang@uniclub.test', '2026-09-15 08:00:00'),
(5, 6, 'Hà', 'Võ Ngọc', NULL, 1, '27 Hòa Bình', 'Ninh Kiều', 'Cần Thơ', '900000', '0900000006', 'ha.vo@uniclub.test', '2026-09-15 08:00:00'),
(6, 7, 'Huy', 'Đặng Quốc', NULL, 1, '12 Nguyễn Huệ', 'Quận 1', 'TP. Hồ Chí Minh', '700000', '0900000007', 'huy.dang@uniclub.test', '2026-09-15 08:00:00'),
(7, 8, 'Lan', 'Bùi Thanh', NULL, 1, '45 Lê Lợi', 'Hải Châu', 'Đà Nẵng', '550000', '0900000008', 'lan.bui@uniclub.test', '2026-09-15 08:00:00'),
(8, 9, 'Long', 'Đỗ Gia', NULL, 1, '8 Tràng Tiền', 'Hoàn Kiếm', 'Hà Nội', '100000', '0900000009', 'long.do@uniclub.test', '2026-09-15 08:00:00'),
(9, 10, 'Mai', 'Ngô Phương', NULL, 1, '102 Trần Phú', 'Nha Trang', 'Khánh Hòa', '650000', '0900000010', 'mai.ngo@uniclub.test', '2026-09-15 08:00:00'),
(10, 2, 'Bình', 'Trần Thị', 'Công ty TNHH Mẫu', 1, '27 Hòa Bình', 'Ninh Kiều', 'Cần Thơ', '900000', '0900000002', 'binh.tran@uniclub.test', '2026-09-15 08:00:00'),
(11, 3, 'Cường', 'Lê Hoàng', 'Công ty TNHH Mẫu', 1, '12 Nguyễn Huệ', 'Quận 1', 'TP. Hồ Chí Minh', '700000', '0900000003', 'cuong.le@uniclub.test', '2026-09-15 08:00:00'),
(12, 4, 'Dung', 'Phạm Thu', 'Công ty TNHH Mẫu', 1, '45 Lê Lợi', 'Hải Châu', 'Đà Nẵng', '550000', '0900000004', 'dung.pham@uniclub.test', '2026-09-15 08:00:00');

-- orders (15)
INSERT INTO orders (id, total, note, id_payment, id_user, id_billing_details, create_date) VALUES
(1, 1107000, 'Giao giờ hành chính', 2, 2, 1, '2026-10-07 09:07:00'),
(2, 1995000, NULL, 3, 3, 2, '2026-10-12 10:14:00'),
(3, 179000, 'Gọi trước khi giao', 4, 4, 3, '2026-10-17 11:21:00'),
(4, 1206000, NULL, 1, 5, 4, '2026-10-22 12:28:00'),
(5, 1815000, NULL, 2, 6, 5, '2026-10-27 13:35:00'),
(6, 5038000, 'Giao giờ hành chính', 3, 7, 6, '2026-10-06 14:42:00'),
(7, 2508000, NULL, 4, 8, 7, '2026-11-11 15:49:00'),
(8, 1296000, 'Gọi trước khi giao', 1, 9, 8, '2026-11-16 16:56:00'),
(9, 299000, NULL, 2, 10, 9, '2026-11-21 17:03:00'),
(10, 359000, NULL, 3, 2, 10, '2026-11-26 18:10:00'),
(11, 2244000, 'Giao giờ hành chính', 4, 3, 11, '2026-11-05 19:17:00'),
(12, 1325000, NULL, 1, 4, 12, '2026-11-10 08:24:00'),
(13, 1995000, 'Gọi trước khi giao', 2, 5, 4, '2026-12-15 09:31:00'),
(14, 4024000, NULL, 3, 6, 5, '2026-12-20 10:38:00'),
(15, 4056000, NULL, 4, 7, 6, '2026-12-25 11:45:00');

-- order_variant (33)
INSERT INTO order_variant (id_order, sku_variant, quantity, price) VALUES
(1, 39, 1, 449000),
(1, 82, 2, 329000),
(2, 19, 3, 299000),
(2, 64, 2, 549000),
(3, 129, 1, 179000),
(4, 75, 1, 199000),
(4, 39, 1, 449000),
(4, 94, 2, 279000),
(5, 19, 3, 299000),
(5, 95, 2, 459000),
(6, 119, 3, 890000),
(6, 107, 3, 590000),
(6, 22, 2, 299000),
(7, 118, 2, 890000),
(7, 81, 1, 329000),
(7, 66, 1, 399000),
(8, 71, 1, 399000),
(8, 17, 3, 299000),
(9, 21, 1, 299000),
(10, 27, 1, 359000),
(11, 61, 3, 549000),
(11, 79, 3, 199000),
(12, 11, 3, 229000),
(12, 24, 2, 319000),
(13, 127, 1, 249000),
(13, 35, 3, 449000),
(13, 72, 1, 399000),
(14, 78, 3, 199000),
(14, 119, 2, 890000),
(14, 58, 3, 549000),
(15, 72, 1, 399000),
(15, 86, 3, 329000),
(15, 122, 3, 890000);

-- wishlist (20)
INSERT INTO wishlist (id_product, id_user) VALUES
(1, 7),
(2, 4),
(3, 3),
(3, 5),
(3, 7),
(4, 9),
(5, 3),
(8, 2),
(12, 5),
(12, 9),
(14, 8),
(15, 2),
(15, 5),
(16, 2),
(18, 6),
(18, 10),
(19, 3),
(20, 2),
(20, 3),
(20, 9);

-- review (18)
INSERT INTO review (id, id_product, id_user, star, content, create_date, images) VALUES
(1, 5, 2, 5, 'Chất vải đẹp, đúng size, rất hài lòng.', '2026-10-09 20:00:00', 'review-01.jpg'),
(2, 11, 2, 4, 'Sản phẩm tốt, giao hàng hơi chậm một chút.', '2026-10-09 20:00:00', NULL),
(3, 3, 3, 5, 'Chất vải đẹp, đúng size, rất hài lòng.', '2026-10-14 20:00:00', NULL),
(4, 8, 3, 3, 'Tạm ổn so với giá tiền.', '2026-10-14 20:00:00', NULL),
(5, 20, 4, 4, 'Sản phẩm tốt, giao hàng hơi chậm một chút.', '2026-10-19 20:00:00', 'review-05.jpg'),
(6, 10, 5, 5, 'Chất vải đẹp, đúng size, rất hài lòng.', '2026-10-24 20:00:00', NULL),
(7, 5, 5, 2, 'Màu thực tế hơi khác so với ảnh.', '2026-10-24 20:00:00', NULL),
(8, 12, 5, 5, 'Chất vải đẹp, đúng size, rất hài lòng.', '2026-10-24 20:00:00', NULL),
(9, 3, 6, 4, 'Sản phẩm tốt, giao hàng hơi chậm một chút.', '2026-10-29 20:00:00', 'review-09.jpg'),
(10, 13, 6, 5, 'Chất vải đẹp, đúng size, rất hài lòng.', '2026-10-29 20:00:00', NULL),
(11, 16, 7, 3, 'Tạm ổn so với giá tiền.', '2026-10-08 20:00:00', NULL),
(12, 15, 7, 4, 'Sản phẩm tốt, giao hàng hơi chậm một chút.', '2026-10-08 20:00:00', NULL),
(13, 3, 7, 5, 'Chất vải đẹp, đúng size, rất hài lòng.', '2026-10-08 20:00:00', 'review-13.jpg'),
(14, 16, 8, 2, 'Màu thực tế hơi khác so với ảnh.', '2026-11-13 20:00:00', NULL),
(15, 11, 8, 5, 'Chất vải đẹp, đúng size, rất hài lòng.', '2026-11-13 20:00:00', NULL),
(16, 9, 8, 4, 'Sản phẩm tốt, giao hàng hơi chậm một chút.', '2026-11-13 20:00:00', NULL),
(17, 9, 9, 5, 'Chất vải đẹp, đúng size, rất hài lòng.', '2026-11-18 20:00:00', 'review-17.jpg'),
(18, 3, 9, 3, 'Tạm ổn so với giá tiền.', '2026-11-18 20:00:00', NULL);

-- post (6)
INSERT INTO post (id, content, create_date) VALUES
(1, '5 cách phối áo thun basic cho ngày đi làm.', '2026-11-03 10:00:00'),
(2, 'Xu hướng streetwear nổi bật mùa này.', '2026-11-06 10:00:00'),
(3, 'Cách chọn quần jeans theo dáng người.', '2026-11-09 10:00:00'),
(4, 'Ưu đãi cuối năm tại UniClub.', '2026-11-12 10:00:00'),
(5, 'Hướng dẫn bảo quản giày sneaker luôn mới.', '2026-11-15 10:00:00'),
(6, 'Gợi ý trang phục cho chuyến du lịch biển.', '2026-11-18 10:00:00');

-- post_category (9)
INSERT INTO post_category (id_category, id_post) VALUES
(7, 1),
(6, 2),
(7, 3),
(2, 3),
(8, 4),
(4, 5),
(7, 5),
(6, 6),
(3, 6);

-- comment (13)
INSERT INTO comment (id, id_user, id_post, id_reply, content, create_date) VALUES
(1, 4, 1, NULL, 'Bài viết hữu ích quá!', '2026-11-20 15:00:00'),
(2, 6, 2, NULL, 'Shop có thêm màu khác không ạ?', '2026-11-21 15:00:00'),
(3, 8, 3, NULL, 'Mình sẽ thử cách phối này.', '2026-11-22 15:00:00'),
(4, 10, 4, NULL, 'Chương trình áp dụng đến khi nào vậy shop?', '2026-11-23 15:00:00'),
(5, 3, 5, NULL, 'Cảm ơn shop đã chia sẻ.', '2026-11-24 15:00:00'),
(6, 5, 6, NULL, 'Hóng bài tiếp theo.', '2026-11-25 15:00:00'),
(7, 7, 1, NULL, 'Bài viết hữu ích quá!', '2026-11-26 15:00:00'),
(8, 9, 2, NULL, 'Shop có thêm màu khác không ạ?', '2026-11-27 15:00:00'),
(9, 2, 3, NULL, 'Mình sẽ thử cách phối này.', '2026-11-28 15:00:00'),
(10, 4, 4, NULL, 'Chương trình áp dụng đến khi nào vậy shop?', '2026-11-29 15:00:00'),
(11, 1, 4, 4, 'Chương trình áp dụng đến hết tháng 12 bạn nhé.', '2026-11-30 15:00:00'),
(12, 1, 2, 2, 'Dạ mẫu này shop còn nhiều màu, bạn xem thêm ở trang sản phẩm nhé.', '2026-11-30 16:00:00'),
(13, 10, 4, 11, 'Mình cảm ơn shop.', '2026-12-01 09:00:00');

COMMIT;