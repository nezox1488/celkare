package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/OSXHIDDeviceIterator.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

final class OSXHIDDeviceIterator {

    // ========== ПОЛЯ ==========
    private final long iterator_address;

    // ========== МЕТОДЫ ==========

    public OSXHIDDeviceIterator() throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, net.java.games.input.OSXHIDDeviceIterator.nCreateIterator
        // Доступ к полям: net.java.games.input.OSXHIDDeviceIterator.iterator_address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final native long nCreateIterator();

    public final void close() {
        // Байткод инструкций: 4
        // Вызовы методов: net.java.games.input.OSXHIDDeviceIterator.nReleaseIterator
        // Доступ к полям: net.java.games.input.OSXHIDDeviceIterator.iterator_address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final native void nReleaseIterator(long arg0);

    public final net.java.games.input.OSXHIDDevice next() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: net.java.games.input.OSXHIDDeviceIterator.nNext
        // Доступ к полям: net.java.games.input.OSXHIDDeviceIterator.iterator_address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static final native net.java.games.input.OSXHIDDevice nNext(long arg0) throws java.io.IOException;

}
