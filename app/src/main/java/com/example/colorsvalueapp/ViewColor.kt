package com.example.colorsvalueapp

import android.graphics.Color
import android.os.Bundle
import android.text.Layout
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.core.view.MenuHost
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.room.Delete
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext


class ViewColor : Fragment() {
    private lateinit var  colorDao: ColorDAO
    private lateinit var currentcolor: ColorEntity
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_view_color, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setHasOptionsMenu(true)
        val toolbar: androidx.appcompat.widget.Toolbar = view.findViewById(R.id.view_color_toolbar)
        (requireActivity() as androidx.appcompat.app.AppCompatActivity).setSupportActionBar(toolbar)
        toolbar.setNavigationOnClickListener { view -> findNavController().navigateUp() }
        val view_color_viewname = view.findViewById<TextView>(R.id.view_color_viewname)
        val view_color_hexcode = view.findViewById<TextView>(R.id.view_color_hexcode)
        val view_color_viewcard = view.findViewById<View>(R.id.view_color_viewcard)
        colorDao = ColorDatabase.getInstance(requireContext()).colorDAO()
        val receivedId = arguments?.getInt("colorId") ?: -1


        if (receivedId != -1) {
            viewLifecycleOwner.lifecycleScope.launch(Dispatchers.IO) {
                val color = colorDao.getColorById(receivedId)
                withContext(Dispatchers.Main) {
                    currentcolor=color
                    view_color_viewname.text = color.name
                    view_color_hexcode.text = color.hexcode
                    view_color_viewcard.setBackgroundColor(Color.parseColor(color.hexcode))

                }
            }
        }
    }
    override fun onCreateOptionsMenu(menu: Menu, inflater: MenuInflater) {
        // Inflate the menu resource into the existing menu
        inflater.inflate(R.menu.view_color_menu, menu)
        super.onCreateOptionsMenu(menu, inflater)
    }
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.delete -> {
                viewLifecycleOwner.lifecycleScope.launch(Dispatchers.IO) {
                    colorDao.delete(currentcolor)
                    withContext(Dispatchers.Main){
                        findNavController().navigateUp()
                        Toast.makeText(requireContext(), "Deleted Successfully", Toast.LENGTH_SHORT).show()
                    }
                }
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

 }




