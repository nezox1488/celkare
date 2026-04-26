package com.sun.javafx.perf;

// Декомпилировано с демаппингом из: com/sun/javafx/perf/PerformanceTracker.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class PerformanceTracker {

    // ========== ПОЛЯ ==========
    private static com.sun.javafx.perf.PerformanceTracker$SceneAccessor sceneAccessor;
    private boolean perfLoggingEnabled;
    private boolean firstPulse;
    private float instantFPS;
    private int instantFPSFrames;
    private long instantFPSStartTime;
    private long avgStartTime;
    private int avgFramesTotal;
    private float instantPulses;
    private int instantPulsesFrames;
    private long instantPulsesStartTime;
    private long avgPulsesStartTime;
    private int avgPulsesTotal;
    private java.lang.Runnable onPulse;
    private java.lang.Runnable onFirstPulse;
    private java.lang.Runnable onRenderedFrameTask;

    // ========== МЕТОДЫ ==========

    public PerformanceTracker() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.javafx.perf.PerformanceTracker.firstPulse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isLoggingEnabled() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.getPerformanceTracker
        // Доступ к полям: com.sun.javafx.perf.PerformanceTracker.perfLoggingEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static com.sun.javafx.perf.PerformanceTracker getSceneTracker(javafx.scene.Scene arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.javafx.perf.PerformanceTracker$SceneAccessor.getPerfTracker, com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.createPerformanceTracker, com.sun.javafx.perf.PerformanceTracker$SceneAccessor.setPerfTracker
        // Доступ к полям: com.sun.javafx.perf.PerformanceTracker.sceneAccessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void releaseSceneTracker(javafx.scene.Scene arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.perf.PerformanceTracker$SceneAccessor.setPerfTracker
        // Доступ к полям: com.sun.javafx.perf.PerformanceTracker.sceneAccessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void setSceneAccessor(com.sun.javafx.perf.PerformanceTracker$SceneAccessor arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.perf.PerformanceTracker.sceneAccessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void logEvent(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.getPerformanceTracker, com.sun.javafx.perf.PerformanceTracker.doLogEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void outputLog() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.getPerformanceTracker, com.sun.javafx.perf.PerformanceTracker.doOutputLog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean isPerfLoggingEnabled() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.perf.PerformanceTracker.perfLoggingEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void setPerfLoggingEnabled(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.perf.PerformanceTracker.perfLoggingEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract long nanoTime();

    public abstract void doOutputLog();

    public abstract void doLogEvent(java.lang.String arg0);

    public synchronized float getInstantFPS() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.perf.PerformanceTracker.instantFPS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public synchronized float getAverageFPS() {
        // Байткод инструкций: 23
        // Числовые константы: 1.0E9
        // Вызовы методов: com.sun.javafx.perf.PerformanceTracker.nanoTime, com.sun.javafx.perf.PerformanceTracker.getInstantFPS
        // Доступ к полям: com.sun.javafx.perf.PerformanceTracker.avgStartTime, com.sun.javafx.perf.PerformanceTracker.avgFramesTotal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public synchronized void resetAverageFPS() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.perf.PerformanceTracker.nanoTime
        // Доступ к полям: com.sun.javafx.perf.PerformanceTracker.avgStartTime, com.sun.javafx.perf.PerformanceTracker.avgFramesTotal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getInstantPulses() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.perf.PerformanceTracker.instantPulses
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getAveragePulses() {
        // Байткод инструкций: 23
        // Числовые константы: 1.0E9
        // Вызовы методов: com.sun.javafx.perf.PerformanceTracker.nanoTime, com.sun.javafx.perf.PerformanceTracker.getInstantPulses
        // Доступ к полям: com.sun.javafx.perf.PerformanceTracker.avgPulsesStartTime, com.sun.javafx.perf.PerformanceTracker.avgPulsesTotal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void resetAveragePulses() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.perf.PerformanceTracker.nanoTime
        // Доступ к полям: com.sun.javafx.perf.PerformanceTracker.avgPulsesStartTime, com.sun.javafx.perf.PerformanceTracker.avgPulsesTotal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void pulse() {
        // Байткод инструкций: 32
        // Строковые константы: "first repaint"
        // Вызовы методов: com.sun.javafx.perf.PerformanceTracker.calcPulses, com.sun.javafx.perf.PerformanceTracker.updateInstantFps, com.sun.javafx.perf.PerformanceTracker.doLogEvent, com.sun.javafx.perf.PerformanceTracker.resetAverageFPS, com.sun.javafx.perf.PerformanceTracker.resetAveragePulses
        // Доступ к полям: com.sun.javafx.perf.PerformanceTracker.firstPulse, com.sun.javafx.perf.PerformanceTracker.onFirstPulse, com.sun.javafx.perf.PerformanceTracker.onPulse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void frameRendered() {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.javafx.perf.PerformanceTracker.calcFPS, java.lang.Runnable.run
        // Доступ к полям: com.sun.javafx.perf.PerformanceTracker.onRenderedFrameTask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void calcPulses() {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.javafx.perf.PerformanceTracker.updateInstantPulses
        // Доступ к полям: com.sun.javafx.perf.PerformanceTracker.avgPulsesTotal, com.sun.javafx.perf.PerformanceTracker.instantPulsesFrames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private synchronized void calcFPS() {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.javafx.perf.PerformanceTracker.updateInstantFps
        // Доступ к полям: com.sun.javafx.perf.PerformanceTracker.avgFramesTotal, com.sun.javafx.perf.PerformanceTracker.instantFPSFrames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private synchronized void updateInstantFps() {
        // Байткод инструкций: 29
        // Числовые константы: 1000000000, 1.0E9
        // Вызовы методов: com.sun.javafx.perf.PerformanceTracker.nanoTime
        // Доступ к полям: com.sun.javafx.perf.PerformanceTracker.instantFPSStartTime, com.sun.javafx.perf.PerformanceTracker.instantFPSFrames, com.sun.javafx.perf.PerformanceTracker.instantFPS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void updateInstantPulses() {
        // Байткод инструкций: 29
        // Числовые константы: 1000000000, 1.0E9
        // Вызовы методов: com.sun.javafx.perf.PerformanceTracker.nanoTime
        // Доступ к полям: com.sun.javafx.perf.PerformanceTracker.instantPulsesStartTime, com.sun.javafx.perf.PerformanceTracker.instantPulsesFrames, com.sun.javafx.perf.PerformanceTracker.instantPulses
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setOnPulse(java.lang.Runnable arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.perf.PerformanceTracker.onPulse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Runnable getOnPulse() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.perf.PerformanceTracker.onPulse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setOnFirstPulse(java.lang.Runnable arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.perf.PerformanceTracker.onFirstPulse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Runnable getOnFirstPulse() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.perf.PerformanceTracker.onFirstPulse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setOnRenderedFrameTask(java.lang.Runnable arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.perf.PerformanceTracker.onRenderedFrameTask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Runnable getOnRenderedFrameTask() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.perf.PerformanceTracker.onRenderedFrameTask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
