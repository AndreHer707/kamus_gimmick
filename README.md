# 📖 Kamus Bahasa Indonesia — Aplikasi Desktop Java Swing (JFrame)

Aplikasi kamus dua arah (**Indonesia ↔ Inggris**) berbasis struktur data **Red-Black Tree (RBT)** untuk penyimpanan kosakata serta **Custom HashMap** untuk memicu fitur *gimmick* / *easter egg*. Proyek ini dikembangkan menggunakan **Java 21**, **Apache Maven**, dan **Java Swing (JFrame)**.

---

## 🗂️ Struktur Direktori Proyek

```text
src/
├── main/
│   ├── java/com/kamus/
│   │   ├── tree/
│   │   │   ├── RBNode.java              # Representasi simpul RBT (warna RED/BLACK & relasi parent/anak)
│   │   │   └── RedBlackTree.java        # Logika penyisipan, perbaikan warna/rotasi, dan pencarian
│   │   ├── dictionary/
│   │   │   └── Dictionary.java          # Layanan pencarian dua arah Indonesia <-> Inggris
│   │   ├── gimmick/
│   │   │   ├── GimmickInterface.java    # Kontrak perilaku fitur gimmick
│   │   │   ├── GimmickHashMap.java      # Tabel hash kustom (chaining) untuk kata kunci gimmick
│   │   │   ├── GimmickNode.java         # Simpul rantai (bucket) pada GimmickHashMap
│   │   │   └── HelloGimmick.java        # Contoh implementasi pesan easter egg
│   │   ├── utils/
│   │   │   ├── Language.java            # Enum opsi bahasa pada ComboBox
│   │   │   ├── State.java               # Enum mode arah terjemahan yang aktif
│   │   │   └── CsvLoader.java           # Pembaca berkas CSV ke dalam struktur kamus
│   │   ├── Main.java                    # Titik masuk (entry point) aplikasi JavaFX
│   │   └── KamusFrame.java              # Jendela GUI (JFrame) beserta logika interaksinya
│   └── resources/
│       ├── fxml/
│       │   └── main-view.fxml           # Susunan tata letak halaman utama GUI
│       └── dataset/
│           └── data.csv                 # Kumpulan data pasangan kata (format CSV)
└── test/
    └── java/com/kamus/tree/
        └── RedBlackTreeTest.java        # Pengujian unit untuk operasi Red-Black Tree
```

---

## 🧩 Kebutuhan Sistem (Requirements)

### Java 21
Proyek ini membutuhkan **JDK 21** terpasang di sistem operasi yang digunakan.

**Linux (Ubuntu / Debian)**
```bash
sudo apt update
sudo apt install openjdk-21-jdk
```

**Windows**  
Unduh installer OpenJDK 21 (Microsoft Build / Eclipse Temurin):
```text
[https://learn.microsoft.com/en-us/java/openjdk/download](https://learn.microsoft.com/en-us/java/openjdk/download)
```

**Cek instalasi:**
```bash
java -version
javac -version
```

**Keluaran yang diharapkan:**
```text
openjdk version "21.x"
javac 21.x
```

---

## ⚙️ Pengaturan `JAVA_HOME`

### Linux
Cari lokasi biner Java aktif:
```bash
readlink -f $(which java)
# Contoh output: /usr/lib/jvm/java-21-openjdk-amd64
```

Atur variabel lingkungan untuk sesi saat ini:
```bash
export JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64
export PATH="$JAVA_HOME/bin:$PATH"
```

Agar tersimpan permanen di shell Bash:
```bash
echo 'export JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64' >> ~/.bashrc
echo 'export PATH="$JAVA_HOME/bin:$PATH"' >> ~/.bashrc
source ~/.bashrc
```

### Windows
1. Buka **System Properties** → **Environment Variables**.
2. Pada bagian **System variables**, klik **New** lalu isi:
   ```text
   JAVA_HOME = C:\Program Files\Microsoft\jdk-21
   ```
3. Pilih variabel **Path** → klik **Edit** → tambahkan entri baru:
   ```text
   %JAVA_HOME%\bin
   ```

---

## 📥 Instalasi Apache Maven

### Linux
```bash
sudo apt install maven
```

**Windows**  
Unduh paket biner Apache Maven dari situs resmi:
```text
[https://maven.apache.org/download.cgi](https://maven.apache.org/download.cgi)
```
Setelah diekstrak, tambahkan variabel `MAVEN_HOME` yang mengarah ke folder Maven serta sertakan `%MAVEN_HOME%\bin` ke dalam **Path**.

**Verifikasi versi Maven:**
```bash
mvn -v
```

---

## 🔨 Kompilasi & Pengujian Proyek

**Kompilasi kode sumber:**
```bash
mvn clean compile
```

**Jalankan unit test:**
```bash
mvn test
```

**Build penuh proyek:**
```bash
mvn clean install
```

---

## 🚀 Menjalankan Aplikasi

**Jalankan antarmuka JavaFX melalui Maven:**
```bash
mvn compile exec:java
```

---

## 🛠️ Pemecahan Masalah Umum (Troubleshooting)

**Dependensi / modul JavaFX belum terunduh sempurna:**
```bash
mvn dependency:resolve
```

**Gagal mengambil paket dari Maven Central akibat cache bermasalah:**
```bash
mvn -U clean install
```

**Versi compiler Java tidak sesuai:**  
Pastikan perintah `java -version`, `javac -version`, dan `mvn -v` seluruhnya merujuk ke **JDK 21**.
