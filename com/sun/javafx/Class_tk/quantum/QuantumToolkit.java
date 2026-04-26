package com.sun.javafx.tk.quantum;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/quantum/QuantumToolkit.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class QuantumToolkit extends com.sun.javafx.tk.Toolkit {

    // ========== ПОЛЯ ==========
    public static final boolean verbose;
    public static final boolean pulseDebug;
    private static final boolean multithreaded;
    private static boolean debug;
    private static java.lang.Integer pulseHZ;
    static final boolean liveResize;
    static final boolean drawInPaint;
    private static boolean singleThreaded;
    private static boolean noRenderJobs;
    private java.util.concurrent.atomic.AtomicBoolean toolkitRunning;
    private com.sun.javafx.tk.quantum.QuantumToolkit$PulseTask animationRunning;
    private com.sun.javafx.tk.quantum.QuantumToolkit$PulseTask nextPulseRequested;
    private java.util.concurrent.atomic.AtomicBoolean pulseRunning;
    private int inPulse;
    private java.util.concurrent.CountDownLatch launchLatch;
    final int PULSE_INTERVAL;
    final int FULLSPEED_INTERVAL = 1;
    boolean nativeSystemVsync;
    private long firstPauseRequestTime;
    private boolean pauseRequested;
    private static final long PAUSE_THRESHOLD_DURATION = 250;
    private float _maxPixelScale;
    private java.lang.Runnable pulseRunnable;
    private java.lang.Runnable userRunnable;
    private java.lang.Runnable timerRunnable;
    private com.sun.glass.ui.Timer pulseTimer;
    private java.lang.Thread shutdownHook;
    private com.sun.javafx.tk.quantum.PaintCollector collector;
    private com.sun.javafx.tk.quantum.QuantumRenderer renderer;
    private com.sun.prism.GraphicsPipeline pipeline;
    private java.lang.ClassLoader ccl;
    private java.util.HashMap eventLoopMap;
    private final com.sun.javafx.perf.PerformanceTracker perfTracker;
    private static com.sun.javafx.tk.ScreenConfigurationAccessor screenAccessor;
    private java.util.Map contextMap;
    private com.sun.scenario.DelayedRunnable animationRunnable;
    static com.sun.prism.BasicStroke tmpStroke;
    private com.sun.javafx.tk.quantum.QuantumClipboard clipboard;
    private com.sun.javafx.tk.quantum.GlassSystemMenu systemMenu;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public QuantumToolkit() {
        // Байткод инструкций: 85
        // Вызовы методов: com.sun.javafx.tk.Toolkit.<init>, java.util.concurrent.atomic.AtomicBoolean.<init>, com.sun.javafx.tk.quantum.QuantumToolkit$PulseTask.<init>, java.util.concurrent.CountDownLatch.<init>, java.util.concurrent.TimeUnit.toMillis и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.toolkitRunning, com.sun.javafx.tk.quantum.QuantumToolkit.animationRunning, com.sun.javafx.tk.quantum.QuantumToolkit.nextPulseRequested, com.sun.javafx.tk.quantum.QuantumToolkit.pulseRunning, com.sun.javafx.tk.quantum.QuantumToolkit.inPulse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean init() {
        // Байткод инструкций: 24
        // Строковые константы: "Glass/Prism Shutdown Hook"
        // Вызовы методов: com.sun.javafx.tk.quantum.QuantumRenderer.getInstance, com.sun.javafx.tk.quantum.PaintCollector.createInstance, com.sun.prism.GraphicsPipeline.getPipeline, com.sun.javafx.tk.quantum.QuantumToolkit$1.<init>, java.security.AccessController.doPrivileged
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.renderer, com.sun.javafx.tk.quantum.QuantumToolkit.collector, com.sun.javafx.tk.quantum.QuantumToolkit.pipeline, com.sun.javafx.tk.quantum.QuantumToolkit.shutdownHook
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void startup(java.lang.Runnable arg0) {
        // Байткод инструкций: 46
        // Вызовы методов: java.lang.Thread.currentThread, java.lang.Thread.getContextClassLoader, com.sun.glass.ui.Application.run, java.lang.RuntimeException.printStackTrace, java.lang.Throwable.printStackTrace
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.ccl, com.sun.javafx.tk.quantum.QuantumToolkit.userRunnable, com.sun.javafx.tk.quantum.QuantumToolkit.verbose, com.sun.javafx.tk.quantum.QuantumToolkit.launchLatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void assertToolkitRunning() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean shouldWaitForRenderingToComplete() {
        // Байткод инструкций: 8
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.multithreaded
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static void initSceneGraph() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.stage.Screen.getPrimary
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void runToolkit() {
        // Байткод инструкций: 134
        // Строковые константы: "JavaFX Application Thread", "Toolkit.startup - finished", "Toolkit.startup - finished" и еще 1
        // Вызовы методов: java.lang.Thread.currentThread, java.util.concurrent.atomic.AtomicBoolean.getAndSet, java.lang.Thread.setName, java.lang.Thread.setContextClassLoader, com.sun.javafx.tk.quantum.QuantumToolkit.setFxUserThread и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.toolkitRunning, com.sun.javafx.tk.quantum.QuantumToolkit.ccl, com.sun.javafx.tk.quantum.QuantumToolkit.renderer, com.sun.javafx.tk.quantum.QuantumToolkit.pulseRunnable, com.sun.javafx.tk.quantum.QuantumToolkit.timerRunnable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.Object runWithoutRenderLock(java.util.function.Supplier arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.concurrent.locks.ReentrantLock.isHeldByCurrentThread, java.util.concurrent.locks.ReentrantLock.unlock, java.util.function.Supplier.get, java.util.concurrent.locks.ReentrantLock.lock
        // Доступ к полям: com.sun.javafx.tk.quantum.ViewPainter.renderLock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object runWithRenderLock(java.util.function.Supplier arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.concurrent.locks.ReentrantLock.lock, java.util.function.Supplier.get, java.util.concurrent.locks.ReentrantLock.unlock
        // Доступ к полям: com.sun.javafx.tk.quantum.ViewPainter.renderLock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean hasNativeSystemVsync() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.nativeSystemVsync
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean isVsyncEnabled() {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.prism.GraphicsPipeline.isVsyncSupported
        // Доступ к полям: com.sun.prism.impl.PrismSettings.isVsyncEnabled, com.sun.javafx.tk.quantum.QuantumToolkit.pipeline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void checkFxUserThread() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.tk.Toolkit.checkFxUserThread, com.sun.javafx.tk.quantum.QuantumRenderer.checkRendererIdle
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.renderer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected static java.lang.Thread getFxUserThread() {
        // Байткод инструкций: 2
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getFxUserThread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.Future addRenderJob(com.sun.javafx.tk.RenderJob arg0) {
        // Байткод инструкций: 43
        // Вызовы методов: com.sun.javafx.tk.RenderJob.getCompletionListener, com.sun.javafx.tk.quantum.PaintRenderJob.getScene, com.sun.javafx.tk.quantum.GlassScene.setPainting, com.sun.javafx.tk.CompletionListener.done, java.lang.Throwable.printStackTrace
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.noRenderJobs, com.sun.javafx.tk.quantum.QuantumToolkit.singleThreaded, com.sun.javafx.tk.quantum.QuantumToolkit.renderer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void postPulse() {
        // Байткод инструкций: 55
        // Вызовы методов: java.util.concurrent.atomic.AtomicBoolean.get, com.sun.javafx.tk.quantum.QuantumToolkit$PulseTask.get, com.sun.javafx.tk.quantum.QuantumToolkit.setPulseRunning, com.sun.glass.ui.Application.invokeLater, java.lang.System.nanoTime и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.toolkitRunning, com.sun.javafx.tk.quantum.QuantumToolkit.animationRunning, com.sun.javafx.tk.quantum.QuantumToolkit.nextPulseRequested, com.sun.javafx.tk.quantum.QuantumToolkit.pulseRunnable, com.sun.javafx.tk.quantum.QuantumToolkit.debug
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private synchronized void pauseTimer() {
        // Байткод инструкций: 40
        // Числовые константы: 250
        // Вызовы методов: java.lang.System.currentTimeMillis, com.sun.glass.ui.Timer.pause, java.lang.System.nanoTime, com.sun.javafx.tk.quantum.QuantumToolkit.pulseString, java.io.PrintStream.println
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.pauseRequested, com.sun.javafx.tk.quantum.QuantumToolkit.firstPauseRequestTime, com.sun.javafx.tk.quantum.QuantumToolkit.pulseTimer, com.sun.javafx.tk.quantum.QuantumToolkit.debug, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private synchronized void resumeTimer() {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.glass.ui.Timer.resume
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.pauseRequested, com.sun.javafx.tk.quantum.QuantumToolkit.pulseTimer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.String pulseString() {
        // Байткод инструкций: 38
        // Строковые константы: "T", "t", "A" и еще 5
        // Вызовы методов: java.util.concurrent.atomic.AtomicBoolean.get, com.sun.javafx.tk.quantum.QuantumToolkit$PulseTask.get
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.toolkitRunning, com.sun.javafx.tk.quantum.QuantumToolkit.animationRunning, com.sun.javafx.tk.quantum.QuantumToolkit.pulseRunning, com.sun.javafx.tk.quantum.QuantumToolkit.nextPulseRequested
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean setPulseRunning() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.atomic.AtomicBoolean.getAndSet
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.pulseRunning
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void endPulseRunning() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.concurrent.atomic.AtomicBoolean.set, java.lang.System.nanoTime, java.io.PrintStream.println
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.pulseRunning, com.sun.javafx.tk.quantum.QuantumToolkit.debug, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void pulseFromQueue() {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.javafx.tk.quantum.QuantumToolkit.pulse, com.sun.javafx.tk.quantum.QuantumToolkit.endPulseRunning
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void pulse() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.tk.quantum.QuantumToolkit.pulse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void pulse(boolean arg0) {
        // Байткод инструкций: 83
        // Вызовы методов: com.sun.javafx.logging.PulseLogger.pulseStart, java.util.concurrent.atomic.AtomicBoolean.get, com.sun.javafx.logging.PulseLogger.pulseEnd, com.sun.javafx.tk.quantum.QuantumToolkit$PulseTask.set, com.sun.scenario.DelayedRunnable.run и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.inPulse, com.sun.javafx.logging.PulseLogger.PULSE_LOGGING_ENABLED, com.sun.javafx.tk.quantum.QuantumToolkit.toolkitRunning, com.sun.javafx.tk.quantum.QuantumToolkit.nextPulseRequested, com.sun.javafx.tk.quantum.QuantumToolkit.animationRunnable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void vsyncHint() {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.javafx.tk.quantum.QuantumToolkit.isVsyncEnabled, java.lang.System.nanoTime, java.io.PrintStream.println, com.sun.javafx.tk.quantum.QuantumToolkit.postPulse
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.debug, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.tk.AppletWindow createAppletWindow(long arg0, java.lang.String arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.javafx.tk.quantum.GlassAppletWindow.<init>, com.sun.javafx.tk.quantum.WindowStage.setAppletWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void closeAppletWindow() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.tk.quantum.WindowStage.getAppletWindow, com.sun.javafx.tk.quantum.GlassAppletWindow.dispose, com.sun.javafx.tk.quantum.WindowStage.setAppletWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.tk.TKStage createTKStage(javafx.stage.Window arg0, boolean arg1, javafx.stage.StageStyle arg2, boolean arg3, javafx.stage.Modality arg4, com.sun.javafx.tk.TKStage arg5, boolean arg6, java.security.AccessControlContext arg7) {
        // Байткод инструкций: 29
        // Вызовы методов: com.sun.javafx.tk.quantum.QuantumToolkit.assertToolkitRunning, com.sun.javafx.tk.quantum.WindowStage.<init>, com.sun.javafx.tk.quantum.WindowStage.setSecurityContext, com.sun.javafx.tk.quantum.WindowStage.setIsPrimary, com.sun.javafx.tk.quantum.WindowStage.setRTL
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.systemMenu
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean canStartNestedEventLoop() {
        // Байткод инструкций: 9
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.inPulse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object enterNestedEventLoop(java.lang.Object arg0) {
        // Байткод инструкций: 59
        // Строковые константы: "Cannot enter nested loop durin..."
        // Вызовы методов: com.sun.javafx.tk.quantum.QuantumToolkit.checkFxUserThread, java.lang.NullPointerException.<init>, com.sun.javafx.tk.quantum.QuantumToolkit.canStartNestedEventLoop, java.lang.IllegalStateException.<init>, java.util.HashMap.<init> и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.eventLoopMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void exitNestedEventLoop(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: com.sun.javafx.tk.quantum.QuantumToolkit.checkFxUserThread, java.lang.NullPointerException.<init>, java.util.HashMap.containsKey, java.lang.IllegalArgumentException.<init>, java.util.HashMap.get
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.eventLoopMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void exitAllNestedEventLoops() {
        // Байткод инструкций: 27
        // Вызовы методов: com.sun.javafx.tk.quantum.QuantumToolkit.checkFxUserThread, java.util.HashMap.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.eventLoopMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.tk.TKStage createTKPopupStage(javafx.stage.Window arg0, javafx.stage.StageStyle arg1, com.sun.javafx.tk.TKStage arg2, java.security.AccessControlContext arg3) {
        // Байткод инструкций: 34
        // Вызовы методов: com.sun.javafx.tk.quantum.QuantumToolkit.assertToolkitRunning, com.sun.javafx.tk.quantum.WindowStage.isSecurityDialog, com.sun.javafx.tk.quantum.WindowStage.<init>, com.sun.javafx.tk.quantum.WindowStage.setSecurityContext, com.sun.javafx.tk.quantum.WindowStage.setIsPopup
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.systemMenu
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.tk.TKStage createTKEmbeddedStage(com.sun.javafx.embed.HostInterface arg0, java.security.AccessControlContext arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.tk.quantum.QuantumToolkit.assertToolkitRunning, com.sun.javafx.tk.quantum.EmbeddedStage.<init>, com.sun.javafx.tk.quantum.EmbeddedStage.setSecurityContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.tk.ScreenConfigurationAccessor setScreenConfigurationListener(com.sun.javafx.tk.TKScreenConfigurationListener arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.tk.quantum.QuantumToolkit$4.<init>, com.sun.glass.ui.Screen.setEventHandler
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.screenAccessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void assignScreensAdapters() {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.prism.GraphicsPipeline.getPipeline, com.sun.glass.ui.Screen.getScreens, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void notifyScreenListener(com.sun.javafx.tk.TKScreenConfigurationListener arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.tk.quantum.QuantumToolkit.assignScreensAdapters, com.sun.javafx.tk.TKScreenConfigurationListener.screenConfigurationChanged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getPrimaryScreen() {
        // Байткод инструкций: 2
        // Вызовы методов: com.sun.glass.ui.Screen.getMainScreen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getScreens() {
        // Байткод инструкций: 2
        // Вызовы методов: com.sun.glass.ui.Screen.getScreens
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.tk.ScreenConfigurationAccessor getScreenConfigurationAccessor() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.screenAccessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.perf.PerformanceTracker getPerformanceTracker() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.perfTracker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.perf.PerformanceTracker createPerformanceTracker() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.tk.quantum.PerformanceTrackerImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private float getMaxRenderScale() {
        // Байткод инструкций: 37
        // Вызовы методов: com.sun.javafx.tk.quantum.QuantumToolkit.getScreens, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.sun.glass.ui.Screen.getRecommendedOutputScaleX
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit._maxPixelScale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public com.sun.javafx.tk.ImageLoader loadImage(java.lang.String arg0, double arg1, double arg2, boolean arg3, boolean arg4) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.tk.quantum.QuantumToolkit.getMaxRenderScale, com.sun.javafx.tk.quantum.PrismImageLoader2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.tk.ImageLoader loadImage(java.io.InputStream arg0, double arg1, double arg2, boolean arg3, boolean arg4) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.tk.quantum.PrismImageLoader2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.runtime.async.AbstractRemoteResource loadImageAsync(com.sun.javafx.runtime.async.AsyncOperationListener arg0, java.lang.String arg1, double arg2, double arg3, boolean arg4, boolean arg5) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.javafx.tk.quantum.PrismImageLoader2$AsyncImageLoader.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void defer(java.lang.Runnable arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.concurrent.atomic.AtomicBoolean.get, com.sun.glass.ui.Application.invokeLater
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.toolkitRunning
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void exit() {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.javafx.tk.quantum.QuantumToolkit.checkFxUserThread, com.sun.glass.ui.Timer.stop, com.sun.javafx.tk.quantum.PaintCollector.getInstance, com.sun.javafx.tk.quantum.PaintCollector.waitForRenderingToComplete, com.sun.javafx.tk.quantum.QuantumToolkit.notifyShutdownHooks
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.pulseTimer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void dispose() {
        // Байткод инструкций: 23
        // Вызовы методов: java.util.concurrent.atomic.AtomicBoolean.compareAndSet, com.sun.glass.ui.Timer.stop, com.sun.javafx.tk.quantum.QuantumRenderer.stopRenderer, java.security.AccessController.doPrivileged
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.toolkitRunning, com.sun.javafx.tk.quantum.QuantumToolkit.pulseTimer, com.sun.javafx.tk.quantum.QuantumToolkit.renderer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isForwardTraversalKey(javafx.scene.input.KeyEvent arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: javafx.scene.input.KeyEvent.getCode, javafx.scene.input.KeyEvent.getEventType, javafx.scene.input.KeyEvent.isShiftDown
        // Доступ к полям: javafx.scene.input.KeyCode.TAB, javafx.scene.input.KeyEvent.KEY_PRESSED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isBackwardTraversalKey(javafx.scene.input.KeyEvent arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: javafx.scene.input.KeyEvent.getCode, javafx.scene.input.KeyEvent.getEventType, javafx.scene.input.KeyEvent.isShiftDown
        // Доступ к полям: javafx.scene.input.KeyCode.TAB, javafx.scene.input.KeyEvent.KEY_PRESSED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Map getContextMap() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.contextMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getRefreshRate() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Integer.intValue
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.pulseHZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setAnimationRunnable(com.sun.scenario.DelayedRunnable arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.tk.quantum.QuantumToolkit$PulseTask.set
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.animationRunning, com.sun.javafx.tk.quantum.QuantumToolkit.animationRunnable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void requestNextPulse() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.tk.quantum.QuantumToolkit$PulseTask.set
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.nextPulseRequested
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void waitFor(com.sun.javafx.tk.Toolkit$Task arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.tk.Toolkit$Task.isFinished
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.Object createColorPaint(javafx.scene.paint.Color arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: javafx.scene.paint.Color.getRed, javafx.scene.paint.Color.getGreen, javafx.scene.paint.Color.getBlue, javafx.scene.paint.Color.getOpacity, com.sun.prism.paint.Color.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.prism.paint.Color toPrismColor(javafx.scene.paint.Color arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getPaintAccessor, com.sun.javafx.tk.Toolkit$PaintAccessor.getPlatformPaint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.List convertStops(java.util.List arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: java.util.List.size, java.util.ArrayList.<init>, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object createLinearGradientPaint(javafx.scene.paint.LinearGradient arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: javafx.scene.paint.LinearGradient.getCycleMethod, javafx.scene.paint.LinearGradient.getStops, com.sun.javafx.tk.quantum.QuantumToolkit.convertStops, javafx.scene.paint.LinearGradient.getStartX, javafx.scene.paint.LinearGradient.getStartY
        // Доступ к полям: javafx.scene.paint.CycleMethod.NO_CYCLE, javafx.scene.paint.CycleMethod.REFLECT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object createRadialGradientPaint(javafx.scene.paint.RadialGradient arg0) {
        // Байткод инструкций: 58
        // Вызовы методов: javafx.scene.paint.RadialGradient.getCenterX, javafx.scene.paint.RadialGradient.getCenterY, javafx.scene.paint.RadialGradient.getFocusAngle, javafx.scene.paint.RadialGradient.getFocusDistance, javafx.scene.paint.RadialGradient.getCycleMethod и другие...
        // Доступ к полям: javafx.scene.paint.CycleMethod.NO_CYCLE, javafx.scene.paint.CycleMethod.REFLECT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object createImagePatternPaint(javafx.scene.paint.ImagePattern arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: javafx.scene.paint.ImagePattern.getImage, com.sun.javafx.tk.Toolkit.getImageAccessor, com.sun.javafx.tk.Toolkit$ImageAccessor.getPlatformImage, javafx.scene.paint.ImagePattern.getX, javafx.scene.paint.ImagePattern.getY
        // Доступ к полям: com.sun.prism.paint.Color.TRANSPARENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void initStroke(javafx.scene.shape.StrokeType arg0, double arg1, javafx.scene.shape.StrokeLineCap arg2, javafx.scene.shape.StrokeLineJoin arg3, float arg4, float[] arg5, float arg6) {
        // Байткод инструкций: 77
        // Вызовы методов: com.sun.prism.BasicStroke.set и другие...
        // Доступ к полям: javafx.scene.shape.StrokeType.CENTERED, javafx.scene.shape.StrokeType.INSIDE, javafx.scene.shape.StrokeLineCap.BUTT, javafx.scene.shape.StrokeLineCap.SQUARE, javafx.scene.shape.StrokeLineJoin.BEVEL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void accumulateStrokeBounds(com.sun.javafx.geom.Shape arg0, float[] arg1, javafx.scene.shape.StrokeType arg2, double arg3, javafx.scene.shape.StrokeLineCap arg4, javafx.scene.shape.StrokeLineJoin arg5, float arg6, com.sun.javafx.geom.transform.BaseTransform arg7) {
        // Байткод инструкций: 27
        // Вызовы методов: com.sun.javafx.tk.quantum.QuantumToolkit.initStroke, com.sun.javafx.geom.transform.BaseTransform.isTranslateOrIdentity, com.sun.prism.BasicStroke.accumulateShapeBounds, com.sun.prism.BasicStroke.createStrokedShape, com.sun.javafx.geom.Shape.accumulate
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.tmpStroke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean strokeContains(com.sun.javafx.geom.Shape arg0, double arg1, double arg2, javafx.scene.shape.StrokeType arg3, double arg4, javafx.scene.shape.StrokeLineCap arg5, javafx.scene.shape.StrokeLineJoin arg6, float arg7) {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.javafx.tk.quantum.QuantumToolkit.initStroke, com.sun.prism.BasicStroke.createStrokedShape, com.sun.javafx.geom.Shape.contains
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.tmpStroke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.javafx.geom.Shape createStrokedShape(com.sun.javafx.geom.Shape arg0, javafx.scene.shape.StrokeType arg1, double arg2, javafx.scene.shape.StrokeLineCap arg3, javafx.scene.shape.StrokeLineJoin arg4, float arg5, float[] arg6, float arg7) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.tk.quantum.QuantumToolkit.initStroke, com.sun.prism.BasicStroke.createStrokedShape
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.tmpStroke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Dimension2D getBestCursorSize(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.tk.quantum.CursorUtils.getBestCursorSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getMaximumCursorColors() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getKeyCodeForChar(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, com.sun.glass.events.KeyEvent.getKeyCodeForChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public javafx.scene.shape.PathElement[] convertShapeToFXPath(java.lang.Object arg0) {
        // Байткод инструкций: 151
        // Вызовы методов: java.util.ArrayList.<init>, com.sun.javafx.geom.Shape.getPathIterator, com.sun.javafx.tk.quantum.PathIteratorHelper.<init>, com.sun.javafx.tk.quantum.PathIteratorHelper$Struct.<init>, com.sun.javafx.tk.quantum.PathIteratorHelper.isDone и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.PathIteratorHelper$Struct.f0, com.sun.javafx.tk.quantum.PathIteratorHelper$Struct.f1, com.sun.javafx.tk.quantum.PathIteratorHelper$Struct.f2, com.sun.javafx.tk.quantum.PathIteratorHelper$Struct.f3, com.sun.javafx.tk.quantum.PathIteratorHelper$Struct.f4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.effect.Filterable toFilterable(javafx.scene.image.Image arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getImageAccessor, com.sun.javafx.tk.Toolkit$ImageAccessor.getPlatformImage, com.sun.scenario.effect.impl.prism.PrImage.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.effect.FilterContext getFilterContext(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.scenario.effect.impl.prism.PrFilterContext.getDefaultInstance, com.sun.scenario.effect.impl.prism.PrFilterContext.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.animation.AbstractPrimaryTimer getPrimaryTimer() {
        // Байткод инструкций: 2
        // Вызовы методов: com.sun.javafx.tk.quantum.PrimaryTimer.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.tk.FontLoader getFontLoader() {
        // Байткод инструкций: 2
        // Вызовы методов: com.sun.javafx.font.PrismFontLoader.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.scene.text.TextLayoutFactory getTextLayoutFactory() {
        // Байткод инструкций: 2
        // Вызовы методов: com.sun.javafx.text.PrismTextLayoutFactory.getFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object createSVGPathObject(javafx.scene.shape.SVGPath arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: javafx.scene.shape.SVGPath.getFillRule, com.sun.javafx.geom.Path2D.<init>, javafx.scene.shape.SVGPath.getContent, com.sun.javafx.geom.Path2D.appendSVGPath
        // Доступ к полям: javafx.scene.shape.FillRule.NON_ZERO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Path2D createSVGPath2D(javafx.scene.shape.SVGPath arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: javafx.scene.shape.SVGPath.getFillRule, com.sun.javafx.geom.Path2D.<init>, javafx.scene.shape.SVGPath.getContent, com.sun.javafx.geom.Path2D.appendSVGPath
        // Доступ к полям: javafx.scene.shape.FillRule.NON_ZERO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean imageContains(java.lang.Object arg0, float arg1, float arg2) {
        // Байткод инструкций: 141
        // Числовые константы: -16777216
        // Вызовы методов: com.sun.prism.Image.getMinX, com.sun.prism.Image.getMinY, com.sun.prism.Image.isOpaque, com.sun.prism.Image.getPixelFormat, com.sun.prism.Image.getPixelBuffer и другие...
        // Доступ к полям: com.sun.prism.PixelFormat.INT_ARGB_PRE, com.sun.prism.PixelFormat.BYTE_BGRA_PRE, com.sun.prism.PixelFormat.BYTE_ALPHA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isNestedLoopRunning() {
        // Байткод инструкций: 2
        // Вызовы методов: com.sun.glass.ui.Application.isNestedLoopRunning
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isSupported(javafx.application.ConditionalFeature arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: javafx.application.ConditionalFeature.ordinal, com.sun.prism.GraphicsPipeline.getPipeline, com.sun.prism.GraphicsPipeline.is3DSupported, com.sun.prism.GraphicsPipeline.isEffectSupported, com.sun.glass.ui.Application.GetApplication и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit$6.$SwitchMap$javafx$application$ConditionalFeature
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isMSAASupported() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.prism.GraphicsPipeline.getPipeline, com.sun.prism.GraphicsPipeline.isMSAASupported
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private int toGlassKeyCode(javafx.scene.input.KeyCode arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.input.KeyCode.ordinal
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit$6.$SwitchMap$javafx$scene$input$KeyCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.Optional isKeyLocked(javafx.scene.input.KeyCode arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.glass.ui.Application.GetApplication, com.sun.javafx.tk.quantum.QuantumToolkit.toGlassKeyCode, com.sun.glass.ui.Application.isKeyLocked
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static javafx.scene.input.TransferMode clipboardActionToTransferMode(int arg0) {
        // Байткод инструкций: 20
        // Доступ к полям: javafx.scene.input.TransferMode.COPY, javafx.scene.input.TransferMode.MOVE, javafx.scene.input.TransferMode.LINK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.tk.TKClipboard getSystemClipboard() {
        // Байткод инструкций: 14
        // Строковые константы: "SYSTEM"
        // Вызовы методов: com.sun.glass.ui.ClipboardAssistance.<init>, com.sun.javafx.tk.quantum.QuantumClipboard.getClipboardInstance
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.clipboard
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.tk.TKSystemMenu getSystemMenu() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.systemMenu
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.tk.TKClipboard getNamedClipboard(java.lang.String arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void startDrag(com.sun.javafx.tk.TKScene arg0, java.util.Set arg1, com.sun.javafx.tk.TKDragSourceListener arg2, javafx.scene.input.Dragboard arg3) {
        // Байткод инструкций: 26
        // Строковые константы: "dragboard should not be null"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.sun.javafx.tk.quantum.GlassScene.setTKDragSourceListener, com.sun.javafx.scene.input.DragboardHelper.getPeer, com.sun.javafx.tk.quantum.QuantumClipboard.setSupportedTransferMode, com.sun.javafx.tk.quantum.QuantumClipboard.flush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void enableDrop(com.sun.javafx.tk.TKScene arg0, com.sun.javafx.tk.TKDropTargetListener arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.AssertionError.<init>, com.sun.javafx.tk.quantum.GlassScene.setTKDropTargetListener
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerDragGestureListener(com.sun.javafx.tk.TKScene arg0, java.util.Set arg1, com.sun.javafx.tk.TKDragGestureListener arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.AssertionError.<init>, com.sun.javafx.tk.quantum.GlassScene.setTKDragGestureListener
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void installInputMethodRequests(com.sun.javafx.tk.TKScene arg0, javafx.scene.input.InputMethodRequests arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.AssertionError.<init>, com.sun.javafx.tk.quantum.GlassScene.setInputMethodRequests
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.tk.ImageLoader loadPlatformImage(java.lang.Object arg0) {
        // Байткод инструкций: 32
        // Строковые константы: "unsupported class for loadPlat..."
        // Вызовы методов: com.sun.javafx.tk.quantum.QuantumToolkit$QuantumImage.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.tk.PlatformImage createPlatformImage(int arg0, int arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: java.nio.ByteBuffer.allocate, com.sun.prism.Image.fromByteBgraPreData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object renderToImage(com.sun.javafx.tk.Toolkit$ImageRenderingContext arg0) {
        // Байткод инструкций: 59
        // Вызовы методов: com.sun.javafx.tk.quantum.QuantumToolkit$5.<init>, com.sun.javafx.tk.RenderJob.<init>, java.util.concurrent.CountDownLatch.<init>, com.sun.javafx.tk.RenderJob.setCompletionListener, com.sun.javafx.tk.quantum.QuantumToolkit.addRenderJob и другие...
        // Доступ к полям: com.sun.javafx.tk.Toolkit$ImageRenderingContext.platformImage, com.sun.javafx.tk.Toolkit$ImageRenderingContext.platformPaint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.glass.ui.CommonDialogs$FileChooserResult showFileChooser(com.sun.javafx.tk.TKStage arg0, java.lang.String arg1, java.io.File arg2, java.lang.String arg3, com.sun.javafx.tk.FileChooserType arg4, java.util.List arg5, javafx.stage.FileChooser$ExtensionFilter arg6) {
        // Байткод инструкций: 63
        // Вызовы методов: com.sun.javafx.tk.quantum.QuantumToolkit.blockOwnerStage, com.sun.javafx.tk.quantum.WindowStage.getPlatformWindow, com.sun.javafx.tk.quantum.QuantumToolkit.convertExtensionFilters, java.util.List.indexOf, com.sun.glass.ui.CommonDialogs.showFileChooser и другие...
        // Доступ к полям: com.sun.javafx.tk.FileChooserType.SAVE, com.sun.javafx.tk.FileChooserType.OPEN_MULTIPLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.io.File showDirectoryChooser(com.sun.javafx.tk.TKStage arg0, java.lang.String arg1, java.io.File arg2) {
        // Байткод инструкций: 41
        // Вызовы методов: com.sun.javafx.tk.quantum.QuantumToolkit.blockOwnerStage, com.sun.javafx.tk.quantum.WindowStage.getPlatformWindow, com.sun.glass.ui.CommonDialogs.showFolderChooser, com.sun.javafx.tk.quantum.WindowStage.setEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.tk.quantum.WindowStage blockOwnerStage(com.sun.javafx.tk.TKStage arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.javafx.tk.quantum.WindowStage.getOwner, com.sun.javafx.tk.quantum.WindowStage.setEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.List convertExtensionFilters(java.util.List arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: java.util.List.size, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, javafx.stage.FileChooser$ExtensionFilter.getDescription
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long getMultiClickTime() {
        // Байткод инструкций: 2
        // Вызовы методов: com.sun.glass.ui.View.getMultiClickTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int getMultiClickMaxX() {
        // Байткод инструкций: 2
        // Вызовы методов: com.sun.glass.ui.View.getMultiClickMaxX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getMultiClickMaxY() {
        // Байткод инструкций: 2
        // Вызовы методов: com.sun.glass.ui.View.getMultiClickMaxY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getThemeName() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.glass.ui.Application.GetApplication, com.sun.glass.ui.Application.getHighContrastTheme
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.glass.ui.GlassRobot createRobot() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.glass.ui.Application.GetApplication, com.sun.glass.ui.Application.createRobot
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.runtime.async.AsyncOperation loadImageAsync(com.sun.javafx.runtime.async.AsyncOperationListener arg0, java.lang.String arg1, double arg2, double arg3, boolean arg4, boolean arg5) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.tk.quantum.QuantumToolkit.loadImageAsync
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$renderToImage$15(java.util.concurrent.CountDownLatch arg0, com.sun.javafx.tk.RenderJob arg1) {
        // Байткод инструкций: 3
        // Вызовы методов: java.util.concurrent.CountDownLatch.countDown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Void lambda$dispose$14() {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Runtime.getRuntime, java.lang.Runtime.removeShutdownHook
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.shutdownHook
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object lambda$exit$13() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.glass.ui.Application.GetApplication, com.sun.glass.ui.Application.terminate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$runToolkit$12() {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.tk.quantum.QuantumToolkit.postPulse, java.lang.Throwable.printStackTrace
        // Доступ к полям: java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$runToolkit$11() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.tk.quantum.QuantumToolkit.pulseFromQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$startup$10() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.tk.quantum.QuantumToolkit.runToolkit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Void lambda$init$9() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Runtime.getRuntime, java.lang.Runtime.addShutdownHook
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.shutdownHook
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Boolean lambda$static$8() {
        // Байткод инструкций: 13
        // Строковые константы: "quantum.norenderjobs", "Warning: Quantum will not subm..."
        // Вызовы методов: java.lang.Boolean.getBoolean, java.lang.Boolean.valueOf, java.lang.Boolean.booleanValue, java.io.PrintStream.println
        // Доступ к полям: java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Boolean lambda$static$7() {
        // Байткод инструкций: 13
        // Строковые константы: "quantum.singlethreaded", "Warning: Single GUI Threadiong..."
        // Вызовы методов: java.lang.Boolean.getBoolean, java.lang.Boolean.valueOf, java.lang.Boolean.booleanValue, java.io.PrintStream.println
        // Доступ к полям: java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Boolean lambda$static$6() {
        // Байткод инструкций: 22
        // Строковые константы: "swt", "glass.platform", "true" и еще 3
        // Вызовы методов: java.lang.System.getProperty, java.lang.String.equals, com.sun.javafx.PlatformUtil.isMac, java.lang.Boolean.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Boolean lambda$static$5() {
        // Байткод инструкций: 25
        // Строковые константы: "swt", "glass.platform", "true" и еще 3
        // Вызовы методов: java.lang.System.getProperty, java.lang.String.equals, com.sun.javafx.PlatformUtil.isMac, com.sun.javafx.PlatformUtil.isWindows, java.lang.Boolean.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Integer lambda$static$4() {
        // Байткод инструкций: 3
        // Строковые константы: "javafx.animation.pulse"
        // Вызовы методов: java.lang.Integer.getInteger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Boolean lambda$static$3() {
        // Байткод инструкций: 4
        // Строковые константы: "quantum.debug"
        // Вызовы методов: java.lang.Boolean.getBoolean, java.lang.Boolean.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Boolean lambda$static$2() {
        // Байткод инструкций: 27
        // Строковые константы: "quantum.multithreaded", "Multi-Threading Enabled", "Multi-Threading Disabled"
        // Вызовы методов: java.lang.System.getProperty, java.lang.Boolean.valueOf, java.lang.Boolean.parseBoolean, java.io.PrintStream.println
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumToolkit.verbose, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Boolean lambda$static$1() {
        // Байткод инструкций: 4
        // Строковые константы: "quantum.pulse"
        // Вызовы методов: java.lang.Boolean.getBoolean, java.lang.Boolean.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Boolean lambda$static$0() {
        // Байткод инструкций: 4
        // Строковые константы: "quantum.verbose"
        // Вызовы методов: java.lang.Boolean.getBoolean, java.lang.Boolean.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
