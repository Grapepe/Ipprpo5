package org.example.observer;

/** Наблюдатель (Observer): получает уведомления о ходе обработки данных. */
public interface ProcessingListener {
    void onStrategyCompleted(String strategyName, int linesCount);
}
