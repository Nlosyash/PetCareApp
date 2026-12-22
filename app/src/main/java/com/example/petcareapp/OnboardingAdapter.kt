
package com.example.petcareapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

data class OnboardingPage(
    val title: String,
    val description: String,
    val illustration: String,
    val imageResId: Int = 0
)

class OnboardingAdapter(
    private val pages: List<OnboardingPage>
) : RecyclerView.Adapter<OnboardingAdapter.OnboardingViewHolder>() {

    class OnboardingViewHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView) {

        val title: TextView =
            itemView.findViewById(R.id.tvPageTitle)

        val description: TextView =
            itemView.findViewById(R.id.tvPageDescription)

        val illustration: TextView =
            itemView.findViewById(R.id.tvIllustrationPlaceholder)

        val image: ImageView =
            itemView.findViewById(R.id.ivPageIllustration)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): OnboardingViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_onboarding, parent, false)

        return OnboardingViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: OnboardingViewHolder,
        position: Int
    ) {
        val page = pages[position]

        holder.title.text = page.title
        holder.description.text = page.description

        if (page.imageResId != 0) {
            holder.image.setImageResource(page.imageResId)
            holder.image.visibility = View.VISIBLE
            holder.illustration.visibility = View.GONE
        } else {
            holder.image.visibility = View.GONE
            holder.illustration.visibility = View.VISIBLE
            holder.illustration.text = page.illustration
        }
    }

    override fun getItemCount(): Int = pages.size
}
