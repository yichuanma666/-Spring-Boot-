-- 初始化数据

USE online_order;

-- 插入默认管理员账号（密码：admin123）
INSERT INTO `admin` (`username`, `password`, `name`, `status`) VALUES
('admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iwK8p6w2', '系统管理员', 1);

-- 插入测试商家（密码：merchant123）
INSERT INTO `merchant` (`phone`, `password`, `name`, `description`, `address`, `delivery_range`, `delivery_fee`, `min_order_price`, `open_time`, `close_time`, `status`, `rating`, `sales_count`) VALUES
('13800138001', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iwK8p6w2', '美味餐厅', '提供各种美味菜品', '北京市朝阳区xxx街道', '5', 5.00, 20.00, '09:00:00', '22:00:00', 1, 4.8, 1000);

-- 插入测试用户（密码：user123）
INSERT INTO `user` (`phone`, `password`, `nickname`, `status`) VALUES
('13900139001', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iwK8p6w2', '测试用户', 1);
