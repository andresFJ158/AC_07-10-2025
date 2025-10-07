package com.example.sensores;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerSensores;
    private Button btnActualizar;
    private SensorManager gestorSensores;
    private SensorAdapter adaptador;
    private List<SensorInfo> listaSensores;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerSensores = findViewById(R.id.recyclerSensores);
        btnActualizar = findViewById(R.id.btnActualizar);

        recyclerSensores.setLayoutManager(new LinearLayoutManager(this));
        listaSensores = new ArrayList<>();
        adaptador = new SensorAdapter(listaSensores);
        recyclerSensores.setAdapter(adaptador);

        gestorSensores = (SensorManager) getSystemService(SENSOR_SERVICE);
        cargarSensores();

        btnActualizar.setOnClickListener(v -> cargarSensores());
    }

    private void cargarSensores() {
        List<Sensor> sensores = gestorSensores.getSensorList(Sensor.TYPE_ALL);
        listaSensores.clear();

        for (Sensor sensor : sensores) {
            SensorInfo sensorInfo = new SensorInfo(
                    sensor.getName(),
                    getSensorType(sensor.getType()),
                    sensor.getVendor(),
                    sensor.getMaximumRange(),
                    sensor.getResolution()
            );
            listaSensores.add(sensorInfo);
        }

        adaptador.notifyDataSetChanged();
    }

    private String getSensorType(int type) {
        switch (type) {
            case Sensor.TYPE_ACCELEROMETER:
                return "Acelerómetro";
            case Sensor.TYPE_GYROSCOPE:
                return "Giroscopio";
            case Sensor.TYPE_LIGHT:
                return "Sensor de Luz";
            default:
                return "Desconocido";
        }
    }
}
