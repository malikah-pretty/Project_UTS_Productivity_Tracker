# Project UTS: All-in-One Girly Productivity & Self-Care Tracker

**Tugas Pengganti UTS / UAS — Program Pelacak Produktivitas & Keseimbangan Harian Berbasis Konsol**  
**Nama:** [Isi Nama Lengkapmu]  
**NIM:** [Isi NIM-mu]  

---

## Studi Kasus
Sebagai mahasiswi aktif yang memiliki jadwal perkuliahan padat sekaligus ingin tetap merawat diri, menjaga konsistensi antara produktivitas akademik dan *self-care* sering kali menjadi tantangan. Banyak kegiatan harian—mulai dari mengerjakan tugas kuliah, sesi belajar mandiri, hingga rutinitas dasar seperti tidur cukup, minum air, dan *skincare*—sering tidak terpantau dengan baik. Akibatnya, manajemen waktu menjadi berantakan: terkadang terlalu memaksakan diri hingga kelelahan (*burnout*), atau justru kehilangan fokus karena menunda pekerjaan tanpa target yang jelas.

Masalah tersebut menjadi dasar pengembangan program **All-in-One Girly Productivity & Self-Care Tracker** berbasis teks (konsol) menggunakan bahasa **Java**. Program ini dirancang dengan antarmuka menu interaktif untuk membantu pengguna memantau kegiatan produktif dan keseimbangan diri dalam satu tempat tanpa melibatkan perhitungan finansial atau pengeluaran.

Pada **menu pertama**, pengguna memasukkan daftar tugas atau sesi belajar beserta durasi fokus (menit) dan tingkat prioritasnya. Sistem akan menjumlahkan total waktu produktif, menghitung rata-rata durasi per sesi, serta mengklasifikasikan tingkat produktivitas harian (mulai dari *Soft & Steady* hingga *Main Character Productive*). Pada **menu kedua**, pengguna dapat mengevaluasi rasio fokus dan istirahat dengan memasukkan target durasi belajar serta jeda istirahat, lalu sistem menghitung persentase efektivitas fokus dan memberikan rekomendasi waktu *recharge* agar terhindar dari kelelahan. Pada **menu ketiga**, pengguna melakukan *check-in* rutinitas *self-care* harian (seperti durasi tidur, asupan air, dan perawatan diri) serta tingkat energi saat ini untuk mendapatkan evaluasi keseimbangan harian. Selain itu, seluruh input dilengkapi validasi agar program tetap berjalan stabil dan tidak berhenti tiba-tiba saat menerima input huruf, angka nol, angka negatif, maupun pilihan di luar batas menu.

Keterbatasan sistem ini terletak pada input yang masih dilakukan secara manual oleh pengguna sehingga keakuratan analisis bergantung pada kejujuran pencatatan data, serta penyimpanan data yang masih bersifat sementara selama sesi program berjalan (belum terhubung ke basis data permanen). Meskipun demikian, program ini diharapkan dapat membantu pengguna mengatur ritme belajar dan *self-care* secara terstruktur, terukur, dan menyenangkan.

---

## Latar Belakang
Manajemen waktu dan konsistensi kebiasaan harian merupakan faktor penting dalam menunjang keberhasilan akademik maupun kesehatan mental mahasiswa. Di tengah tuntutan tugas kuliah, praktikum, dan aktivitas sehari-hari, banyak mahasiswi mengalami kesulitan dalam menyeimbangkan antara target belajar dengan kebutuhan istirahat serta perawatan diri (*self-care*). Tanpa pencatatan yang terstruktur, pembagian waktu sering kali hanya mengandalkan perkiraan semata.

Ketika fokus terlalu berat ke tugas tanpa jeda yang cukup, tingkat stres meningkat dan kualitas kerja menurun. Sebaliknya, apabila rutinitas harian tidak dipantau, waktu mudah terbuang tanpa capaian yang jelas. Pencatatan manual di kertas atau catatan terpisah sering kali kurang praktis karena pengguna harus menghitung sendiri total durasi belajar, persentase ketercapaian target, maupun evaluasi keseimbangan hariannya.

Berdasarkan kebutuhan tersebut, dikembangkan sebuah program konsol berbasis bahasa pemrograman **Java** bernama **All-in-One Girly Productivity & Self-Care Tracker**. Program ini menyatukan fitur pencatatan tugas dan durasi fokus, evaluasi rasio belajar-istirahat, serta pemantauan rutinitas *self-care* dan tingkat energi dalam satu sistem menu yang sederhana. Dilengkapi dengan percabangan untuk klasifikasi status, perulangan untuk memproses banyak data sekaligus, serta validasi input terhadap kesalahan pengetikan maupun nilai di luar batas, program ini mampu memberikan hasil analisis yang cepat, rapi, dan mudah dipahami.

---

## Algoritma
1. Mulai.
2. Tampilkan menu utama yang berisi lima pilihan:
   - `1. Catat & Evaluasi Daftar Tugas / Sesi Belajar`
   - `2. Analisis Rasio Fokus & Rekomendasi Istirahat`
   - `3. Cek Keseimbangan Self-Care & Tingkat Energi`
   - `4. Informasi Program`
   - `5. Keluar`
3. Masukkan pilihan menu dari pengguna.
4. Tentukan arah proses berdasarkan pilihan menu:
   - Jika pilihan = `1`, lanjut ke langkah 5.
   - Jika pilihan = `2`, lanjut ke langkah 17.
   - Jika pilihan = `3`, lanjut ke langkah 25.
   - Jika pilihan = `4`, lanjut ke langkah 34.
   - Jika pilihan = `5`, lanjut ke langkah 37.
   - Jika pilihan lainnya (atau bukan angka `1–5`), lanjut ke langkah 35.
