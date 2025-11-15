package prova.ex3;

public class EmergencyState implements INuclearPlantState {

    @Override
    public void checkAndTransition(NuclearPlantContext context) {
        PlantParameters params = context.getParameters();

        if (params.coolingSystemActive && params.temperature < 300.0) {
            System.out.println("[INFO] Systems stabilized - Returning to RED ALERT for monitoring");
            context.setState(new RedAlertState());
        } else {
            System.out.println("[EMERGENCY] Plant remains in emergency state - immediate shutdown required");
        }
    }

    @Override
    public String getStateName() {
        return "EMERGENCIA";
    }

    @Override
    public void enterState(NuclearPlantContext context) {
        System.out.println("[STATE] *** ENTERING EMERGENCY STATE ***");
        System.out.println("[EMERGENCY] INITIATING EMERGENCY PROTOCOLS");
        System.out.println("[EMERGENCY] ALL PERSONNEL EVACUATE IMMEDIATELY");
    }

    @Override
    public void exitState(NuclearPlantContext context) {
        System.out.println("[STATE] Exiting EMERGENCY STATE");
    }
}
