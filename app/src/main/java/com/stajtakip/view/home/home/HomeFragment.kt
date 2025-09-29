package com.stajtakip.view.home.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.stajtakip.R
import com.stajtakip.databinding.FragmentHomeBinding
import com.stajtakip.view.home.home.adapter.Date
import com.stajtakip.view.home.home.adapter.Month
import com.stajtakip.view.home.home.adapter.StatusCard
import com.stajtakip.view.home.home.adapter.StatusCardsAdapter
import com.stajtakip.view.home.home.adapter.UpcomingAdapter
import com.stajtakip.view.home.home.adapter.UpcomingCard

class HomeFragment : Fragment() {
    private  var _binding: FragmentHomeBinding? = null
    private val binding get () = _binding!!


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentHomeBinding.inflate(inflater,container,false)
        return binding.root

    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val statusList = listOf<StatusCard>(
            StatusCard(20, R.color.statusTotalBg,R.drawable.application_24,"Toplam Başvuru",20,R.color.statusTotal),
            StatusCard(12, R.color.statusInProgressBg,R.drawable.in_progress_24,"Devam Ediyor",10,R.color.statusInProgressBg),
            StatusCard(15, R.color.statusPending,R.drawable.pending_24,"Beklemede",5,R.color.statusPending),
            StatusCard(16, R.color.statusApprovedBg,R.drawable.approve_24,"Kabul",2,R.color.statusApproved),
            StatusCard(13, R.color.statusRejectedBg,R.drawable.reject,"Toplam Red",3,R.color.statusRejected),

            )
        val adapter = StatusCardsAdapter(requireContext(), statusList)

        binding.statusAnalysRv.layoutManager = LinearLayoutManager(requireContext(),
            LinearLayoutManager.HORIZONTAL,false)
        binding.statusAnalysRv.adapter = adapter


        val d1 = Date(12, Month.JANUARY,2025)
        val d2 = Date(14, Month.FEBRUARY,2023)
        val d3 = Date(13, Month.APRIL,2025)
        val d4 = Date(25, Month.APRIL,2025)

        
        val upComingList = listOf<UpcomingCard>(
            UpcomingCard("ABC Teknoloji","Yazılım Stajı",d1,d2,4,2,"Mülakat Süreci"),
            UpcomingCard("XYZ Bilişim","Donanım Stajı",d3,d3,3,3,"Ön Değerlendirme"),
            UpcomingCard("DEF Yazılım","Mobil Stajı",d1,d2,5,3,"Teknik Mülakat"),
            UpcomingCard("GHI İnternet","Web Stajı",d3,d4,4,2,"Mülakat Süreci"),
            UpcomingCard("JKL Teknoloji","Yazılım Stajı",d1,d2,4,1,"Mülakat Süreci"),
        )

        val upcomingAdapter = UpcomingAdapter(requireContext(),upComingList)

        binding.upcomingApplicationsRv.layoutManager = LinearLayoutManager(requireContext(),
            LinearLayoutManager.VERTICAL,false)

        binding.upcomingApplicationsRv.adapter = upcomingAdapter

    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}