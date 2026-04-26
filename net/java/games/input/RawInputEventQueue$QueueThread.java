package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/RawInputEventQueue$QueueThread.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

final class RawInputEventQueue$QueueThread extends java.lang.Thread {

    // ========== ПОЛЯ ==========
    private boolean initialized;
    private net.java.games.input.DummyWindow window;
    private java.io.IOException exception;
    private final net.java.games.input.RawInputEventQueue this$0;

    // ========== МЕТОДЫ ==========

    public RawInputEventQueue$QueueThread(net.java.games.input.RawInputEventQueue arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Thread.<init>, net.java.games.input.RawInputEventQueue$QueueThread.setDaemon
        // Доступ к полям: net.java.games.input.RawInputEventQueue$QueueThread.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isInitialized() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.RawInputEventQueue$QueueThread.initialized
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final java.io.IOException getException() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.RawInputEventQueue$QueueThread.exception
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void run() {
        // Байткод инструкций: 119
        // Вызовы методов: net.java.games.input.DummyWindow.<init>, net.java.games.input.RawInputEventQueue.access$000, java.lang.Object.notify, java.util.HashSet.<init>, net.java.games.input.RawInputEventQueue.access$100 и другие...
        // Доступ к полям: net.java.games.input.RawInputEventQueue$QueueThread.window, net.java.games.input.RawInputEventQueue$QueueThread.exception, net.java.games.input.RawInputEventQueue$QueueThread.initialized, net.java.games.input.RawInputEventQueue$QueueThread.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
