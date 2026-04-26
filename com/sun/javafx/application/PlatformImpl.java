package com.sun.javafx.application;

// Декомпилировано с демаппингом из: com/sun/javafx/application/PlatformImpl.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class PlatformImpl {

    // ========== ПОЛЯ ==========
    private static java.util.concurrent.atomic.AtomicBoolean initialized;
    private static java.util.concurrent.atomic.AtomicBoolean platformExit;
    private static java.util.concurrent.atomic.AtomicBoolean toolkitExit;
    private static java.util.concurrent.CountDownLatch startupLatch;
    private static java.util.concurrent.atomic.AtomicBoolean listenersRegistered;
    private static com.sun.javafx.tk.TKListener toolkitListener;
    private static volatile boolean implicitExit;
    private static boolean taskbarApplication;
    private static boolean contextual2DNavigation;
    private static java.util.concurrent.atomic.AtomicInteger pendingRunnables;
    private static java.util.concurrent.atomic.AtomicInteger numWindows;
    private static volatile boolean firstWindowShown;
    private static volatile boolean lastWindowClosed;
    private static java.util.concurrent.atomic.AtomicBoolean reallyIdle;
    private static java.util.Set finishListeners;
    private static final java.lang.Object runLaterLock;
    private static java.lang.Boolean isGraphicsSupported;
    private static java.lang.Boolean isControlsSupported;
    private static java.lang.Boolean isMediaSupported;
    private static java.lang.Boolean isWebSupported;
    private static java.lang.Boolean isSWTSupported;
    private static java.lang.Boolean isSwingSupported;
    private static java.lang.Boolean isFXMLSupported;
    private static java.lang.Boolean hasTwoLevelFocus;
    private static java.lang.Boolean hasVirtualKeyboard;
    private static java.lang.Boolean hasTouch;
    private static java.lang.Boolean hasMultiTouch;
    private static java.lang.Boolean hasPointer;
    private static boolean isThreadMerged;
    private static java.lang.String applicationType;
    private static javafx.beans.property.BooleanProperty accessibilityActive;
    private static java.util.concurrent.CountDownLatch allNestedLoopsExitedLatch;
    private static final boolean verbose;
    private static final boolean DEBUG;
    private static final javafx.util.FXPermission FXCANVAS_PERMISSION;
    private static final java.util.concurrent.CountDownLatch platformExitLatch;
    private static boolean isModena;
    private static boolean isCaspian;
    private static java.lang.String accessibilityTheme;

    // ========== МЕТОДЫ ==========

    public PlatformImpl() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void setTaskbarApplication(boolean arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.application.PlatformImpl.taskbarApplication
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isTaskbarApplication() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.javafx.application.PlatformImpl.taskbarApplication
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void setApplicationName(java.lang.Class arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.application.PlatformImpl.runLater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isContextual2DNavigation() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.javafx.application.PlatformImpl.contextual2DNavigation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void startup(java.lang.Runnable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.application.PlatformImpl.startup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void startup(java.lang.Runnable arg0, boolean arg1) {
        // Байткод инструкций: 108
        // Строковые константы: "Platform.exit has been called", "Toolkit already initialized", "javafx.graphics" и еще 1
        // Вызовы методов: java.util.concurrent.atomic.AtomicBoolean.get, java.lang.IllegalStateException.<init>, java.util.concurrent.atomic.AtomicBoolean.getAndSet, com.sun.javafx.application.PlatformImpl.runLater, java.lang.Class.getModule и другие...
        // Доступ к полям: com.sun.javafx.application.PlatformImpl.platformExit, com.sun.javafx.application.PlatformImpl.initialized, com.sun.javafx.application.PlatformImpl.DEBUG, java.lang.System.err, com.sun.javafx.application.PlatformImpl.applicationType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void initDeviceDetailsFXCanvas() {
        // Байткод инструкций: 32
        // Строковые константы: "javafx.embed.eventProc", "javafx.embed.eventProc"
        // Вызовы методов: java.security.AccessController.doPrivileged, java.lang.Long.longValue, com.sun.glass.ui.Application.getDeviceDetails, java.util.HashMap.<init>, com.sun.glass.ui.Application.setDeviceDetails
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void addExportsToFXCanvas(java.lang.Class arg0) {
        // Байткод инструкций: 68
        // Строковые константы: "com.sun.glass.ui", "com.sun.javafx.cursor", "com.sun.javafx.embed" и еще 2
        // Вызовы методов: java.io.PrintStream.println, com.sun.javafx.util.ModuleHelper.getModule, com.sun.javafx.util.ModuleHelper.addExports и другие...
        // Доступ к полям: com.sun.javafx.application.PlatformImpl.DEBUG, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void initFXCanvas() {
        // Байткод инструкций: 56
        // Строковые константы: "FXCanvas: no permission to acc...", "javafx.embed.swt.FXCanvas"
        // Вызовы методов: java.lang.System.getSecurityManager, java.lang.SecurityManager.checkPermission, java.io.PrintStream.println, java.lang.SecurityException.printStackTrace, java.security.AccessController.doPrivileged и другие...
        // Доступ к полям: com.sun.javafx.application.PlatformImpl.FXCANVAS_PERMISSION, java.lang.System.err, com.sun.javafx.application.PlatformImpl.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void installFwEventQueue() {
        // Байткод инструкций: 3
        // Строковые константы: "installFwEventQueue"
        // Вызовы методов: com.sun.javafx.application.PlatformImpl.invokeSwingFXUtilsMethod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void removeFwEventQueue() {
        // Байткод инструкций: 3
        // Строковые константы: "removeFwEventQueue"
        // Вызовы методов: com.sun.javafx.application.PlatformImpl.invokeSwingFXUtilsMethod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void invokeSwingFXUtilsMethod(java.lang.String arg0) {
        // Байткод инструкций: 35
        // Строковые константы: "com.sun.javafx.embed.swing.Swi...", "Property javafx.embed.singleTh..."
        // Вызовы методов: java.lang.Class.forName, java.lang.Class.getDeclaredMethod, com.sun.javafx.application.PlatformImpl.waitForStart, java.lang.reflect.Method.invoke, java.lang.RuntimeException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void waitForStart() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.concurrent.CountDownLatch.getCount, java.util.concurrent.CountDownLatch.await, java.lang.InterruptedException.printStackTrace
        // Доступ к полям: com.sun.javafx.application.PlatformImpl.startupLatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isFxApplicationThread() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.isFxUserThread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void runLater(java.lang.Runnable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.application.PlatformImpl.runLater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void runLater(java.lang.Runnable arg0, boolean arg1) {
        // Байткод инструкций: 51
        // Строковые константы: "Toolkit not initialized"
        // Вызовы методов: java.util.concurrent.atomic.AtomicBoolean.get, java.lang.IllegalStateException.<init>, java.util.concurrent.atomic.AtomicInteger.incrementAndGet, com.sun.javafx.application.PlatformImpl.waitForStart, java.util.concurrent.atomic.AtomicInteger.decrementAndGet и другие...
        // Доступ к полям: com.sun.javafx.application.PlatformImpl.initialized, com.sun.javafx.application.PlatformImpl.pendingRunnables, com.sun.javafx.application.PlatformImpl.runLaterLock, com.sun.javafx.application.PlatformImpl.toolkitExit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void runAndWait(java.lang.Runnable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.application.PlatformImpl.runAndWait
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void runAndWait(java.lang.Runnable arg0, boolean arg1) {
        // Байткод инструкций: 47
        // Строковые константы: "Exception in runnable", "Toolkit has exited"
        // Вызовы методов: com.sun.javafx.application.PlatformImpl.isFxApplicationThread, java.lang.Runnable.run, java.io.PrintStream.println, java.lang.Throwable.printStackTrace, java.util.concurrent.CountDownLatch.<init>
        // Доступ к полям: java.lang.System.err, com.sun.javafx.application.PlatformImpl.toolkitExit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void setImplicitExit(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.application.PlatformImpl.checkIdle
        // Доступ к полям: com.sun.javafx.application.PlatformImpl.implicitExit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isImplicitExit() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.javafx.application.PlatformImpl.implicitExit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void addListener(com.sun.javafx.application.PlatformImpl$FinishListener arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.concurrent.atomic.AtomicBoolean.set, java.util.Set.add
        // Доступ к полям: com.sun.javafx.application.PlatformImpl.listenersRegistered, com.sun.javafx.application.PlatformImpl.finishListeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void removeListener(com.sun.javafx.application.PlatformImpl$FinishListener arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.Set.remove, java.util.Set.isEmpty, java.util.concurrent.atomic.AtomicBoolean.set, java.util.concurrent.atomic.AtomicBoolean.get, com.sun.javafx.application.PlatformImpl.checkIdle
        // Доступ к полям: com.sun.javafx.application.PlatformImpl.finishListeners, com.sun.javafx.application.PlatformImpl.listenersRegistered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void notifyFinishListeners(boolean arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: java.util.concurrent.atomic.AtomicBoolean.get, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.sun.javafx.application.PlatformImpl$FinishListener.exitCalled
        // Доступ к полям: com.sun.javafx.application.PlatformImpl.listenersRegistered, com.sun.javafx.application.PlatformImpl.finishListeners, com.sun.javafx.application.PlatformImpl.implicitExit, com.sun.javafx.application.PlatformImpl.platformExit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void checkIdle() {
        // Байткод инструкций: 82
        // Вызовы методов: java.util.concurrent.atomic.AtomicBoolean.get, com.sun.javafx.application.PlatformImpl.isFxApplicationThread, com.sun.javafx.application.PlatformImpl.runLater, java.util.concurrent.atomic.AtomicInteger.get, java.util.concurrent.atomic.AtomicBoolean.set и другие...
        // Доступ к полям: com.sun.javafx.application.PlatformImpl.initialized, com.sun.javafx.application.PlatformImpl.numWindows, com.sun.javafx.application.PlatformImpl.firstWindowShown, com.sun.javafx.application.PlatformImpl.lastWindowClosed, com.sun.javafx.application.PlatformImpl.reallyIdle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.util.concurrent.CountDownLatch test_getPlatformExitLatch() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.javafx.application.PlatformImpl.platformExitLatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void tkExit() {
        // Байткод инструкций: 44
        // Строковые константы: "Could not exit all nested even..."
        // Вызовы методов: java.util.concurrent.atomic.AtomicBoolean.getAndSet, java.util.concurrent.atomic.AtomicBoolean.get, com.sun.javafx.application.PlatformImpl.runAndWait, java.util.concurrent.CountDownLatch.await, java.lang.RuntimeException.<init>
        // Доступ к полям: com.sun.javafx.application.PlatformImpl.toolkitExit, com.sun.javafx.application.PlatformImpl.initialized, com.sun.javafx.application.PlatformImpl.platformExit, com.sun.javafx.application.PlatformImpl.allNestedLoopsExitedLatch, com.sun.javafx.application.PlatformImpl.isThreadMerged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static javafx.beans.property.BooleanProperty accessibilityActiveProperty() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.javafx.application.PlatformImpl.accessibilityActive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void exit() {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.concurrent.atomic.AtomicBoolean.set, com.sun.javafx.application.PlatformImpl.notifyFinishListeners
        // Доступ к полям: com.sun.javafx.application.PlatformImpl.platformExit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.Boolean checkForClass(java.lang.String arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Class.getClassLoader, java.lang.Class.forName
        // Доступ к полям: java.lang.Boolean.TRUE, java.lang.Boolean.FALSE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isSupported(javafx.application.ConditionalFeature arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: com.sun.javafx.application.PlatformImpl.isSupportedImpl, java.lang.System.getSecurityManager, java.lang.SecurityManager.checkPermission
        // Доступ к полям: javafx.application.ConditionalFeature.TRANSPARENT_WINDOW, com.sun.javafx.FXPermissions.CREATE_TRANSPARENT_WINDOW_PERMISSION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void setDefaultPlatformUserAgentStylesheet() {
        // Байткод инструкций: 3
        // Строковые константы: "MODENA"
        // Вызовы методов: com.sun.javafx.application.PlatformImpl.setPlatformUserAgentStylesheet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isModena() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.javafx.application.PlatformImpl.isModena
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isCaspian() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.javafx.application.PlatformImpl.isCaspian
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void setPlatformUserAgentStylesheet(java.lang.String arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.application.PlatformImpl.isFxApplicationThread, com.sun.javafx.application.PlatformImpl._setPlatformUserAgentStylesheet, com.sun.javafx.application.PlatformImpl.runLater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean setAccessibilityTheme(java.lang.String arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.javafx.css.StyleManager.getInstance, com.sun.javafx.css.StyleManager.removeUserAgentStylesheet, com.sun.javafx.application.PlatformImpl._setAccessibilityTheme, com.sun.javafx.css.StyleManager.addUserAgentStylesheet
        // Доступ к полям: com.sun.javafx.application.PlatformImpl.accessibilityTheme
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static void _setAccessibilityTheme(java.lang.String arg0) {
        // Байткод инструкций: 90
        // Строковые константы: "com/sun/javafx/scene/control/s...", "BLACKONWHITE", "WHITEONBLACK" и еще 7
        // Вызовы методов: java.security.AccessController.doPrivileged, com.sun.javafx.application.PlatformImpl.isCaspian, com.sun.javafx.application.PlatformImpl.isModena, java.lang.String.toUpperCase, java.lang.String.hashCode и другие...
        // Доступ к полям: com.sun.javafx.application.PlatformImpl.accessibilityTheme, com.sun.javafx.application.PlatformImpl$2.$SwitchMap$com$sun$javafx$application$PlatformImpl$HighContrastScheme
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void _setPlatformUserAgentStylesheet(java.lang.String arg0) {
        // Байткод инструкций: 164
        // Строковые константы: "CASPIAN", "com/sun/javafx/scene/control/s...", "com/sun/javafx/scene/control/s..." и еще 15
        // Вызовы методов: java.security.AccessController.doPrivileged, java.util.ArrayList.<init>, java.lang.String.equalsIgnoreCase, java.util.List.add, com.sun.javafx.application.PlatformImpl.isSupported и другие...
        // Доступ к полям: com.sun.javafx.application.PlatformImpl.isCaspian, com.sun.javafx.application.PlatformImpl.isModena, javafx.application.ConditionalFeature.INPUT_TOUCH, javafx.application.ConditionalFeature.TWO_LEVEL_FOCUS, javafx.application.ConditionalFeature.VIRTUAL_KEYBOARD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void addNoTransparencyStylesheetToScene(javafx.scene.Scene arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.javafx.application.PlatformImpl.isCaspian, java.security.AccessController.doPrivileged, com.sun.javafx.application.PlatformImpl.isModena
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean isSupportedImpl(javafx.application.ConditionalFeature arg0) {
        // Байткод инструкций: 177
        // Строковые константы: "javafx.stage.Stage", "javafx.scene.control.Control", "javafx.scene.media.MediaView" и еще 6
        // Вызовы методов: javafx.application.ConditionalFeature.ordinal, com.sun.javafx.application.PlatformImpl.checkForClass, java.lang.Boolean.booleanValue, com.sun.javafx.PlatformUtil.isEmbedded, java.security.AccessController.doPrivileged и другие...
        // Доступ к полям: com.sun.javafx.application.PlatformImpl$2.$SwitchMap$javafx$application$ConditionalFeature, com.sun.javafx.application.PlatformImpl.isGraphicsSupported, com.sun.javafx.application.PlatformImpl.isControlsSupported, com.sun.javafx.application.PlatformImpl.isMediaSupported, com.sun.javafx.application.PlatformImpl.isWebSupported
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.lang.Void lambda$isSupportedImpl$24() {
        // Байткод инструкций: 9
        // Строковые константы: "com.sun.javafx.experimental.em...", "false"
        // Вызовы методов: java.lang.System.getProperty, java.lang.Boolean.valueOf
        // Доступ к полям: com.sun.javafx.application.PlatformImpl.isWebSupported
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Void lambda$isSupportedImpl$23() {
        // Байткод инструкций: 9
        // Строковые константы: "com.sun.javafx.experimental.em...", "false"
        // Вызовы методов: java.lang.System.getProperty, java.lang.Boolean.valueOf
        // Доступ к полям: com.sun.javafx.application.PlatformImpl.isMediaSupported
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object lambda$addNoTransparencyStylesheetToScene$22(javafx.scene.Scene arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "com/sun/javafx/scene/control/s..."
        // Вызовы методов: com.sun.javafx.css.StyleManager.getInstance, com.sun.javafx.css.StyleManager.addUserAgentStylesheet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object lambda$addNoTransparencyStylesheetToScene$21(javafx.scene.Scene arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "com/sun/javafx/scene/control/s..."
        // Вызовы методов: com.sun.javafx.css.StyleManager.getInstance, com.sun.javafx.css.StyleManager.addUserAgentStylesheet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object lambda$_setPlatformUserAgentStylesheet$20(java.util.List arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.css.StyleManager.getInstance, com.sun.javafx.css.StyleManager.setUserAgentStylesheets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String lambda$_setPlatformUserAgentStylesheet$19() {
        // Байткод инструкций: 3
        // Строковые константы: "javafx.userAgentStylesheetUrl"
        // Вызовы методов: java.lang.System.getProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String lambda$_setAccessibilityTheme$18() {
        // Байткод инструкций: 3
        // Строковые константы: "com.sun.javafx.highContrastThe..."
        // Вызовы методов: java.lang.System.getProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$setPlatformUserAgentStylesheet$17(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.application.PlatformImpl._setPlatformUserAgentStylesheet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$tkExit$16() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.exit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$tkExit$15() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.isNestedLoopRunning, com.sun.javafx.tk.Toolkit.exitAllNestedEventLoops, java.util.concurrent.CountDownLatch.countDown
        // Доступ к полям: com.sun.javafx.application.PlatformImpl.allNestedLoopsExitedLatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$checkIdle$14() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$checkIdle$13() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$runAndWait$12(java.lang.Runnable arg0, java.util.concurrent.CountDownLatch arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Runnable.run, java.util.concurrent.CountDownLatch.countDown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$runLater$11(java.lang.Runnable arg0, java.security.AccessControlContext arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: java.security.AccessController.doPrivileged, java.util.concurrent.atomic.AtomicInteger.decrementAndGet, com.sun.javafx.application.PlatformImpl.checkIdle
        // Доступ к полям: com.sun.javafx.application.PlatformImpl.pendingRunnables
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.Void lambda$runLater$10(java.lang.Runnable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Runnable.run
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Optional lambda$initFXCanvas$9(java.util.function.Predicate arg0, java.util.stream.Stream arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.stream.Stream.filter, java.util.stream.Stream.findFirst
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.StackWalker lambda$initFXCanvas$8() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.StackWalker.getInstance
        // Доступ к полям: java.lang.StackWalker$Option.RETAIN_CLASS_REFERENCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean lambda$initFXCanvas$7(java.lang.StackWalker$StackFrame arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "javafx.application.", "com.sun.javafx.application."
        // Вызовы методов: java.lang.StackWalker$StackFrame.getClassName, java.lang.String.startsWith
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.lang.Long lambda$initDeviceDetailsFXCanvas$6() {
        // Байткод инструкций: 4
        // Строковые константы: "javafx.embed.eventProc"
        // Вызовы методов: java.lang.Long.getLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$startup$5(java.lang.Runnable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.CountDownLatch.countDown, java.lang.Runnable.run
        // Доступ к полям: com.sun.javafx.application.PlatformImpl.startupLatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.Void lambda$startup$4() {
        // Байткод инструкций: 6
        // Строковые константы: "glass.taskbarApplication", "false"
        // Вызовы методов: java.lang.System.setProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Void lambda$startup$3() {
        // Байткод инструкций: 102
        // Строковые константы: "com.sun.javafx.application.typ...", "", "com.sun.javafx.isContextual2DN..." и еще 10
        // Вызовы методов: java.lang.System.getProperty, java.lang.Boolean.getBoolean, java.lang.Boolean.valueOf, java.lang.String.equalsIgnoreCase, java.lang.Boolean.booleanValue и другие...
        // Доступ к полям: com.sun.javafx.application.PlatformImpl.applicationType, com.sun.javafx.application.PlatformImpl.contextual2DNavigation, com.sun.javafx.application.PlatformImpl.hasTwoLevelFocus, com.sun.javafx.application.PlatformImpl.hasVirtualKeyboard, com.sun.javafx.application.PlatformImpl.hasTouch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$setApplicationName$2(java.lang.Class arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.glass.ui.Application.GetApplication, java.lang.Class.getName, com.sun.glass.ui.Application.setName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.Boolean lambda$static$1() {
        // Байткод инструкций: 4
        // Строковые константы: "com.sun.javafx.application.deb..."
        // Вызовы методов: java.lang.Boolean.getBoolean, java.lang.Boolean.valueOf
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
