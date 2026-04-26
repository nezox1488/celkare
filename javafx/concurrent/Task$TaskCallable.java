package javafx.concurrent;

// Декомпилировано с демаппингом из: javafx/concurrent/Task$TaskCallable.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class Task$TaskCallable implements java.util.concurrent.Callable {

    // ========== ПОЛЯ ==========
    private javafx.concurrent.Task task;

    // ========== МЕТОДЫ ==========

    private Task$TaskCallable() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object call() throws java.lang.Exception {
        // Байткод инструкций: 51
        // Вызовы методов: javafx.concurrent.Task.runLater, javafx.concurrent.Task.call, javafx.concurrent.Task.isCancelled, java.lang.Exception.<init> и другие...
        // Доступ к полям: javafx.concurrent.Task$TaskCallable.task, javafx.concurrent.Task.started
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$call$2(java.lang.Throwable arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.concurrent.Task._setException, javafx.concurrent.Task.setState
        // Доступ к полям: javafx.concurrent.Task$TaskCallable.task, javafx.concurrent.Worker$State.FAILED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$call$1(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.concurrent.Task.updateValue, javafx.concurrent.Task.setState
        // Доступ к полям: javafx.concurrent.Task$TaskCallable.task, javafx.concurrent.Worker$State.SUCCEEDED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$call$0() {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.concurrent.Task.setState
        // Доступ к полям: javafx.concurrent.Task$TaskCallable.task, javafx.concurrent.Worker$State.SCHEDULED, javafx.concurrent.Worker$State.RUNNING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
