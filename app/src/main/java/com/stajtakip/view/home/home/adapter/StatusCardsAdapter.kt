package com.stajtakip.view.home.home.adapter
import android.content.Context
import android.content.res.ColorStateList
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.card.MaterialCardView
import com.google.android.material.progressindicator.CircularProgressIndicator
import com.stajtakip.R

class StatusCardsAdapter (private val context: Context, private val statusList: List<StatusCard>) :
    RecyclerView.Adapter<StatusCardsAdapter.CardViewHolder>() {
    class CardViewHolder(itemView : View) : RecyclerView.ViewHolder (itemView){
        val statusDesc = itemView.findViewById<TextView>(R.id.tvStatusDesc)
        val statusCount = itemView.findViewById<TextView>(R.id.tvStatusCount)
        val statusProgress = itemView.findViewById<CircularProgressIndicator>(R.id.statusProgressCircle)
        val statusCard = itemView.findViewById<CardView>(R.id.statusCard)
        val statusIcon = itemView.findViewById<ImageView>(R.id.statusCardIcon)

    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CardViewHolder {
        val view  = LayoutInflater.from(parent.context).inflate(R.layout.status_card,parent,false)
        return CardViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: CardViewHolder,
        position: Int
    ) {
        val statusCard = statusList[position]
        holder.statusProgress.isIndeterminate = true
        setCardsUi(statusCard,holder)



    }

    override fun getItemCount(): Int {
        return statusList.size
    }

    private fun setCardsUi(statusCard: StatusCard, holder: CardViewHolder) {
        holder.statusDesc.text = statusCard.desc
        holder.statusCount.text = statusCard.count.toString()
        holder.statusIcon.setImageResource(statusCard.icon)

        val indicatorColor = ContextCompat.getColor(context, statusCard.indicatorColor)

        holder.statusProgress.setIndicatorColor(indicatorColor)
        holder.statusProgress.max = statusCard.count.toInt()
        holder.statusProgress.setProgressCompat(statusCard.progress.toInt(),true)

    }

}