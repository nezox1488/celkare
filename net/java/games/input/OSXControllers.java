package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/OSXControllers.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

final class OSXControllers {

    // ========== ПОЛЯ ==========
    private static final net.java.games.input.OSXEvent osx_event;

    // ========== МЕТОДЫ ==========

    OSXControllers() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static final synchronized float poll(net.java.games.input.OSXHIDElement arg0) throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: net.java.games.input.OSXHIDElement.getElementValue, net.java.games.input.OSXEvent.getValue, net.java.games.input.OSXHIDElement.convertValue
        // Доступ к полям: net.java.games.input.OSXControllers.osx_event
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static final synchronized boolean getNextDeviceEvent(net.java.games.input.Event arg0, net.java.games.input.OSXHIDQueue arg1) throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: net.java.games.input.OSXHIDQueue.getNextEvent, net.java.games.input.OSXHIDQueue.mapEvent, net.java.games.input.OSXComponent.getElement, net.java.games.input.OSXEvent.getValue, net.java.games.input.OSXHIDElement.convertValue
        // Доступ к полям: net.java.games.input.OSXControllers.osx_event
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
