package com.iqbal.dopadose

import android.app.AlertDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.iqbal.dopadose.adapter.MisiAdapter
import com.iqbal.dopadose.database.ItemMisi
import com.iqbal.dopadose.database.RiwayatTransaksi
import com.iqbal.dopadose.utils.CoinManager
import com.iqbal.dopadose.viewmodel.DopaViewModel

class HomeFragment : Fragment() {

    private lateinit var dopaViewModel: DopaViewModel
    private lateinit var coinManager: CoinManager
    private lateinit var tvSaldoUtama: TextView
    private lateinit var adapter: MisiAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        coinManager = CoinManager(requireContext())
        dopaViewModel = ViewModelProvider(this).get(DopaViewModel::class.java)

        tvSaldoUtama = view.findViewById(R.id.tv_saldo_utama)
        val btnTambahMisi = view.findViewById<Button>(R.id.btn_tambah_misi)
        val rvMisi = view.findViewById<RecyclerView>(R.id.rv_misi)

        updateSaldoUI()

        adapter = MisiAdapter(
            onKlaimClick = { tampilkanDialogKlaim(it) },
            onEditClick = { tampilkanDialogEditMisi(it) }
        )
        rvMisi.adapter = adapter
        rvMisi.layoutManager = LinearLayoutManager(requireContext())

        dopaViewModel.semuaMisi.observe(viewLifecycleOwner) { listMisi ->
            adapter.setData(listMisi)
        }

        btnTambahMisi.setOnClickListener {
            tampilkanDialogTambah()
        }
    }

    private fun tampilkanDialogKlaim(misi: ItemMisi) {
        val builder = AlertDialog.Builder(requireContext())
        builder.setTitle("Selesaikan Misi")
        builder.setMessage("Apakah kamu sudah menyelesaikan tugas '${misi.namaMisi}'?")

        builder.setPositiveButton("YA, KLAIM KOIN") { dialog, _ ->
            coinManager.tambahKoin(misi.koinReward)
            updateSaldoUI()
            dopaViewModel.deleteMisi(misi)

            val riwayatBaru = RiwayatTransaksi(
                judulTransaksi = "Misi Selesai: ${misi.namaMisi}",
                tipe = "+",
                jumlahKoin = misi.koinReward
            )
            dopaViewModel.insertRiwayat(riwayatBaru)

            Toast.makeText(requireContext(), "Selamat! +${misi.koinReward} Koin didapat!", Toast.LENGTH_SHORT).show()
            dialog.dismiss()
        }

        builder.setNegativeButton("BELUM") { dialog, _ -> dialog.dismiss() }
        builder.show()
    }

    private fun tampilkanDialogTambah() {
        val dialogView = layoutInflater.inflate(R.layout.dialog_tambah_misi, null)
        val etNama = dialogView.findViewById<EditText>(R.id.et_nama_misi)
        val etKoin = dialogView.findViewById<EditText>(R.id.et_koin_misi)

        val builder = AlertDialog.Builder(requireContext())
        builder.setView(dialogView)
        builder.setTitle("Tambah Misi Baru")

        builder.setPositiveButton("SIMPAN") { dialog, _ ->
            val nama = etNama.text.toString().trim()
            val koin = etKoin.text.toString().trim().toIntOrNull()

            if (nama.isNotEmpty() && koin != null) {
                val misiBaru = ItemMisi(namaMisi = nama, koinReward = koin)
                dopaViewModel.insertMisi(misiBaru)
                Toast.makeText(requireContext(), "Misi berhasil ditambahkan!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(requireContext(), "Gagal! Nama dan Koin wajib diisi dengan benar.", Toast.LENGTH_SHORT).show()
            }
            dialog.dismiss()
        }

        builder.setNegativeButton("BATAL") { dialog, _ -> dialog.dismiss() }
        builder.show()
    }

    private fun tampilkanDialogEditMisi(misiLama: ItemMisi) {
        val dialogView = layoutInflater.inflate(R.layout.dialog_tambah_misi, null)
        val etNama = dialogView.findViewById<EditText>(R.id.et_nama_misi)
        val etKoin = dialogView.findViewById<EditText>(R.id.et_koin_misi)

        etNama.setText(misiLama.namaMisi)
        etKoin.setText(misiLama.koinReward.toString())

        val builder = AlertDialog.Builder(requireContext())
        builder.setView(dialogView)
        builder.setTitle("Edit Misi")

        builder.setPositiveButton("UPDATE") { dialog, _ ->
            val namaBaru = etNama.text.toString().trim()
            val koinBaru = etKoin.text.toString().toIntOrNull()

            if (namaBaru.isNotEmpty() && koinBaru != null) {
                val misiDiupdate = misiLama.copy(
                    namaMisi = namaBaru,
                    koinReward = koinBaru
                )
                dopaViewModel.updateMisi(misiDiupdate)
                Toast.makeText(requireContext(), "Misi diperbarui!", Toast.LENGTH_SHORT).show()
            }
            dialog.dismiss()
        }
        builder.setNegativeButton("BATAL") { dialog, _ -> dialog.dismiss() }
        builder.show()
    }

    private fun updateSaldoUI() {
        tvSaldoUtama.text = "Saldo Dopamin: ${coinManager.getSaldo()} \uD83E\uDE99"
    }
}