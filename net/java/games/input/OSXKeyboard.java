package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/OSXKeyboard.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

final class OSXKeyboard extends net.java.games.input.Keyboard {

    // ========== ПОЛЯ ==========
    private final net.java.games.input.Controller$PortType port;
    private final net.java.games.input.OSXHIDQueue queue;

    // ========== МЕТОДЫ ==========

    protected OSXKeyboard(net.java.games.input.OSXHIDDevice arg0, net.java.games.input.OSXHIDQueue arg1, net.java.games.input.Component[] arg2, net.java.games.input.Controller[] arg3, net.java.games.input.Rumbler[] arg4) {
        // Байткод инструкций: 15
        // Вызовы методов: net.java.games.input.OSXHIDDevice.getProductName, net.java.games.input.Keyboard.<init>, net.java.games.input.OSXHIDDevice.getPortType
        // Доступ к полям: net.java.games.input.OSXKeyboard.queue, net.java.games.input.OSXKeyboard.port
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final boolean getNextDeviceEvent(net.java.games.input.Event arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: net.java.games.input.OSXControllers.getNextDeviceEvent
        // Доступ к полям: net.java.games.input.OSXKeyboard.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final void setDeviceEventQueueSize(int arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: net.java.games.input.OSXHIDQueue.setQueueDepth
        // Доступ к полям: net.java.games.input.OSXKeyboard.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final net.java.games.input.Controller$PortType getPortType() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.OSXKeyboard.port
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
