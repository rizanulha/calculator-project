# Calculator Project

## Tujuan
Program kalkulator sederhana berbasis Java untuk berlatih dasar pemrograman
dan version control menggunakan Git dan GitHub pada Quality Assurance Bootcamp.

## Fitur
- Penjumlahan
- Pengurangan
- Perkalian
- Pembagian

## Tools
- Bahasa pemrograman: Java
- Editor: IntelliJ IDEA
- Version control: Git dan GitHub
- Terminal: Command Prompt (CMD)

## Struktur Folder
```
calculator-project/
├── src/main/java/org/example/fundamental/
│   ├── kalkulator.java
│   └── basekalkulator.java
├── screenshots/
│   └── hasil-1.png
├── .gitignore
└── README.md
```

## Prerequisites
- JDK (Java Development Kit) sudah terinstall
- Git sudah terinstall

## Instalasi
```
git clone https://github.com/rizanulha/calculator-project.git
cd calculator-project
```

## Konfigurasi
Tidak ada konfigurasi khusus. File sensitif (seperti `.env`) tidak disimpan di
repository dan sudah diabaikan lewat `.gitignore`.

## Cara Menjalankan
```
javac -d out src/main/java/org/example/fundamental/*.java
java -cp out org.example.fundamental.kalkulator
```

## Contoh Hasil Pengujian
| Input   | Operasi | Hasil yang diharapkan | Hasil aktual |
|---------|---------|-----------------------|--------------|
| 10, 5   | +       | 15                    | 15           |
| 100, 50 | +       | 150                   | 150          |
| -10, 5  | +       | -5                    | -5           |

![Hasil kalkulator](screenshots/hasil-1.png)

## Author
Rizanul Hidayat Aditiyas - Peserta Quality Assurance Bootcamp