package com.iqbal.dopadose

import android.app.AlertDialog
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.iqbal.dopadose.adapter.RewardAdapter
import com.iqbal.dopadose.database.ItemReward
import com.iqbal.dopadose.database.RiwayatTransaksi
import com.iqbal.dopadose.utils.CoinManager
import com.iqbal.dopadose.viewmodel.DopaViewModel

class FormFragment : Fragment() {

    private lateinit var dopaViewModel: DopaViewModel
    private lateinit var coinManager: CoinManager
    private lateinit var adapter: RewardAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_form, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        coinManager = CoinManager(requireContext())
        dopaViewModel = ViewModelProvider(this).get(DopaViewModel::class.java)

        val rvReward = view.findViewById<RecyclerView>(R.id.rv_reward)
        adapter = RewardAdapter(
            onTukarClick = { tampilkanDialogTukar(it) },
            onEditClick = { tampilkanDialogEditReward(it) }
        )
        rvReward.adapter = adapter
        rvReward.layoutManager = LinearLayoutManager(requireContext())

        dopaViewModel.semuaItem.observe(viewLifecycleOwner) { daftarReward ->
            adapter.setData(daftarReward)
        }

        val btnTambah = view.findViewById<Button>(R.id.btn_tambah_reward)
        btnTambah.setOnClickListener {
            tampilkanDialogTambah()
        }

        val etSearch = view.findViewById<EditText>(R.id.et_search_reward)
        etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val query = s.toString()
                dopaViewModel.searchItem(query).observe(viewLifecycleOwner) { hasilPencarian ->
                    adapter.setData(hasilPencarian)
                }
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun tampilkanDialogTukar(item: ItemReward) {
        val builder = AlertDialog.Builder(requireContext())
        builder.setTitle("Tukarkan Reward")
        builder.setMessage("Tukar ${item.hargaKoin} koin untuk '${item.namaBarang}'?")

        builder.setPositiveButton("YA, TUKAR") { dialog, _ ->
            val saldoSaatIni = coinManager.getSaldo()

            if (saldoSaatIni >= item.hargaKoin) {
                coinManager.kurangiKoin(item.hargaKoin)
                dopaViewModel.deleteItem(item)

                val riwayatBaru = RiwayatTransaksi(
                    judulTransaksi = "Tukar Reward: ${item.namaBarang}",
                    tipe = "-",
                    jumlahKoin = item.hargaKoin
                )
                dopaViewModel.insertRiwayat(riwayatBaru)

                Toast.makeText(requireContext(), "Berhasil klaim! Sisa saldo: ${coinManager.getSaldo()} \uD83E\uDE99", Toast.LENGTH_SHORT).show()
            } else {
                val kurangnya = item.hargaKoin - saldoSaatIni
                Toast.makeText(requireContext(), "Koin kurang $kurangnya lagi. Semangat nugas!", Toast.LENGTH_LONG).show()
            }
            dialog.dismiss()
        }

        builder.setNegativeButton("BATAL") { dialog, _ -> dialog.dismiss() }
        builder.show()
    }

    private fun tampilkanDialogTambah() {
        val dialogView = layoutInflater.inflate(R.layout.dialog_tambah_reward, null)
        val etNama = dialogView.findViewById<EditText>(R.id.et_nama_reward)
        val etHarga = dialogView.findViewById<EditText>(R.id.et_harga_reward)

        val builder = AlertDialog.Builder(requireContext())
        builder.setView(dialogView)
        builder.setTitle("Tambah Reward Impian")

        builder.setPositiveButton("SIMPAN") { dialog, _ ->
            val nama = etNama.text.toString().trim()
            val hargaStr = etHarga.text.toString().trim()
            val harga = hargaStr.toIntOrNull()

            if (nama.isNotEmpty() && harga != null) {
                val itemBaru = ItemReward(
                    namaBarang = nama,
                    hargaKoin = harga,
                    sudahTercapai = false
                )
                dopaViewModel.insertItem(itemBaru)
                Toast.makeText(requireContext(), "Reward '$nama' berhasil ditambahkan!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(requireContext(), "Gagal! Nama dan Harga (Angka) wajib diisi dengan benar.", Toast.LENGTH_SHORT).show()
            }
            dialog.dismiss()
        }

        builder.setNegativeButton("BATAL") { dialog, _ -> dialog.dismiss() }
        builder.show()
    }

    private fun tampilkanDialogEditReward(itemLama: ItemReward) {
        val dialogView = layoutInflater.inflate(R.layout.dialog_tambah_reward, null)
        val etNama = dialogView.findViewById<EditText>(R.id.et_nama_reward)
        val etHarga = dialogView.findViewById<EditText>(R.id.et_harga_reward)

        etNama.setText(itemLama.namaBarang)
        etHarga.setText(itemLama.hargaKoin.toString())

        val builder = AlertDialog.Builder(requireContext())
        builder.setView(dialogView)
        builder.setTitle("Edit Reward Impian")

        builder.setPositiveButton("UPDATE") { dialog, _ ->
            val namaBaru = etNama.text.toString().trim()
            val hargaBaru = etHarga.text.toString().toIntOrNull()

            if (namaBaru.isNotEmpty() && hargaBaru != null) {
                val itemDiupdate = itemLama.copy(
                    namaBarang = namaBaru,
                    hargaKoin = hargaBaru
                )
                dopaViewModel.updateItem(itemDiupdate)
                Toast.makeText(requireContext(), "Reward diperbarui!", Toast.LENGTH_SHORT).show()
            }
            dialog.dismiss()
        }
        builder.setNegativeButton("BATAL") { dialog, _ -> dialog.dismiss() }
        builder.show()
    }
}