package com.example.colorsvalueapp

import android.R.attr.onClick
import android.content.DialogInterface
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.animation.AnimatableView
import org.w3c.dom.Text

class ColorAdapter(
    val colorList: List<ColorEntity>,
    private val listener: (ColorEntity) -> Unit
): RecyclerView.Adapter<ColorAdapter.ColorViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ColorAdapter.ColorViewHolder {
        val layout = LayoutInflater.from(parent.context).inflate( R.layout.item_layout,parent, false)
        return ColorViewHolder(layout)

    }

    override fun onBindViewHolder(holder: ColorAdapter.ColorViewHolder, position: Int) {
        val currentitem=colorList[position]
        holder.rv_textView_name.text=currentitem.name
        val hex = colorList[position].hexcode

        if (!hex.isNullOrBlank() && hex.startsWith("#")) {
            // It's safe to parse!
            holder.rv_textView_hexcode.text=currentitem.hexcode
            holder.container.setBackgroundColor(Color.parseColor(currentitem.hexcode))
        } else {
            holder.container.setBackgroundColor(Color.LTGRAY)
        }
        holder.itemView.setOnClickListener{ listener(currentitem)}


    }

    override fun getItemCount(): Int {
        return colorList.size
    }
    class ColorViewHolder(itemview: View): RecyclerView.ViewHolder(itemview){
        val textviewName: TextView=itemview.findViewById(R.id.rv_textView_name)
        val textViewHex: TextView=itemView.findViewById(R.id.rv_textView_hexcode)
        var rv_textView_name =itemview.findViewById<TextView>(R.id.rv_textView_name)
        var rv_textView_hexcode =itemview.findViewById<TextView>(R.id.rv_textView_hexcode)
        var container: View=itemview.findViewById(R.id.container)



    }
}