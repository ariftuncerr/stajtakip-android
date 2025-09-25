package com.stajtakip.view.home.applications

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.google.android.material.tabs.TabLayoutMediator
import com.stajtakip.R
import com.stajtakip.databinding.FragmentApplicationsBinding

class ApplicationsFragment : Fragment() {
    private var _binding : FragmentApplicationsBinding? = null
    private val binding get() = _binding!!
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentApplicationsBinding.inflate(inflater,container,false)
        return  binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.applicationsViewPager.adapter = ApplicationsPagerAdapter(requireActivity())

        TabLayoutMediator(binding.applicationsTabLayout,binding.applicationsViewPager){tab, position ->
            tab.text = when(position){
                0 ->"Başvurularım"
                1 ->"Tüm Başvurular"
                else -> "Paylaşılanlar"
            }
        }.attach()


    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }


}

