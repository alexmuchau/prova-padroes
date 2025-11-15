package prova.ex3;

public class OfflineState implements INuclearPlantState {

    @Override
    public void checkAndTransition(NuclearPlantContext context) {
        // Can only transition to Normal Operation when started
    }

    @Override
    public String getStateName() {
        return "DESLIGADA";
    }

    @Override
    public void enterState(NuclearPlantContext context) {
        System.out.println("[STATE] Entering OFFLINE state - Plant shut down");
    }

    @Override
    public void exitState(NuclearPlantContext context) {
        System.out.println("[STATE] Exiting OFFLINE state");
    }
}
