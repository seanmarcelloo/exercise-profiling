# Performance Testing

## JMeter
### /add-student request

![Screenshot 2026-04-28 163228.png](Screenshot%202026-04-28%20163228.png)
![Screenshot 2026-04-28 163239.png](Screenshot%202026-04-28%20163239.png)
![Screenshot 2026-04-28 163251.png](Screenshot%202026-04-28%20163251.png)
![Screenshot 2026-04-28 163305.png](Screenshot%202026-04-28%20163305.png)

### /add-student-name request
![img_14.png](img_14.png)
![img_15.png](img_15.png)
![img_16.png](img_16.png)
![img_17.png](img_17.png)

### /highest-gpa request
![img_9.png](img_9.png)
![img_11.png](img_11.png)
![img_12.png](img_12.png)
![img_13.png](img_13.png)

### Via Command Line
![img_3.png](img_3.png)
![img_18.png](img_18.png)
![img_19.png](img_19.png)

# Profiling
## all student
## before
![img_20.png](img_20.png)
![img_21.png](img_21.png)
## after 
![img_36.png](img_36.png)
![img_35.png](img_35.png)


## all student name
### before
![img_29.png](img_29.png)
![img_30.png](img_30.png)
### after
![img_32.png](img_32.png)
![img_31.png](img_31.png)

## highest gpa
### before 
![img_25.png](img_25.png)
![img_26.png](img_26.png)
### after
![img_27.png](img_27.png)
![img_28.png](img_28.png)

# Jmeter After Optimization

## all student
![img_37.png](img_37.png)

Berdasarkan data log JMeter yang saya amati untuk endpoint all-student, perubahan kode yang saya lakukan memberikan hasil yang sangat luar biasa bagi kecepatan aplikasi saya. Jika kita melihat data sebelum optimasi, aplikasi tampak sangat kepayahan melayani permintaan karena waktu responnya sangat lambat, yaitu berada di kisaran rata-rata **10.000 hingga 11.000 milidetik**. Namun, setelah saya memperbaiki struktur kodenya agar tidak lagi melakukan query database berulang-ulang di dalam perulangan, waktu eksekusinya turun secara drastis menjadi hanya sekitar **112 hingga 740 milidetik** saja. Penurunan waktu respon yang mencapai lebih dari 90 persen ini membuktikan bahwa masalah kemacetan performa yang sangat parah sudah berhasil diatasi, sehingga sekarang aplikasi saya sanggup melayani banyak permintaan sekaligus dengan jauh lebih responsif dan stabil.

## all student name
![img_38.png](img_38.png)

Berdasarkan hasil pemantauan log JMeter untuk endpoint all-student-name, terlihat jelas bahwa perubahan kode yang saya lakukan memberikan dampak positif yang sangat besar pada kecepatan aplikasi. Jika kita melihat data sebelum optimasi, waktu yang dibutuhkan untuk menggabungkan ribuan nama mahasiswa cukup lama, yaitu berada di kisaran rata-rata 350 milidetik dengan titik terlambat mencapai 436 milidetik. Namun, setelah saya mengganti cara penggabungan teks tersebut dengan metode yang lebih efisien, waktu eksekusinya terpangkas drastis menjadi rata-rata di bawah 100 milidetik untuk sebagian besar permintaan, bahkan permintaan tercepat sanggup diselesaikan hanya dalam 75 milidetik saja. Penurunan waktu respon yang mencapai lebih dari 70 persen ini membuktikan bahwa masalah pemborosan memori dan CPU saat memproses teks panjang sudah berhasil diatasi, sehingga aplikasi sekarang jauh lebih ringan dan sanggup melayani permintaan dengan sangat cepat.

## highest gpa
![img_39.png](img_39.png)

Berdasarkan hasil pengukuran ulang menggunakan JMeter setelah melakukan optimasi pada kode program, saya menemukan adanya peningkatan performa yang sangat signifikan bagi aplikasi saya. Jika melihat data sebelum optimasi, waktu rata-rata yang dibutuhkan untuk menyelesaikan satu permintaan tertinggi gpa berkisar di angka 90 sampai 100 milidetik, bahkan beberapa permintaan sempat menyentuh angka 166 milidetik saat beban kerja sedang ramai. Namun, setelah saya melakukan refactoring pada logika pencarian mahasiswa tersebut, waktu eksekusinya turun drastis menjadi rata-rata hanya 10 milidetik saja untuk sebagian besar permintaan, yang berarti target peningkatan performa minimal 20 persen yang diminta dalam tutorial ini sudah terlampaui dengan sangat baik. Peningkatan ini membuktikan bahwa strategi untuk memproses data secara lebih efisien di sisi aplikasi benar-benar berhasil mengurangi beban kerja sistem secara keseluruhan.

