# 🛍️ Electronic Shop - Android App

App bán hàng điện tử được xây dựng bằng **Kotlin + Jetpack Compose + Firebase**

---

## 📋 Yêu cầu hệ thống

### Phần cứng tối thiểu:
- **RAM:** 8GB (khuyến nghị 16GB)
- **Ổ cứng:** 10GB trống
- **CPU:** Intel i5 hoặc tương đương

### Phần mềm cần cài đặt:

1. **JDK (Java Development Kit)**
   - Version: JDK 17 trở lên
   - Download: [Oracle JDK](https://www.oracle.com/java/technologies/downloads/) hoặc [OpenJDK](https://adoptium.net/)
   - Kiểm tra: `java -version` và `javac -version`

2. **Android Studio**
   - Version: Android Studio Hedgehog (2023.1.1) hoặc mới hơn
   - Download: [Android Studio](https://developer.android.com/studio)
   - Components cần cài:
     - Android SDK
     - Android SDK Platform
     - Android Virtual Device (AVD)

3. **Git** (để clone project)
   - Download: [Git](https://git-scm.com/downloads)
   - Kiểm tra: `git --version`

---

## 🚀 Hướng dẫn cài đặt & chạy app

### Bước 1: Clone hoặc copy project

**Option A: Nếu có Git**
```bash
git clone [URL_REPOSITORY]
cd electronic_shop_app
```

**Option B: Nếu nhận file zip**
```bash
# Giải nén file zip
# Mở terminal/cmd tại thư mục project
cd electronic_shop_app
```

---

### Bước 2: Cấu hình Firebase

#### 2.1. Tạo Firebase Project (nếu chưa có)

1. Vào [Firebase Console](https://console.firebase.google.com/)
2. Click **"Add project"** hoặc chọn project có sẵn
3. Nhập tên project: `Electronic Shop` → Continue
4. Tắt Google Analytics (hoặc bật nếu muốn) → Create project

#### 2.2. Thêm Android App vào Firebase

1. Trong Firebase Console, click icon Android (**Add app**)
2. Điền thông tin:
   - **Android package name:** `com.decade.electronicshop`
   - **App nickname:** Electronic Shop
   - **Debug signing certificate SHA-1:** (có thể bỏ qua)
3. Click **Register app**

#### 2.3. Tải google-services.json

1. Download file `google-services.json`
2. Copy vào thư mục: `app/google-services.json`
   ```
   electronic_shop_app/
   └── app/
       └── google-services.json  ← Đặt tại đây
   ```

#### 2.4. Cấu hình Firebase Authentication

1. Trong Firebase Console → **Authentication**
2. Click **Get started**
3. Chọn **Sign-in method** → Enable **Email/Password**
4. Save

#### 2.5. Cấu hình Firestore Database

1. Trong Firebase Console → **Firestore Database**
2. Click **Create database**
3. Chọn location: **asia-southeast1** (Singapore)
4. Start in **production mode**
5. Click **Enable**

#### 2.6. Cấu hình Firestore Rules

Vào tab **Rules** và thay bằng:
```javascript
rules_version = '2';
service cloud.firestore {
  match /databases/{database}/documents {
    // Products - cho phép đọc công khai
    match /products/{productId} {
      allow read: if true;
      allow write: if request.auth != null;
    }
    
    // Users - chỉ user đó mới đọc/ghi được
    match /users/{userId} {
      allow read, write: if request.auth != null && request.auth.uid == userId;
    }
    
    // Cart - chỉ user đó mới đọc/ghi được
    match /cart/{userId}/items/{itemId} {
      allow read, write: if request.auth != null && request.auth.uid == userId;
    }
  }
}
```
Click **Publish**

---

### Bước 3: Mở project trong Android Studio

1. Mở Android Studio
2. **File → Open** → Chọn thư mục `electronic_shop_app`
3. Chờ Gradle sync xong (có thể mất 5-10 phút lần đầu)

#### Nếu gặp lỗi Gradle:

**Lỗi: "Unable to find Java"**
- **File → Project Structure → SDK Location**
- Set JDK location đến JDK 17 đã cài

**Lỗi: "Unsupported Java version"**
```bash
# Trong file gradle.properties, thêm:
org.gradle.java.home=C:/Program Files/Java/jdk-17
# (thay đường dẫn cho đúng)
```

---

### Bước 4: Chạy app

#### Option A: Trên emulator (máy ảo)

1. Click **Device Manager** (icon điện thoại bên phải)
2. Click **Create Virtual Device**
3. Chọn **Pixel 6** → Next
4. Download system image: **Android 13 (API 33)** → Next → Finish
5. Click **Run** ▶️ (hoặc Shift+F10)

#### Option B: Trên thiết bị thật

1. Bật **Developer Options** trên điện thoại:
   - **Settings → About phone → Tap "Build number" 7 lần**
2. Bật **USB Debugging**:
   - **Settings → Developer options → USB debugging → ON**
3. Cắm USB vào máy tính
4. Chọn thiết bị trong Android Studio → Click **Run** ▶️

---

### Bước 5: Tạo tài khoản đầu tiên

1. App khởi động → Màn hình Login
2. Click **"Đăng ký"**
3. Nhập:
   - Email: test@example.com
   - Password: 123456
4. Click **Đăng ký**
5. Login với tài khoản vừa tạo

---

## 📦 Thêm sản phẩm vào app

Xem file: **`HUONG_DAN_THEM_SAN_PHAM.md`**

---

## 📁 Cấu trúc project

```
electronic_shop_app/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/decade/electronicshop/
│   │       │   ├── data/              # Models, Repository
│   │       │   ├── ui/                # Screens, ViewModels
│   │       │   └── MainActivity.kt
│   │       ├── res/                   # Resources
│   │       └── AndroidManifest.xml
│   ├── build.gradle.kts
│   └── google-services.json          # ← File Firebase
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
└── README.md
```

---

## 🐛 Troubleshooting

### 1. App không kết nối được Firebase

**Kiểm tra:**
- File `google-services.json` đã đặt đúng chỗ chưa?
- Package name trong Firebase có khớp với app không?
- Internet có hoạt động không?

**Fix:**
```bash
# Clean và rebuild
./gradlew clean
./gradlew assembleDebug
```

### 2. Gradle sync failed

**Kiểm tra:**
- Java version: `java -version` (phải JDK 17+)
- Kết nối internet (Gradle tải dependencies)
- Disk space (cần ít nhất 5GB trống)

**Fix:**
```bash
# Xóa cache Gradle
rm -rf ~/.gradle/caches/
# Windows: rd /s /q %USERPROFILE%\.gradle\caches

# Sync lại trong Android Studio
File → Invalidate Caches → Invalidate and Restart
```

### 3. App crash khi mở

**Kiểm tra Logcat:**
- Android Studio → Logcat → Filter: "AndroidRuntime"
- Tìm error message

**Lỗi thường gặp:**
- `FirebaseApp not initialized`: Thiếu google-services.json
- `PERMISSION_DENIED`: Firestore Rules chưa đúng
- `Network error`: Không có internet

### 4. Không thấy sản phẩm

**Kiểm tra:**
1. Firestore có collection `products` chưa?
2. Firestore Rules cho phép read chưa?
3. Xem Logcat có lỗi gì không

**Fix:** Thêm sản phẩm theo `HUONG_DAN_THEM_SAN_PHAM.md`

---

## 📱 Build APK để cài trên điện thoại khác

### Debug APK (để test)

```bash
# Trong terminal/cmd
cd electronic_shop_app
./gradlew assembleDebug

# Windows:
gradlew.bat assembleDebug
```

**APK ở:** `app/build/outputs/apk/debug/app-debug.apk`

### Release APK (để phát hành)

```bash
./gradlew assembleRelease
```

**Lưu ý:** Release build cần signing key

---

## 🔧 Các lệnh hữu ích

```bash
# Clean build
./gradlew clean

# Build debug
./gradlew assembleDebug

# Install trên device
./gradlew installDebug

# Uninstall
adb uninstall com.decade.electronicshop

# Xem devices kết nối
adb devices

# Xem log realtime
adb logcat | grep "ElectronicShop"
```

---

## 💡 Tips

### Tăng tốc Gradle build

**File `gradle.properties`:**
```properties
org.gradle.jvmargs=-Xmx4096m -XX:+HeapDumpOnOutOfMemoryError
org.gradle.parallel=true
org.gradle.caching=true
android.useAndroidX=true
```

### Giảm dung lượng APK

```bash
# Enable ProGuard (minify code)
# File app/build.gradle.kts
buildTypes {
    release {
        isMinifyEnabled = true
        isShrinkResources = true
    }
}
```

---

## 📞 Hỗ trợ

Nếu gặp vấn đề:
1. Xem **Troubleshooting** ở trên
2. Check Logcat trong Android Studio
3. Google error message
4. Stack Overflow

---

## 📄 License

MIT License - Free to use

---

**Chúc bạn code vui vẻ!** 🚀

