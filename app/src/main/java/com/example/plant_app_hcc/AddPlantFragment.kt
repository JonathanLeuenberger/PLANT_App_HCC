package com.example.plant_app_hcc

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.plant_app_hcc.databinding.FragmentAddPlantBinding
import com.example.plant_app_hcc.databinding.ItemPlantSuggestionBinding
import com.example.plant_app_hcc.search.Images
import com.example.plant_app_hcc.search.PlantCatalog
import com.example.plant_app_hcc.search.Species

class AddPlantFragment : Fragment() {
    private var _binding: FragmentAddPlantBinding? = null
    private val binding get() = _binding!!

    private var catalog: PlantCatalog? = null
    private var images: Images? = null
    private var selectedSpecies: Species? = null
    private var isSelectingSuggestion = false

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAddPlantBinding.inflate(inflater, container, false)
        return binding.root
    }

    /** Initializes catalog resources, configures real-time auto-complete search listeners, and sets up plant creation. */
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        catalog = PlantCatalog(requireContext())
        images = Images(requireContext())

        setupAutoComplete()

        binding.btnAddToMyGarden.setOnClickListener {
            val plantName = binding.inputPlantName.text.toString().trim()
            val plantType = binding.inputPlantType.text.toString().trim()
            val location = binding.inputPlantLocation.text.toString().trim()

            val displayName = when {
                plantName.isNotEmpty() -> plantName
                plantType.isNotEmpty() -> plantType
                else -> "My Plant"
            }

            val currentCatalog = catalog
            val matching = selectedSpecies
                ?: if (plantType.isNotEmpty() && currentCatalog != null) {
                    currentCatalog.localSearch(plantType).firstOrNull()
                } else if (plantName.isNotEmpty() && currentCatalog != null) {
                    currentCatalog.localSearch(plantName).firstOrNull()
                } else null

            val source = matching ?: Species().apply { name = displayName }
            UserGarden.add(requireContext(), source, displayName, location)

            Toast.makeText(requireContext(), "Added $displayName to My Garden!", Toast.LENGTH_SHORT).show()
            findNavController().navigateUp()
        }
    }

    /** Sets up text watchers and focus listeners to trigger dynamic plant suggestion search. */
    private fun setupAutoComplete() {
        val watcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                if (isSelectingSuggestion) return
                updateSuggestions()
            }
        }

        binding.inputPlantName.addTextChangedListener(watcher)
        binding.inputPlantType.addTextChangedListener(watcher)

        binding.inputPlantName.setOnFocusChangeListener { _, hasFocus ->
            if (hasFocus) updateSuggestions() else binding.layoutSuggestions.visibility = View.GONE
        }
        binding.inputPlantType.setOnFocusChangeListener { _, hasFocus ->
            if (hasFocus) updateSuggestions() else binding.layoutTypeSuggestions.visibility = View.GONE
        }
    }

    /** Queries local catalog and inflates auto-complete suggestion items with thumbnails and care details. */
    private fun updateSuggestions() {
        val currentCatalog = catalog ?: return
        val isNameFocused = binding.inputPlantName.hasFocus()
        val isTypeFocused = binding.inputPlantType.hasFocus()

        val query = when {
            isNameFocused -> binding.inputPlantName.text.toString().trim()
            isTypeFocused -> binding.inputPlantType.text.toString().trim()
            else -> ""
        }

        val targetContainer = if (isNameFocused) binding.layoutSuggestions else binding.layoutTypeSuggestions
        val otherContainer = if (isNameFocused) binding.layoutTypeSuggestions else binding.layoutSuggestions

        otherContainer.visibility = View.GONE

        if (query.isEmpty()) {
            targetContainer.visibility = View.GONE
            return
        }

        val matches = currentCatalog.localSearch(query).take(5)
        if (matches.isEmpty()) {
            targetContainer.visibility = View.GONE
            return
        }

        targetContainer.removeAllViews()
        val inflater = LayoutInflater.from(requireContext())

        for (species in matches) {
            val itemBinding = ItemPlantSuggestionBinding.inflate(inflater, targetContainer, false)
            itemBinding.textSuggestionName.text = species.name
            itemBinding.textSuggestionScientific.text = species.scientific
            images?.load(itemBinding.imgSuggestionPlant, species.image)

            val onSelect = View.OnClickListener {
                isSelectingSuggestion = true
                selectedSpecies = species
                binding.inputPlantName.setText(species.name)
                binding.inputPlantType.setText(species.name)

                if (species.water.isNotEmpty() || species.light.isNotEmpty()) {
                    binding.textCareGuideTitle.text = "Care guide: ${species.name}"
                    val waterInfo = if (species.water.isNotEmpty()) "Water: ${species.water}" else ""
                    val lightInfo = if (species.light.isNotEmpty()) "Light: ${species.light}" else ""
                    binding.textCareGuideSubtitle.text = listOf(waterInfo, lightInfo)
                        .filter { it.isNotEmpty() }
                        .joinToString("\n")
                }

                binding.layoutSuggestions.visibility = View.GONE
                binding.layoutTypeSuggestions.visibility = View.GONE
                isSelectingSuggestion = false
            }

            itemBinding.root.setOnClickListener(onSelect)
            itemBinding.btnSelectSuggestion.setOnClickListener(onSelect)
            targetContainer.addView(itemBinding.root)
        }

        targetContainer.visibility = View.VISIBLE
    }

    override fun onDestroyView() {
        super.onDestroyView()
        catalog?.close()
        catalog = null
        images?.close()
        images = null
        _binding = null
    }
}
