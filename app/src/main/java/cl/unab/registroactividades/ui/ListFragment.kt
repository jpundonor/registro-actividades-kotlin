package cl.unab.registroactividades.ui

import android.content.pm.PackageManager
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import cl.unab.registroactividades.databinding.FragmentListBinding

class ListFragment : Fragment() {

    private var _binding: FragmentListBinding? = null
    private val binding get() = _binding!!

    private val viewModel: ActivityViewModel by activityViewModels()
    private lateinit var adapter: ActivityAdapter


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = ActivityAdapter(emptyList())
        binding.rView.layoutManager = LinearLayoutManager(requireContext())
        binding.rView.adapter = adapter

        viewModel.activities.observe(viewLifecycleOwner) { list ->
            adapter.updateList(list)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }

}