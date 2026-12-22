
package com.example.petcareapp

import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView

class IndicatorAdapter(
    private val itemCount: Int
) : RecyclerView.Adapter<IndicatorAdapter.IndicatorViewHolder>() {

    var selectedPosition = 0

    class IndicatorViewHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): IndicatorViewHolder {

        val view = View(parent.context)

        val params = RecyclerView.LayoutParams(
            12.dp(parent),
            5.dp(parent)
        )

        params.marginStart = 4.dp(parent)
        params.marginEnd = 4.dp(parent)

        view.layoutParams = params

        return IndicatorViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: IndicatorViewHolder,
        position: Int
    ) {
        val isSelected = position == selectedPosition

        val drawable = GradientDrawable().apply {
            shape = GradientDrawable.RECTANGLE
            cornerRadius = 10.dp(holder.itemView).toFloat()
            setColor(
                if (isSelected) Color.rgb(244, 174, 75)
                else Color.rgb(225, 225, 235)
            )
        }

        holder.itemView.background = drawable

        val params = holder.itemView.layoutParams
        params.width = if (isSelected) 20.dp(holder.itemView) else 12.dp(holder.itemView)
        holder.itemView.layoutParams = params
    }

    override fun getItemCount(): Int = itemCount

    fun updateSelectedPosition(position: Int) {
        selectedPosition = position
        notifyDataSetChanged()
    }

    private fun Int.dp(view: View): Int {
        return (this * view.resources.displayMetrics.density).toInt()
    }
}
