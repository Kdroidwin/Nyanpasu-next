package com.zhenxiang.nyaa.fragment

import android.content.Intent
import android.content.SharedPreferences
import android.net.Uri
import android.os.Bundle
import android.text.InputType
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import androidx.preference.Preference
import androidx.preference.PreferenceFragmentCompat
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.zhenxiang.nyaa.R
import com.zhenxiang.nyaa.util.AccentColorUtils
import com.zhenxiang.nyaa.util.UIModeUtils

class SettingsFragment : PreferenceFragmentCompat(), SharedPreferences.OnSharedPreferenceChangeListener {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        preferenceManager.sharedPreferences?.registerOnSharedPreferenceChangeListener(this)
    }

    override fun onDestroy() {
        preferenceManager.sharedPreferences?.unregisterOnSharedPreferenceChangeListener(this)
        super.onDestroy()
    }

    override fun onCreatePreferences(savedInstanceState: Bundle?, rootKey: String?) {
        setPreferencesFromResource(R.xml.root_preferences, rootKey)
        updateAccentColorSummary()
    }

    override fun onPreferenceTreeClick(preference: Preference): Boolean {
        when (preference.key) {
            getString(R.string.open_discord_key) -> {
                try {
                    val intent = Intent(Intent.ACTION_VIEW)
                    intent.data = Uri.parse("https://discord.gg/PDJVtsHJMc")
                    startActivity(intent)
                } catch (_: Exception) {}
                return true
            }
            getString(R.string.accent_color_key) -> {
                showAccentColorDialog()
                return true
            }
        }
        return super.onPreferenceTreeClick(preference)
    }

    companion object {
        @JvmStatic
        fun newInstance() =
            SettingsFragment().apply {
            }
    }

    override fun onSharedPreferenceChanged(sharedPreferences: SharedPreferences?, key: String?) {
        when (key) {
            getString(R.string.ui_mode_key) -> {
                if (UIModeUtils.updateUIMode(requireContext())) {
                    // Dark and AMOLED both map to MODE_NIGHT_YES, so AppCompat
                    // does not recreate the Activity when switching between them.
                    requireActivity().recreate()
                }
            }
            getString(R.string.accent_color_key) -> {
                updateAccentColorSummary()
                requireActivity().recreate()
            }
            getString(R.string.category_icons_key) -> {
                // Recreate the host so the category spinner rebuilds its adapter.
                requireActivity().recreate()
            }
        }
    }

    private fun updateAccentColorSummary() {
        findPreference<Preference>(getString(R.string.accent_color_key))?.summary =
            AccentColorUtils.getStoredHex(requireContext())
                ?: getString(R.string.accent_color_summary_default)
    }

    private fun showAccentColorDialog() {
        val input = EditText(requireContext()).apply {
            setSingleLine(true)
            inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_FLAG_CAP_CHARACTERS
            hint = getString(R.string.accent_color_hint)
            setText(AccentColorUtils.getStoredHex(requireContext()).orEmpty())
            setSelection(text.length)
        }
        val dialog = MaterialAlertDialogBuilder(requireContext())
            .setTitle(R.string.accent_color_title)
            .setMessage(R.string.accent_color_dialog_message)
            .setView(input, 24, 0, 24, 0)
            .setNegativeButton(R.string.cancel, null)
            .setNeutralButton(R.string.accent_color_reset, null)
            .setPositiveButton(R.string.save, null)
            .create()

        dialog.setOnShowListener {
            dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener {
                val normalized = AccentColorUtils.normalizeHex(input.text.toString())
                if (normalized == null) {
                    input.error = getString(R.string.accent_color_invalid)
                } else {
                    AccentColorUtils.setStoredHex(requireContext(), normalized)
                    dialog.dismiss()
                }
            }
            dialog.getButton(AlertDialog.BUTTON_NEUTRAL).setOnClickListener {
                AccentColorUtils.clearStoredHex(requireContext())
                dialog.dismiss()
            }
        }
        dialog.show()
    }
}
