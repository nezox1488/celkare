package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/LinuxMouse.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

final class LinuxMouse extends net.java.games.input.Mouse {

    // ========== ПОЛЯ ==========
    private final net.java.games.input.Controller$PortType port;
    private final net.java.games.input.LinuxEventDevice device;

    // ========== МЕТОДЫ ==========

    protected LinuxMouse(net.java.games.input.LinuxEventDevice arg0, net.java.games.input.Component[] arg1, net.java.games.input.Controller[] arg2, net.java.games.input.Rumbler[] arg3) throws java.io.IOException {
        // Байткод инструкций: 15
        // Вызовы методов: net.java.games.input.LinuxEventDevice.getName, net.java.games.input.Mouse.<init>, net.java.games.input.LinuxEventDevice.getPortType
        // Доступ к полям: net.java.games.input.LinuxMouse.device, net.java.games.input.LinuxMouse.port
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final net.java.games.input.Controller$PortType getPortType() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.LinuxMouse.port
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void pollDevice() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: net.java.games.input.LinuxEventDevice.pollKeyStates
        // Доступ к полям: net.java.games.input.LinuxMouse.device
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final boolean getNextDeviceEvent(net.java.games.input.Event arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: net.java.games.input.LinuxControllers.getNextDeviceEvent
        // Доступ к полям: net.java.games.input.LinuxMouse.device
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
