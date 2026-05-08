package com.mh.match;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

public class DemoBroadcastReceiver extends BroadcastReceiver {

    public static final String ACTION_PHASE_BROADCAST = "com.mh.match.PHASE_DEMO_BROADCAST";

    @Override
    public void onReceive(Context context, Intent intent) {
        if (intent != null && ACTION_PHASE_BROADCAST.equals(intent.getAction())) {
            Toast.makeText(context, R.string.broadcast_received, Toast.LENGTH_SHORT).show();
        }
    }
}
