package com.example.semprotracker

import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.semprotracker.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding
    private lateinit var semproItem: SemproItem

    companion object {
        const val EXTRA_SEMPRO = "extra_sempro"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        semproItem = readSemproFromIntent()
        showDetail(semproItem)

        binding.btnBackTop.setOnClickListener {
            finish()
        }

        binding.btnBagikan.setOnClickListener {
            shareSempro(semproItem)
        }
    }

    @Suppress("DEPRECATION")
    private fun readSemproFromIntent(): SemproItem {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getSerializableExtra(EXTRA_SEMPRO, SemproItem::class.java)
        } else {
            intent.getSerializableExtra(EXTRA_SEMPRO) as? SemproItem
        } ?: SemproItem(
            0,
            "Data tidak ditemukan",
            "-",
            "-",
            "-",
            "-",
            "-",
            "-",
            "-",
            "-",
            "-"
        )
    }

    private fun showDetail(item: SemproItem) {
        binding.txtNamaDetail.text = item.namaMahasiswa
        binding.txtNpmDetail.text = item.npm
        binding.txtJudulDetail.text = item.judulSeminar
        binding.txtWaktuDetail.text = item.waktu
        binding.txtTempatDetail.text = item.tempat
        binding.txtPembimbing1Detail.text = item.pembimbing1
        binding.txtPembimbing2Detail.text = item.pembimbing2
        binding.txtPengujiDetail.text = item.penguji
        binding.txtKeteranganDetail.text = item.keterangan
    }

    private fun shareSempro(item: SemproItem) {
        val shareText = """
            Detail Sempro Tracker
            Nama: ${item.namaMahasiswa}
            NPM: ${item.npm}
            Judul: ${item.judulSeminar}
            Waktu: ${item.waktu}
            Tempat: ${item.tempat}
            Pembimbing 1: ${item.pembimbing1}
            Pembimbing 2: ${item.pembimbing2}
            Penguji: ${item.penguji}
            Keterangan: ${item.keterangan}
        """.trimIndent()

        val shareIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, "Detail Sempro ${item.namaMahasiswa}")
            putExtra(Intent.EXTRA_TEXT, shareText)
        }
        startActivity(Intent.createChooser(shareIntent, "Bagikan detail sempro"))
    }
}
