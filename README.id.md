# 🛡️ HardcorezBlocker

<p align="center">
  <img src="app/src/main/res/mipmap-xxxhdpi/ic_launcher.png" alt="Logo HardcorezBlocker" width="120" height="120" style="border-radius: 24px; box-shadow: 0 8px 24px rgba(0,0,0,0.3);" />
</p>

<p align="center">
  <strong>Perisai Pemblokir Panggilan Spam & Karantina SMS 100% Offline Tanpa Kompromi Privasi</strong><br>
  <em>Bahasa: 🇮🇩 <strong>Bahasa Indonesia</strong> | 🇬🇧 <a href="README.md">English</a></em>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Versi-v1.0.4-0B6BCB?style=for-the-badge" alt="Versi v1.0.4" />
  <img src="https://img.shields.io/badge/Kotlin-2.0-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white" alt="Kotlin" />
  <img src="https://img.shields.io/badge/Jetpack_Compose-Material_3-4285F4?style=for-the-badge&logo=android&logoColor=white" alt="Compose" />
  <img src="https://img.shields.io/badge/Privasi-100%25_Offline-05875E?style=for-the-badge&logo=shield&logoColor=white" alt="100% Offline" />
  <img src="https://img.shields.io/badge/Zero_Trackers-Tanpa_Izin_Internet-C26308?style=for-the-badge" alt="Zero Trackers" />
  <img src="https://img.shields.io/badge/Lisensi-All_Rights_Reserved-DC2626?style=for-the-badge" alt="All Rights Reserved" />
</p>

<p align="center">
  <a href="release/HardcorezBlocker.apk?raw=true">
    <img src="https://img.shields.io/badge/📥_Unduh_APK-v1.0.4_Produksi-05875E?style=for-the-badge&logo=android&logoColor=white" alt="Unduh APK Produksi" />
  </a>
</p>

---

## 🌟 Mengapa HardcorezBlocker?

Aplikasi pemblokir komersial umum kerap mengharuskan Anda mengunggah seluruh kontak dan log panggilan ke server cloud dengan alasan "analisis komunitas". Data pribadi keluarga, rekan bisnis, dan riwayat komunikasi Anda menjadi rentan disalahgunakan.

**HardcorezBlocker dibangun dengan prinsip privasi mutlak:**
- 🚫 **Tanpa Izin Internet**: Izin `android.permission.INTERNET` **sama sekali tidak dicantumkan** di dalam `AndroidManifest.xml`. Secara teknis **mustahil** ada data yang dikirim keluar dari ponsel Anda.
- ⚡ **Pemutusan 0-Milidetik**: Terintegrasi langsung dengan subsistem resmi `Android Telecom Framework` (`CallScreeningService`), memutus panggilan spam sebelum ponsel sempat bergetar atau berdering.
- 📋 **Riwayat Panggilan Diblokir Lengkap**: Mencatat setiap nomor panggilan yang ditolak (serta menyinkronkan log blokir sistem Android) lengkap dengan alasan pemblokiran, tombol cepat telepon balik, simpan kontak, salin nomor, atau masukkan ke Blacklist permanen.
- 💬 **Karantina SMS Cerdas**: Memisahkan SMS penipuan (APK kurir palsu, surat tilang fiktif, pinjol ilegal, tautan phishing) dan SMS promosi/iklan ke kotak terisolasi.
- 🌐 **Dukungan Bilingual Penuh**: Beralih instan antara **🇮🇩 Bahasa Indonesia** dan **🇬🇧 English** langsung dari Pengaturan tanpa restart aplikasi.

> **Catatan Cakupan:** HardcorezBlocker menyaring **Panggilan Seluler dan SMS/MMS** pada level sistem Android Telecom & Telephony. Aplikasi ini **tidak** memblokir panggilan atau pesan berbasis internet di aplikasi pihak ketiga seperti WhatsApp, Telegram, atau VoIP lainnya.

---

## 🚀 Fitur Utama

### 1. 🛡️ Mode Pertahanan Ganda & Whitelist Kontak Otomatis
- **Mode Hardcore (Hanya Kontak)**: Hanya nomor yang tersimpan di Buku Kontak Anda yang dapat masuk. Semua nomor asing/tak dikenal otomatis ditolak seketika—sangat efektif menghentikan teror pinjol, penipu, dan telemarketer.
- **Mode Smart Filter (Berbasis Aturan)**: Memblokir panggilan dan SMS berdasarkan aturan khusus Anda (Blacklist nomor, Awalan/Prefix wilayah & kode negara, Filter Nomor Asing, serta Kata Kunci SMS), sembari tetap meloloskan panggilan penting seperti kurir paket.
- **Whitelist Kontak Otomatis**: Setiap nomor yang Anda simpan di aplikasi Kontak ponsel otomatis dianggap aman (*whitelisted*) secara lokal.

