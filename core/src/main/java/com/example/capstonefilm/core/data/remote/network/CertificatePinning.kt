package com.example.capstonefilm.core.data.remote.network

import okhttp3.CertificatePinner

/**
 * Certificate pinning untuk api.themoviedb.org.
 *
 * Pin diambil dari Qualys SSL Labs untuk api.themoviedb.org
 * (leaf *.themoviedb.org, berlaku 19 Okt 2026 - 4 Mei 2027).
 * Tiga pin dipasang sekaligus supaya rotasi sertifikat leaf
 * (Amazon menerbitkan ulang tiap beberapa bulan) tidak memutus
 * aplikasi, selama penerbitnya tetap Amazon RSA 2048 M04 / root
 * Amazon Root CA 1:
 *  - leaf: *.themoviedb.org
 *  - intermediate: Amazon RSA 2048 M04 (berlaku s.d. 2030)
 *  - root: Amazon Root CA 1
 * Dipakai di CoreModule.kt (networkModule) lewat OkHttpClient.
 */
object CertificatePinning {
    const val HOSTNAME = "api.themoviedb.org"

    val certificatePinner: CertificatePinner = CertificatePinner.Builder()
        .add(HOSTNAME, "sha256/yjQVflXE/i5fcT0VLt6FjNtlSCyBtcbVe0efe9pj9js=")
        .add(HOSTNAME, "sha256/G9LNNAql897egYsabashkzUCTEJkWBzgoEtk8X/678c=")
        .add(HOSTNAME, "sha256/++MBgDH5WGvL9Bcn5Be30cRcL0f5O+NyoXuWtQdX1aI=")
        .build()
}
