package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/DummyWindow.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

final class DummyWindow {

    // ========== ПОЛЯ ==========
    private final long hwnd_address;

    // ========== МЕТОДЫ ==========

    public DummyWindow() throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, net.java.games.input.DummyWindow.createWindow
        // Доступ к полям: net.java.games.input.DummyWindow.hwnd_address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final native long createWindow() throws java.io.IOException;

    public final void destroy() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: net.java.games.input.DummyWindow.nDestroy
        // Доступ к полям: net.java.games.input.DummyWindow.hwnd_address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final native void nDestroy(long arg0) throws java.io.IOException;

    public final long getHwnd() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.DummyWindow.hwnd_address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
