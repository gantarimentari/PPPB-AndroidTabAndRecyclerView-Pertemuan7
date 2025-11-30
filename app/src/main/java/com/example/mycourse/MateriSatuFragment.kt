package com.example.mycourse

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mycourse.databinding.FragmentMateriSatuBinding

class MateriSatuFragment : Fragment() {

    private var _binding: FragmentMateriSatuBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentMateriSatuBinding.inflate(layoutInflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val listMateri = generateDummy()
        val materiAdapter = MateriAdapter(listMateri) { materi ->
            Toast.makeText(requireContext(), "Kamu klik ${materi.title}", Toast.LENGTH_SHORT).show()
        }

        with(binding) {
            rvMateri.apply {
                adapter = materiAdapter
                layoutManager = LinearLayoutManager(requireContext())
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }

    private fun generateDummy(): List<Materi> {
        return listOf(
            Materi(title = "Activity Navigation", description = "how to navigate between activity with intent", date = "2 Sept 2025"),
            Materi(title = "Activity Navigation", description = "how to navigate between activity with intent", date = "2 Sept 2025"),
            Materi(title = "Activity Navigation", description = "how to navigate between activity with intent", date = "2 Sept 2025"),
            Materi(title = "Activity Navigation", description = "how to navigate between activity with intent", date = "2 Sept 2025"),
            Materi(title = "Activity Navigation", description = "how to navigate between activity with intent", date = "2 Sept 2025"),
            Materi(title = "Activity Navigation", description = "how to navigate between activity with intent", date = "2 Sept 2025"),
            Materi(title = "Activity Navigation", description = "how to navigate between activity with intent", date = "2 Sept 2025"),
            Materi(title = "Activity Navigation", description = "how to navigate between activity with intent", date = "2 Sept 2025"),
            Materi(title = "Activity Navigation", description = "how to navigate between activity with intent", date = "2 Sept 2025"),
            Materi(title = "Activity Navigation", description = "how to navigate between activity with intent", date = "2 Sept 2025"),
            Materi(title = "Activity Navigation", description = "how to navigate between activity with intent", date = "2 Sept 2025"),
            Materi(title = "Activity Navigation", description = "how to navigate between activity with intent", date = "2 Sept 2025"),
            Materi(title = "Activity Navigation", description = "how to navigate between activity with intent", date = "2 Sept 2025"),
            Materi(title = "Activity Navigation", description = "how to navigate between activity with intent", date = "2 Sept 2025"),
            Materi(title = "Activity Navigation", description = "how to navigate between activity with intent", date = "2 Sept 2025"),
            Materi(title = "Activity Navigation", description = "how to navigate between activity with intent", date = "2 Sept 2025"),

        )
    }
}