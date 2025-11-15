package prova.ex3;

public class NormalOperationState implements INuclearPlantState {

    @Override
    public void checkAndTransition(NuclearPlantContext context) {
        PlantParameters params = context.getParameters();

        if (params.temperature > 300.0) {
            System.out.println("[ALERT] Temperature exceeds 300°C - Transitioning to YELLOW ALERT");
            context.setState(new YellowAlertState());
        }
    }

    @Override
    public String getStateName() {
        return "OPERACAO_NORMAL";
    }

    @Override
    public void enterState(NuclearPlantContext context) {
        System.out.println("[STATE] Entering NORMAL OPERATION - All systems nominal");
        context.getParameters().highTempStartTime = 0;
    }

    @Override
    public void exitState(NuclearPlantContext context) {
        System.out.println("[STATE] Exiting NORMAL OPERATION");
    }
}
