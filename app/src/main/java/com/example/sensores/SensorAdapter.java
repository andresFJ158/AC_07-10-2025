package com.example.sensores;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class SensorAdapter extends RecyclerView.Adapter<SensorAdapter.SensorViewHolder> {

    private List<SensorInfo> sensores;

    public SensorAdapter(List<SensorInfo> sensores) {
        this.sensores = sensores;
    }

    @NonNull
    @Override
    public SensorViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_sensor, parent, false);
        return new SensorViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull SensorViewHolder holder, int position) {
        SensorInfo sensor = sensores.get(position);
        holder.txtSensorName.setText(sensor.getName());
        holder.txtSensorType.setText("Tipo: " + sensor.getType());
        holder.txtSensorVendor.setText("Fabricante: " + sensor.getVendor());
        holder.txtSensorMaxRange.setText("Rango máximo: " + sensor.getMaxRange());
        holder.txtSensorRange.setText("Rango actual: " + sensor.getRange());
    }

    @Override
    public int getItemCount() {
        return sensores.size();
    }

    public static class SensorViewHolder extends RecyclerView.ViewHolder {
        TextView txtSensorName;
        TextView txtSensorType;
        TextView txtSensorVendor;
        TextView txtSensorMaxRange;
        TextView txtSensorRange;

        public SensorViewHolder(@NonNull View itemView) {
            super(itemView);
            txtSensorName = itemView.findViewById(R.id.txtSensorName);
            txtSensorType = itemView.findViewById(R.id.txtSensorType);
            txtSensorVendor = itemView.findViewById(R.id.txtSensorVendor);
            txtSensorMaxRange = itemView.findViewById(R.id.txtSensorMaxRange);
            txtSensorRange = itemView.findViewById(R.id.txtSensorRange);
        }
    }
}
