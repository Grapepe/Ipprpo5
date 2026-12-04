package org.example.observer;

public class ConsoleLogListener implements ProcessingListener {
    @Override
    public void onStrategyCompleted(String strategyName, int linesCount) {
        System.out.println("[LOG] Обработка завершена: " + strategyName + " (строк в результате: " + linesCount + ")");
    }
}
