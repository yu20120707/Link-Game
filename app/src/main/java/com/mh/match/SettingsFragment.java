package com.mh.match;

import android.app.Fragment;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.Toast;

public class SettingsFragment extends Fragment implements View.OnClickListener {

    private RadioButton simpleButton;
    private RadioButton normalButton;
    private RadioButton hardButton;
    private CheckBox bgmCheckBox;
    private CheckBox soundCheckBox;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_settings, container, false);
        simpleButton = (RadioButton) view.findViewById(R.id.radio_difficulty_simple);
        normalButton = (RadioButton) view.findViewById(R.id.radio_difficulty_normal);
        hardButton = (RadioButton) view.findViewById(R.id.radio_difficulty_hard);
        bgmCheckBox = (CheckBox) view.findViewById(R.id.checkbox_bgm);
        soundCheckBox = (CheckBox) view.findViewById(R.id.checkbox_sound);
        Button saveButton = (Button) view.findViewById(R.id.btn_save_settings);
        saveButton.setOnClickListener(this);
        bindSavedValues();
        return view;
    }

    @Override
    public void onClick(View v) {
        if (getActivity() == null) {
            return;
        }
        SharedPreferences.Editor editor = getActivity()
                .getSharedPreferences(CoursePrefs.PREF_NAME, Context.MODE_PRIVATE)
                .edit();
        editor.putString(CoursePrefs.KEY_DIFFICULTY, getSelectedDifficulty());
        editor.putBoolean(CoursePrefs.KEY_BGM, bgmCheckBox.isChecked());
        editor.putBoolean(CoursePrefs.KEY_SOUND, soundCheckBox.isChecked());
        editor.apply();
        Toast.makeText(getActivity(), R.string.settings_saved, Toast.LENGTH_SHORT).show();
    }

    private void bindSavedValues() {
        if (getActivity() == null) {
            return;
        }
        SharedPreferences preferences = getActivity().getSharedPreferences(CoursePrefs.PREF_NAME, Context.MODE_PRIVATE);
        String difficulty = preferences.getString(CoursePrefs.KEY_DIFFICULTY, CoursePrefs.DIFFICULTY_NORMAL);
        boolean bgmEnabled = preferences.getBoolean(CoursePrefs.KEY_BGM, true);
        boolean soundEnabled = preferences.getBoolean(CoursePrefs.KEY_SOUND, true);

        simpleButton.setChecked(CoursePrefs.DIFFICULTY_SIMPLE.equals(difficulty));
        normalButton.setChecked(CoursePrefs.DIFFICULTY_NORMAL.equals(difficulty));
        hardButton.setChecked(CoursePrefs.DIFFICULTY_HARD.equals(difficulty));
        bgmCheckBox.setChecked(bgmEnabled);
        soundCheckBox.setChecked(soundEnabled);
    }

    private String getSelectedDifficulty() {
        if (simpleButton.isChecked()) {
            return CoursePrefs.DIFFICULTY_SIMPLE;
        }
        if (hardButton.isChecked()) {
            return CoursePrefs.DIFFICULTY_HARD;
        }
        return CoursePrefs.DIFFICULTY_NORMAL;
    }
}
