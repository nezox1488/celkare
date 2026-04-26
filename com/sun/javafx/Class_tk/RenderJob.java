package com.sun.javafx.tk;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/RenderJob.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class RenderJob extends java.util.concurrent.FutureTask {

    // ========== ПОЛЯ ==========
    private com.sun.javafx.tk.CompletionListener listener;
    private java.lang.Object futureReturn;

    // ========== МЕТОДЫ ==========

    public RenderJob(java.lang.Runnable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.FutureTask.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RenderJob(java.lang.Runnable arg0, com.sun.javafx.tk.CompletionListener arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.concurrent.FutureTask.<init>, com.sun.javafx.tk.RenderJob.setCompletionListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.tk.CompletionListener getCompletionListener() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.RenderJob.listener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setCompletionListener(com.sun.javafx.tk.CompletionListener arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.tk.RenderJob.listener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void run() {
        // Байткод инструкций: 50
        // Строковые константы: "RenderJob.run: task cancelled", "RenderJob.run: internal except..."
        // Вызовы методов: java.util.concurrent.FutureTask.runAndReset, java.util.concurrent.FutureTask.get, java.io.PrintStream.println, java.util.concurrent.ExecutionException.getCause, java.lang.Throwable.printStackTrace
        // Доступ к полям: java.lang.System.err, com.sun.javafx.tk.RenderJob.listener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object get() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.RenderJob.futureReturn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setFutureReturn(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.tk.RenderJob.futureReturn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
