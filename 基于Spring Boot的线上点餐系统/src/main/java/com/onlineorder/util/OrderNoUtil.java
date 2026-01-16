package com.onlineorder.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class OrderNoUtil {
    public static String generateOrderNo() {
        return "ORD" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss")) + 
               String.format("%04d", (int)(Math.random() * 10000));
    }
}
