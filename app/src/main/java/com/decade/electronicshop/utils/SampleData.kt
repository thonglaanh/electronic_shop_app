package com.decade.electronicshop.utils

import com.decade.electronicshop.data.models.Product

object SampleData {
    val sampleProducts = listOf(
        Product(
            id = "1",
            name = "iPhone 15 Pro Max",
            description = "iPhone 15 Pro Max với chip A17 Pro, camera 48MP, màn hình Super Retina XDR 6.7 inch",
            price = 29990000,
            imageUrl = "https://images.unsplash.com/photo-1695048133142-1a20484d2569",
            category = "Điện thoại",
            brand = "Apple",
            stock = 50,
            rating = 4.8f,
            ratingCount = 250,
            specifications = mapOf(
                "Màn hình" to "6.7 inch Super Retina XDR",
                "Chip" to "A17 Pro",
                "Camera" to "48MP chính + 12MP ultra wide + 12MP telephoto",
                "Pin" to "4422 mAh"
            )
        ),
        Product(
            id = "2",
            name = "Samsung Galaxy S24 Ultra",
            description = "Galaxy S24 Ultra với S Pen, camera 200MP, Snapdragon 8 Gen 3, màn hình Dynamic AMOLED 6.8 inch",
            price = 31990000,
            imageUrl = "https://images.unsplash.com/photo-1610945415295-d9bbf067e59c",
            category = "Điện thoại",
            brand = "Samsung",
            stock = 40,
            rating = 4.7f,
            ratingCount = 180,
            specifications = mapOf(
                "Màn hình" to "6.8 inch Dynamic AMOLED 2X",
                "Chip" to "Snapdragon 8 Gen 3",
                "Camera" to "200MP chính + 50MP periscope + 12MP ultra wide",
                "Pin" to "5000 mAh"
            )
        ),
        Product(
            id = "3",
            name = "MacBook Pro 14\" M3",
            description = "MacBook Pro 14 inch với chip M3, RAM 16GB, SSD 512GB, màn hình Liquid Retina XDR",
            price = 42990000,
            imageUrl = "https://images.unsplash.com/photo-1517336714731-489689fd1ca8",
            category = "Laptop",
            brand = "Apple",
            stock = 30,
            rating = 4.9f,
            ratingCount = 120,
            specifications = mapOf(
                "Màn hình" to "14.2 inch Liquid Retina XDR",
                "Chip" to "Apple M3",
                "RAM" to "16GB unified memory",
                "Storage" to "512GB SSD"
            )
        ),
        Product(
            id = "4",
            name = "AirPods Pro Gen 2",
            description = "AirPods Pro thế hệ 2 với chống ồn chủ động, chip H2, case sạc USB-C",
            price = 6490000,
            imageUrl = "https://images.unsplash.com/photo-1606841837239-c5a1a4a07af7",
            category = "Tai nghe",
            brand = "Apple",
            stock = 100,
            rating = 4.6f,
            ratingCount = 350,
            specifications = mapOf(
                "Kiểu dáng" to "In-ear",
                "Chống ồn" to "Active Noise Cancellation",
                "Pin" to "6 giờ + 30 giờ (case)",
                "Kết nối" to "Bluetooth 5.3"
            )
        ),
        Product(
            id = "5",
            name = "Dell XPS 15",
            description = "Dell XPS 15 với Intel Core i7, RAM 16GB, SSD 512GB, màn hình OLED 15.6 inch",
            price = 35990000,
            imageUrl = "https://images.unsplash.com/photo-1593642632823-8f785ba67e45",
            category = "Laptop",
            brand = "Dell",
            stock = 25,
            rating = 4.5f,
            ratingCount = 89,
            specifications = mapOf(
                "Màn hình" to "15.6 inch OLED 4K",
                "CPU" to "Intel Core i7-13700H",
                "RAM" to "16GB DDR5",
                "Storage" to "512GB SSD"
            )
        ),
        Product(
            id = "6",
            name = "Sony WH-1000XM5",
            description = "Tai nghe chống ồn Sony WH-1000XM5, pin 30 giờ, Bluetooth 5.2, âm thanh Hi-Res",
            price = 8990000,
            imageUrl = "https://images.unsplash.com/photo-1546435770-a3e426bf472b",
            category = "Tai nghe",
            brand = "Sony",
            stock = 60,
            rating = 4.8f,
            ratingCount = 420,
            specifications = mapOf(
                "Kiểu dáng" to "Over-ear",
                "Chống ồn" to "Industry Leading",
                "Pin" to "30 giờ",
                "Kết nối" to "Bluetooth 5.2, NFC"
            )
        ),
        Product(
            id = "7",
            name = "Adapter Sạc Nhanh 65W",
            description = "Củ sạc nhanh 65W với cổng USB-C, hỗ trợ PD 3.0, tương thích với iPhone, iPad, MacBook",
            price = 890000,
            imageUrl = "https://images.unsplash.com/photo-1583394838336-acd977736f90",
            category = "Phụ kiện",
            brand = "Apple",
            stock = 200,
            rating = 4.3f,
            ratingCount = 200,
            specifications = mapOf(
                "Công suất" to "65W",
                "Cổng" to "USB-C",
                "Tương thích" to "iPhone, iPad, MacBook",
                "Chứng nhận" to "PD 3.0"
            )
        ),
        Product(
            id = "8",
            name = "Cáp Sạc Lightning to USB-C",
            description = "Cáp sạc Lightning to USB-C chính hãng Apple, dài 1m, hỗ trợ sạc nhanh PD",
            price = 390000,
            imageUrl = "https://images.unsplash.com/photo-1556656793-08538906a9f8",
            category = "Phụ kiện",
            brand = "Apple",
            stock = 300,
            rating = 4.4f,
            ratingCount = 150,
            specifications = mapOf(
                "Chiều dài" to "1m",
                "Cổng" to "Lightning to USB-C",
                "Chống nước" to "Không",
                "Sạc nhanh" to "PD hỗ trợ"
            )
        ),
        Product(
            id = "9",
            name = "Google Pixel 8 Pro",
            description = "Google Pixel 8 Pro với Tensor G3, camera AI, màn hình LTPO OLED 6.7 inch",
            price = 25990000,
            imageUrl = "https://images.unsplash.com/photo-1598327105666-5b89351aff97",
            category = "Điện thoại",
            brand = "Google",
            stock = 35,
            rating = 4.7f,
            ratingCount = 160,
            specifications = mapOf(
                "Màn hình" to "6.7 inch LTPO OLED",
                "Chip" to "Google Tensor G3",
                "Camera" to "50MP chính + 48MP telephoto + 48MP ultra wide",
                "Pin" to "5050 mAh"
            )
        ),
        Product(
            id = "10",
            name = "HP Spectre x360",
            description = "HP Spectre x360 - laptop 2 trong 1, màn hình cảm ứng OLED 13.5 inch, Intel Core i7",
            price = 38990000,
            imageUrl = "https://images.unsplash.com/photo-1496181133206-80ce9b88a853",
            category = "Laptop",
            brand = "HP",
            stock = 18,
            rating = 4.6f,
            ratingCount = 95,
            specifications = mapOf(
                "Màn hình" to "13.5 inch OLED cảm ứng",
                "CPU" to "Intel Core i7-1355U",
                "RAM" to "16GB LPDDR4x",
                "Storage" to "1TB SSD"
            )
        )
    )
}
