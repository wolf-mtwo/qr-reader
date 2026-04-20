package com.example.qrreader

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class QrResultFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private val resultsList = mutableListOf<String>()
    private lateinit var adapter: ResultAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_qr_result, container, false)
        recyclerView = view.findViewById(R.id.resultList)
        recyclerView.layoutManager = LinearLayoutManager(context)
        adapter = ResultAdapter(resultsList)
        recyclerView.adapter = adapter
        return view
    }

    fun addResult(text: String) {
        resultsList.add(text)
        adapter.notifyItemInserted(0)
        recyclerView.scrollToPosition(0)
    }

    private class ResultAdapter(private val results: List<String>) :
        RecyclerView.Adapter<ResultAdapter.ViewHolder>() {

        class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
            val textView: TextView = view.findViewById(R.id.resultItemText)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_qr_result, parent, false)
            return ViewHolder(view)
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            holder.textView.text = results[position]
        }

        override fun getItemCount() = results.size
    }
}