### 2. 📞 Riwayat Panggilan Diblokir & Lembar Detail Interaktif
- **Jejak Audit Lengkap**: Pantau seluruh panggilan dan SMS yang berhasil dicegat di tab **Riwayat** (filter *Semua*, *Panggilan*, *SMS*), tersinkronisasi otomatis dengan `CallLog.Calls.BLOCKED_TYPE` sistem Android.
- **Bottom Sheet Detail & Aksi Cepat**: Ketuk baris riwayat mana saja untuk melihat alasan pemblokiran lengkap dan waktu kejadian, menyalin nomor, menelepon balik (`ACTION_DIAL`), menyimpan nomor ke Kontak agar lolos di masa depan, menghapus catatan satuan, atau memblokir permanen.

### 3. 📋 Mesin Aturan Fleksibel & Simulator On-Device
- **Nomor Persis (Exact)**: Blokir nomor spesifik tertentu (contoh: `081299998888`).
- **Awalan (+Prefix)**: Blokir kode negara luar negeri (contoh: `+60`, `+1`, `+44`) atau awalan telemarketing (`021`, `140`).
- **Kata Kunci SMS & Pola Regex**: Deteksi isi pesan spam atau pola angka kompleks menggunakan ekspresi reguler.
- **Simulator Uji Aturan**: Uji nomor panggilan atau teks SMS langsung di tab Aturan untuk melihat hasil evaluasi (*Diblokir* atau *Lolos*) sebelum aturan disimpan.

### 4. 💬 Karantina SMS Aman, Kontrol Notifikasi & Balas Cepat
- **Dukungan Penuh Default SMS App**: Mendukung peran resmi Android Default SMS (`SMS_DELIVER`, `WAP_PUSH_DELIVER`, `RESPOND_VIA_MESSAGE`) agar SMS scam dan promo langsung dicegat sebelum masuk ke aplikasi pesan lain.
- **Deteksi Tautan Berbahaya & Promo**: Mengisolasi pesan berisikan `.apk`, `bit.ly`, `t.me`, `wa.me` maupun broadcast promosi komersial (`tsurvey`, iklan operator, dll).
- **Ekstraksi Kode OTP 1-Ketuk**: Mendeteksi kode OTP 4–8 digit dengan tombol salin cepat.
- **Kontrol Notifikasi Granular & Notification Access**: Atur notifikasi terpisah untuk SMS Bahaya, OTP Resmi, Promo, dan Panggilan Diblokir, uji lencana icon (*HyperOS/launcher*), serta gunakan akses notifikasi opsional (`SmsNotificationFilterService`) untuk membersihkan notifikasi push spam dari Google Messages/Pesan bawaan.
- **Tulis & Balas SMS Langsung**: Kirim SMS baru atau balas langsung dari lembar detail pesan.

### 5. 🌓 Tema Terang/Gelap Adaptif & Panduan Interaktif 4 Langkah
- **Mode Terang, Gelap & Sistem**: Antarmuka Material 3 yang bersih, kontras tinggi, nyaman di mata, dengan penanganan *safe area* penuh untuk layar *edge-to-edge*.
- **Panduan In-App 4 Langkah**: Menjelaskan Mode Pertahanan & Whitelist, Riwayat Panggilan & Simulator Aturan, serta 4 izin resmi Android—bisa dibuka kembali kapan saja dari menu **Pengaturan**.

### 6. 🔄 Kartu Terpadu Cadangan, Panduan & Info Versi
- Ekspor & impor aturan pemblokiran berbasis teks JSON/clipboard lengkap dengan validasi instan, digabung rapi bersama tombol Panduan, status Privasi Offline, Versi Aplikasi, dan waktu Pembaruan Terakhir dalam satu kartu terpadu.

---

## 🌏 Fokus Regional & Fleksibilitas Global

Meskipun **HardcorezBlocker** telah dioptimalkan untuk ekosistem komunikasi **Indonesia** (kamus kata kunci penipuan lokal, filter nomor asing non-`+62`, pola promo operator & perbankan), seluruh mesin intinya (`CallScreeningService`, whitelist Kontak, aturan awalan negara, blacklist persis, dan regex) bekerja secara universal di negara dan operator seluler mana pun.

---

## 🛠️ Arsitektur & Teknologi

```text
HardcorezBlocker
├── app/
│   ├── src/main/java/com/hardcorezblocker/app/
│   │   ├── data/
│   │   │   ├── model/         # BlockRule, BlockedLog, BlockSettings, SmsMessageItem
│   │   │   └── repository/    # BlockRepository (Penyimpanan lokal, sinkronisasi CallLog & filter)
│   │   ├── service/           # HardcoreCallScreeningService, HardcoreSmsReceiver,
│   │   │                      # SmsDeliverReceiver, MmsDeliverReceiver, HeadlessSmsSendService,
│   │   │                      # SmsNotificationFilterService, NotificationActionReceiver
│   │   ├── ui/
│   │   │   ├── components/    # CommonComponents, AddRuleDialog, BackupRestoreDialogs,
│   │   │   │                  # RuleSimulatorBottomSheet, SmsDetailBottomSheet
│   │   │   ├── i18n/          # AppStrings terpusat (Bahasa Indonesia & English)
│   │   │   ├── screens/       # Splash, Onboarding (Panduan 4 Langkah), Dashboard, Inbox, Rules, Logs, Settings
│   │   │   ├── theme/         # Token warna Light/Dark & penyedia tema Material 3
│   │   │   └── viewmodel/     # MainViewModel (StateFlow reaktif)
│   │   ├── HardcorezBlockerApp.kt
│   │   └── MainActivity.kt
```

