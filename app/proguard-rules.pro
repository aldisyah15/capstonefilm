# ProGuard / R8 rules — CapstoneFilm
# Obfuscation aktif lewat isMinifyEnabled = true di app/build.gradle.kts
# (buildTypes > release). File ini hanya berisi keep yang wajib ada.

# --- Gson: simpan field yang dipetakan dari JSON TMDB ---
-keepattributes Signature, *Annotation*
-keepclassmembers class * {
    @com.google.gson.annotations.SerializedName <fields>;
}
-keep class com.example.capstonefilm.core.data.remote.response.** { *; }
-keep class com.example.capstonefilm.core.domain.model.** { *; }

# --- Room: entity dan database ---
-keep class com.example.capstonefilm.core.data.local.entity.** { *; }
-keep class * extends androidx.room.RoomDatabase
-keep @androidx.room.Entity class *

# --- Retrofit: interface API ---
-keep class com.example.capstonefilm.core.data.remote.network.ApiService { *; }
-keepattributes Exceptions

# --- Refleksi (WAJIB): dua class ini dibuka lewat Class.forName() ---
# MainActivity membuka FavoriteFragment, FavoriteFragment membuka
# DetailFragment. Kalau di-rename R8, Class.forName() akan gagal.
-keep class com.example.capstonefilm.favorites.ui.FavoriteFragment { *; }
-keep class com.example.capstonefilm.ui.detail.DetailFragment { *; }
-keepclassmembers class com.example.capstonefilm.ui.detail.DetailFragment$Companion { *; }

# --- SQLCipher (enkripsi database) ---
-keep class net.sqlcipher.** { *; }
-keep class net.sqlcipher.database.** { *; }
-dontwarn net.sqlcipher.**

# --- Glide ---
-keep public class * implements com.bumptech.glide.module.GlideModule
-keep class * extends com.bumptech.glide.module.AppGlideModule { *; }
-keep public enum com.bumptech.glide.load.ImageHeaderParser$** {
    **[] $VALUES;
    public *;
}

# --- OkHttp / Retrofit ---
-dontwarn okhttp3.**
-dontwarn okio.**
-dontwarn javax.annotation.**
-dontwarn retrofit2.**
