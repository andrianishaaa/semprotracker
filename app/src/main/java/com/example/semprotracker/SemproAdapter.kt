package com.example.semprotracker

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.semprotracker.databinding.ItemSemproBinding

class SemproAdapter(
    private var semproList: List<SemproItem>,
    private val onItemClick: (SemproItem) -> Unit
) : RecyclerView.Adapter<SemproAdapter.SemproViewHolder>() {

    inner class SemproViewHolder(private val binding: ItemSemproBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: SemproItem) {
            binding.txtNama.text = item.namaMahasiswa
            binding.txtNpm.text = item.npm
            binding.txtJudul.text = item.judulSeminar
            binding.txtTanggal.text = item.hariTanggal
            binding.txtStatus.text = item.keterangan
            binding.txtWaktu.text = formatJam(item.waktu)
            binding.txtTempat.text = "Ruang ${item.tempat}"

            binding.root.setOnClickListener {
                onItemClick(item)
            }
        }
    }

    private fun formatJam(waktu: String): String {
        return waktu.substringAfterLast(",").trim().ifBlank { waktu }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SemproViewHolder {
        val binding = ItemSemproBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return SemproViewHolder(binding)
    }

    override fun onBindViewHolder(holder: SemproViewHolder, position: Int) {
        holder.bind(semproList[position])
    }

    override fun getItemCount(): Int = semproList.size

    fun updateData(newList: List<SemproItem>) {
        semproList = newList
        notifyDataSetChanged()
    }
}
