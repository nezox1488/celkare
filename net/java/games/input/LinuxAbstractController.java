package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/LinuxAbstractController.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

final class LinuxAbstractController extends net.java.games.input.AbstractController {

    // ========== ПОЛЯ ==========
    private final net.java.games.input.Controller$PortType port;
    private final net.java.games.input.LinuxEventDevice device;
    private final net.java.games.input.Controller$Type type;

    // ========== МЕТОДЫ ==========

    protected LinuxAbstractController(net.java.games.input.LinuxEventDevice arg0, net.java.games.input.Component[] arg1, net.java.games.input.Controller[] arg2, net.java.games.input.Rumbler[] arg3, net.java.games.input.Controller$Type arg4) throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: net.java.games.input.LinuxEventDevice.getName, net.java.games.input.AbstractController.<init>, net.java.games.input.LinuxEventDevice.getPortType
        // Доступ к полям: net.java.games.input.LinuxAbstractController.device, net.java.games.input.LinuxAbstractController.port, net.java.games.input.LinuxAbstractController.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final net.java.games.input.Controller$PortType getPortType() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.LinuxAbstractController.port
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void pollDevice() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: net.java.games.input.LinuxEventDevice.pollKeyStates
        // Доступ к полям: net.java.games.input.LinuxAbstractController.device
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final boolean getNextDeviceEvent(net.java.games.input.Event arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: net.java.games.input.LinuxControllers.getNextDeviceEvent
        // Доступ к полям: net.java.games.input.LinuxAbstractController.device
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public net.java.games.input.Controller$Type getType() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.LinuxAbstractController.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
