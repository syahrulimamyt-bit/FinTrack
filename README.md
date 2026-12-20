# FinTrack
Aplikasi pencatatan keuangan pribadi berbasis React + Vite + Capacitor.

## Fitur versi awal
- Dashboard saldo, pemasukan, dan pengeluaran bulanan.
- Tambah/hapus transaksi dan kategori.
- Riwayat transaksi dengan pencarian dan filter.
- Ringkasan arus kas bulanan.
- Ekspor laporan CSV.
- Penyimpanan lokal pada perangkat.

## Menjalankan lokal
`npm install` lalu `npm run dev`.

## APK Android
Setiap push perubahan aplikasi ke branch `main` memicu GitHub Actions. Unduh APK dari tab Actions > workflow terbaru > Artifacts > FinTrack-debug-apk.

## Catatan
Versi awal belum membaca notifikasi aplikasi lain secara otomatis. Fitur tersebut memerlukan Notification Listener Android native dan izin khusus yang harus diaktifkan oleh pengguna.
