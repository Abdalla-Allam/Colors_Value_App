package com.example.colorsvalueapp

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.lifecycle.lifecycleScope
import androidx.navigation.findNavController
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext


class HomePage : Fragment() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_home_page, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val button: FloatingActionButton = view.findViewById(R.id.addbutton)
        button.setOnClickListener { view -> findNavController().navigate(R.id.action_homePage_to_addColor) }
        val colordao = ColorDatabase.getInstance(requireContext()).colorDAO()

        val rv: RecyclerView = view.findViewById(R.id.rv)
        rv.layoutManager = LinearLayoutManager(requireContext())
        viewLifecycleOwner.lifecycleScope.launch(Dispatchers.IO) {
            val color = colordao.getAll()
            withContext(Dispatchers.Main) {
                rv.adapter = ColorAdapter(color, { clickedcolor->
                    val bundle = Bundle().apply {
                        putInt("colorId", clickedcolor.id) // Put the ID in the envelope
                    }
                    findNavController().navigate(R.id.action_homePage_to_viewColor, bundle)
                })
            }
        }
    }
}



