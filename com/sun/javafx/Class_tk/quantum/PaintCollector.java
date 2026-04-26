package com.sun.javafx.tk.quantum;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/quantum/PaintCollector.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class PaintCollector implements com.sun.javafx.tk.CompletionListener {

    // ========== ПОЛЯ ==========
    private static volatile com.sun.javafx.tk.quantum.PaintCollector collector;
    private static final java.util.Comparator DIRTY_SCENE_SORTER;
    private final java.util.List dirtyScenes;
    private volatile java.util.concurrent.CountDownLatch allWorkCompletedLatch;
    private volatile boolean hasDirty;
    private final com.sun.javafx.tk.quantum.QuantumToolkit toolkit;
    private volatile boolean needsHint;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    static com.sun.javafx.tk.quantum.PaintCollector createInstance(com.sun.javafx.tk.quantum.QuantumToolkit arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.tk.quantum.PaintCollector.<init>
        // Доступ к полям: com.sun.javafx.tk.quantum.PaintCollector.collector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.sun.javafx.tk.quantum.PaintCollector getInstance() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.javafx.tk.quantum.PaintCollector.collector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private PaintCollector(com.sun.javafx.tk.quantum.QuantumToolkit arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayList.<init>, java.util.concurrent.CountDownLatch.<init>
        // Доступ к полям: com.sun.javafx.tk.quantum.PaintCollector.dirtyScenes, com.sun.javafx.tk.quantum.PaintCollector.allWorkCompletedLatch, com.sun.javafx.tk.quantum.PaintCollector.toolkit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void waitForRenderingToComplete() {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.concurrent.CountDownLatch.await
        // Доступ к полям: com.sun.javafx.tk.quantum.PaintCollector.allWorkCompletedLatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean hasDirty() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.quantum.PaintCollector.hasDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private final void setDirty(boolean arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.javafx.tk.quantum.QuantumToolkit.getToolkit, com.sun.javafx.tk.Toolkit.requestNextPulse
        // Доступ к полям: com.sun.javafx.tk.quantum.PaintCollector.hasDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void addDirtyScene(com.sun.javafx.tk.quantum.GlassScene arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.Thread.currentThread, com.sun.javafx.tk.quantum.QuantumToolkit.getFxUserThread, java.lang.AssertionError.<init>, java.lang.System.nanoTime, java.io.PrintStream.println
        // Доступ к полям: com.sun.javafx.tk.quantum.PaintCollector.$assertionsDisabled, com.sun.javafx.tk.quantum.QuantumToolkit.verbose, java.lang.System.err, com.sun.javafx.tk.quantum.PaintCollector.dirtyScenes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void removeDirtyScene(com.sun.javafx.tk.quantum.GlassScene arg0) {
        // Байткод инструкций: 43
        // Вызовы методов: java.lang.Thread.currentThread, com.sun.javafx.tk.quantum.QuantumToolkit.getFxUserThread, java.lang.AssertionError.<init>, java.io.PrintStream.println, java.util.List.remove
        // Доступ к полям: com.sun.javafx.tk.quantum.PaintCollector.$assertionsDisabled, com.sun.javafx.tk.quantum.QuantumToolkit.verbose, java.lang.System.err, com.sun.javafx.tk.quantum.PaintCollector.dirtyScenes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final com.sun.javafx.tk.CompletionListener getRendered() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void done(com.sun.javafx.tk.RenderJob arg0) {
        // Байткод инструкций: 62
        // Строковые константы: "PaintCollector: invalid Render...", "PaintCollector: null scene"
        // Вызовы методов: java.lang.Thread.currentThread, com.sun.javafx.tk.quantum.QuantumToolkit.getFxUserThread, java.lang.AssertionError.<init>, java.lang.IllegalArgumentException.<init>, com.sun.javafx.tk.quantum.PaintRenderJob.getScene и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.PaintCollector.$assertionsDisabled, com.sun.javafx.tk.quantum.PaintCollector.allWorkCompletedLatch, com.sun.javafx.tk.quantum.PaintCollector.needsHint, com.sun.javafx.tk.quantum.PaintCollector.toolkit, com.sun.javafx.logging.PulseLogger.PULSE_LOGGING_ENABLED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void liveRepaintRenderJob(com.sun.javafx.tk.quantum.ViewScene arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.javafx.tk.quantum.ViewScene.getPainter, com.sun.javafx.tk.quantum.QuantumToolkit.getToolkit, com.sun.javafx.tk.quantum.QuantumToolkit.pulse, java.util.concurrent.CountDownLatch.<init>, com.sun.javafx.tk.quantum.QuantumToolkit.runWithoutRenderLock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void renderAll() {
        // Байткод инструкций: 183
        // Вызовы методов: java.lang.Thread.currentThread, com.sun.javafx.tk.quantum.QuantumToolkit.getFxUserThread, java.lang.AssertionError.<init>, java.util.List.size, java.lang.System.nanoTime и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.PaintCollector.$assertionsDisabled, com.sun.javafx.tk.quantum.QuantumToolkit.pulseDebug, java.lang.System.err, com.sun.javafx.tk.quantum.PaintCollector.dirtyScenes, com.sun.javafx.tk.quantum.PaintCollector.hasDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.Object lambda$liveRepaintRenderJob$2(com.sun.javafx.tk.quantum.QuantumToolkit arg0, com.sun.javafx.tk.quantum.ViewPainter arg1, java.util.concurrent.CountDownLatch arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.javafx.tk.RenderJob.<init>, com.sun.javafx.tk.quantum.QuantumToolkit.addRenderJob, java.util.concurrent.CountDownLatch.await
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$liveRepaintRenderJob$1(java.util.concurrent.CountDownLatch arg0, com.sun.javafx.tk.RenderJob arg1) {
        // Байткод инструкций: 3
        // Вызовы методов: java.util.concurrent.CountDownLatch.countDown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int lambda$static$0(com.sun.javafx.tk.quantum.GlassScene arg0, com.sun.javafx.tk.quantum.GlassScene arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.javafx.tk.quantum.GlassScene.isSynchronous
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
