package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/OSXAbstractController.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

final class OSXAbstractController extends net.java.games.input.AbstractController {

    // ========== ПОЛЯ ==========
    private final net.java.games.input.Controller$PortType port;
    private final net.java.games.input.OSXHIDQueue queue;
    private final net.java.games.input.Controller$Type type;

    // ========== МЕТОДЫ ==========

    protected OSXAbstractController(net.java.games.input.OSXHIDDevice arg0, net.java.games.input.OSXHIDQueue arg1, net.java.games.input.Component[] arg2, net.java.games.input.Controller[] arg3, net.java.games.input.Rumbler[] arg4, net.java.games.input.Controller$Type arg5) {
        // Байткод инструкций: 18
        // Вызовы методов: net.java.games.input.OSXHIDDevice.getProductName, net.java.games.input.AbstractController.<init>, net.java.games.input.OSXHIDDevice.getPortType
        // Доступ к полям: net.java.games.input.OSXAbstractController.queue, net.java.games.input.OSXAbstractController.type, net.java.games.input.OSXAbstractController.port
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final boolean getNextDeviceEvent(net.java.games.input.Event arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: net.java.games.input.OSXControllers.getNextDeviceEvent
        // Доступ к полям: net.java.games.input.OSXAbstractController.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final void setDeviceEventQueueSize(int arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: net.java.games.input.OSXHIDQueue.setQueueDepth
        // Доступ к полям: net.java.games.input.OSXAbstractController.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public net.java.games.input.Controller$Type getType() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.OSXAbstractController.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final net.java.games.input.Controller$PortType getPortType() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.OSXAbstractController.port
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
