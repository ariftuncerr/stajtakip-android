package com.stajtakip.view.home.home.adapter

import android.content.Context
import android.content.res.ColorStateList
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.collection.longFloatMapOf
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.progressindicator.LinearProgressIndicator
import com.stajtakip.R
import java.time.LocalDateTime
import java.util.Calendar

class UpcomingAdapter (val context: Context, val upcomingList: List<UpcomingCard>) : RecyclerView.Adapter<UpcomingAdapter.UpcomingCardHolder> () {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): UpcomingCardHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.upcoming_applications_card,parent,false)
        return UpcomingCardHolder(view)
    }

    override fun onBindViewHolder(
        holder: UpcomingCardHolder,
        position: Int
    ) {
        val upComingCard = upcomingList[position]
        setCardsUi(upComingCard,holder)

        holder.upcomingCard.setOnClickListener {
            TODO() // go to application detail page
        }

    }

    override fun getItemCount(): Int {
        return upcomingList.size

    }

    class UpcomingCardHolder (itemView: View) : RecyclerView.ViewHolder(itemView) {
        val upcomingCard = itemView.findViewById<CardView>(R.id.upcomingCard)
        val applicationTitle = itemView.findViewById<TextView>(R.id.applicationTitle) // companyName - applicationTitle
        val dateRange = itemView.findViewById<TextView>(R.id.tvDateRange) // startDate + EndDate 22 Eylül - 22 Aralık

        val remainingTime = itemView.findViewById<TextView>(R.id.tvRemainingTime) // remaining days to end date
        val currentStage = itemView.findViewById<TextView>(R.id.tvCurrentStage) // currentStageName
        val currentStageNumber = itemView.findViewById<TextView>(R.id.tvCurrentStageNumber) // currentStage / totalStage
        val progressStage = itemView.findViewById<LinearProgressIndicator>(R.id.progressStage) // currentStage / totalStage progress

        val currentStatue = itemView.findViewById<TextView>(R.id.tvCurrentStatue) // currentStageName + textcolor + bgcolor
    }


    private fun setCardsUi(upComingCard: UpcomingCard, holder: UpcomingCardHolder) {
        holder.applicationTitle.text = "${upComingCard.companyName} - ${upComingCard.applicationTitle}"
        holder.dateRange.text = "${upComingCard.startDate.day} ${upComingCard.startDate.month.monthName} - ${upComingCard.endDate.day} ${upComingCard.endDate.month.monthName}"
        holder.currentStage.text ="Aşama: ${upComingCard.currentStageName}"
        holder.currentStageNumber.text = "${upComingCard.currentStage} / ${upComingCard.totalStage}"
        holder.progressStage.max = upComingCard.totalStage.toInt()
        holder.progressStage.setProgressCompat(upComingCard.currentStage.toInt(),true)

        if(upComingCard.currentStage == 1 ) {
            holder.currentStageNumber.setTextColor(context.getColor(R.color.statusPendingBg))
            holder.currentStage.setTextColor(context.getColor(R.color.statusPendingBg))
            holder.progressStage.setIndicatorColor(context.getColor(R.color.statusPendingBg))
        }
        else if (upComingCard.currentStage == upComingCard.totalStage){
            holder.currentStageNumber.setTextColor(context.getColor(R.color.statusApprovedBg))
            holder.currentStage.setTextColor(context.getColor(R.color.statusApprovedBg))
            holder.progressStage.setIndicatorColor(context.getColor(R.color.statusApprovedBg))


        }
        else {
            holder.currentStageNumber.setTextColor(context.getColor(R.color.statusInProgressBg))
            holder.currentStage.setTextColor(context.getColor(R.color.statusInProgressBg))
            holder.progressStage.setIndicatorColor(context.getColor(R.color.statusInProgressBg))


        }

        // set current statue
        val(statueText, statueBgColor, statueTextColor) = when(upComingCard.currentStage){
            1 -> Triple("Beklemede", context.getColor(R.color.statusPendingBg), context.getColor(R.color.statusPending))
            upComingCard.totalStage -> Triple("Sonuç", context.getColor(R.color.statusApproved), context.getColor(R.color.statusApproved))
            else -> Triple("Devam Ediyor", context.getColor(R.color.statusInProgressBg), context.getColor(R.color.statusInProgress))
        }
        holder.currentStatue.text = statueText
        holder.currentStatue.backgroundTintList = ColorStateList.valueOf(statueBgColor)
        holder.currentStatue.setTextColor(statueTextColor)

        val remainingTime = System.currentTimeMillis()
        holder.remainingTime.text = "Son: ${remainingTime(endDate = upComingCard.endDate)}"

    }

    private fun remainingTime(endDate: Date) : String {

        val oldDate = Calendar.getInstance().apply {
            set(endDate.year, endDate.month.id, endDate.day)
        }
        val now = Calendar.getInstance() // şu an
        val dayDiff = now.get(Calendar.DAY_OF_YEAR) - oldDate.get(Calendar.DAY_OF_YEAR)
        val yearDiff = now.get(Calendar.YEAR) - oldDate.get(Calendar.YEAR)
        val monthDiff = now.get(Calendar.MONTH) - oldDate.get(Calendar.MONTH)

        return if(monthDiff > 0 ) "$monthDiff Ay $dayDiff gün kaldı" else "$dayDiff gün kaldı"
    }

}