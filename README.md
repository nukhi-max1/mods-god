# Sovereign Boss Mod

Konfigurasi mod bos kustom **Sovereign Aurelius** (Raja Para Dewa) untuk **Forge 1.20.1** + **GeckoLib 4.4.9**.

## Spesifikasi Bos
- **Darah Maksimal**: 50.000 HP
- **Infinite Defense**: Aktif (mode bypass: `mythic_tag_only`)
- **Model & Skin**: Proporsi player (classic), skala 1.35x, tekstur 64x64 di `textures/entity/sovereign_aurelius.png`
- **Target Output**: `build/libs/sovereign_boss-1.0.0-forge1.20.1.jar`

## Cara Kompilasi menjadi file .jar
1. **Opsi Cloud (Paling Mudah — GitHub Actions, tanpa install Java/Gradle di PC)**:
   - Buat repositori baru di GitHub.
   - Upload seluruh **isi folder ini** (termasuk folder `.github` dan `src`, bukan folder luarnya).
   - Buka tab **Actions** di repositori GitHub → klik workflow **Build Mod JAR** terbaru.
   - Setelah selesai hijau, download file artifact **`sovereign_boss-jar`** → ekstrak untuk mendapatkan `.jar` siap pakai.
2. **Opsi Lokal (Windows PowerShell)**:
   - Pasang **JDK 17** (Adoptium Temurin) dan **Gradle 8.8**.
   - Klik address bar File Explorer di folder ini, ketik `powershell`, lalu tekan Enter.
   - Jalankan perintah `gradle build`.
   - File hasil kompilasi tersedia di folder `build/libs/`.
3. **Cara Memasang & Memanggil Bos di Minecraft**:
   - Salin file `.jar` **beserta mod GeckoLib 4.4.9** ke folder `mods/`.
   - Di dalam game, panggil bos dengan perintah:
     `/summon sovereign_boss:sovereign_aurelius`
