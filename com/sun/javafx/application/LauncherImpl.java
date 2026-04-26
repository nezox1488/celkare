package com.sun.javafx.application;

// Декомпилировано с демаппингом из: com/sun/javafx/application/LauncherImpl.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class LauncherImpl {

    // ========== ПОЛЯ ==========
    public static final java.lang.String LAUNCH_MODE_CLASS = "LM_CLASS";
    public static final java.lang.String LAUNCH_MODE_JAR = "LM_JAR";
    public static final java.lang.String LAUNCH_MODE_MODULE = "LM_MODULE";
    private static final boolean trace = 0;
    private static final boolean verbose;
    private static final java.lang.String MF_MAIN_CLASS = "Main-Class";
    private static final java.lang.String MF_JAVAFX_MAIN = "JavaFX-Application-Class";
    private static final java.lang.String MF_JAVAFX_PRELOADER = "JavaFX-Preloader-Class";
    private static final java.lang.String MF_JAVAFX_CLASS_PATH = "JavaFX-Class-Path";
    private static final java.lang.String MF_JAVAFX_ARGUMENT_PREFIX = "JavaFX-Argument-";
    private static final java.lang.String MF_JAVAFX_PARAMETER_NAME_PREFIX = "JavaFX-Parameter-Name-";
    private static final java.lang.String MF_JAVAFX_PARAMETER_VALUE_PREFIX = "JavaFX-Parameter-Value-";
    private static final boolean simulateSlowProgress = 0;
    private static java.util.concurrent.atomic.AtomicBoolean launchCalled;
    private static final java.util.concurrent.atomic.AtomicBoolean toolkitStarted;
    private static volatile java.lang.RuntimeException launchException;
    private static javafx.application.Preloader currentPreloader;
    private static java.lang.Class savedPreloaderClass;
    private static java.lang.ClassLoader savedMainCcl;
    private static volatile boolean error;
    private static volatile java.lang.Throwable pConstructorError;
    private static volatile java.lang.Throwable pInitError;
    private static volatile java.lang.Throwable pStartError;
    private static volatile java.lang.Throwable pStopError;
    private static volatile java.lang.Throwable constructorError;
    private static volatile java.lang.Throwable initError;
    private static volatile java.lang.Throwable startError;
    private static volatile java.lang.Throwable stopError;

    // ========== МЕТОДЫ ==========

    public static void launchApplication(java.lang.Class arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 36
        // Вызовы методов: java.security.AccessController.doPrivileged, java.lang.Class.getClassLoader, java.lang.Class.forName, java.io.PrintStream.printf, java.lang.Exception.printStackTrace
        // Доступ к полям: com.sun.javafx.application.LauncherImpl.savedPreloaderClass, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void launchApplication(java.lang.Class arg0, java.lang.Class arg1, java.lang.String[] arg2) {
        // Байткод инструкций: 83
        // Строковые константы: "Application launch must not be...", "Application launch must not be...", "JavaFX-Launcher" и еще 1
        // Вызовы методов: com.sun.glass.ui.Application.isEventThread, java.lang.IllegalStateException.<init>, java.util.concurrent.atomic.AtomicBoolean.getAndSet, java.lang.Class.isAssignableFrom, java.lang.Class.getName и другие...
        // Доступ к полям: com.sun.javafx.application.LauncherImpl.launchCalled, com.sun.javafx.application.LauncherImpl.launchException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void launchApplication(java.lang.String arg0, java.lang.String arg1, java.lang.String[] arg2) {
        // Байткод инструкций: 268
        // Строковые константы: "LM_JAR", "Can't get manifest attributes ...", "JavaFX-Class-Path" и еще 14
        // Вызовы методов: java.io.PrintStream.println, java.lang.String.equals, com.sun.javafx.application.LauncherImpl.getJarAttributes, com.sun.javafx.application.LauncherImpl.abort, java.util.jar.Attributes.getValue и другие...
        // Доступ к полям: com.sun.javafx.application.LauncherImpl.verbose, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.Class loadClass(com.sun.javafx.application.ModuleAccess arg0, java.lang.String arg1) {
        // Байткод инструкций: 59
        // Строковые константы: "os.name", "", "OS X"
        // Вызовы методов: java.lang.Thread.currentThread, java.lang.Thread.getContextClassLoader, com.sun.javafx.application.ModuleAccess.classForName, java.lang.Class.forName, java.lang.System.getProperty и другие...
        // Доступ к полям: java.text.Normalizer$Form.NFD, java.text.Normalizer$Form.NFC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void launchApplicationWithArgs(com.sun.javafx.application.ModuleAccess arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String[] arg3) {
        // Байткод инструкций: 141
        // Строковые константы: "Toolkit initialization error", "main", "Calling main(String[]) method" и еще 3
        // Вызовы методов: com.sun.javafx.application.LauncherImpl.startToolkit, com.sun.javafx.application.LauncherImpl.abort, java.util.concurrent.atomic.AtomicReference.<init>, com.sun.javafx.application.PlatformImpl.runAndWait, java.util.concurrent.atomic.AtomicReference.get и другие...
        // Доступ к полям: com.sun.javafx.application.LauncherImpl.savedPreloaderClass, com.sun.javafx.application.LauncherImpl.verbose, java.lang.System.err, com.sun.javafx.application.LauncherImpl.savedMainCcl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.net.URL fileToURL(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: java.io.File.getCanonicalFile, java.io.File.toURI, java.net.URI.toURL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.ClassLoader setupJavaFXClassLoader(java.io.File arg0, java.lang.String arg1) {
        // Байткод инструкций: 211
        // Строковые константы: " ", "java.class.path", "===== URL list" и еще 1
        // Вызовы методов: java.io.File.getParentFile, java.util.ArrayList.<init>, java.lang.String.length, java.lang.String.indexOf, java.io.File.<init> и другие...
        // Доступ к полям: com.sun.javafx.application.LauncherImpl.verbose, java.lang.System.err, java.io.File.pathSeparatorChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String decodeBase64(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Base64.getDecoder, java.util.Base64$Decoder.decode, java.lang.String.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String[] getAppArguments(java.util.jar.Attributes arg0) {
        // Байткод инструкций: 97
        // Строковые константы: "JavaFX-Argument-", "JavaFX-Parameter-Name-", "JavaFX-Parameter-Value-" и еще 2
        // Вызовы методов: java.util.LinkedList.<init>, java.util.jar.Attributes.getValue, com.sun.javafx.application.LauncherImpl.decodeBase64, java.util.List.add, java.io.PrintStream.println и другие...
        // Доступ к полям: com.sun.javafx.application.LauncherImpl.verbose, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void abort(java.lang.Throwable arg0, java.lang.String arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.String.format, java.io.PrintStream.println, java.lang.System.exit
        // Доступ к полям: java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.util.jar.Attributes getJarAttributes(java.lang.String arg0) {
        // Байткод инструкций: 70
        // Строковые константы: "No manifest in jar file %1$s", "Error launching jar file %1%s"
        // Вызовы методов: java.util.jar.JarFile.<init>, java.util.jar.JarFile.getManifest, com.sun.javafx.application.LauncherImpl.abort, java.util.jar.Manifest.getMainAttributes, java.util.jar.JarFile.close и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void startToolkit() throws java.lang.InterruptedException {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.concurrent.atomic.AtomicBoolean.getAndSet, java.util.concurrent.CountDownLatch.<init>, com.sun.javafx.application.PlatformImpl.startup, java.util.concurrent.CountDownLatch.await
        // Доступ к полям: com.sun.javafx.application.LauncherImpl.toolkitStarted
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void launchApplication1(java.lang.Class arg0, java.lang.Class arg1, java.lang.String[] arg2) throws java.lang.Exception {
        // Байткод инструкций: 318
        // Строковые константы: "Exception in Preloader init me...", "Exception in Application init ...", "Exception in Preloader init me..." и еще 5
        // Вызовы методов: com.sun.javafx.application.LauncherImpl.startToolkit, java.lang.Thread.currentThread, java.lang.Thread.getContextClassLoader, com.sun.javafx.application.PlatformImpl.runLater, java.util.concurrent.atomic.AtomicBoolean.<init> и другие...
        // Доступ к полям: com.sun.javafx.application.LauncherImpl.savedMainCcl, com.sun.javafx.application.LauncherImpl.currentPreloader, com.sun.javafx.application.LauncherImpl.error, java.lang.System.err, com.sun.javafx.application.LauncherImpl.pInitError
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void notifyStateChange(javafx.application.Preloader arg0, javafx.application.Preloader$StateChangeNotification$Type arg1, javafx.application.Application arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.application.PlatformImpl.runAndWait
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void notifyProgress(javafx.application.Preloader arg0, double arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.application.PlatformImpl.runAndWait
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean notifyError(java.lang.String arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.concurrent.atomic.AtomicBoolean.<init>, com.sun.javafx.application.PlatformImpl.runAndWait, java.util.concurrent.atomic.AtomicBoolean.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static void notifyCurrentPreloader(javafx.application.Preloader$PreloaderNotification arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.application.PlatformImpl.runAndWait
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void notifyPreloader(javafx.application.Application arg0, javafx.application.Preloader$PreloaderNotification arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.concurrent.atomic.AtomicBoolean.get, com.sun.javafx.application.LauncherImpl.notifyCurrentPreloader
        // Доступ к полям: com.sun.javafx.application.LauncherImpl.launchCalled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private LauncherImpl() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.InternalError.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$notifyCurrentPreloader$14(javafx.application.Preloader$PreloaderNotification arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.application.Preloader.handleApplicationNotification
        // Доступ к полям: com.sun.javafx.application.LauncherImpl.currentPreloader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$notifyError$13(java.lang.String arg0, java.lang.Throwable arg1, java.util.concurrent.atomic.AtomicBoolean arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: javafx.application.Preloader$ErrorNotification.<init>, javafx.application.Preloader.handleErrorNotification, java.util.concurrent.atomic.AtomicBoolean.set, java.lang.Throwable.printStackTrace
        // Доступ к полям: com.sun.javafx.application.LauncherImpl.currentPreloader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$notifyProgress$12(javafx.application.Preloader arg0, double arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.application.Preloader$ProgressNotification.<init>, javafx.application.Preloader.handleProgressNotification
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$notifyStateChange$11(javafx.application.Preloader arg0, javafx.application.Preloader$StateChangeNotification$Type arg1, javafx.application.Application arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.application.Preloader$StateChangeNotification.<init>, javafx.application.Preloader.handleStateChangeNotification
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$launchApplication1$10(javafx.application.Application arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "Exception in Application stop ..."
        // Вызовы методов: javafx.application.Application.stop, java.io.PrintStream.println
        // Доступ к полям: java.lang.System.err, com.sun.javafx.application.LauncherImpl.stopError, com.sun.javafx.application.LauncherImpl.error
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$launchApplication1$9(java.util.concurrent.atomic.AtomicBoolean arg0, javafx.application.Application arg1) {
        // Байткод инструкций: 27
        // Строковые константы: "Exception in Application start..."
        // Вызовы методов: java.util.concurrent.atomic.AtomicBoolean.set, javafx.stage.Stage.<init>, com.sun.javafx.stage.StageHelper.setPrimary, javafx.application.Application.start, java.io.PrintStream.println
        // Доступ к полям: java.lang.System.err, com.sun.javafx.application.LauncherImpl.startError, com.sun.javafx.application.LauncherImpl.error
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$launchApplication1$8(java.lang.Class arg0, java.util.concurrent.atomic.AtomicReference arg1, java.lang.String[] arg2) {
        // Байткод инструкций: 36
        // Строковые константы: "Exception in Application const..."
        // Вызовы методов: java.lang.Class.getConstructor, java.lang.reflect.Constructor.newInstance, java.util.concurrent.atomic.AtomicReference.set, java.util.concurrent.atomic.AtomicReference.get, com.sun.javafx.application.ParametersImpl.<init>
        // Доступ к полям: java.lang.System.err, com.sun.javafx.application.LauncherImpl.constructorError, com.sun.javafx.application.LauncherImpl.error
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$launchApplication1$7(java.util.concurrent.atomic.AtomicBoolean arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "Exception in Preloader start m..."
        // Вызовы методов: java.util.concurrent.atomic.AtomicBoolean.set, javafx.stage.Stage.<init>, com.sun.javafx.stage.StageHelper.setPrimary, javafx.application.Preloader.start, java.io.PrintStream.println
        // Доступ к полям: com.sun.javafx.application.LauncherImpl.currentPreloader, java.lang.System.err, com.sun.javafx.application.LauncherImpl.pStartError, com.sun.javafx.application.LauncherImpl.error
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$launchApplication1$6(java.lang.Class arg0, java.util.concurrent.atomic.AtomicReference arg1, java.lang.String[] arg2) {
        // Байткод инструкций: 34
        // Строковые константы: "Exception in Preloader constru..."
        // Вызовы методов: java.lang.Class.getConstructor, java.lang.reflect.Constructor.newInstance, java.util.concurrent.atomic.AtomicReference.set, java.util.concurrent.atomic.AtomicReference.get, com.sun.javafx.application.ParametersImpl.<init>
        // Доступ к полям: java.lang.System.err, com.sun.javafx.application.LauncherImpl.pConstructorError, com.sun.javafx.application.LauncherImpl.error
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$launchApplication1$5(java.lang.ClassLoader arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Thread.currentThread, java.lang.Thread.setContextClassLoader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$startToolkit$4(java.util.concurrent.CountDownLatch arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: java.util.concurrent.CountDownLatch.countDown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$launchApplicationWithArgs$3(com.sun.javafx.application.ModuleAccess arg0, java.lang.String arg1, java.util.concurrent.atomic.AtomicReference arg2, java.lang.String arg3, java.util.concurrent.atomic.AtomicReference arg4) {
        // Байткод инструкций: 77
        // Строковые константы: "Missing JavaFX application cla...", "Missing JavaFX application cla...", "Missing JavaFX preloader class..." и еще 1
        // Вызовы методов: com.sun.javafx.application.LauncherImpl.loadClass, com.sun.javafx.application.ModuleAccess.getName, com.sun.javafx.application.LauncherImpl.abort, java.util.concurrent.atomic.AtomicReference.set, java.lang.Class.isAssignableFrom и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$launchApplication$2(java.lang.Class arg0, java.lang.Class arg1, java.lang.String[] arg2, java.util.concurrent.CountDownLatch arg3) {
        // Байткод инструкций: 50
        // Строковые константы: "Application launch exception", "Application launch error"
        // Вызовы методов: com.sun.javafx.application.LauncherImpl.launchApplication1, java.util.concurrent.CountDownLatch.countDown, java.lang.RuntimeException.<init>
        // Доступ к полям: com.sun.javafx.application.LauncherImpl.launchException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String lambda$launchApplication$1() {
        // Байткод инструкций: 3
        // Строковые константы: "javafx.preloader"
        // Вызовы методов: java.lang.System.getProperty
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
