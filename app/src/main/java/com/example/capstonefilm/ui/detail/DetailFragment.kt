package com.example.capstonefilm.ui.detail

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import com.example.capstonefilm.databinding.FragmentDetailBinding
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel

class DetailFragment : Fragment() {
    private var _binding: FragmentDetailBinding? = null
    private val binding get() = _binding!!
    private val viewModel: DetailViewModel by viewModel()
    private var currentMovieId: Int = 0
    companion object {
        private const val ARG_MOVIE_ID = "movie_id"
        fun newInstance(movieId: Int): DetailFragment {
            return DetailFragment().apply {
                arguments = Bundle().apply { putInt(ARG_MOVIE_ID, movieId) }
            }
        }
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        currentMovieId = arguments?.getInt(ARG_MOVIE_ID, 0) ?: 0
    }
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentDetailBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel.getMovieDetail(currentMovieId)
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.movie.collect { movie ->
                movie?.let {
                    binding.tvTitleDetail.text = it.title
                    binding.tvRatingDetail.text = it.rating.toString()
                    binding.tvOverviewDetail.text = it.overview
                    Glide.with(requireContext()).load("https://image.tmdb.org/t/p/w500${it.posterPath}").into(binding.ivPosterDetail)
                    binding.btnFavorite.text = if (it.isFavorite) "Hapus Favorit" else "Tambah Favorit"
                    binding.btnFavorite.setOnClickListener { _ ->
                        if (it.isFavorite) viewModel.removeFavorite(it) else viewModel.addFavorite(it)
                    }
                }
            }
        }
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
