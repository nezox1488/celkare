package com.sun.javafx.font;

// Декомпилировано с демаппингом из: com/sun/javafx/font/Disposer.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class Disposer implements java.lang.Runnable {

    // ========== ПОЛЯ ==========
    private static final java.lang.ref.ReferenceQueue queue;
    private static final java.util.Hashtable records;
    private static com.sun.javafx.font.Disposer disposerInstance;

    // ========== МЕТОДЫ ==========

    public Disposer() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.ref.WeakReference addRecord(java.lang.Object arg0, com.sun.javafx.font.DisposerRecord arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.ref.WeakReference.<init>, java.util.Hashtable.put
        // Доступ к полям: com.sun.javafx.font.Disposer.queue, com.sun.javafx.font.Disposer.disposerInstance, com.sun.javafx.font.Disposer.records
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void run() {
        // Байткод инструкций: 29
        // Вызовы методов: java.lang.ref.ReferenceQueue.remove, java.lang.ref.Reference.clear, java.util.Hashtable.remove, com.sun.javafx.font.DisposerRecord.dispose, java.io.PrintStream.println
        // Доступ к полям: com.sun.javafx.font.Disposer.queue, com.sun.javafx.font.Disposer.records, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
