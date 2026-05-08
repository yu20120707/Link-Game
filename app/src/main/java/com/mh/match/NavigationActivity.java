package com.mh.match;

import android.app.Activity;
import android.app.Fragment;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class NavigationActivity extends Activity implements View.OnClickListener {

    private Button btnHome;
    private Button btnGuide;
    private Button btnSettings;
    private Button btnRank;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_navigation);

        btnHome = (Button) findViewById(R.id.btn_nav_home);
        btnGuide = (Button) findViewById(R.id.btn_nav_guide);
        btnSettings = (Button) findViewById(R.id.btn_nav_settings);
        btnRank = (Button) findViewById(R.id.btn_nav_rank);

        btnHome.setOnClickListener(this);
        btnGuide.setOnClickListener(this);
        btnSettings.setOnClickListener(this);
        btnRank.setOnClickListener(this);

        if (savedInstanceState == null) {
            switchFragment(new HomeFragment());
            setSelected(btnHome);
        }
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btn_nav_home) {
            switchFragment(new HomeFragment());
            setSelected(btnHome);
        } else if (v.getId() == R.id.btn_nav_guide) {
            switchFragment(new GuideFragment());
            setSelected(btnGuide);
        } else if (v.getId() == R.id.btn_nav_settings) {
            switchFragment(new SettingsFragment());
            setSelected(btnSettings);
        } else if (v.getId() == R.id.btn_nav_rank) {
            switchFragment(new RankFragment());
            setSelected(btnRank);
        }
    }

    private void switchFragment(Fragment fragment) {
        getFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }

    private void setSelected(Button selected) {
        btnHome.setEnabled(true);
        btnGuide.setEnabled(true);
        btnSettings.setEnabled(true);
        btnRank.setEnabled(true);
        btnHome.setBackgroundResource(R.drawable.bg_secondary_button);
        btnGuide.setBackgroundResource(R.drawable.bg_secondary_button);
        btnSettings.setBackgroundResource(R.drawable.bg_secondary_button);
        btnRank.setBackgroundResource(R.drawable.bg_secondary_button);
        btnHome.setTextColor(Color.parseColor("#3F2D21"));
        btnGuide.setTextColor(Color.parseColor("#3F2D21"));
        btnSettings.setTextColor(Color.parseColor("#3F2D21"));
        btnRank.setTextColor(Color.parseColor("#3F2D21"));
        selected.setEnabled(false);
        selected.setBackgroundResource(R.drawable.bg_primary_button);
        selected.setTextColor(Color.parseColor("#FFFDF9"));
    }
}
