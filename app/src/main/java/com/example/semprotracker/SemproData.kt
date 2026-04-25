package com.example.semprotracker

object SemproData {
    fun getSemproList(): MutableList<SemproItem> = mutableListOf(
        SemproItem(
            1,
            "Sultan Rafi Muhannad Siraj",
            "20562020002",
            "Sistem Pengambilan Keputusan Evaluasi Kinerja Dosen Menggunakan Metode AHP (Analytical Hierarchy Process) Berbasis Web",
            "Rabu, 06 Agu 2025",
            "Rabu, 06 Agu 2025, 10.00 WIB",
            "F2",
            "Yudo Bismo Utomo, S.Kom., M.Kom",
            "Ach. Arif Alfin, S.Si., M.MT",
            "Iin Kurniasari, S.Kom., M.Si., M.Kom",
            "Sidang Tugas Akhir"
        ),
        SemproItem(2, "Ahmad Arif Nuhuda", "21562020007", "Rancang Bangun Sistem Pakar Diagnosis dan Pencegahan Stunting Pada Balita Menggunakan Metode Forward Chaining Berbasis Website", "Kamis, 7 Agu 2025", "Kamis, 7 Agu 2025, 10.00 WIB", "F2", "Dr. Riska Nurtantyo Sarbini, S.T., M.T", "Harso Kurniadi, S.Kom., M.Kom", "Dody Pradipta, S.Pd., M.Kom", "Sidang Tugas Akhir"),
        SemproItem(3, "Luthfi Taufiqulhakim", "215620200037", "Implementasi Sistem Informasi Geografis Pemetaan Kampus di Kota Kediri Berbasis Web", "Selasa, 03 Jun 2025", "Selasa, 03 Jun 2025, 13.00 WIB", "F2", "Yudo Bismo Utomo, S.Kom., M.Kom", "Harso Kurniadi, S.Kom., M.Kom", "Halimahtus Mukminna, S.Pd., M.Pd", "Sidang Tugas Akhir"),
        SemproItem(4, "Yovanda Willi Saftana Putra", "20562020050", "Implementasi Naive Bayes Dalam Pemilihan Penjurusan Bidang Minat Program Studi Teknik Komputer", "Kamis, 09 Jan 2025", "Kamis, 09 Jan 2025, 09.00 WIB", "F2", "Yudo Bismo Utomo, S.Kom., M.Kom", "Halimahtus Mukminna, S.Pd., M.Pd", "Moh. Syaiful Anam, S.Kom., M.Kom", "Seminar Proposal"),
        SemproItem(5, "Muhammad Riko Ardiansyah", "20562020063", "Pengembangan Aplikasi Prediksi Harga Motor Bekas Berbasis Regresi Linear Berganda Dengan Mempertimbangkan Faktor Penentu Harga", "Jum'at, 11 Apr 2025", "Jum'at, 11 Apr 2025, 09.00 WIB", "F2", "Yudo Bismo Utomo, S.Kom., M.Kom", "Moh. Syaiful Anam, S.Kom., M.Kom", "Halimahtus Mukminna, S.Pd., M.Pd", "Sidang Tugas Akhir"),
        SemproItem(6, "Senazh Abny Firmansyah", "20562020026", "Analisis Profil Port Knocking dan Port Blocking Pada Implementasi Keamanan Jaringan Berbasis Mikrotik", "Kamis, 12 Sep 2024", "Kamis, 12 Sep 2024, 10.00 WIB", "F2", "Dr. Riska Nurtantyo Sarbini, S.T., M.T", "Harso Kurniadi, S.Kom., M.Kom", "Halimahtus Mukminna, S.Pd., M.Pd", "Sidang Tugas Akhir"),
        SemproItem(7, "Ikhwan Nur Avif", "20562020024", "Rancang Bangun Aplikasi Presensi Fingerprint Berbasis Website", "Jum'at, 13 Sep 2024", "Jum'at, 13 Sep 2024, 13.00 WIB", "F2", "Dr. Riska Nurtantyo Sarbini, S.T., M.T", "Iin Kurniasari, S.Kom., M.Si., M.Kom", "Harso Kurniadi, S.Kom., M.Kom", "Sidang Tugas Akhir"),
        SemproItem(8, "Muhammad Avisena", "19562020026", "Implementasi Kriptografi Advanced Encryption Standard (AES) Dalam Aplikasi Secret Ingredient Berbasis Web", "Jum'at, 13 Sep 2024", "Jum'at, 13 Sep 2024, 09.30 WIB", "F2", "Iin Kurniasari, S.Kom., M.Si., M.Kom", "Harso Kurniadi, S.Kom., M.Kom", "Dr. Riska Nurtantyo Sarbini, S.T., M.T", "Sidang Tugas Akhir"),
        SemproItem(9, "Muhammad Koko Arizal Abdul Aziz", "21562020001", "Pengembangan Sistem Informasi Penempatan Siswa PKL Berbasis Web dengan Rekomendasi Lokasi PKL Menggunakan Metode SAW", "Rabu, 17 Des  2025", "Rabu, 17 Des  2025, 11.00 WIB", "F2", "Yudo Bismo Utomo, S.Kom., M.Kom", "Moh. Syaiful Anam, S.Kom., M.Kom", "Halimahtus Mukminna, S.Pd., M.Pd", "Seminar Proposal"),
        SemproItem(10, "Dewi Faizatin Nazaadah", "20562020053", "Implementasi Sistem Informasi Siswa Berbasis Web di SMK AL Amien dengan Menggunakan Pengamanan Algoritma Kriptografi AES (Advanced Encryption Standard)", "Selasa, 22 Apr 2025", "Selasa, 22 Apr 2025, 09.00 WIB", "F2", "Iin Kurniasari, S.Kom., M.Si., M.Kom", "Ach. Arif Alfin, S.Si., M.MT", "Dr. Riska Nurtantyo Sarbini, S.T., M.T", "Sidang Tugas Akhir"),
        SemproItem(11, "Yovie Ferdianto", "20562020003", "Perancangan Sistem Pakar Diagnosa Penyakit Pada Anak-Anak Menggunakan Forward Chaining", "Jum'at, 16 Agu 2024", "Jum'at, 16 Agu 2024, 09.00 WIB", "F2", "Yudo Bismo Utomo, S.Kom., M.Kom", "Halimahtus Mukminna, S.Pd., M.Pd", "Dody Pradipta, S.Pd., M.Kom", "Sidang Tugas Akhir"),
        SemproItem(12, "Muhammad Ainun Yanuarsyam", "20562020015", "Sistem Pendukung Keputusan Diagnosa Penyakit Infeksi Saluran Pernapasan Akut (ISPA) Menggunakan Metode Certainty Factor", "Jum'at, 16 Agu 2024", "Jum'at, 16 Agu 2024, 10.00 WIB", "F2", "Ach. Arif Alfin, S.Si., M.MT", "Dr. Riska Nurtantyo Sarbini, S.T., M.T", "Halimahtus Mukminna, S.Pd., M.Pd", "Sidang Tugas Akhir"),
        SemproItem(13, "Muhammad Bagus Hermawan", "20562020006", "Rancang Bangun Aplikasi Manajemen Pelanggan pada PT. Trimitra Aditama Koneksindo dengan Menerapkan CRM", "Selasa, 17 Jun 2025", "Selasa, 17 Jun 2025, 19.00 WIB", "F2", "Yudo Bismo Utomo, S.Kom., M.Kom", "Moh. Syaiful Anam, S.Kom., M.Kom", "Dody Pradipta, S.Pd., M.Kom", "Sidang Tugas Akhir"),
        SemproItem(14, "Sheika Safira", "21562020052", "Pengembangan Aplikasi Antrian Pasien Dengan Metode FIFO Berbasis Website di Puskesmas", "Rabu, 26 Feb 2025", "Rabu, 26 Feb 2025, 10.30 WIB", "F2", "Dr. Riska Nurtantyo Sarbini, S.T., M.T", "Halimahtus Mukminna, S.Pd., M.Pd", "Iin Kurniasari, S.Kom., M.Si., M.Kom", "Seminar Proposal"),
        SemproItem(15, "Muhamad Bagus Nuur Rohman", "19562020021", "Rancang Bangun Aplikasi Berbasis Website Untuk Monitoring Tugas Akhir Mahasiswa", "Rabu, 26 Feb 2025", "Rabu, 26 Feb 2025, 10.30 WIB", "Lab.Kom Lt.3", "Yudo Bismo Utomo, S.Kom., M.Kom", "Moh. Syaiful Anam, S.Kom., M.Kom", "Harso Kurniadi, S.Kom., M.Kom", "Seminar Proposal"),
        SemproItem(16, "Fara Camila Widia Rachma", "20562020042", "Penerapan Teknologi QR Code Untuk Sistem Absensi Digital Mahasiswa di Fakultas Teknik UNISKA", "Rabu, 23 Okt 2024", "Rabu, 23 Okt 2024, 14.00 WIB", "F2", "Halimahtus Mukminna, S.Pd., M.Pd", "Dr. Riska Nurtantyo Sarbini, S.T., M.T", "Dody Pradipta, S.Pd., M.Kom", "Seminar Proposal"),
        SemproItem(17, "Ridofas Tri Sandi Fantiantoro", "20562020023", "penerapan Metode Weighted Product Untuk Pemilihan Lembaga Pendidikan Bahasa Inggris", "Rabu, 28 Agu 2024", "Rabu, 28 Agu 2024, 11.00 WIB", "F2", "Yudo Bismo Utomo, S.Kom., M.Kom", "Moh. Syaiful Anam, S.Kom., M.Kom", "Ach. Arif Alfin, S.Si., M.MT", "Sidang Tugas Akhir"),
        SemproItem(18, "Koing Suryo Nugroho", "20562020020", "Implementasi Keamanan Data Rekam Medis Pasien Pada Puskesmas Menggunakan Algoritma Kriptografi Advanced Encryption Standard (AES)", "Rabu, 28 Agu 2024", "Rabu, 28 Agu 2024, 12.00 WIB", "F2", "Yudo Bismo Utomo, S.Kom., M.Kom", "Ach. Arif Alfin, S.Si., M.MT", "Iin Kurniasari, S.Kom., M.Si., M.Kom", "Sidang Tugas Akhir"),
        SemproItem(19, "M. Maylatif Fauzi", "20562020036", "Rancang Bangun Aplikasi Pendukung Keputusan Penentuan Benih dan Obat untuk Tanaman Jagung Berbasis SAW", "Jum'at, 03 Jan 2025", "Jum'at, 03 Jan 2025, 10.00 WIB", "F2", "Dr. Riska Nurtantyo Sarbini, S.T., M.T", "Widyana Rahmatika, S.P., M.P", "Harso Kurniadi, S.Kom., M.Kom", "Seminar Proposal"),
        SemproItem(20, "Nisa Aulia Prameswari", "22562020036", "Analisis Kinerja Keamanan dan Imperceptibility pada Steganografi Citra Digital Menggunakan Hybrid Cryptosystem RSA-LSB", "Rabu, 22 Apr 2026", "Rabu, 22 Apr 2026, 10.00 WIB", "F2", "Ach. Arif Alfin, S.Si., M.MT", "Moh. Syaiful Anam, S.Kom., M.Kom", "Yudo Bismo Utomo, S.Kom., M.Kom", "Seminar Proposal")
    )
}
