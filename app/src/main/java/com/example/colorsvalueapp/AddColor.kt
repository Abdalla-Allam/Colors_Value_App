package com.example.colorsvalueapp

import android.content.Context
import android.graphics.Color
import android.graphics.drawable.Drawable
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.SeekBar
import android.widget.TextView
import android.widget.Toast
import android.widget.Toolbar
import androidx.lifecycle.lifecycleScope
import androidx.navigation.findNavController
import androidx.navigation.fragment.findNavController
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlin.concurrent.thread


class AddColor : Fragment() {



    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_add_color, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val toolbar: androidx.appcompat.widget.Toolbar=view.findViewById(R.id.add_color_toolbar)
        toolbar.setNavigationOnClickListener { view-> findNavController().navigateUp() }
        val Rslider: SeekBar=view.findViewById(R.id.R_slider)
        val Gslider: SeekBar=view.findViewById(R.id.G_slider)
        val Bslider: SeekBar=view.findViewById(R.id.B_slider)
        val addcolor_viewcard: TextView=view.findViewById(R.id.addcolor_viewcard)
        val ColorName_input: EditText=view.findViewById(R.id.ColorName_input)
        val addColor: Button=view.findViewById(R.id.addcolor_button)

        fun refreshUI(red:Int,green:Int,blue:Int){


            val color = String.format("#%02X%02X%02X", red, green, blue)

            addcolor_viewcard.text=color
            val cardcolor =Color.parseColor(color)
            val black= Color.parseColor("#000000")
            val white= Color.parseColor("#FFFFFF")
            if(color=="#FFFFFF"){
                addcolor_viewcard.setTextColor(black)
                addcolor_viewcard.setBackgroundColor(cardcolor)
            }
            else {
                addcolor_viewcard.setTextColor(white)
                addcolor_viewcard.setBackgroundColor(cardcolor)
            }
        }


        val seeklistener =object :SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(
                seekBar: SeekBar?,
                progress: Int,
                fromUser: Boolean
            ) {
                val Rprogress:Int =Rslider.progress
                val Gprogress:Int =Gslider.progress
                val Bprogress:Int =Bslider.progress
                refreshUI(Rprogress,Gprogress,Bprogress)



            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {
            }

            override fun onStopTrackingTouch(seekBar: SeekBar?) {
            }
        }

        Rslider.setOnSeekBarChangeListener(seeklistener)
        Gslider.setOnSeekBarChangeListener(seeklistener)
        Bslider.setOnSeekBarChangeListener(seeklistener)

        val colordao= ColorDatabase.getInstance(requireContext()).colorDAO()
        addColor.setOnClickListener {
            if (ColorName_input.text.toString().isEmpty()==false){

            viewLifecycleOwner.lifecycleScope.launch(Dispatchers.IO) {
                    colordao.insert(ColorEntity(name=ColorName_input.text.toString(),hexcode=addcolor_viewcard.text.toString()))

            }
                Toast.makeText(requireContext(), "Color saved successfully", Toast.LENGTH_SHORT).show()

            }
            else
                Toast.makeText(requireContext(), "Enter Color Name", Toast.LENGTH_SHORT).show()

        }





    }
}