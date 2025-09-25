package com.stajtakip.view.home.applications.pages

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.stajtakip.R
import com.stajtakip.databinding.FragmentSharedApplicationsBinding
import com.stajtakip.view.home.home.adapter.Date
import com.stajtakip.view.home.home.adapter.Month
import com.stajtakip.view.home.home.adapter.UpcomingAdapter
import com.stajtakip.view.home.home.adapter.UpcomingCard

class SharedApplicationsFragment : Fragment() {
    private var _binding : FragmentSharedApplicationsBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentSharedApplicationsBinding.inflate(layoutInflater,container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val d1 = Date(12, Month.JANUARY,2025)
        val d2 =Date(14, Month.FEBRUARY,2023)
        val d3 = Date(13, Month.APRIL,2025)
        val d4 = Date(25, Month.APRIL,2025)

        val upComingList = listOf<UpcomingCard>(
            UpcomingCard("Tusaş","Sky Discover",d1,d2,4,2,"Mülakat Süreci"),
            UpcomingCard("Havelsan","HIT",d3,d4,3,1,"Başvuru"),
            UpcomingCard("Invio","Çekirge",d3,d4,3,1,"Başvuru"),

            )

        val upcomingAdapter = UpcomingAdapter(requireActivity(),upComingList)

        binding.rvSharedApplications.layoutManager = LinearLayoutManager(requireContext(),
            LinearLayoutManager.VERTICAL,false)

        binding.rvSharedApplications.adapter = upcomingAdapter
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }
}