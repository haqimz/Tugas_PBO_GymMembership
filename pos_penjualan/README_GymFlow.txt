GYMFLOW - MODUL 4 POS & PRODUK SUPLEMEN (Haqi Muhammad Zaidan)

Project web NetBeans berbasis JSP/Servlet dengan alur MVC, mengikuti dokumen Modul 4. SkeletonJurnal15 hanya referensi struktur proyek.

FITUR
- F10 katalog Supplement dan Merchandise, atribut khusus produk, update stok.
- F11 POS multi-item, kalkulasi harga setelah diskon, cek stok, proses pembayaran, stok berkurang saat transaksi diproses.
- F12 calculateDiscount berbeda per subclass dan ringkasan penjualan dengan filter rentang tanggal.
- Data produk ArrayList di ServletContext attribute products; SaleRepository ArrayList di ServletContext attribute saleRepository.
- SaleTransaction items memakai List<Product>; staff memakai objek Staff.

ASUMSI
- Dokumen belum menentukan persentase diskon. Implementasi demo memakai Supplement 10% dan Merchandise 5%; silakan ubah calculateDiscount() setelah kesepakatan kelompok.
- checkBPOM() dan checkSizeAvailability() dibuat sebagai method dasar/demo karena belum ada aturan validasi detail pada dokumen.
- Untuk pengujian mandiri disertakan integration/Staff.java sebagai STUB. Hapus stub dan sesuaikan import/akses getter saat integrasi dengan class Staff Modul 1 (Almira). PosServlet mengambil objek dari session attribute loggedInUser jika tersedia; fallback Staff demo hanya untuk tes standalone.
- Listener ini sementara menginisialisasi repository dan contoh data. Saat merge, pindahkan baris setAttribute saleRepository ke AppContextListener bersama milik Almira, jangan memiliki dua listener duplikat.
- Modul tidak mengimplementasikan login, membership, booking, atau verifikasi staff.
- Data disimpan dalam memori; restart aplikasi akan mengembalikan data awal dan menghapus transaksi.

CARA BUKA
1. Extract ZIP. NetBeans > File > Open Project, pilih folder SkeletonJurnal14.
2. Gunakan JDK 8+ dan Apache Tomcat 9 (javax.servlet).
3. Run project; buka URL aplikasi. Tidak perlu MySQL/database. Bootstrap memakai CDN, perlu internet untuk styling.

STRUKTUR PENTING
models: Sellable, Product abstract, Supplement, Merchandise, SaleTransaction
repository: SaleRepository
servlet: ProductServlet (/products), PosServlet (/pos), SalesSummaryServlet (/sales/summary)
listener: AppContextListener (temporary standalone setup)
WEB-INF/views: JSP product/list, pos/cart, sales/summary
