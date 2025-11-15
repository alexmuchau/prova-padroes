package prova.ex3;

public class PlantParameters {
    public double temperature;
    public double pressure;
    public double radiationLevel;
    public boolean coolingSystemActive;
    public long highTempStartTime;

    public PlantParameters(double temperature, double pressure, double radiationLevel, boolean coolingSystemActive) {
        this.temperature = temperature;
        this.pressure = pressure;
        this.radiationLevel = radiationLevel;
        this.coolingSystemActive = coolingSystemActive;
        this.highTempStartTime = 0;
    }

    @Override
    public String toString() {
        return String.format("Temp=%.1f°C, Pressure=%.1f bar, Radiation=%.2f mSv/h, Cooling=%s",
                           temperature, pressure, radiationLevel, coolingSystemActive ? "OK" : "FAILED");
    }
}