5. Masukkan jumlah tugas/sesi yang ingin dicatat (validasi antara `1` sampai `20`).
6. Atur nilai awal `i = 0`, `totalMenit = 0`, dan `tugasPrioritas = 0`.
7. Masukkan nama tugas/sesi, durasi fokus dalam menit (`> 0`), dan tingkat prioritas (`1 = Tinggi`, `2 = Sedang`, `3 = Rendah`).
8. Tambahkan durasi ke `totalMenit`. Jika prioritas = `1`, tambahkan `1` ke `tugasPrioritas`. Naikkan `i` sebesar `1`.
9. Jika `i` masih kurang dari jumlah tugas/sesi, ulangi dari langkah 7.
10. Hitung rata-rata durasi per sesi: `rataRata = totalMenit / jumlahTugas`, serta konversi total waktu ke jam: `totalJam = totalMenit / 60.0`.
11. Tampilkan ringkasan daftar tugas, total waktu produktif (menit dan jam), rata-rata durasi, serta jumlah tugas prioritas tinggi.
12. Evaluasi kategori produktivitas harian berdasarkan `totalMenit`:
    - Jika `totalMenit >= 240`, tampilkan status **MAIN CHARACTER PRODUCTIVE** beserta pesan apresiasi.
    - Jika `totalMenit >= 120`, tampilkan status **SOFT & STEADY** beserta pesan penyemangat.
    - Jika kurang dari `120`, tampilkan status **WARM-UP MODE** dan saran menambah sesi fokus ringan.
13. Lanjut ke langkah 36.
14. *(Cadangan validasi)* Jika input bukan angka atau di luar rentang yang diizinkan, tampilkan pesan kesalahan dan minta input ulang.
15. *(Cadangan alur)* Pastikan nilai pembagi tidak nol sebelum menghitung rata-rata.
16. *(Cadangan alur)* Format angka desimal hingga dua angka di belakang koma.
17. Masukkan durasi fokus yang telah dilakukan (menit, `> 0`) dan durasi istirahat yang diambil (menit, `>= 0`).
18. Hitung total waktu sesi: `totalSesi = durasiFokus + durasiIstirahat`.
19. Hitung persentase efektivitas fokus: `persenFokus = (durasiFokus / totalSesi) × 100`.
20. Tampilkan durasi fokus, durasi istirahat, dan persentase fokus.
21. Evaluasi kondisi ritme kerja:
    - Jika `persenFokus > 85` dan `durasiFokus >= 90`, tampilkan status **RAWAN BURNOUT** dan sarankan *long recharge* minimal `20–30 menit`.
    - Jika `persenFokus >= 65`, tampilkan status **SEIMBANG & OPTIMAL** dan sarankan *short break* `10 menit`.
    - Jika kurang dari `65`, tampilkan status **TERLALU BANYAK JEDA** dan sarankan sesi fokus singkat `25 menit` (teknik Pomodoro).
22. Hitung estimasi sisa target fokus harian dari target standar `240 menit`: `sisaTarget = 240 - durasiFokus`.
23. Jika `sisaTarget > 0`, tampilkan sisa menit untuk mencapai target harian; jika tidak, tampilkan keterangan bahwa target harian sudah terpenuhi.
24. Lanjut ke langkah 36.
25. Masukkan jumlah kebiasaan *self-care* yang sudah dilakukan hari ini (dari total `5` kebiasaan utama: tidur cukup, minum air 2 liter, *skincare* pagi/malam, makan teratur, dan peregangan/olahraga ringan; validasi `0–5`) serta tingkat energi saat ini (skala `1–5`).
26. Hitung persentase capaian *self-care*: `persenSelfCare = (jumlahKebiasaan / 5.0) × 100`.
27. Tampilkan persentase *self-care* dan tingkat energi pengguna.
28. Evaluasi rekomendasi aktivitas harian:
    - Jika `persenSelfCare >= 80` dan `energi >= 4`, tampilkan status **GLOWING & READY** (siap mengerjakan tugas prioritas tinggi).
    - Jika `persenSelfCare >= 60` atau `energi == 3`, tampilkan status **COZY & BALANCED** (kerjakan tugas bertahap dengan ritme santai).
    - Jika kurang dari itu, tampilkan status **RECHARGE MODE** (utamakan istirahat, hidrasi, dan selesaikan hal paling mendesak saja).
29. Jika `jumlahKebiasaan < 5`, tampilkan pengingat lembut untuk melengkapi sisa kebiasaan *self-care* hari ini.
30. Lanjut ke langkah 36.
31. *(Cadangan alur)* Pastikan seluruh variabel penampung direset setiap kali menu baru dijalankan.
32. *(Cadangan alur)* Gunakan `try-catch` atau pengecekan `Scanner` agar input huruf tidak membuat program *crash*.
33. *(Cadangan alur)* Tampilkan seluruh hasil dengan satuan yang jelas (`menit`, `jam`, `%`, `tugas`, `skala`).
34. Tampilkan informasi lengkap mengenai tujuan program, fitur utama, dan panduan penggunaan, lalu lanjut ke langkah 36.
35. Tampilkan pesan kesalahan bahwa pilihan menu tidak valid (harus angka `1` sampai `5`), lalu lanjut ke langkah 36.
36. Tampilkan pesan `"Tekan Enter untuk kembali ke menu utama..."`, tunggu input Enter, lalu kembali ke langkah 2.
37. Tampilkan pesan penutup penyemangat dan akhiri perulangan menu.
38. Selesai.

---

## Flowchart
*(Unggah file gambar flowchart kamu ke repositori dengan nama `flowchart-productivity.png`, lalu biarkan baris di bawah ini agar gambarnya langsung muncul di halaman GitHub)*

![Flowchart Program Productivity Tracker](flowchart-productivity.png)
