package com.sun.glass.ui;

// Декомпилировано с демаппингом из: com/sun/glass/ui/Application.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class Application {

    // ========== ПОЛЯ ==========
    private static final java.lang.String DEFAULT_NAME = "java";
    protected java.lang.String name;
    private com.sun.glass.ui.Application$EventHandler eventHandler;
    private boolean initialActiveEventReceived;
    private java.lang.String[] initialOpenedFiles;
    private static boolean loaded;
    private static com.sun.glass.ui.Application application;
    private static java.lang.Thread eventThread;
    private static final boolean disableThreadChecks;
    private static volatile java.util.Map deviceDetails;
    private boolean terminateWhenLastWindowClosed;
    private static int nestedEventLoopCounter;

    // ========== МЕТОДЫ ==========

    protected static synchronized void loadNativeLibrary(java.lang.String arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.glass.utils.NativeLibLoader.loadLibrary
        // Доступ к полям: com.sun.glass.ui.Application.loaded
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected static synchronized void loadNativeLibrary() {
        // Байткод инструкций: 3
        // Строковые константы: "glass"
        // Вызовы методов: com.sun.glass.ui.Application.loadNativeLibrary
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void setDeviceDetails(java.util.Map arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.Application.deviceDetails
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.util.Map getDeviceDetails() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.glass.ui.Application.deviceDetails
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected Application() {
        // Байткод инструкций: 15
        // Строковые константы: "java"
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.glass.ui.Application.name, com.sun.glass.ui.Application.initialActiveEventReceived, com.sun.glass.ui.Application.initialOpenedFiles, com.sun.glass.ui.Application.terminateWhenLastWindowClosed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void run(java.lang.Runnable arg0) {
        // Байткод инструкций: 24
        // Строковые константы: "Application is already running"
        // Вызовы методов: java.lang.IllegalStateException.<init>, com.sun.glass.ui.PlatformFactory.getPlatformFactory, com.sun.glass.ui.PlatformFactory.createApplication, com.sun.glass.ui.Application.runLoop, java.lang.Throwable.printStackTrace
        // Доступ к полям: com.sun.glass.ui.Application.application
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void runLoop(java.lang.Runnable arg0);

    protected void finishTerminating() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.Application.application
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getName() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Application.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setName(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "java"
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, java.lang.String.equals
        // Доступ к полям: com.sun.glass.ui.Application.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getDataDirectory() {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, java.security.AccessController.doPrivileged
        // Доступ к полям: java.io.File.separator, com.sun.glass.ui.Application.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void notifyWillFinishLaunching() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.glass.ui.Application.getEventHandler, java.lang.System.nanoTime, com.sun.glass.ui.Application$EventHandler.handleWillFinishLaunchingAction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void notifyDidFinishLaunching() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.glass.ui.Application.getEventHandler, java.lang.System.nanoTime, com.sun.glass.ui.Application$EventHandler.handleDidFinishLaunchingAction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void notifyWillBecomeActive() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.glass.ui.Application.getEventHandler, java.lang.System.nanoTime, com.sun.glass.ui.Application$EventHandler.handleWillBecomeActiveAction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void notifyDidBecomeActive() {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.glass.ui.Application.getEventHandler, java.lang.System.nanoTime, com.sun.glass.ui.Application$EventHandler.handleDidBecomeActiveAction
        // Доступ к полям: com.sun.glass.ui.Application.initialActiveEventReceived
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void notifyWillResignActive() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.glass.ui.Application.getEventHandler, java.lang.System.nanoTime, com.sun.glass.ui.Application$EventHandler.handleWillResignActiveAction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean notifyThemeChanged(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.glass.ui.Application.getEventHandler, com.sun.glass.ui.Application$EventHandler.handleThemeChanged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void notifyDidResignActive() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.glass.ui.Application.getEventHandler, java.lang.System.nanoTime, com.sun.glass.ui.Application$EventHandler.handleDidResignActiveAction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void notifyDidReceiveMemoryWarning() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.glass.ui.Application.getEventHandler, java.lang.System.nanoTime, com.sun.glass.ui.Application$EventHandler.handleDidReceiveMemoryWarning
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void notifyWillHide() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.glass.ui.Application.getEventHandler, java.lang.System.nanoTime, com.sun.glass.ui.Application$EventHandler.handleWillHideAction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void notifyDidHide() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.glass.ui.Application.getEventHandler, java.lang.System.nanoTime, com.sun.glass.ui.Application$EventHandler.handleDidHideAction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void notifyWillUnhide() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.glass.ui.Application.getEventHandler, java.lang.System.nanoTime, com.sun.glass.ui.Application$EventHandler.handleWillUnhideAction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void notifyDidUnhide() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.glass.ui.Application.getEventHandler, java.lang.System.nanoTime, com.sun.glass.ui.Application$EventHandler.handleDidUnhideAction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void notifyOpenFiles(java.lang.String[] arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.sun.glass.ui.Application.getEventHandler, java.lang.System.nanoTime, com.sun.glass.ui.Application$EventHandler.handleOpenFilesAction
        // Доступ к полям: com.sun.glass.ui.Application.initialActiveEventReceived, com.sun.glass.ui.Application.initialOpenedFiles
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void notifyWillQuit() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.glass.ui.Application.getEventHandler, java.lang.System.nanoTime, com.sun.glass.ui.Application$EventHandler.handleQuitAction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void installDefaultMenus(com.sun.glass.ui.MenuBar arg0) {
        // Байткод инструкций: 2
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.glass.ui.Application$EventHandler getEventHandler() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.Application.eventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setEventHandler(com.sun.glass.ui.Application$EventHandler arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Application.notifyOpenFiles
        // Доступ к полям: com.sun.glass.ui.Application.eventHandler, com.sun.glass.ui.Application.initialOpenedFiles
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean shouldTerminateWhenLastWindowClosed() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Application.terminateWhenLastWindowClosed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final void setTerminateWhenLastWindowClosed(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Application.terminateWhenLastWindowClosed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean shouldUpdateWindow() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasWindowManager() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void notifyRenderingFinished() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void terminate() {
        // Байткод инструкций: 58
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Window.getWindows, java.util.LinkedList.<init>, java.util.List.iterator, java.util.Iterator.hasNext и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.sun.glass.ui.Application GetApplication() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.glass.ui.Application.application
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static void setEventThread(java.lang.Thread arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.Application.eventThread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected static java.lang.Thread getEventThread() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.glass.ui.Application.eventThread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isEventThread() {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Thread.currentThread
        // Доступ к полям: com.sun.glass.ui.Application.eventThread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void checkEventThread() {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Thread.currentThread, java.lang.Thread.getName, java.lang.IllegalStateException.<init>
        // Доступ к полям: com.sun.glass.ui.Application.disableThreadChecks, com.sun.glass.ui.Application.eventThread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void reportException(java.lang.Throwable arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Thread.currentThread, java.lang.Thread.getUncaughtExceptionHandler, java.lang.Thread$UncaughtExceptionHandler.uncaughtException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void _invokeAndWait(java.lang.Runnable arg0);

    public static void invokeAndWait(java.lang.Runnable arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.glass.ui.Application.isEventThread, java.lang.Runnable.run, com.sun.glass.ui.Application.GetApplication, com.sun.glass.ui.Application._invokeAndWait
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void _invokeLater(java.lang.Runnable arg0);

    public static void invokeLater(java.lang.Runnable arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.glass.ui.Application.GetApplication, com.sun.glass.ui.Application._invokeLater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract java.lang.Object _enterNestedEventLoop();

    protected abstract void _leaveNestedEventLoop(java.lang.Object arg0);

    static java.lang.Object enterNestedEventLoop() {
        // Байткод инструкций: 24
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Application.GetApplication, com.sun.glass.ui.Application._enterNestedEventLoop
        // Доступ к полям: com.sun.glass.ui.Application.nestedEventLoopCounter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void leaveNestedEventLoop(java.lang.Object arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "Not in a nested event loop"
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, java.lang.IllegalStateException.<init>, com.sun.glass.ui.Application.GetApplication, com.sun.glass.ui.Application._leaveNestedEventLoop
        // Доступ к полям: com.sun.glass.ui.Application.nestedEventLoopCounter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isNestedLoopRunning() {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Application.nestedEventLoopCounter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void menuAboutAction() {
        // Байткод инструкций: 4
        // Строковые константы: "about"
        // Вызовы методов: java.io.PrintStream.println
        // Доступ к полям: java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract com.sun.glass.ui.Window createWindow(com.sun.glass.ui.Window arg0, com.sun.glass.ui.Screen arg1, int arg2);

    public final com.sun.glass.ui.Window createWindow(com.sun.glass.ui.Screen arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.glass.ui.Application.createWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.sun.glass.ui.Window createWindow(long arg0);

    public abstract com.sun.glass.ui.View createView();

    public abstract com.sun.glass.ui.Cursor createCursor(int arg0);

    public abstract com.sun.glass.ui.Cursor createCursor(int arg0, int arg1, com.sun.glass.ui.Pixels arg2);

    protected abstract void staticCursor_setVisible(boolean arg0);

    protected abstract com.sun.glass.ui.Size staticCursor_getBestSize(int arg0, int arg1);

    public final com.sun.glass.ui.Menu createMenu(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.glass.ui.Menu.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.sun.glass.ui.Menu createMenu(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.glass.ui.Menu.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.sun.glass.ui.MenuBar createMenuBar() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.MenuBar.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.sun.glass.ui.MenuItem createMenuItem(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.glass.ui.Application.createMenuItem
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.sun.glass.ui.MenuItem createMenuItem(java.lang.String arg0, com.sun.glass.ui.MenuItem$Callback arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.glass.ui.Application.createMenuItem
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.sun.glass.ui.MenuItem createMenuItem(java.lang.String arg0, com.sun.glass.ui.MenuItem$Callback arg1, int arg2, int arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.glass.ui.Application.createMenuItem
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.sun.glass.ui.MenuItem createMenuItem(java.lang.String arg0, com.sun.glass.ui.MenuItem$Callback arg1, int arg2, int arg3, com.sun.glass.ui.Pixels arg4) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.glass.ui.MenuItem.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.sun.glass.ui.Pixels createPixels(int arg0, int arg1, java.nio.ByteBuffer arg2);

    public abstract com.sun.glass.ui.Pixels createPixels(int arg0, int arg1, java.nio.IntBuffer arg2);

    public abstract com.sun.glass.ui.Pixels createPixels(int arg0, int arg1, java.nio.IntBuffer arg2, float arg3, float arg4);

    protected abstract int staticPixels_getNativeFormat();

    static com.sun.glass.ui.Pixels createPixels(int arg0, int arg1, int[] arg2, float arg3, float arg4) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.glass.ui.Application.GetApplication, java.nio.IntBuffer.wrap, com.sun.glass.ui.Application.createPixels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static float getScaleFactor(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 75
        // Вызовы методов: com.sun.glass.ui.Screen.getScreens, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.sun.glass.ui.Screen.getX и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public abstract com.sun.glass.ui.GlassRobot createRobot();

    protected abstract double staticScreen_getVideoRefreshPeriod();

    protected abstract com.sun.glass.ui.Screen[] staticScreen_getScreens();

    public abstract com.sun.glass.ui.Timer createTimer(java.lang.Runnable arg0);

    protected abstract int staticTimer_getMinPeriod();

    protected abstract int staticTimer_getMaxPeriod();

    public final com.sun.glass.ui.EventLoop createEventLoop() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.EventLoop.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.glass.ui.Accessible createAccessible() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract com.sun.glass.ui.CommonDialogs$FileChooserResult staticCommonDialogs_showFileChooser(com.sun.glass.ui.Window arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, int arg4, boolean arg5, com.sun.glass.ui.CommonDialogs$ExtensionFilter[] arg6, int arg7);

    protected abstract java.io.File staticCommonDialogs_showFolderChooser(com.sun.glass.ui.Window arg0, java.lang.String arg1, java.lang.String arg2);

    protected abstract long staticView_getMultiClickTime();

    protected abstract int staticView_getMultiClickMaxX();

    protected abstract int staticView_getMultiClickMaxY();

    public java.lang.String getHighContrastScheme(java.lang.String arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getHighContrastTheme() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean _supportsInputMethods() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean supportsInputMethods() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Application._supportsInputMethods
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected abstract boolean _supportsTransparentWindows();

    public final boolean supportsTransparentWindows() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Application._supportsTransparentWindows
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasTwoLevelFocus() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasVirtualKeyboard() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasTouch() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasMultiTouch() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPointer() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected abstract boolean _supportsUnifiedWindows();

    public final boolean supportsUnifiedWindows() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Application._supportsUnifiedWindows
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean _supportsSystemMenu() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean supportsSystemMenu() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Application._supportsSystemMenu
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected abstract int _getKeyCodeForChar(char arg0);

    public static int getKeyCodeForChar(char arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application._getKeyCodeForChar
        // Доступ к полям: com.sun.glass.ui.Application.application
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _isKeyLocked(int arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final java.util.Optional isKeyLocked(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Application._isKeyLocked, java.lang.Boolean.valueOf, java.util.Optional.of, java.util.Optional.empty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String lambda$getDataDirectory$2() {
        // Байткод инструкций: 3
        // Строковые константы: "user.home"
        // Вызовы методов: java.lang.System.getProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$run$1(java.lang.Runnable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Screen.initScreens, java.lang.Runnable.run
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.Boolean lambda$static$0() {
        // Байткод инструкций: 9
        // Строковые константы: "glass.disableThreadChecks", "false", "true"
        // Вызовы методов: java.lang.System.getProperty, java.lang.String.equalsIgnoreCase, java.lang.Boolean.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
