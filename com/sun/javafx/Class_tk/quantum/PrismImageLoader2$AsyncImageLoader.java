package com.sun.javafx.tk.quantum;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/quantum/PrismImageLoader2$AsyncImageLoader.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class PrismImageLoader2$AsyncImageLoader extends com.sun.javafx.runtime.async.AbstractRemoteResource {

    // ========== ПОЛЯ ==========
    private static final java.util.concurrent.ExecutorService BG_LOADING_EXECUTOR;
    private final java.security.AccessControlContext acc;
    double width;
    double height;
    boolean preserveRatio;
    boolean smooth;

    // ========== МЕТОДЫ ==========

    public PrismImageLoader2$AsyncImageLoader(com.sun.javafx.runtime.async.AsyncOperationListener arg0, java.lang.String arg1, double arg2, double arg3, boolean arg4, boolean arg5) {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.javafx.runtime.async.AbstractRemoteResource.<init>, java.security.AccessController.getContext
        // Доступ к полям: com.sun.javafx.tk.quantum.PrismImageLoader2$AsyncImageLoader.width, com.sun.javafx.tk.quantum.PrismImageLoader2$AsyncImageLoader.height, com.sun.javafx.tk.quantum.PrismImageLoader2$AsyncImageLoader.preserveRatio, com.sun.javafx.tk.quantum.PrismImageLoader2$AsyncImageLoader.smooth, com.sun.javafx.tk.quantum.PrismImageLoader2$AsyncImageLoader.acc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.sun.javafx.tk.quantum.PrismImageLoader2 processStream(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.tk.quantum.PrismImageLoader2.<init>
        // Доступ к полям: com.sun.javafx.tk.quantum.PrismImageLoader2$AsyncImageLoader.width, com.sun.javafx.tk.quantum.PrismImageLoader2$AsyncImageLoader.height, com.sun.javafx.tk.quantum.PrismImageLoader2$AsyncImageLoader.preserveRatio, com.sun.javafx.tk.quantum.PrismImageLoader2$AsyncImageLoader.smooth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.tk.quantum.PrismImageLoader2 call() throws java.io.IOException {
        // Байткод инструкций: 26
        // Вызовы методов: java.security.AccessController.doPrivileged, java.security.PrivilegedActionException.getCause, java.lang.reflect.UndeclaredThrowableException.<init>
        // Доступ к полям: com.sun.javafx.tk.quantum.PrismImageLoader2$AsyncImageLoader.acc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void start() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.ExecutorService.execute
        // Доступ к полям: com.sun.javafx.tk.quantum.PrismImageLoader2$AsyncImageLoader.BG_LOADING_EXECUTOR, com.sun.javafx.tk.quantum.PrismImageLoader2$AsyncImageLoader.future
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.util.concurrent.ExecutorService createExecutor() {
        // Байткод инструкций: 17
        // Вызовы методов: java.security.AccessController.doPrivileged, java.util.concurrent.Executors.newCachedThreadPool, java.util.concurrent.ThreadPoolExecutor.setKeepAliveTime
        // Доступ к полям: java.util.concurrent.TimeUnit.SECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object call() throws java.io.IOException {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.tk.quantum.PrismImageLoader2$AsyncImageLoader.call
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object processStream(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.tk.quantum.PrismImageLoader2$AsyncImageLoader.processStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Thread lambda$createExecutor$3(java.lang.ThreadGroup arg0, java.lang.Runnable arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Thread lambda$createExecutor$2(java.lang.ThreadGroup arg0, java.lang.Runnable arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Thread.<init>, java.lang.Thread.setPriority
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.ThreadGroup lambda$createExecutor$1() {
        // Байткод инструкций: 7
        // Строковые константы: "Background image loading threa..."
        // Вызовы методов: com.sun.javafx.tk.quantum.QuantumToolkit.getFxUserThread, java.lang.Thread.getThreadGroup, java.lang.ThreadGroup.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.tk.quantum.PrismImageLoader2 lambda$call$0() throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.tk.quantum.PrismImageLoader2$AsyncImageLoader.access$001
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object access$001(com.sun.javafx.tk.quantum.PrismImageLoader2$AsyncImageLoader arg0) throws java.io.IOException {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.runtime.async.AbstractRemoteResource.call
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
