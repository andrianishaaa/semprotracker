package com.example.semprotracker

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.widget.doOnTextChanged
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.semprotracker.databinding.FragmentFirstBinding

class FirstFragment : Fragment() {

    private var _binding: FragmentFirstBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: SemproAdapter
    private val allSemproList = SemproData.getSemproList()
    private var searchQuery: String = ""

    companion object {
        private const val KEY_SEARCH = "key_search_sempro"
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFirstBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        searchQuery = savedInstanceState?.getString(KEY_SEARCH).orEmpty()

        adapter = SemproAdapter(allSemproList) { item ->
            val intent = Intent(requireContext(), DetailActivity::class.java).apply {
                putExtra(DetailActivity.EXTRA_SEMPRO, item)
            }
            startActivity(intent)
        }

        binding.recyclerSempro.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerSempro.adapter = adapter

        binding.edtSearch.setText(searchQuery)
        filterSempro(searchQuery)

        binding.edtSearch.doOnTextChanged { text, _, _, _ ->
            searchQuery = text.toString()
            filterSempro(searchQuery)
        }

        binding.btnInfoAplikasi.setOnClickListener {
            findNavController().navigate(R.id.action_FirstFragment_to_SecondFragment)
        }
    }

    private fun filterSempro(keyword: String) {
        val filteredList = if (keyword.isBlank()) {
            allSemproList
        } else {
            allSemproList.filter { item ->
                item.namaMahasiswa.contains(keyword, ignoreCase = true) ||
                        item.npm.contains(keyword, ignoreCase = true) ||
                        item.judulSeminar.contains(keyword, ignoreCase = true) ||
                        item.hariTanggal.contains(keyword, ignoreCase = true) ||
                        item.waktu.contains(keyword, ignoreCase = true) ||
                        item.tempat.contains(keyword, ignoreCase = true) ||
                        item.pembimbing1.contains(keyword, ignoreCase = true) ||
                        item.pembimbing2.contains(keyword, ignoreCase = true) ||
                        item.penguji.contains(keyword, ignoreCase = true) ||
                        item.keterangan.contains(keyword, ignoreCase = true)
            }
        }
        adapter.updateData(filteredList)
    }



    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}