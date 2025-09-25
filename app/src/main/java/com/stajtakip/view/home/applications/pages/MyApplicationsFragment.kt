package com.stajtakip.view.home.applications.pages

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.stajtakip.R
import com.stajtakip.databinding.FragmentMyApplicationsBinding
import com.stajtakip.view.home.home.adapter.Date
import com.stajtakip.view.home.home.adapter.Month
import com.stajtakip.view.home.home.adapter.UpcomingAdapter
import com.stajtakip.view.home.home.adapter.UpcomingCard

class MyApplicationsFragment : Fragment() {
    private var _binding : FragmentMyApplicationsBinding? = null
    private val binding get() = _binding!!
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentMyApplicationsBinding.inflate(inflater,container,false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val d1 = Date(12, Month.JANUARY,2025)
        val d2 =Date(14, Month.FEBRUARY,2023)
        val d3 = Date(13, Month.APRIL,2025)
        val d4 = Date(25, Month.APRIL,2025)


        val upComingList = listOf<UpcomingCard>(
            UpcomingCard("ABC Teknoloji","Yazılım Stajı",d1,d2,4,2,"Mülakat Süreci"),
            UpcomingCard("XYZ Bilişim","Donanım Stajı",d3,d3,3,3,"Ön Değerlendirme"),
            UpcomingCard("DEF Yazılım","Mobil Stajı",d1,d2,5,3,"Teknik Mülakat"),
            UpcomingCard("GHI İnternet","Web Stajı",d3,d4,4,2,"Mülakat Süreci"),
            UpcomingCard("JKL Teknoloji","Yazılım Stajı",d1,d2,4,1,"Mülakat Süreci"),
        )

        val upcomingAdapter = UpcomingAdapter(requireActivity(),upComingList)

        binding.rvMyApplications.layoutManager = LinearLayoutManager(requireContext(),
            LinearLayoutManager.VERTICAL,false)

        binding.rvMyApplications.adapter = upcomingAdapter
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }


}