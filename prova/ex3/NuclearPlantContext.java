package prova.ex3;

public class NuclearPlantContext {
    private INuclearPlantState currentState;
    private PlantParameters parameters;

    public NuclearPlantContext() {
        this.parameters = new PlantParameters(20.0, 1.0, 0.5, true);
        this.currentState = new OfflineState();
        this.currentState.enterState(this);
    }

    public void setState(INuclearPlantState newState) {
        if (currentState != null) {
            currentState.exitState(this);
        }
        this.currentState = newState;
        this.currentState.enterState(this);
    }

    public void updateConditions() {
        System.out.println("\n[MONITORING] Current State: " + currentState.getStateName());
        System.out.println("[MONITORING] Parameters: " + parameters);
        currentState.checkAndTransition(this);
    }

    public void startPlant() {
        System.out.println("\n[COMMAND] Starting plant...");
        setState(new NormalOperationState());
    }

    public void enterMaintenanceMode() {
        System.out.println("\n[COMMAND] Entering maintenance mode...");
        setState(new MaintenanceState(currentState));
    }

    public void exitMaintenanceMode() {
        if (currentState instanceof MaintenanceState) {
            ((MaintenanceState) currentState).exitMaintenance(this);
        } else {
            System.out.println("[ERROR] Not in maintenance mode");
        }
    }

    public void setTemperature(double temp) {
        parameters.temperature = temp;
    }

    public void setPressure(double pressure) {
        parameters.pressure = pressure;
    }

    public void setRadiationLevel(double radiation) {
        parameters.radiationLevel = radiation;
    }

    public void setCoolingSystem(boolean active) {
        parameters.coolingSystemActive = active;
    }

    public PlantParameters getParameters() {
        return parameters;
    }

    public String getCurrentStateName() {
        return currentState.getStateName();
    }
}
