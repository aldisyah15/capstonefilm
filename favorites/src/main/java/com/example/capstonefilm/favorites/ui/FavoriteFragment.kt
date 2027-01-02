package com.example.capstonefilm.favorites.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.capstonefilm.favorites.databinding.FragmentFavoriteBinding
import com.example.capstonefilm.favorites.di.favoriteModule
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel
import org.koin.core.context.loadKoinModules

class FavoriteFragment : Fragment() {

    private var _binding: FragmentFavoriteBinding? = null
    private val binding get() = _binding!!

    private val viewModel: FavoriteViewModel by viewModel()
    private lateinit var adapter: FavoriteAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Modul Koin milik fitur ini dimuat dari dalam modul itu sendiri,
        // jadi :app tidak perlu mengenal FavoriteViewModel.
        // Dibungkus try-catch: membuka Favorit kedua kali akan memuat
        // modul yang sama lagi, dan itu tidak boleh crash.
        try {
            loadKoinModules(favoriteModule)
        } catch (e: Exception) {
            // Modul sudah dimuat sebelumnya, lanjut saja.
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFavoriteBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = FavoriteAdapter(
            onRemoveClick = { movie -> viewModel.removeFavorite(movie) },
            onItemClick = { movie -> openDetail(movie.id) }
        )
        binding.rvFavorites.layoutManager = LinearLayoutManager(requireContext())
        binding.rvFavorites.adapter = adapter

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.favorites.collect { list ->
                adapter.submitList(list)
            }
        }
    }

    // :favorites tidak boleh mengimpor DetailFragment dari :app secara
    // langsung (arah dependensi terbalik). Detail dibuka lewat refleksi:
    // DetailFragment.newInstance(movieId) lalu replace + addToBackStack,
    // supaya back dari detail kembali ke daftar favorit.
    private fun openDetail(movieId: Int) {
        try {
            val clazz = Class.forName(
                "com.example.capstonefilm.ui.detail.DetailFragment"
            )
            val newInstance = clazz.getMethod("newInstance", Int::class.javaPrimitiveType)
            val fragment = newInstance.invoke(null, movieId) as Fragment
            parentFragmentManager.beginTransaction()
                .replace(
                    (requireView().parent as ViewGroup).id,
                    fragment
                )
                .addToBackStack(null)
                .commit()
        } catch (e: Exception) {
            Toast.makeText(
                requireContext(),
                "Tidak bisa membuka detail: ${e.message}",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
