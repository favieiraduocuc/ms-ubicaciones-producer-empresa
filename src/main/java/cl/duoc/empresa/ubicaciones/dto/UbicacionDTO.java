package cl.duoc.empresa.ubicaciones.dto;

import java.time.Instant;

public class UbicacionDTO {
    private String vehicleId;
    private Double lat;
    private Double lon;
    private Instant timestamp;

    public UbicacionDTO() {}

    public UbicacionDTO(String vehicleId, Double lat, Double lon, Instant timestamp) {
        this.vehicleId = vehicleId;
        this.lat = lat;
        this.lon = lon;
        this.timestamp = timestamp;
    }

    public String getVehicleId() { return vehicleId; }
    public Double getLat() { return lat; }
    public Double getLon() { return lon; }
    public Instant getTimestamp() { return timestamp; }
}
