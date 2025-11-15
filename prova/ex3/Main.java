package prova.ex3;

/**
 * QUESTÃO 3 - Implementação do Padrão State
 *
 * Padrão Utilizado: STATE PATTERN
 *
 * Justificativa:
 * O padrão State foi escolhido porque o problema requer:
 * 1. Múltiplos estados distintos com comportamentos específicos
 * 2. Transições complexas com validações (temperatura, pressão, radiação)
 * 3. Algumas transições bidirecionais, outras unidirecionais
 * 4. Prevenção de transições circulares perigosas
 * 5. Estado EMERGENCIA só acessível via ALERTA_VERMELHO
 * 6. Modo manutenção que sobrescreve estados normais
 *
 * Estrutura:
 * - INuclearPlantState (interface): Contrato para todos os estados
 * - OfflineState: Usina desligada
 * - NormalOperationState: Operação normal
 * - YellowAlertState: Alerta amarelo (temperatura > 300°C)
 * - RedAlertState: Alerta vermelho (temperatura > 400°C por 30s)
 * - EmergencyState: Emergência (falha no resfriamento)
 * - MaintenanceState: Modo manutenção (sobrescreve estados normais)
 * - NuclearPlantContext: Contexto que mantém estado atual
 * - PlantParameters: Parâmetros da usina (temp, pressão, radiação)
 *
 * Regras de Transição Implementadas:
 * ✓ OPERACAO_NORMAL → ALERTA_AMARELO: temperatura > 300°C
 * ✓ ALERTA_AMARELO → ALERTA_VERMELHO: temperatura > 400°C por mais de 30 segundos
 * ✓ ALERTA_VERMELHO → EMERGENCIA: sistema de resfriamento falhar
 * ✓ Transições bidirecionais quando condições normalizam
 * ✓ EMERGENCIA só acessível via ALERTA_VERMELHO
 * ✓ Modo MANUTENCAO pode sobrescrever qualquer estado
 */
public class Main {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=".repeat(70));
        System.out.println("QUESTÃO 3: SISTEMA DE CONTROLE DE USINA NUCLEAR");
        System.out.println("Padrão Implementado: STATE PATTERN");
        System.out.println("=".repeat(70));

        NuclearPlantContext plant = new NuclearPlantContext();

        // Demonstração 1: Iniciar usina
        System.out.println("\n" + "=".repeat(70));
        System.out.println("DEMONSTRAÇÃO 1: Iniciando a Usina");
        System.out.println("=".repeat(70));
        plant.startPlant();
        plant.updateConditions();

        // Demonstração 2: Transição para Alerta Amarelo
        System.out.println("\n" + "=".repeat(70));
        System.out.println("DEMONSTRAÇÃO 2: Temperatura Elevada → Alerta Amarelo");
        System.out.println("=".repeat(70));
        plant.setTemperature(350.0);
        plant.updateConditions();

        // Demonstração 3: Temperatura crítica (timer de 30s)
        System.out.println("\n" + "=".repeat(70));
        System.out.println("DEMONSTRAÇÃO 3: Temperatura Crítica > 400°C (iniciando timer)");
        System.out.println("=".repeat(70));
        plant.setTemperature(450.0);
        plant.updateConditions();

        // Simular passagem de tempo (vamos usar 5 segundos como exemplo ao invés de 30)
        System.out.println("\n[SIMULATION] Waiting 5 seconds to simulate timer...");
        Thread.sleep(5000);

        // Ajustar o timer manualmente para demonstração
        plant.getParameters().highTempStartTime = System.currentTimeMillis() - 31000;
        plant.updateConditions();

        // Demonstração 4: Falha no sistema de resfriamento → Emergência
        System.out.println("\n" + "=".repeat(70));
        System.out.println("DEMONSTRAÇÃO 4: Falha no Sistema de Resfriamento → Emergência");
        System.out.println("=".repeat(70));
        plant.setCoolingSystem(false);
        plant.updateConditions();

        // Demonstração 5: Modo Manutenção
        System.out.println("\n" + "=".repeat(70));
        System.out.println("DEMONSTRAÇÃO 5: Ativando Modo Manutenção");
        System.out.println("=".repeat(70));
        plant.enterMaintenanceMode();
        plant.updateConditions();

        // Demonstração 6: Saindo do Modo Manutenção
        System.out.println("\n" + "=".repeat(70));
        System.out.println("DEMONSTRAÇÃO 6: Saindo do Modo Manutenção");
        System.out.println("=".repeat(70));
        plant.exitMaintenanceMode();

        // Demonstração 7: Normalização gradual
        System.out.println("\n" + "=".repeat(70));
        System.out.println("DEMONSTRAÇÃO 7: Normalização de Sistemas");
        System.out.println("=".repeat(70));
        plant.setCoolingSystem(true);
        plant.setTemperature(250.0);
        plant.updateConditions();

        plant.setTemperature(280.0);
        plant.updateConditions();

        System.out.println("\n" + "=".repeat(70));
        System.out.println("BENEFÍCIOS DO PADRÃO STATE DEMONSTRADOS:");
        System.out.println("=".repeat(70));
        System.out.println("✓ Comportamento muda conforme estado atual da usina");
        System.out.println("✓ Transições com validações complexas (temp, pressão, radiação)");
        System.out.println("✓ Algumas transições bidirecionais (normalização de condições)");
        System.out.println("✓ Transições unidirecionais protegidas (EMERGENCIA via ALERTA_VERMELHO)");
        System.out.println("✓ Prevenção de transições perigosas");
        System.out.println("✓ Modo manutenção sobrescreve estados normais");
        System.out.println("✓ Timer para transição ALERTA_AMARELO → ALERTA_VERMELHO (30s)");
        System.out.println("=".repeat(70));
    }
}
