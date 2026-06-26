package com.iqbal.dopadose

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.iqbal.dopadose.adapter.RiwayatAdapter
import com.iqbal.dopadose.viewmodel.DopaViewModel

class HistoryFragment : Fragment() {

    private lateinit var dopaViewModel: DopaViewModel
    private lateinit var adapter: RiwayatAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_history, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        dopaViewModel = ViewModelProvider(this).get(DopaViewModel::class.java)

        val rvHistory = view.findViewById<RecyclerView>(R.id.rv_history)
        adapter = RiwayatAdapter()
        rvHistory.adapter = adapter
        rvHistory.layoutManager = LinearLayoutManager(requireContext())

        dopaViewModel.semuaRiwayat.observe(viewLifecycleOwner) { riwayatList ->
            adapter.setData(riwayatList)
        }
    }
}