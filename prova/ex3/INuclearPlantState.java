package prova.ex3;

public interface INuclearPlantState {
    void checkAndTransition(NuclearPlantContext context);
    String getStateName();
    void enterState(NuclearPlantContext context);
    void exitState(NuclearPlantContext context);
}
