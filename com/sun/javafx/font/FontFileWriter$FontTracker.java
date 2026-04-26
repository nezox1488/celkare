package com.sun.javafx.font;

// Декомпилировано с демаппингом из: com/sun/javafx/font/FontFileWriter$FontTracker.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class FontFileWriter$FontTracker {

    // ========== ПОЛЯ ==========
    public static final int MAX_FILE_SIZE = 33554432;
    public static final int MAX_TOTAL_BYTES = 335544320;
    static int numBytes;
    static com.sun.javafx.font.FontFileWriter$FontTracker tracker;
    private static java.util.concurrent.Semaphore field78;

    // ========== МЕТОДЫ ==========

    FontFileWriter$FontTracker() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static synchronized com.sun.javafx.font.FontFileWriter$FontTracker getTracker() {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.font.FontFileWriter$FontTracker.<init>
        // Доступ к полям: com.sun.javafx.font.FontFileWriter$FontTracker.tracker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized int getNumBytes() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.javafx.font.FontFileWriter$FontTracker.numBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public synchronized void addBytes(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.sun.javafx.font.FontFileWriter$FontTracker.numBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void subBytes(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.sun.javafx.font.FontFileWriter$FontTracker.numBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static synchronized java.util.concurrent.Semaphore getCS() {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.concurrent.Semaphore.<init>
        // Доступ к полям: com.sun.javafx.font.FontFileWriter$FontTracker.cs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean acquirePermit() throws java.lang.InterruptedException {
        // Байткод инструкций: 5
        // Числовые константы: 120
        // Вызовы методов: com.sun.javafx.font.FontFileWriter$FontTracker.getCS, java.util.concurrent.Semaphore.tryAcquire
        // Доступ к полям: java.util.concurrent.TimeUnit.SECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void releasePermit() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.font.FontFileWriter$FontTracker.getCS, java.util.concurrent.Semaphore.release
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(java.io.File arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.font.FontFileWriter$FontTracker$TempFileDeletionHook.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void set(java.io.File arg0, java.io.RandomAccessFile arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.font.FontFileWriter$FontTracker$TempFileDeletionHook.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove(java.io.File arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.font.FontFileWriter$FontTracker$TempFileDeletionHook.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
