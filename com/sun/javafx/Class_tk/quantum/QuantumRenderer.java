package com.sun.javafx.tk.quantum;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/quantum/QuantumRenderer.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class QuantumRenderer extends java.util.concurrent.ThreadPoolExecutor {

    // ========== ПОЛЯ ==========
    private static boolean usePurgatory;
    private static final java.util.concurrent.atomic.AtomicReference instanceReference;
    private java.lang.Thread _renderer;
    private java.lang.Throwable _initThrowable;
    private java.util.concurrent.CountDownLatch initLatch;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    private QuantumRenderer() {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.concurrent.LinkedBlockingQueue.<init>, java.util.concurrent.ThreadPoolExecutor.<init>, java.util.concurrent.CountDownLatch.<init>, com.sun.javafx.tk.quantum.QuantumRenderer$QuantumThreadFactory.<init>, com.sun.javafx.tk.quantum.QuantumRenderer.setThreadFactory
        // Доступ к полям: java.util.concurrent.TimeUnit.MILLISECONDS, com.sun.javafx.tk.quantum.QuantumRenderer._initThrowable, com.sun.javafx.tk.quantum.QuantumRenderer.initLatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.Throwable initThrowable() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumRenderer._initThrowable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void setInitThrowable(java.lang.Throwable arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumRenderer._initThrowable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void createResourceFactory() {
        // Байткод инструкций: 32
        // Вызовы методов: java.util.concurrent.CountDownLatch.<init>, com.sun.javafx.tk.RenderJob.<init>, com.sun.javafx.tk.quantum.QuantumRenderer.submit, java.util.concurrent.CountDownLatch.await, java.lang.Throwable.printStackTrace
        // Доступ к полям: java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void disposePresentable(com.sun.prism.Presentable arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: java.lang.Thread.currentThread, java.lang.Object.equals, java.lang.AssertionError.<init>, com.sun.javafx.tk.RenderJob.<init>, com.sun.javafx.tk.quantum.QuantumRenderer.submit
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumRenderer.$assertionsDisabled, com.sun.javafx.tk.quantum.QuantumRenderer._renderer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void stopRenderer() {
        // Байткод инструкций: 24
        // Строковые константы: "QuantumRenderer: shutdown"
        // Вызовы методов: java.security.AccessController.doPrivileged, java.io.PrintStream.println, com.sun.javafx.tk.quantum.QuantumRenderer.isShutdown, java.lang.AssertionError.<init>, java.util.concurrent.atomic.AtomicReference.set
        // Доступ к полям: com.sun.prism.impl.PrismSettings.verbose, java.lang.System.out, com.sun.javafx.tk.quantum.QuantumRenderer.$assertionsDisabled, com.sun.javafx.tk.quantum.QuantumRenderer.instanceReference
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.util.concurrent.RunnableFuture newTaskFor(java.lang.Runnable arg0, java.lang.Object arg1) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.concurrent.Future submitRenderJob(com.sun.javafx.tk.RenderJob arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.tk.quantum.QuantumRenderer.submit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void afterExecute(java.lang.Runnable arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.concurrent.ThreadPoolExecutor.afterExecute, com.sun.glass.ui.Screen.getMainScreen, com.sun.scenario.effect.impl.prism.PrFilterContext.getInstance, com.sun.scenario.effect.impl.Renderer.getRenderer, com.sun.scenario.effect.impl.Renderer.releasePurgatory
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumRenderer.usePurgatory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void checkRendererIdle() {
        // Байткод инструкций: 71
        // Вызовы методов: com.sun.javafx.tk.quantum.PaintCollector.getInstance, java.util.concurrent.locks.ReentrantLock.isLocked, java.util.concurrent.locks.ReentrantLock.isHeldByCurrentThread, com.sun.javafx.tk.quantum.PaintCollector.hasDirty, java.io.PrintStream.println и другие...
        // Доступ к полям: com.sun.prism.impl.PrismSettings.threadCheck, com.sun.javafx.tk.quantum.ViewPainter.renderLock, java.lang.System.err, com.sun.javafx.tk.quantum.QuantumRenderer._renderer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static synchronized com.sun.javafx.tk.quantum.QuantumRenderer getInstance() {
        // Байткод инструкций: 78
        // Строковые константы: "Cannot initialize a graphics p...", "Could not initialize prism too..."
        // Вызовы методов: java.util.concurrent.atomic.AtomicReference.get, com.sun.javafx.tk.quantum.QuantumRenderer.<init>, com.sun.javafx.tk.quantum.QuantumRenderer.prestartCoreThread, java.util.concurrent.CountDownLatch.await, com.sun.javafx.tk.quantum.QuantumRenderer.setInitThrowable и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumRenderer.instanceReference, com.sun.javafx.tk.quantum.QuantumRenderer.initLatch, com.sun.prism.impl.PrismSettings.verbose, com.sun.prism.impl.PrismSettings.noFallback, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Void lambda$stopRenderer$4() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.tk.quantum.QuantumRenderer.shutdown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$disposePresentable$3(com.sun.prism.GraphicsResource arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.prism.GraphicsResource.dispose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$createResourceFactory$2() {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.prism.GraphicsPipeline.getDefaultResourceFactory, java.lang.AssertionError.<init>
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumRenderer.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$createResourceFactory$1(java.util.concurrent.CountDownLatch arg0, com.sun.javafx.tk.RenderJob arg1) {
        // Байткод инструкций: 3
        // Вызовы методов: java.util.concurrent.CountDownLatch.countDown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.Boolean lambda$static$0() {
        // Байткод инструкций: 4
        // Строковые константы: "decora.purgatory"
        // Вызовы методов: java.lang.Boolean.getBoolean, java.lang.Boolean.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