- **Bahasa**: Kotlin 2.0
- **UI Toolkit**: Jetpack Compose & Material 3
- **State Management**: Kotlin Coroutines & `StateFlow`
- **Integrasi OS**: `android.telecom.CallScreeningService`, Android Telephony Provider & `NotificationListenerService`
- **Kemandirian**: Zero network SDK, tanpa analitik, tanpa Firebase, tanpa tracker.

---

## 📲 Panduan Kompilasi & Instalasi

### Prasyarat Sistem:
- **Android Studio**: Ladybug / Koala (atau versi lebih baru)
- **JDK**: Versi 17 atau lebih tinggi
- **Android SDK**: Min SDK 29 (Android 10) • Target SDK 35 (Android 15)

### Langkah Kompilasi & Instalasi:

1. **Clone Repositori**:
   ```powershell
   git clone https://github.com/Zettt416/HardcorezBlocker.git
   Set-Location HardcorezBlocker
   ```

2. **Build Debug APK**:
   ```powershell
   .\gradlew.bat assembleDebug
   ```
   *File output:* `app/build/outputs/apk/debug/app-debug.apk`

3. **Build Release APK Produksi (Tertandatangani)**:
   ```powershell
   .\gradlew.bat assembleRelease
   ```
   *Output standar Gradle:* `app\build\outputs\apk\release\app-release.apk` (tersedia juga di `release/HardcorezBlocker.apk`).

4. **Instal ke Perangkat via ADB**:
   ```powershell
   adb install -r release/HardcorezBlocker.apk
   ```

---

## 📦 Unduh / APK / Rilis

- **Rilis GitHub:** Belum ada tag GitHub Releases yang dipublikasikan.
- **APK Siap Pasang di Repo:** [release/HardcorezBlocker.apk](release/HardcorezBlocker.apk?raw=true) (`v1.0.4`).
- **OS Minimal:** Android 10+ (API 29).
- **Catatan instalasi:** Jika memasang APK secara *sideload* di Android, aktifkan izin **Instal aplikasi tidak dikenal** (*unknown sources*) di pengaturan perangkat atau pasang lewat ADB.

---

## 🧪 Pengujian & Quality Check

```powershell
.\gradlew.bat testDebugUnitTest lintDebug
```

---

## 🏷️ Versioning

Menggunakan Semantic Versioning (`vMAJOR.MINOR.PATCH`):
- Versi aktif di `app/build.gradle.kts`: **`v1.0.4`** (`versionName: "1.0.4"`, `versionCode: 5`).

---

## 🔐 Transparansi Hak Akses Sistem

HardcorezBlocker hanya meminta izin resmi Android yang mutlak diperlukan untuk penyaringan lokal dan perpesanan:

| Hak Akses / Peran Sistem | Tujuan Penggunaan |
|---|---|
| `ROLE_CALL_SCREENING` | Memberi wewenang tingkat sistem untuk menyaring panggilan masuk dan menolak spam sebelum berdering. |
| `READ_CALL_LOG` & `READ_PHONE_STATE` | Membaca metadata penyaringan dan menyinkronkan log panggilan terblokir ke daftar Riwayat aplikasi. |
| `READ_CONTACTS` | Memverifikasi nomor yang tersimpan di Kontak secara lokal sebagai *whitelist* otomatis. |
| `ROLE_SMS` (`RECEIVE_SMS`, `READ_SMS`, `SEND_SMS`) | Mencegat SMS spam/scam di level sistem, mengekstrak kode OTP, serta mengirim/membalas SMS saat menjadi Default SMS App. |
| `BIND_NOTIFICATION_LISTENER_SERVICE` | Izin opsional untuk menghapus notifikasi push spam/promo dari aplikasi SMS bawaan/Google Messages sesuai setelan notifikasi Anda. |
| `POST_NOTIFICATIONS` | Menampilkan notifikasi lokal opsional saat panggilan/SMS diblokir atau OTP masuk. |

> 🛡️ **Jaminan Privasi:** Aplikasi ini **sama sekali tidak memiliki izin `INTERNET`**. Kontak, SMS, dan riwayat panggilan Anda tidak pernah keluar dari perangkat.

---

## 📜 Lisensi & Hak Cipta

**Hak Cipta © 2026 Zettt416. All Rights Reserved (Seluruh Hak Cipta Dilindungi).**

Seluruh kode sumber, file binary terkompilasi (APK), aset antarmuka, dan dokumentasi di repositori ini adalah kekayaan intelektual eksklusif milik **Zettt416**.  
Dilarang menyalin, memodifikasi, mendistribusikan ulang, melakukan rekayasa balik (*reverse engineering*), atau menggunakan sebagian/seluruh perangkat lunak ini tanpa izin tertulis resmi dari pemegang hak cipta. Lihat file [LICENSE](LICENSE) untuk ketentuan lengkap.
