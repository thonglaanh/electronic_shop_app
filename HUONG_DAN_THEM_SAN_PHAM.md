# 📦 Hướng dẫn thêm sản phẩm vào Electronic Shop

## 🔥 Truy cập Firebase Console

1. Vào: https://console.firebase.google.com/
2. Chọn project **Electronic Shop**
3. Sidebar trái → Click **Firestore Database**

---

## ➕ Thêm sản phẩm mới

### Bước 1: Tạo collection (nếu chưa có)

- Nếu chưa có dữ liệu gì → Click **Start collection**
- Collection ID: **`products`**
- Click **Next**

### Bước 2: Thêm document (sản phẩm)

1. Click **Add document** (hoặc dấu **+** nếu đã có collection)
2. **Document ID:** Để trống (Firebase tự tạo ID)
3. Thêm các field theo bảng dưới

---

## 📋 Cấu trúc dữ liệu sản phẩm

| Field Name | Type | Required | Example |
|------------|------|----------|---------|
| `name` | string | ✅ | iPhone 15 Pro Max 256GB |
| `description` | string | ✅ | iPhone 15 Pro Max với chip A17 Pro, camera 48MP, màn hình 6.7 inch |
| `price` | **number** | ✅ | 29990000 |
| `category` | string | ✅ | Điện thoại |
| `brand` | string | ❌ | Apple |
| `stock` | **number** | ❌ | 50 |
| `imageUrl` | string | ✅ | https://images.unsplash.com/... |
| `rating` | **number** | ❌ | 4.5 |
| `ratingCount` | **number** | ❌ | 125 |
| `specifications` | map | ❌ | {screen: "6.7 inch", chip: "A17 Pro"} |
| `createdAt` | timestamp | ❌ | (auto) |

### ⚠️ Chú ý quan trọng:

1. **Type `number`** - KHÔNG phải string:
   - ✅ `price: 29990000` (number)
   - ❌ `price: "29990000"` (string) ← SAI!

2. **imageUrl** - Viết chữ **u thường**:
   - ✅ `imageUrl` 
   - ❌ `imageURL` ← SAI!

3. **category** - Phải khớp với app:
   - ✅ "Điện thoại"
   - ✅ "Laptop"  
   - ✅ "Tai nghe"
   - ✅ "Phụ kiện"

---

## 📱 Mẫu sản phẩm để copy-paste

### Sản phẩm 1: iPhone 15 Pro Max

**Thêm từng field:**
```
name: iPhone 15 Pro Max 256GB
description: iPhone 15 Pro Max với chip A17 Pro, camera 48MP, màn hình 6.7 inch
price: 29990000
category: Điện thoại
brand: Apple
stock: 50
imageUrl: https://images.unsplash.com/photo-1695048133142-1a20484d2569
rating: 4.5
ratingCount: 125
```

---

### Sản phẩm 2: Samsung Galaxy S24 Ultra

```
name: Samsung Galaxy S24 Ultra 512GB
description: Galaxy S24 Ultra với camera 200MP, S Pen, màn hình Dynamic AMOLED 2X
price: 27990000
category: Điện thoại
brand: Samsung
stock: 35
imageUrl: https://images.unsplash.com/photo-1610945415295-d9bbf067e59c
rating: 4.7
ratingCount: 89
```

---

### Sản phẩm 3: MacBook Pro 14

```
name: MacBook Pro 14 M3 Pro 18GB 512GB
description: MacBook Pro 14 inch với chip M3 Pro, RAM 18GB, SSD 512GB
price: 52990000
category: Laptop
brand: Apple
stock: 25
imageUrl: https://images.unsplash.com/photo-1517336714731-489689fd1ca8
rating: 4.8
ratingCount: 156
```

---

### Sản phẩm 4: AirPods Pro 2

```
name: AirPods Pro 2 USB-C
description: AirPods Pro thế hệ 2 với chip H2, chống ồn chủ động, cổng USB-C
price: 5990000
category: Tai nghe
brand: Apple
stock: 100
imageUrl: https://images.unsplash.com/photo-1606841837239-c5a1a4a07af7
rating: 4.6
ratingCount: 234
```

---

### Sản phẩm 5: Dell XPS 15

```
name: Dell XPS 15 9530 Core i7 RTX 4060
description: Laptop Dell XPS 15 với Core i7 thế hệ 13, RTX 4060, màn hình 3.5K OLED
price: 45990000
category: Laptop
brand: Dell
stock: 15
imageUrl: https://images.unsplash.com/photo-1593642632823-8f785ba67e45
rating: 4.4
ratingCount: 78
```

---

### Sản phẩm 6: Sony WH-1000XM5

```
name: Sony WH-1000XM5 Wireless Headphones
description: Tai nghe Sony WH-1000XM5 với chống ồn hàng đầu, âm thanh Hi-Res
price: 8990000
category: Tai nghe
brand: Sony
stock: 60
imageUrl: https://images.unsplash.com/photo-1546435770-a3e426bf472b
rating: 4.8
ratingCount: 312
```

---

### Sản phẩm 7: Magic Keyboard

```
name: Apple Magic Keyboard with Touch ID
description: Bàn phím không dây Magic Keyboard với Touch ID, layout US
price: 3490000
category: Phụ kiện
brand: Apple
stock: 80
imageUrl: https://images.unsplash.com/photo-1587829741301-dc798b83add3
rating: 4.3
ratingCount: 145
```

---

### Sản phẩm 8: iPad Pro 11

