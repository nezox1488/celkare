package com.sun.javafx.runtime.async;

// Декомпилировано с демаппингом из: com/sun/javafx/runtime/async/AbstractAsyncOperation.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class AbstractAsyncOperation implements com.sun.javafx.runtime.async.AsyncOperation, java.util.concurrent.Callable {

    // ========== ПОЛЯ ==========
    protected final java.util.concurrent.FutureTask future;
    protected final com.sun.javafx.runtime.async.AsyncOperationListener listener;
    private int progressGranularity;
    private int progressMax;
    private int lastProgress;
    private int progressIncrement;
    private int nextProgress;
    private int bytesRead;

    // ========== МЕТОДЫ ==========

    protected AbstractAsyncOperation(com.sun.javafx.runtime.async.AsyncOperationListener arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.Object.<init>, com.sun.javafx.runtime.async.AbstractAsyncOperation$1.<init>, com.sun.javafx.runtime.async.AbstractAsyncOperation$2.<init>
        // Доступ к полям: com.sun.javafx.runtime.async.AbstractAsyncOperation.progressGranularity, com.sun.javafx.runtime.async.AbstractAsyncOperation.listener, com.sun.javafx.runtime.async.AbstractAsyncOperation.future
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isCancelled() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.FutureTask.isCancelled
        // Доступ к полям: com.sun.javafx.runtime.async.AbstractAsyncOperation.future
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isDone() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.FutureTask.isDone
        // Доступ к полям: com.sun.javafx.runtime.async.AbstractAsyncOperation.future
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void cancel() {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.concurrent.FutureTask.cancel
        // Доступ к полям: com.sun.javafx.runtime.async.AbstractAsyncOperation.future
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void start() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.runtime.async.BackgroundExecutor.getExecutor, java.util.concurrent.ExecutorService.execute
        // Доступ к полям: com.sun.javafx.runtime.async.AbstractAsyncOperation.future
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void notifyProgress() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.application.Platform.runLater
        // Доступ к полям: com.sun.javafx.runtime.async.AbstractAsyncOperation.lastProgress, com.sun.javafx.runtime.async.AbstractAsyncOperation.progressMax
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void addProgress(int arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: com.sun.javafx.runtime.async.AbstractAsyncOperation.notifyProgress
        // Доступ к полям: com.sun.javafx.runtime.async.AbstractAsyncOperation.bytesRead, com.sun.javafx.runtime.async.AbstractAsyncOperation.nextProgress, com.sun.javafx.runtime.async.AbstractAsyncOperation.lastProgress, com.sun.javafx.runtime.async.AbstractAsyncOperation.progressIncrement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int getProgressMax() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.runtime.async.AbstractAsyncOperation.progressMax
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void setProgressMax(int arg0) {
        // Байткод инструкций: 49
        // Вызовы методов: com.sun.javafx.runtime.async.AbstractAsyncOperation.notifyProgress
        // Доступ к полям: com.sun.javafx.runtime.async.AbstractAsyncOperation.progressGranularity, com.sun.javafx.runtime.async.AbstractAsyncOperation.progressIncrement, com.sun.javafx.runtime.async.AbstractAsyncOperation.progressMax, com.sun.javafx.runtime.async.AbstractAsyncOperation.lastProgress, com.sun.javafx.runtime.async.AbstractAsyncOperation.nextProgress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int getProgressGranularity() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.runtime.async.AbstractAsyncOperation.progressGranularity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void setProgressGranularity(int arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.sun.javafx.runtime.async.AbstractAsyncOperation.notifyProgress
        // Доступ к полям: com.sun.javafx.runtime.async.AbstractAsyncOperation.progressGranularity, com.sun.javafx.runtime.async.AbstractAsyncOperation.progressMax, com.sun.javafx.runtime.async.AbstractAsyncOperation.progressIncrement, com.sun.javafx.runtime.async.AbstractAsyncOperation.lastProgress, com.sun.javafx.runtime.async.AbstractAsyncOperation.nextProgress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$notifyProgress$1(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.runtime.async.AsyncOperationListener.onProgress
        // Доступ к полям: com.sun.javafx.runtime.async.AbstractAsyncOperation.listener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Object lambda$new$0() throws java.lang.Exception {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.runtime.async.AbstractAsyncOperation.call
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
