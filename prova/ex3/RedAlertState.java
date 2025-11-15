package prova.ex3;

public class RedAlertState implements INuclearPlantState {

    @Override
    public void checkAndTransition(NuclearPlantContext context) {
        PlantParameters params = context.getParameters();

        if (!params.coolingSystemActive) {
            System.out.println("[EMERGENCY] Cooling system failure detected - Transitioning to EMERGENCY");
            context.setState(new EmergencyState());
            return;
        }

        if (params.temperature <= 400.0) {
            System.out.println("[INFO] Temperature decreased - Returning to YELLOW ALERT");
            context.setState(new YellowAlertState());
        }
    }

    @Override
    public String getStateName() {
        return "ALERTA_VERMELHO";
    }

    @Override
    public void enterState(NuclearPlantContext context) {
        System.out.println("[STATE] Entering RED ALERT - Critical temperature levels");
        context.getParameters().highTempStartTime = 0;
    }

    @Override
    public void exitState(NuclearPlantContext context) {
        System.out.println("[STATE] Exiting RED ALERT");
    }
}