```
name: iPad Pro 11 M2 WiFi 128GB
description: iPad Pro 11 inch với chip M2, màn hình Liquid Retina, hỗ trợ Apple Pencil 2
price: 19990000
category: Điện thoại
brand: Apple
stock: 40
imageUrl: https://images.unsplash.com/photo-1544244015-0df4b3ffc6b0
rating: 4.7
ratingCount: 203
```

---

## 🖼️ Link ảnh miễn phí (Unsplash)

### Cách lấy link ảnh:

1. Vào: https://unsplash.com/
2. Tìm kiếm: "iphone" hoặc "laptop" hoặc "headphones"
3. Click vào ảnh
4. Click chuột phải vào ảnh → **Copy image address**
5. Paste vào field `imageUrl`

### Ảnh sẵn có thể dùng:

**iPhone/Phone:**
```
https://images.unsplash.com/photo-1695048133142-1a20484d2569
https://images.unsplash.com/photo-1610945415295-d9bbf067e59c
https://images.unsplash.com/photo-1592286927505-2c0b7a2b8f6b
```

**Laptop:**
```
https://images.unsplash.com/photo-1517336714731-489689fd1ca8
https://images.unsplash.com/photo-1496181133206-80ce9b88a853
https://images.unsplash.com/photo-1593642632823-8f785ba67e45
```

**Tai nghe:**
```
https://images.unsplash.com/photo-1606841837239-c5a1a4a07af7
https://images.unsplash.com/photo-1546435770-a3e426bf472b
https://images.unsplash.com/photo-1484704849700-f032a568e944
```

**Tablet/iPad:**
```
https://images.unsplash.com/photo-1544244015-0df4b3ffc6b0
https://images.unsplash.com/photo-1561154464-82e9adf32764
```

**Phụ kiện:**
```
https://images.unsplash.com/photo-1587829741301-dc798b83add3
https://images.unsplash.com/photo-1583394838336-acd977736f90
```

---

## 🎯 Hướng dẫn chi tiết từng bước (có ảnh)

### Bước 1: Vào Firestore Database
![](https://via.placeholder.com/800x200/667eea/FFFFFF?text=Firebase+Console+→+Firestore+Database)

### Bước 2: Click "Add document"
![](https://via.placeholder.com/800x200/764ba2/FFFFFF?text=Click+Add+Document+→+Auto+ID)

### Bước 3: Thêm fields
![](https://via.placeholder.com/800x200/4CAF50/FFFFFF?text=Add+Field+→+name+(string)+→+value)

**Lặp lại cho các field khác:**
- Field name: `name` → Type: **string** → Value: "iPhone 15..."
- Field name: `price` → Type: **number** → Value: 29990000 (không có dấu ngoặc)
- Field name: `category` → Type: **string** → Value: "Điện thoại"
- ...

### Bước 4: Click "Save"

---

## ✅ Kiểm tra đã thêm đúng chưa

### 1. Trong Firebase Console:
- Xem collection `products`
- Phải thấy documents với các fields đầy đủ
- Field `price`, `stock`, `rating` phải có icon số (123)

### 2. Trong app:
- Mở app
- Login
- Vào HomeScreen
- **Phải thấy sản phẩm hiển thị**

### 3. Xem log (nếu không thấy):
```
Android Studio → Logcat → Filter: ProductRepository
```

**Log thành công:**
```
D/ProductRepository: ✅ Successfully loaded X products
```

**Log lỗi:**
```
E/ProductRepository: ❌ Error: ...
```

---

## ❌ Lỗi thường gặp

### 1. Sản phẩm không hiển thị

**Nguyên nhân:**
- Firestore Rules không cho phép read
- Field name sai (VD: `imageURL` thay vì `imageUrl`)
- Type sai (VD: price là string thay vì number)

**Fix:**
1. Check Firestore Rules → Phải có `allow read: if true;`
2. Check field names → Phải giống hệt mẫu
3. Check types → `price`, `stock`, `rating` phải là **number**

---

### 2. Ảnh không hiển thị

**Nguyên nhân:**
- Link ảnh sai hoặc bị chặn
- Field name là `imageURL` thay vì `imageUrl`

**Fix:**
1. Mở link trong browser → Phải mở được ảnh
2. Link phải bắt đầu bằng `https://`
3. Dùng link từ Unsplash (luôn work)

---

### 3. Giá hiển thị "0"

**Nguyên nhân:**
- Field `price` là **string** thay vì **number**

**Fix:**
1. Vào Firebase Console
2. Click vào document
3. Field `price` → Thay đổi type thành **number**
4. Nhập lại giá (không có dấu ngoặc)

---

## 💡 Tips

### Thêm nhanh nhiều sản phẩm:

1. Thêm 1 sản phẩm hoàn chỉnh
2. Click document đó → **3 dots** → **Duplicate**
3. Sửa lại name, description, imageUrl
4. Save

### Xóa sản phẩm:

1. Click vào document
2. **3 dots** → **Delete document**

### Sửa sản phẩm:

1. Click vào document
2. Click vào field cần sửa
3. Sửa value → Enter

---

## 📊 Thống kê sản phẩm nên có:

Để app trông đầy đủ, nên có ít nhất:
- **5-10 sản phẩm** "Điện thoại"
- **3-5 sản phẩm** "Laptop"
- **2-3 sản phẩm** "Tai nghe"
- **2-3 sản phẩm** "Phụ kiện"

**Tổng: ~15-20 sản phẩm**

---

## 🎉 Done!

Sau khi thêm sản phẩm:
1. Mở app (hoặc restart nếu đang mở)
2. Vào HomeScreen
3. **Thấy sản phẩm hiển thị đẹp!**

---

**Chúc bạn thêm sản phẩm thành công!** 🚀

