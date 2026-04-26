package com.sun.javafx.tk.quantum;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/quantum/QuantumRenderer$QuantumThreadFactory.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class QuantumRenderer$QuantumThreadFactory implements java.util.concurrent.ThreadFactory {

    // ========== ПОЛЯ ==========
    final java.util.concurrent.atomic.AtomicInteger threadNumber;
    static final boolean $assertionsDisabled;
    final com.sun.javafx.tk.quantum.QuantumRenderer this$0;

    // ========== МЕТОДЫ ==========

    private QuantumRenderer$QuantumThreadFactory(com.sun.javafx.tk.quantum.QuantumRenderer arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.atomic.AtomicInteger.<init>
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumRenderer$QuantumThreadFactory.this$0, com.sun.javafx.tk.quantum.QuantumRenderer$QuantumThreadFactory.threadNumber
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Thread newThread(java.lang.Runnable arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: com.sun.javafx.tk.quantum.QuantumRenderer$PipelineRunnable.<init>, java.security.AccessController.doPrivileged, java.util.concurrent.atomic.AtomicInteger.get, java.lang.AssertionError.<init>
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumRenderer$QuantumThreadFactory.this$0, com.sun.javafx.tk.quantum.QuantumRenderer._renderer, com.sun.javafx.tk.quantum.QuantumRenderer$QuantumThreadFactory.$assertionsDisabled, com.sun.javafx.tk.quantum.QuantumRenderer$QuantumThreadFactory.threadNumber
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Thread lambda$newThread$1(com.sun.javafx.tk.quantum.QuantumRenderer$PipelineRunnable arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Thread.<init>, java.util.concurrent.atomic.AtomicInteger.getAndIncrement, java.lang.Thread.setName, java.lang.Thread.setDaemon, java.lang.Thread.setUncaughtExceptionHandler
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumRenderer$QuantumThreadFactory.threadNumber
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$newThread$0(java.lang.Thread arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Thread.getName, java.lang.Object.getClass, java.lang.Class.getName, java.io.PrintStream.println, java.lang.Throwable.printStackTrace
        // Доступ к полям: java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
