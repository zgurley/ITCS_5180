package com.example.assignment12.fragments;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.room.Room;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.assignment12.AppDatabase;
import com.example.assignment12.LogEntry;
import com.example.assignment12.databinding.FragmentMetricsBinding;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;

import com.example.assignment12.R;

import java.util.ArrayList;
import java.util.List;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link MetricsFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class MetricsFragment extends Fragment {

    private LineChart chartSleepHours;
    private LineChart chartSleepQuality;
    private LineChart chartExerciseHours;
    private LineChart chartWeight;

    FragmentMetricsBinding binding;
    AppDatabase db;

    List<LogEntry> mList;



    public MetricsFragment() {
        // Required empty public constructor
    }



    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        db = Room.databaseBuilder(getContext(), AppDatabase.class, "task.db")
                .allowMainThreadQueries()
                .fallbackToDestructiveMigration()
                .build();
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentMetricsBinding.inflate(inflater, container, false);


        mList = db.entryDao().getAll();
        chartSleepHours = binding.chartSleepHours;
        chartSleepQuality = binding.chartSleepQuality;
        chartExerciseHours = binding.chartExerciseHours;
        chartWeight = binding.chartWeight;

        setupChart(chartSleepHours, mList, "Sleep Hours", 1);
        setupChart(chartSleepQuality, mList, "Sleep Quality", 2);
        setupChart(chartExerciseHours, mList, "Exercise Hours", 3);
        setupChart(chartWeight, mList, "Weight", 4);


        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.buttonCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.cancel();
            }
        });

    }

    MetricsListener mListener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        mListener = (MetricsListener) context;
    }

    public interface MetricsListener {
        void cancel();
    }

    private void setupChart(LineChart chart, List<LogEntry> data, String label, int metricType) {
        ArrayList<Entry> entries = new ArrayList<>();

        for (int i = 0; i < data.size(); i++) {
            LogEntry entry = data.get(i);
            float value = 0f;

            switch (metricType) {
                case 1:
                    value = (float) entry.getSleepHours();
                    break;
                case 2:
                    value = (float) entry.getSleepQuality();
                    break;
                case 3:
                    value = (float) entry.getExerciseHrs();
                    break;
                case 4:
                    value = (float) entry.getWeight();
                    break;
            }

            entries.add(new Entry(i, value));
        }

        LineDataSet dataSet = new LineDataSet(entries, label);
        dataSet.setColor(Color.BLUE);
        dataSet.setValueTextColor(Color.BLACK);
        dataSet.setLineWidth(2f);
        dataSet.setCircleRadius(4f);
        dataSet.setCircleColor(Color.RED);

        LineData lineData = new LineData(dataSet);
        chart.setData(lineData);

        // Format X-axis with dates
        List<String> dateLabels = new ArrayList<>();
        for (LogEntry e : data) {
            dateLabels.add(e.getDateStr());
        }

        XAxis xAxis = chart.getXAxis();
        xAxis.setValueFormatter(new IndexAxisValueFormatter(dateLabels));
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setGranularity(1f);
        xAxis.setLabelRotationAngle(-45f);
        xAxis.setLabelCount(dateLabels.size(), true); // Ensure each date shows
        xAxis.setDrawGridLines(false);       // Optional: cleaner look
        chart.getXAxis().setAvoidFirstLastClipping(true);

        chart.getAxisRight().setEnabled(false);
        chart.getDescription().setText(label);
        chart.invalidate(); // Refresh chart
    }


}