package prova.ex3;

public class YellowAlertState implements INuclearPlantState {

    @Override
    public void checkAndTransition(NuclearPlantContext context) {
        PlantParameters params = context.getParameters();

        if (params.temperature <= 300.0) {
            System.out.println("[INFO] Temperature normalized - Returning to NORMAL OPERATION");
            context.setState(new NormalOperationState());
            return;
        }

        if (params.temperature > 400.0) {
            if (params.highTempStartTime == 0) {
                params.highTempStartTime = System.currentTimeMillis();
                System.out.println("[WARNING] Temperature exceeds 400°C - Starting timer for RED ALERT");
            } else {
                long duration = System.currentTimeMillis() - params.highTempStartTime;
                if (duration > 30000) {
                    System.out.println("[CRITICAL] Temperature above 400°C for >30s - Transitioning to RED ALERT");
                    context.setState(new RedAlertState());
                } else {
                    System.out.println("[WARNING] High temperature duration: " + (duration / 1000) + "s / 30s");
                }
            }
        } else {
            params.highTempStartTime = 0;
        }
    }

    @Override
    public String getStateName() {
        return "ALERTA_AMARELO";
    }

    @Override
    public void enterState(NuclearPlantContext context) {
        System.out.println("[STATE] Entering YELLOW ALERT - Elevated temperature detected");
    }

    @Override
    public void exitState(NuclearPlantContext context) {
        System.out.println("[STATE] Exiting YELLOW ALERT");
    }
}
