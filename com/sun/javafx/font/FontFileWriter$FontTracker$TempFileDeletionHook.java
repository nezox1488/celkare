package com.sun.javafx.font;

// Декомпилировано с демаппингом из: com/sun/javafx/font/FontFileWriter$FontTracker$TempFileDeletionHook.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class FontFileWriter$FontTracker$TempFileDeletionHook {

    // ========== ПОЛЯ ==========
    private static java.util.HashMap files;
    private static java.lang.Thread field64;

    // ========== МЕТОДЫ ==========

    static void init() {
        // Байткод инструкций: 7
        // Вызовы методов: java.security.AccessController.doPrivileged
        // Доступ к полям: com.sun.javafx.font.FontFileWriter$FontTracker$TempFileDeletionHook.t
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private FontFileWriter$FontTracker$TempFileDeletionHook() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static synchronized void add(java.io.File arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.font.FontFileWriter$FontTracker$TempFileDeletionHook.init, java.util.HashMap.put
        // Доступ к полям: com.sun.javafx.font.FontFileWriter$FontTracker$TempFileDeletionHook.files
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static synchronized void set(java.io.File arg0, java.io.RandomAccessFile arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.HashMap.put
        // Доступ к полям: com.sun.javafx.font.FontFileWriter$FontTracker$TempFileDeletionHook.files
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static synchronized void remove(java.io.File arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.HashMap.remove
        // Доступ к полям: com.sun.javafx.font.FontFileWriter$FontTracker$TempFileDeletionHook.files
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static synchronized void runHooks() {
        // Байткод инструкций: 38
        // Вызовы методов: java.util.HashMap.isEmpty, java.util.HashMap.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: com.sun.javafx.font.FontFileWriter$FontTracker$TempFileDeletionHook.files
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.Object lambda$init$1() {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Thread.<init>, java.lang.Runtime.getRuntime, java.lang.Runtime.addShutdownHook
        // Доступ к полям: com.sun.javafx.font.FontFileWriter$FontTracker$TempFileDeletionHook.t
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$init$0() {
        // Байткод инструкций: 2
        // Вызовы методов: com.sun.javafx.font.FontFileWriter$FontTracker$TempFileDeletionHook.runHooks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
