# Keep untuk modul dynamic feature :favorites.
# Class ini dibuka lewat refleksi dari :app (Class.forName), jadi
# namanya tidak boleh di-rename oleh R8 saat minify aktif.
-keep class com.example.capstonefilm.favorites.ui.FavoriteFragment { *; }
-keep class com.example.capstonefilm.favorites.ui.FavoriteViewModel { *; }
-keep class com.example.capstonefilm.favorites.di.FavoriteModuleKt { *; }
