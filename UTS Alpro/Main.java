import java.util.Scanner;

public class Main {

    // Helper untuk membaca angka bulat (int) dengan aman jika pengguna memasukkan huruf/simbol
    private static int bacaInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Input tidak valid! Masukkan angka bulat yang benar.");
            }
        }
    }

    // Helper untuk membaca angka desimal (double) dengan aman
    private static double bacaDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim().replace(',', '.');
            try {
                double nilai = Double.parseDouble(input);
                if (Double.isNaN(nilai) || Double.isInfinite(nilai)) {
                    System.out.println("Input tidak valid! Masukkan angka yang wajar.");
                    continue;
                }
                return nilai;
            } catch (NumberFormatException e) {
                System.out.println("Input tidak valid! Masukkan angka yang benar.");
            }
        }
    }

    // Helper untuk membaca rentang angka bulat [min..max]
    private static int bacaRentangInt(Scanner scanner, String prompt, int min, int max) {
        while (true) {
            int nilai = bacaInt(scanner, prompt);
            if (nilai < min || nilai > max) {
                System.out.println("Nilai harus berada di antara " + min + " sampai " + max + ".");
            } else {
                return nilai;
            }
        }
    }

    // Helper untuk membaca angka desimal positif (> 0)
    private static double bacaPositifDouble(Scanner scanner, String prompt) {
        while (true) {
            double nilai = bacaDouble(scanner, prompt);
            if (nilai <= 0) {
                System.out.println("Nilai harus lebih dari 0 (tidak boleh nol atau negatif).");
            } else {
                return nilai;
            }
        }
    }

    // Helper untuk membaca angka desimal non-negatif (>= 0)
    private static double bacaNonNegatifDouble(Scanner scanner, String prompt) {
        while (true) {
            double nilai = bacaDouble(scanner, prompt);
            if (nilai < 0) {
                System.out.println("Nilai tidak boleh negatif.");
            } else {
                return nilai;
            }
        }
    }

    // Menu 1: Catat & Evaluasi Daftar Tugas / Sesi Belajar
    private static void menuTugasDanFokus(Scanner scanner) {
        System.out.println("\n--- 1. CATAT & EVALUASI TUGAS / SESI BELAJAR ---");
        int jumlahTugas = bacaRentangInt(scanner, "Masukkan jumlah tugas/sesi (1 - 20): ", 1, 20);

        String[] namaTugas = new String[jumlahTugas];
        double[] durasiMenit = new double[jumlahTugas];
        int[] prioritas = new int[jumlahTugas];

        double totalMenit = 0;
        int jumlahPrioritasTinggi = 0;

        for (int i = 0; i < jumlahTugas; i++) {
            System.out.println("\nData ke-" + (i + 1));
            System.out.print("Nama tugas/sesi: ");
            String nama = scanner.nextLine().trim();
            if (nama.isEmpty()) {
                nama = "Sesi " + (i + 1);
            }
            namaTugas[i] = nama;

            durasiMenit[i] = bacaPositifDouble(scanner, "Durasi fokus (menit): ");
            prioritas[i] = bacaRentangInt(scanner, "Prioritas (1 = Tinggi, 2 = Sedang, 3 = Rendah): ", 1, 3);

            totalMenit += durasiMenit[i];
            if (prioritas[i] == 1) {
                jumlahPrioritasTinggi++;
            }
        }

        double rataRata = jumlahTugas > 0 ? totalMenit / jumlahTugas : 0.0;
        double totalJam = totalMenit / 60.0;

        System.out.println("\n=== RINGKASAN TUGAS & WAKTU PRODUKTIF ===");
        for (int i = 0; i < jumlahTugas; i++) {
            String labelPrioritas;
            switch (prioritas[i]) {
                case 1:
                    labelPrioritas = "Tinggi";
                    break;
                case 2:
                    labelPrioritas = "Sedang";
                    break;
                default:
                    labelPrioritas = "Rendah";
                    break;
            }
            System.out.printf("%d. %s | %.1f menit | Prioritas: %s%n",
                    (i + 1), namaTugas[i], durasiMenit[i], labelPrioritas);
        }

        System.out.printf("Total waktu fokus   : %.2f menit (%.2f jam)%n", totalMenit, totalJam);
        System.out.printf("Rata-rata per sesi  : %.2f menit%n", rataRata);
        System.out.println("Tugas prioritas tinggi: " + jumlahPrioritasTinggi + " tugas");

        if (totalMenit >= 240) {
            System.out.println("Status: MAIN CHARACTER PRODUCTIVE — Keren banget, ritme belajarmu konsisten hari ini!");
        } else if (totalMenit >= 120) {
            System.out.println("Status: SOFT & STEADY — Progresnya sudah bagus dan stabil, pertahankan!");
        } else {
            System.out.println("Status: WARM-UP MODE — Masih pemanasan, coba tambah 1–2 sesi singkat kalau sempat.");
        }
    }

    // Menu 2: Analisis Rasio Fokus & Rekomendasi Istirahat
    private static void menuRasioFokusIstirahat(Scanner scanner) {
        System.out.println("\n--- 2. ANALISIS RASIO FOKUS & REKOMENDASI ISTIRAHAT ---");
        double durasiFokus = bacaPositifDouble(scanner, "Durasi fokus yang sudah dilakukan (menit): ");
        double durasiIstirahat = bacaNonNegatifDouble(scanner, "Durasi istirahat yang diambil (menit): ");

        double totalSesi = durasiFokus + durasiIstirahat;
        double persenFokus = totalSesi > 0 ? (durasiFokus / totalSesi) * 100.0 : 0.0;

        System.out.println("\n=== HASIL ANALISIS FOKUS & JEDA ===");
        System.out.printf("Durasi fokus     : %.2f menit%n", durasiFokus);
        System.out.printf("Durasi istirahat : %.2f menit%n", durasiIstirahat);
        System.out.printf("Persentase fokus : %.2f%%%n", persenFokus);

        if (persenFokus > 85 && durasiFokus >= 90) {
            System.out.println("Status: RAWAN BURNOUT — Rekomendasi: ambil long recharge 20–30 menit (regangkan badan & minum air).");
        } else if (persenFokus >= 65) {
            System.out.println("Status: SEIMBANG & OPTIMAL — Rekomendasi: ambil short break 10 menit sebelum lanjut.");
        } else {
            System.out.println("Status: TERLALU BANYAK JEDA — Rekomendasi: coba sesi fokus singkat 25 menit tanpa distraksi.");
        }

        final double TARGET_HARIAN_MENIT = 240.0;
        double sisaTarget = TARGET_HARIAN_MENIT - durasiFokus;
        if (sisaTarget > 0) {
            System.out.printf("Sisa target fokus harian (target 240 menit): %.2f menit%n", sisaTarget);
        } else {
            System.out.println("Target fokus harian (240 menit) sudah tercapai!");
        }
    }

    // Menu 3: Cek Keseimbangan Self-Care & Tingkat Energi
    private static void menuSelfCareDanEnergi(Scanner scanner) {
        System.out.println("\n--- 3. CEK KESEIMBANGAN SELF-CARE & TINGKAT ENERGI ---");
        System.out.println("5 kebiasaan utama: (1) Tidur cukup, (2) Minum air 2L, (3) Skincare, (4) Makan teratur, (5) Gerak ringan");

        int jumlahKebiasaan = bacaRentangInt(scanner, "Jumlah kebiasaan self-care yang dilakukan (0 - 5): ", 0, 5);
        int energi = bacaRentangInt(scanner, "Tingkat energi saat ini (skala 1 - 5): ", 1, 5);

        double persenSelfCare = (jumlahKebiasaan / 5.0) * 100.0;

        System.out.println("\n=== EVALUASI SELF-CARE & ENERGI ===");
        System.out.printf("Capaian self-care : %.2f%% (%d/5 kebiasaan)%n", persenSelfCare, jumlahKebiasaan);
        System.out.println("Tingkat energi    : " + energi + "/5");

        if (persenSelfCare >= 80 && energi >= 4) {
            System.out.println("Status: GLOWING & READY — Energi dan self-care kamu prima, pas untuk tugas prioritas tinggi.");
        } else if (persenSelfCare >= 60 || energi == 3) {
            System.out.println("Status: COZY & BALANCED — Kerjakan tugas bertahap dengan tempo santai dan tetap jaga jeda.");
        } else {
            System.out.println("Status: RECHARGE MODE — Utamakan istirahat, hidrasi, dan selesaikan hal paling mendesak saja.");
        }

        if (jumlahKebiasaan < 5) {
            int sisa = 5 - jumlahKebiasaan;
            System.out.println("Pengingat lembut: masih ada " + sisa + " kebiasaan self-care yang bisa kamu lengkapi hari ini.");
        }
    }

    // Menu 4: Informasi Program
    private static void tampilkanInformasiProgram() {
        System.out.println("\n--- 4. INFORMASI PROGRAM ---");
        System.out.println("Nama Program : All-in-One Girly Productivity & Self-Care Tracker");
        System.out.println("Bahasa       : Java (Aplikasi Konsol)");
        System.out.println("Fungsi       : Membantu memantau durasi tugas/fokus, rasio fokus & istirahat,");
        System.out.println("               serta keseimbangan self-care dan tingkat energi harian.");
        System.out.println("Catatan      : Data hanya tersimpan selama sesi program berjalan dan tidak memakai perhitungan uang.");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean berjalan = true;

        while (berjalan) {
            System.out.println("\n=========================================================");
            System.out.println("   ALL-IN-ONE GIRLY PRODUCTIVITY & SELF-CARE TRACKER");
            System.out.println("=========================================================");
            System.out.println("1. Catat & Evaluasi Tugas / Sesi Belajar");
            System.out.println("2. Analisis Rasio Fokus & Rekomendasi Istirahat");
            System.out.println("3. Cek Keseimbangan Self-Care & Tingkat Energi");
            System.out.println("4. Informasi Program");
            System.out.println("5. Keluar");
            System.out.println("=========================================================");

            int pilihan = bacaInt(scanner, "Pilih menu (1 - 5): ");

            switch (pilihan) {
                case 1:
                    menuTugasDanFokus(scanner);
                    break;
                case 2:
                    menuRasioFokusIstirahat(scanner);
                    break;
                case 3:
                    menuSelfCareDanEnergi(scanner);
                    break;
                case 4:
                    tampilkanInformasiProgram();
                    break;
                case 5:
                    System.out.println("\nTerima kasih sudah memakai tracker ini. Tetap jaga ritme dan kesehatanmu ya!");
                    berjalan = false;
                    break;
                default:
                    System.out.println("\nPilihan tidak valid! Silakan pilih angka 1 sampai 5.");
                    break;
            }

            if (berjalan) {
                System.out.print("\nTekan Enter untuk kembali ke menu utama...");
                scanner.nextLine();
            }
        }

        scanner.close();
    }
}