package prova.ex3;

public class MaintenanceState implements INuclearPlantState {
    private INuclearPlantState previousState;

    public MaintenanceState(INuclearPlantState previousState) {
        this.previousState = previousState;
    }

    @Override
    public void checkAndTransition(NuclearPlantContext context) {
        // Maintenance mode - no automatic transitions
    }

    public void exitMaintenance(NuclearPlantContext context) {
        System.out.println("[MAINTENANCE] Exiting maintenance mode - Restoring previous state");
        context.setState(previousState);
    }

    @Override
    public String getStateName() {
        return "MANUTENCAO";
    }

    @Override
    public void enterState(NuclearPlantContext context) {
        System.out.println("[STATE] Entering MAINTENANCE MODE - Overriding normal operations");
        System.out.println("[MAINTENANCE] Previous state saved: " + previousState.getStateName());
    }

    @Override
    public void exitState(NuclearPlantContext context) {
        System.out.println("[STATE] Exiting MAINTENANCE MODE");
    }

    public INuclearPlantState getPreviousState() {
        return previousState;
    }
}
