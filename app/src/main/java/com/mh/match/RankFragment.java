package com.mh.match;

import android.app.Fragment;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

public class RankFragment extends Fragment implements View.OnClickListener {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_rank, container, false);
        Button rankButton = (Button) view.findViewById(R.id.btn_fragment_rank_detail);
        Button providerButton = (Button) view.findViewById(R.id.btn_fragment_provider_query);
        rankButton.setOnClickListener(this);
        providerButton.setOnClickListener(this);
        return view;
    }

    @Override
    public void onClick(View v) {
        if (getActivity() == null) {
            return;
        }
        if (v.getId() == R.id.btn_fragment_rank_detail) {
            startActivity(new Intent(getActivity(), RankActivity.class));
        } else if (v.getId() == R.id.btn_fragment_provider_query) {
            Cursor cursor = getActivity().getContentResolver().query(
                    ScoreProvider.CONTENT_URI,
                    null,
                    null,
                    null,
                    null
            );
            int count = 0;
            if (cursor != null) {
                count = cursor.getCount();
                cursor.close();
            }
            Toast.makeText(getActivity(), getString(R.string.provider_query_result, count), Toast.LENGTH_SHORT).show();
        }
    }
}
