package com.sun.javafx.tk;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/Toolkit.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class Toolkit {

    // ========== ПОЛЯ ==========
    private static java.lang.String field149;
    private static com.sun.javafx.tk.Toolkit TOOLKIT;
    private static java.lang.Thread fxUserThread;
    private static final java.lang.String QUANTUM_TOOLKIT = "com.sun.javafx.tk.quantum.QuantumToolkit";
    private static final java.lang.String DEFAULT_TOOLKIT = "com.sun.javafx.tk.quantum.QuantumToolkit";
    private static final java.util.Map gradientMap;
    private static final boolean verbose;
    private static final java.lang.String[] msLibNames;
    private final java.util.Map stagePulseListeners;
    private final java.util.Map scenePulseListeners;
    private final java.util.Map postScenePulseListeners;
    private final java.util.Map toolkitListeners;
    private final java.util.Set shutdownHooks;
    private com.sun.javafx.tk.TKPulseListener lastTkPulseListener;
    private java.security.AccessControlContext lastTkPulseAcc;
    private java.util.concurrent.CountDownLatch pauseScenesLatch;
    private static com.sun.javafx.tk.Toolkit$WritableImageAccessor writableImageAccessor;
    private static com.sun.javafx.tk.Toolkit$PaintAccessor paintAccessor;
    private static com.sun.javafx.tk.Toolkit$ImageAccessor imageAccessor;

    // ========== МЕТОДЫ ==========

    private static java.lang.String lookupToolkitClass(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "prism", "com.sun.javafx.tk.quantum.Quan...", "quantum" и еще 1
        // Вызовы методов: java.lang.String.equalsIgnoreCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static synchronized void loadMSWindowsLibraries() {
        // Байткод инструкций: 34
        // Вызовы методов: com.sun.glass.utils.NativeLibLoader.loadLibrary, java.io.PrintStream.println
        // Доступ к полям: com.sun.javafx.tk.Toolkit.msLibNames, com.sun.javafx.tk.Toolkit.verbose, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String getDefaultToolkit() {
        // Байткод инструкций: 32
        // Строковые константы: "com.sun.javafx.tk.quantum.Quan...", "com.sun.javafx.tk.quantum.Quan...", "com.sun.javafx.tk.quantum.Quan..." и еще 3
        // Вызовы методов: com.sun.javafx.PlatformUtil.isWindows, com.sun.javafx.PlatformUtil.isMac, com.sun.javafx.PlatformUtil.isLinux, com.sun.javafx.PlatformUtil.isIOS, com.sun.javafx.PlatformUtil.isAndroid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static synchronized com.sun.javafx.tk.Toolkit getToolkit() {
        // Байткод инструкций: 136
        // Строковые константы: "javafx.toolkit", "StubToolkit", "No toolkit found"
        // Вызовы методов: java.security.AccessController.doPrivileged, com.sun.javafx.PlatformUtil.isWindows, com.sun.javafx.tk.Toolkit.loadMSWindowsLibraries, java.lang.System.getProperty, com.sun.javafx.tk.Toolkit.getDefaultToolkit и другие...
        // Доступ к полям: com.sun.javafx.tk.Toolkit.TOOLKIT, com.sun.javafx.tk.Toolkit.tk, com.sun.javafx.tk.Toolkit.verbose, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static java.lang.Thread getFxUserThread() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.javafx.tk.Toolkit.fxUserThread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static void setFxUserThread(java.lang.Thread arg0) {
        // Байткод инструкций: 11
        // Строковые константы: "Error: FX User Thread already ..."
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // Доступ к полям: com.sun.javafx.tk.Toolkit.fxUserThread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void checkFxUserThread() {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.tk.Toolkit.isFxUserThread, java.lang.Thread.currentThread, java.lang.Thread.getName, java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isFxUserThread() {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Thread.currentThread
        // Доступ к полям: com.sun.javafx.tk.Toolkit.fxUserThread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected Toolkit() {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.Object.<init>, java.util.WeakHashMap.<init>, java.util.HashSet.<init>
        // Доступ к полям: com.sun.javafx.tk.Toolkit.stagePulseListeners, com.sun.javafx.tk.Toolkit.scenePulseListeners, com.sun.javafx.tk.Toolkit.postScenePulseListeners, com.sun.javafx.tk.Toolkit.toolkitListeners, com.sun.javafx.tk.Toolkit.shutdownHooks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract boolean init();

    public abstract boolean canStartNestedEventLoop();

    public abstract java.lang.Object enterNestedEventLoop(java.lang.Object arg0);

    public abstract void exitNestedEventLoop(java.lang.Object arg0, java.lang.Object arg1);

    public abstract void exitAllNestedEventLoops();

    public abstract boolean isNestedLoopRunning();

    public abstract com.sun.javafx.tk.TKStage createTKStage(javafx.stage.Window arg0, boolean arg1, javafx.stage.StageStyle arg2, boolean arg3, javafx.stage.Modality arg4, com.sun.javafx.tk.TKStage arg5, boolean arg6, java.security.AccessControlContext arg7);

    public abstract com.sun.javafx.tk.TKStage createTKPopupStage(javafx.stage.Window arg0, javafx.stage.StageStyle arg1, com.sun.javafx.tk.TKStage arg2, java.security.AccessControlContext arg3);

    public abstract com.sun.javafx.tk.TKStage createTKEmbeddedStage(com.sun.javafx.embed.HostInterface arg0, java.security.AccessControlContext arg1);

    public abstract com.sun.javafx.tk.AppletWindow createAppletWindow(long arg0, java.lang.String arg1);

    public abstract void closeAppletWindow();

    private void runPulse(com.sun.javafx.tk.TKPulseListener arg0, java.security.AccessControlContext arg1) {
        // Байткод инструкций: 14
        // Строковые константы: "Invalid AccessControlContext"
        // Вызовы методов: java.lang.IllegalStateException.<init>, java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void firePulse() {
        // Байткод инструкций: 118
        // Вызовы методов: java.util.WeakHashMap.<init>, java.util.Map.putAll, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.sun.javafx.tk.Toolkit.stagePulseListeners, com.sun.javafx.tk.Toolkit.scenePulseListeners, com.sun.javafx.tk.Toolkit.postScenePulseListeners, com.sun.javafx.tk.Toolkit.lastTkPulseListener, com.sun.javafx.tk.Toolkit.lastTkPulseAcc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addStageTkPulseListener(com.sun.javafx.tk.TKPulseListener arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: java.security.AccessController.getContext, java.util.Map.put
        // Доступ к полям: com.sun.javafx.tk.Toolkit.stagePulseListeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeStageTkPulseListener(com.sun.javafx.tk.TKPulseListener arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.util.Map.remove
        // Доступ к полям: com.sun.javafx.tk.Toolkit.stagePulseListeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addSceneTkPulseListener(com.sun.javafx.tk.TKPulseListener arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: java.security.AccessController.getContext, java.util.Map.put
        // Доступ к полям: com.sun.javafx.tk.Toolkit.scenePulseListeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeSceneTkPulseListener(com.sun.javafx.tk.TKPulseListener arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.util.Map.remove
        // Доступ к полям: com.sun.javafx.tk.Toolkit.scenePulseListeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addPostSceneTkPulseListener(com.sun.javafx.tk.TKPulseListener arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: java.security.AccessController.getContext, java.util.Map.put
        // Доступ к полям: com.sun.javafx.tk.Toolkit.postScenePulseListeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removePostSceneTkPulseListener(com.sun.javafx.tk.TKPulseListener arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.util.Map.remove
        // Доступ к полям: com.sun.javafx.tk.Toolkit.postScenePulseListeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addTkListener(com.sun.javafx.tk.TKListener arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.security.AccessController.getContext, java.util.Map.put
        // Доступ к полям: com.sun.javafx.tk.Toolkit.toolkitListeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeTkListener(com.sun.javafx.tk.TKListener arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.remove
        // Доступ к полям: com.sun.javafx.tk.Toolkit.toolkitListeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setLastTkPulseListener(com.sun.javafx.tk.TKPulseListener arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.security.AccessController.getContext
        // Доступ к полям: com.sun.javafx.tk.Toolkit.lastTkPulseAcc, com.sun.javafx.tk.Toolkit.lastTkPulseListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addShutdownHook(java.lang.Runnable arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: java.util.Set.add
        // Доступ к полям: com.sun.javafx.tk.Toolkit.shutdownHooks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeShutdownHook(java.lang.Runnable arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.util.Set.remove
        // Доступ к полям: com.sun.javafx.tk.Toolkit.shutdownHooks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void notifyShutdownHooks() {
        // Байткод инструкций: 43
        // Вызовы методов: java.util.ArrayList.<init>, java.util.Set.clear, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: com.sun.javafx.tk.Toolkit.shutdownHooks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void notifyWindowListeners(java.util.List arg0) {
        // Байткод инструкций: 38
        // Строковые константы: "Invalid AccessControlContext"
        // Вызовы методов: java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getKey
        // Доступ к полям: com.sun.javafx.tk.Toolkit.toolkitListeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void notifyLastNestedLoopExited() {
        // Байткод инструкций: 18
        // Вызовы методов: java.util.Map.keySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.sun.javafx.tk.TKListener.exitedLastNestedLoop
        // Доступ к полям: com.sun.javafx.tk.Toolkit.toolkitListeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract void requestNextPulse();

    public abstract java.util.concurrent.Future addRenderJob(com.sun.javafx.tk.RenderJob arg0);

    public abstract com.sun.javafx.tk.ImageLoader loadImage(java.lang.String arg0, double arg1, double arg2, boolean arg3, boolean arg4);

    public abstract com.sun.javafx.tk.ImageLoader loadImage(java.io.InputStream arg0, double arg1, double arg2, boolean arg3, boolean arg4);

    public abstract com.sun.javafx.runtime.async.AsyncOperation loadImageAsync(com.sun.javafx.runtime.async.AsyncOperationListener arg0, java.lang.String arg1, double arg2, double arg3, boolean arg4, boolean arg5);

    public abstract com.sun.javafx.tk.ImageLoader loadPlatformImage(java.lang.Object arg0);

    public abstract com.sun.javafx.tk.PlatformImage createPlatformImage(int arg0, int arg1);

    public boolean getDefaultImageSmooth() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract void startup(java.lang.Runnable arg0);

    public abstract void defer(java.lang.Runnable arg0);

    public void exit() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.Toolkit.fxUserThread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract java.util.Map getContextMap();

    public abstract int getRefreshRate();

    public abstract void setAnimationRunnable(com.sun.scenario.DelayedRunnable arg0);

    public abstract com.sun.javafx.perf.PerformanceTracker getPerformanceTracker();

    public abstract com.sun.javafx.perf.PerformanceTracker createPerformanceTracker();

    public abstract void waitFor(com.sun.javafx.tk.Toolkit$Task arg0);

    private java.lang.Object checkSingleColor(java.util.List arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.List.size, java.util.List.get, javafx.scene.paint.Stop.getColor, javafx.scene.paint.Color.equals, com.sun.javafx.tk.Toolkit.getPaintAccessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object getPaint(javafx.scene.paint.LinearGradient arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: java.util.Map.get, javafx.scene.paint.LinearGradient.getStops, com.sun.javafx.tk.Toolkit.checkSingleColor, com.sun.javafx.tk.Toolkit.createLinearGradientPaint, java.util.Map.put
        // Доступ к полям: com.sun.javafx.tk.Toolkit.gradientMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object getPaint(javafx.scene.paint.RadialGradient arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: java.util.Map.get, javafx.scene.paint.RadialGradient.getStops, com.sun.javafx.tk.Toolkit.checkSingleColor, com.sun.javafx.tk.Toolkit.createRadialGradientPaint, java.util.Map.put
        // Доступ к полям: com.sun.javafx.tk.Toolkit.gradientMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getPaint(javafx.scene.paint.Paint arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: com.sun.javafx.tk.Toolkit.createColorPaint, com.sun.javafx.tk.Toolkit.getPaint, com.sun.javafx.tk.Toolkit.createImagePatternPaint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static final double clampStopOffset(double arg0) {
        // Байткод инструкций: 17
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected abstract java.lang.Object createColorPaint(javafx.scene.paint.Color arg0);

    protected abstract java.lang.Object createLinearGradientPaint(javafx.scene.paint.LinearGradient arg0);

    protected abstract java.lang.Object createRadialGradientPaint(javafx.scene.paint.RadialGradient arg0);

    protected abstract java.lang.Object createImagePatternPaint(javafx.scene.paint.ImagePattern arg0);

    public abstract void accumulateStrokeBounds(com.sun.javafx.geom.Shape arg0, float[] arg1, javafx.scene.shape.StrokeType arg2, double arg3, javafx.scene.shape.StrokeLineCap arg4, javafx.scene.shape.StrokeLineJoin arg5, float arg6, com.sun.javafx.geom.transform.BaseTransform arg7);

    public abstract boolean strokeContains(com.sun.javafx.geom.Shape arg0, double arg1, double arg2, javafx.scene.shape.StrokeType arg3, double arg4, javafx.scene.shape.StrokeLineCap arg5, javafx.scene.shape.StrokeLineJoin arg6, float arg7);

    public abstract com.sun.javafx.geom.Shape createStrokedShape(com.sun.javafx.geom.Shape arg0, javafx.scene.shape.StrokeType arg1, double arg2, javafx.scene.shape.StrokeLineCap arg3, javafx.scene.shape.StrokeLineJoin arg4, float arg5, float[] arg6, float arg7);

    public abstract int getKeyCodeForChar(java.lang.String arg0);

    public abstract javafx.geometry.Dimension2D getBestCursorSize(int arg0, int arg1);

    public abstract int getMaximumCursorColors();

    public abstract javafx.scene.shape.PathElement[] convertShapeToFXPath(java.lang.Object arg0);

    public abstract com.sun.scenario.effect.Filterable toFilterable(javafx.scene.image.Image arg0);

    public abstract com.sun.scenario.effect.FilterContext getFilterContext(java.lang.Object arg0);

    public abstract boolean isForwardTraversalKey(javafx.scene.input.KeyEvent arg0);

    public abstract boolean isBackwardTraversalKey(javafx.scene.input.KeyEvent arg0);

    public abstract com.sun.scenario.animation.AbstractPrimaryTimer getPrimaryTimer();

    public abstract com.sun.javafx.tk.FontLoader getFontLoader();

    public abstract com.sun.javafx.scene.text.TextLayoutFactory getTextLayoutFactory();

    public abstract java.lang.Object createSVGPathObject(javafx.scene.shape.SVGPath arg0);

    public abstract com.sun.javafx.geom.Path2D createSVGPath2D(javafx.scene.shape.SVGPath arg0);

    public abstract boolean imageContains(java.lang.Object arg0, float arg1, float arg2);

    public abstract com.sun.javafx.tk.TKClipboard getSystemClipboard();

    public com.sun.javafx.tk.TKClipboard createLocalClipboard() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.tk.LocalClipboard.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.sun.javafx.tk.TKSystemMenu getSystemMenu();

    public abstract com.sun.javafx.tk.TKClipboard getNamedClipboard(java.lang.String arg0);

    public boolean isSupported(javafx.application.ConditionalFeature arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isMSAASupported() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract com.sun.javafx.tk.ScreenConfigurationAccessor setScreenConfigurationListener(com.sun.javafx.tk.TKScreenConfigurationListener arg0);

    public abstract java.lang.Object getPrimaryScreen();

    public abstract java.util.List getScreens();

    public abstract com.sun.javafx.tk.ScreenConfigurationAccessor getScreenConfigurationAccessor();

    public abstract void registerDragGestureListener(com.sun.javafx.tk.TKScene arg0, java.util.Set arg1, com.sun.javafx.tk.TKDragGestureListener arg2);

    public abstract void startDrag(com.sun.javafx.tk.TKScene arg0, java.util.Set arg1, com.sun.javafx.tk.TKDragSourceListener arg2, javafx.scene.input.Dragboard arg3);

    public void stopDrag(javafx.scene.input.Dragboard arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract void enableDrop(com.sun.javafx.tk.TKScene arg0, com.sun.javafx.tk.TKDropTargetListener arg1);

    public com.sun.scenario.effect.Color4f toColor4f(javafx.scene.paint.Color arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: javafx.scene.paint.Color.getRed, javafx.scene.paint.Color.getGreen, javafx.scene.paint.Color.getBlue, javafx.scene.paint.Color.getOpacity, com.sun.scenario.effect.Color4f.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.effect.AbstractShadow$ShadowMode toShadowMode(javafx.scene.effect.BlurType arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: javafx.scene.effect.BlurType.ordinal
        // Доступ к полям: com.sun.javafx.tk.Toolkit$1.$SwitchMap$javafx$scene$effect$BlurType, com.sun.scenario.effect.AbstractShadow$ShadowMode.ONE_PASS_BOX, com.sun.scenario.effect.AbstractShadow$ShadowMode.TWO_PASS_BOX, com.sun.scenario.effect.AbstractShadow$ShadowMode.THREE_PASS_BOX, com.sun.scenario.effect.AbstractShadow$ShadowMode.GAUSSIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract void installInputMethodRequests(com.sun.javafx.tk.TKScene arg0, javafx.scene.input.InputMethodRequests arg1);

    public abstract java.lang.Object renderToImage(com.sun.javafx.tk.Toolkit$ImageRenderingContext arg0);

    public javafx.scene.input.KeyCode getPlatformShortcutKey() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.PlatformUtil.isMac
        // Доступ к полям: javafx.scene.input.KeyCode.META, javafx.scene.input.KeyCode.CONTROL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract java.util.Optional isKeyLocked(javafx.scene.input.KeyCode arg0);

    public abstract com.sun.glass.ui.CommonDialogs$FileChooserResult showFileChooser(com.sun.javafx.tk.TKStage arg0, java.lang.String arg1, java.io.File arg2, java.lang.String arg3, com.sun.javafx.tk.FileChooserType arg4, java.util.List arg5, javafx.stage.FileChooser$ExtensionFilter arg6);

    public abstract java.io.File showDirectoryChooser(com.sun.javafx.tk.TKStage arg0, java.lang.String arg1, java.io.File arg2);

    public abstract long getMultiClickTime();

    public abstract int getMultiClickMaxX();

    public abstract int getMultiClickMaxY();

    public static void setWritableImageAccessor(com.sun.javafx.tk.Toolkit$WritableImageAccessor arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.Toolkit.writableImageAccessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.sun.javafx.tk.Toolkit$WritableImageAccessor getWritableImageAccessor() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.javafx.tk.Toolkit.writableImageAccessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void setPaintAccessor(com.sun.javafx.tk.Toolkit$PaintAccessor arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.Toolkit.paintAccessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.sun.javafx.tk.Toolkit$PaintAccessor getPaintAccessor() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.javafx.tk.Toolkit.paintAccessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void setImageAccessor(com.sun.javafx.tk.Toolkit$ImageAccessor arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.Toolkit.imageAccessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.sun.javafx.tk.Toolkit$ImageAccessor getImageAccessor() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.javafx.tk.Toolkit.imageAccessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getThemeName() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.sun.glass.ui.GlassRobot createRobot();

    private static java.lang.Void lambda$notifyWindowListeners$3(com.sun.javafx.tk.TKListener arg0, java.util.List arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.tk.TKListener.changedTopLevelWindows
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Void lambda$runPulse$2(com.sun.javafx.tk.TKPulseListener arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.tk.TKPulseListener.pulse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object lambda$getToolkit$1() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.runtime.VersionInfo.setupSystemProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Boolean lambda$static$0() {
        // Байткод инструкций: 4
        // Строковые константы: "javafx.verbose"
        // Вызовы методов: java.lang.Boolean.getBoolean, java.lang.Boolean.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
