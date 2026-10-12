package homework.DZ_6

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Patterns
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import com.google.android.material.snackbar.Snackbar
import homework.R
import homework.databinding.FragmentFormBinding

class FormFragment : Fragment() {

    private var _binding: FragmentFormBinding? = null
    private val binding: FragmentFormBinding
        get() = checkNotNull(_binding) {
            "Binding is only accessible between onCreateView and onDestroyView"
        }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFormBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRoleDropdown()
        setupTextWatchers()
        setupListeners()
    }

    private fun setupRoleDropdown() {
        val roles = resources.getStringArray(R.array.form_roles)
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_dropdown_item_1line, roles)
        binding.actvRole.setAdapter(adapter)
    }

    private fun setupTextWatchers() {
        binding.etName.addTextChangedListener(clearErrorWatcher { binding.tilName.error = null })
        binding.etEmail.addTextChangedListener(clearErrorWatcher { binding.tilEmail.error = null })
        binding.etPhone.addTextChangedListener(clearErrorWatcher { binding.tilPhone.error = null })
        binding.etPassword.addTextChangedListener(clearErrorWatcher { binding.tilPassword.error = null })
        binding.actvRole.addTextChangedListener(clearErrorWatcher { binding.tilRole.error = null })
        binding.cbTerms.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) binding.tvTermsError.visibility = View.GONE
        }
    }

    private inline fun clearErrorWatcher(crossinline onClear: () -> Unit) = object : TextWatcher {
        override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
        override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
            onClear()
        }
        override fun afterTextChanged(s: Editable?) {}
    }

    private fun setupListeners() {
        binding.btnSubmit.setOnClickListener {
            if (validateForm()) {
                showSuccessResult()
            }
        }

        binding.btnReset.setOnClickListener {
            resetForm()
        }
    }

    private fun validateForm(): Boolean {
        var isValid = true

        val name = binding.etName.text.toString().trim()
        if (name.length < 3) {
            binding.tilName.error = getString(R.string.error_name)
            isValid = false
        } else {
            binding.tilName.error = null
        }

        val email = binding.etEmail.text.toString().trim()
        if (email.isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.tilEmail.error = getString(R.string.error_email)
            isValid = false
        } else {
            binding.tilEmail.error = null
        }

        val phone = binding.etPhone.text.toString().trim()
        if (phone.length < 10) {
            binding.tilPhone.error = getString(R.string.error_phone)
            isValid = false
        } else {
            binding.tilPhone.error = null
        }

        val role = binding.actvRole.text.toString().trim()
        if (role.isEmpty()) {
            binding.tilRole.error = getString(R.string.error_role)
            isValid = false
        } else {
            binding.tilRole.error = null
        }

        val password = binding.etPassword.text.toString()
        if (password.length < 6) {
            binding.tilPassword.error = getString(R.string.error_password)
            isValid = false
        } else {
            binding.tilPassword.error = null
        }

        if (!binding.cbTerms.isChecked) {
            binding.tvTermsError.visibility = View.VISIBLE
            isValid = false
        } else {
            binding.tvTermsError.visibility = View.GONE
        }

        return isValid
    }

    private fun showSuccessResult() {
        val name = binding.etName.text.toString().trim()
        val email = binding.etEmail.text.toString().trim()
        val phone = binding.etPhone.text.toString().trim()
        val role = binding.actvRole.text.toString().trim()
        val about = binding.etAbout.text.toString().trim().ifEmpty { "Не указано" }

        val resultText = StringBuilder().apply {
            append("👤 Имя: ").append(name).append("\n")
            append("📧 Email: ").append(email).append("\n")
            append("📞 Телефон: ").append(phone).append("\n")
            append("💼 Роль: ").append(role).append("\n")
            append("📝 О себе: ").append(about)
        }.toString()

        binding.tvResultContent.text = resultText
        binding.cardResult.visibility = View.VISIBLE

        Snackbar.make(binding.root, R.string.snack_success, Snackbar.LENGTH_LONG)
            .setAnchorView(binding.btnSubmit)
            .show()
    }

    private fun resetForm() {
        binding.etName.text?.clear()
        binding.etEmail.text?.clear()
        binding.etPhone.text?.clear()
        binding.actvRole.text?.clear()
        binding.etPassword.text?.clear()
        binding.etAbout.text?.clear()
        binding.cbTerms.isChecked = false

        binding.tilName.error = null
        binding.tilEmail.error = null
        binding.tilPhone.error = null
        binding.tilRole.error = null
        binding.tilPassword.error = null
        binding.tvTermsError.visibility = View.GONE

        binding.cardResult.visibility = View.GONE
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}