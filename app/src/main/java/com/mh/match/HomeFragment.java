package com.mh.match;

import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

public class HomeFragment extends Fragment implements View.OnClickListener, PopupMenu.OnMenuItemClickListener {

    private TextView difficultyText;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);
        Button startButton = (Button) view.findViewById(R.id.btn_fragment_start_game);
        Button rankButton = (Button) view.findViewById(R.id.btn_fragment_open_rank);
        Button menuButton = (Button) view.findViewById(R.id.btn_fragment_more);
        Button broadcastButton = (Button) view.findViewById(R.id.btn_fragment_send_broadcast);
        Button serviceStartButton = (Button) view.findViewById(R.id.btn_fragment_start_service);
        Button serviceStopButton = (Button) view.findViewById(R.id.btn_fragment_stop_service);
        difficultyText = (TextView) view.findViewById(R.id.tv_fragment_current_difficulty);
        startButton.setOnClickListener(this);
        rankButton.setOnClickListener(this);
        menuButton.setOnClickListener(this);
        broadcastButton.setOnClickListener(this);
        serviceStartButton.setOnClickListener(this);
        serviceStopButton.setOnClickListener(this);
        updateDifficultyText();
        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        updateDifficultyText();
    }

    @Override
    public void onClick(View v) {
        if (getActivity() == null) {
            return;
        }
        if (v.getId() == R.id.btn_fragment_start_game) {
            Toast.makeText(getActivity(), getDifficultyToastText(), Toast.LENGTH_SHORT).show();
            startActivity(new Intent(getActivity(), MainActivity.class));
        } else if (v.getId() == R.id.btn_fragment_open_rank) {
            startActivity(new Intent(getActivity(), RankActivity.class));
        } else if (v.getId() == R.id.btn_fragment_more) {
            PopupMenu popupMenu = new PopupMenu(getActivity(), v);
            popupMenu.getMenuInflater().inflate(R.menu.home_popup_menu, popupMenu.getMenu());
            popupMenu.setOnMenuItemClickListener(this);
            popupMenu.show();
        } else if (v.getId() == R.id.btn_fragment_send_broadcast) {
            Intent intent = new Intent(DemoBroadcastReceiver.ACTION_PHASE_BROADCAST);
            getActivity().sendBroadcast(intent);
        } else if (v.getId() == R.id.btn_fragment_start_service) {
            Intent intent = new Intent(getActivity(), DemoMusicService.class);
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                getActivity().startForegroundService(intent);
            } else {
                getActivity().startService(intent);
            }
            Toast.makeText(getActivity(), R.string.service_started, Toast.LENGTH_SHORT).show();
        } else if (v.getId() == R.id.btn_fragment_stop_service) {
            Intent intent = new Intent(getActivity(), DemoMusicService.class);
            getActivity().stopService(intent);
            Toast.makeText(getActivity(), R.string.service_stopped, Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public boolean onMenuItemClick(android.view.MenuItem item) {
        if (getActivity() == null) {
            return false;
        }
        if (item.getItemId() == R.id.menu_open_game) {
            startActivity(new Intent(getActivity(), MainActivity.class));
            return true;
        } else if (item.getItemId() == R.id.menu_open_rank) {
            startActivity(new Intent(getActivity(), RankActivity.class));
            return true;
        } else if (item.getItemId() == R.id.menu_show_difficulty) {
            Toast.makeText(getActivity(), getDifficultyToastText(), Toast.LENGTH_SHORT).show();
            return true;
        }
        return false;
    }

    private void updateDifficultyText() {
        if (getActivity() == null || difficultyText == null) {
            return;
        }
        difficultyText.setText(getString(
                R.string.current_difficulty_label,
                getDifficultyLabel(),
                CoursePrefs.getIconTypeCount(getActivity()),
                CoursePrefs.getTotalTime(getActivity())
        ));
    }

    private String getDifficultyToastText() {
        if (getActivity() == null) {
            return getString(R.string.current_difficulty_toast, getString(R.string.difficulty_normal), 12, 110);
        }
        return getString(
                R.string.current_difficulty_toast,
                getDifficultyLabel(),
                CoursePrefs.getIconTypeCount(getActivity()),
                CoursePrefs.getTotalTime(getActivity())
        );
    }

    private String getDifficultyLabel() {
        if (getActivity() == null) {
            return getString(R.string.difficulty_normal);
        }
        SharedPreferences preferences = getActivity().getSharedPreferences(CoursePrefs.PREF_NAME, Context.MODE_PRIVATE);
        String difficulty = preferences.getString(CoursePrefs.KEY_DIFFICULTY, CoursePrefs.DIFFICULTY_NORMAL);
        if (CoursePrefs.DIFFICULTY_SIMPLE.equals(difficulty)) {
            return getString(R.string.difficulty_simple);
        } else if (CoursePrefs.DIFFICULTY_HARD.equals(difficulty)) {
            return getString(R.string.difficulty_hard);
        }
        return getString(R.string.difficulty_normal);
    }
}