# Reflection

1. Perbedaan antara pengujian performa dengan JMeter dan profiling dengan IntelliJ Profiler
   Perbedaan utama antara keduanya terletak pada sudut pandang saat melihat kinerja aplikasi. JMeter bekerja dari sisi luar sebagai penguji beban yang mensimulasikan banyak pengguna sekaligus untuk melihat seberapa cepat aplikasi merespon permintaan dalam kondisi stres. Sementara itu, IntelliJ Profiler bekerja dari sisi dalam untuk membedah baris kode dan metode mana yang paling banyak memakan sumber daya CPU atau memori saat aplikasi dijalankan. Jadi, JMeter memberitahu kita bahwa aplikasi terasa lambat bagi pengguna, sedangkan profiler menunjukkan bagian kode spesifik yang menyebabkan kelambatan tersebut.

2. Bagaimana proses profiling membantu mengidentifikasi titik lemah aplikasi
   Proses profiling sangat membantu karena memberikan data visual yang sangat detail seperti grafik api atau flame graph. Dengan melihat grafik tersebut, saya bisa melihat alur pemanggilan metode dari awal sampai akhir dan menemukan metode yang memiliki durasi eksekusi paling lebar. Hal ini memudahkan saya memahami titik lemah aplikasi, misalnya ketika saya menemukan bahwa sebuah perulangan ternyata melakukan pemanggilan database ribuan kali secara tidak efisien.

3. Efektivitas IntelliJ Profiler dalam menganalisis bottleneck
   Saya rasa IntelliJ Profiler sangat efektif karena terintegrasi langsung dengan lingkungan pengembangan tempat saya menulis kode. Fitur seperti Method List yang menampilkan total waktu eksekusi dan penggunaan CPU secara spesifik memungkinkan saya untuk mengurutkan metode mana yang paling boros. Dengan informasi ini, saya tidak perlu menebak-nebak bagian mana yang bermasalah, melainkan bisa langsung fokus melakukan perbaikan pada titik yang tepat.

4. Tantangan utama saat pengujian performa dan cara mengatasinya
   Tantangan utama yang saya hadapi adalah hasil pengukuran yang seringkali tidak stabil karena pengaruh perangkat keras atau kondisi sistem operasi saat pengujian berlangsung. Kadang hasil pengujian pertama terasa lambat karena proses kompilasi awal dari JIT pada JVM belum optimal. Cara saya mengatasinya adalah dengan melakukan pemanasan aplikasi terlebih dahulu dengan memanggil endpoint beberapa kali, kemudian melakukan pengukuran berulang kali untuk mengambil nilai rata-rata yang lebih akurat.

5. Manfaat utama menggunakan IntelliJ Profiler
   Manfaat utama yang saya rasakan adalah kemampuan untuk melihat perbedaan performa secara langsung antara sebelum dan sesudah optimasi dilakukan. Profiler ini memberikan wawasan mendalam tentang perilaku internal aplikasi yang tidak bisa dilihat hanya dengan menjalankan kode biasa. Selain itu, karena tampilannya sangat visual, saya jadi lebih mudah menjelaskan mengenai lokasi kemacetan atau bottleneck dalam sistem yang saya buat.

6. Menangani situasi hasil profiling yang tidak konsisten dengan JMeter
   Jika hasil keduanya tidak konsisten, saya akan melakukan analisis ulang terhadap skenario pengujian yang dilakukan. Bisa jadi JMeter menunjukkan hasil lambat karena masalah jaringan atau koneksi, sementara profiler menunjukkan kode baik-baik saja. Saya akan memastikan bahwa beban yang diberikan JMeter memang cukup untuk memicu beban kerja yang signifikan di sisi server sehingga profiler bisa menangkap aktivitas tersebut dengan lebih jelas.

7. Strategi optimasi dan menjaga fungsionalitas aplikasi
   Strategi yang saya terapkan adalah melakukan refactoring pada bagian yang terbukti memakan banyak CPU, seperti mengganti penggabungan string manual dengan alat yang lebih efisien atau mengurangi jumlah query ke database. Untuk memastikan fungsionalitas tetap terjaga, saya selalu melakukan pengetesan manual melalui browser atau postman setelah mengubah kode untuk memastikan data yang muncul masih sama seperti sebelumnya. Pengujian ulang dengan JMeter juga sangat penting dilakukan agar optimasi performa tidak merusak logika bisnis aplikasi.