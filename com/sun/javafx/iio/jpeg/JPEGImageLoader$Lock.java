package com.sun.javafx.iio.jpeg;

// Декомпилировано с демаппингом из: com/sun/javafx/iio/jpeg/JPEGImageLoader$Lock.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class JPEGImageLoader$Lock {

    // ========== ПОЛЯ ==========
    private boolean locked;

    // ========== МЕТОДЫ ==========

    public JPEGImageLoader$Lock() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.javafx.iio.jpeg.JPEGImageLoader$Lock.locked
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized boolean isLocked() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.iio.jpeg.JPEGImageLoader$Lock.locked
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public synchronized void lock() {
        // Байткод инструкций: 13
        // Строковые константы: "Recursive loading is not allow..."
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // Доступ к полям: com.sun.javafx.iio.jpeg.JPEGImageLoader$Lock.locked
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void unlock() {
        // Байткод инструкций: 13
        // Строковые константы: "Invalid loader state."
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // Доступ к полям: com.sun.javafx.iio.jpeg.JPEGImageLoader$Lock.locked
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
