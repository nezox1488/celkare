package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/LinuxJoystickAbstractController.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

final class LinuxJoystickAbstractController extends net.java.games.input.AbstractController {

    // ========== ПОЛЯ ==========
    private final net.java.games.input.LinuxJoystickDevice device;

    // ========== МЕТОДЫ ==========

    protected LinuxJoystickAbstractController(net.java.games.input.LinuxJoystickDevice arg0, net.java.games.input.Component[] arg1, net.java.games.input.Controller[] arg2, net.java.games.input.Rumbler[] arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: net.java.games.input.LinuxJoystickDevice.getName, net.java.games.input.AbstractController.<init>
        // Доступ к полям: net.java.games.input.LinuxJoystickAbstractController.device
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void setDeviceEventQueueSize(int arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: net.java.games.input.LinuxJoystickDevice.setBufferSize
        // Доступ к полям: net.java.games.input.LinuxJoystickAbstractController.device
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void pollDevice() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: net.java.games.input.LinuxJoystickDevice.poll
        // Доступ к полям: net.java.games.input.LinuxJoystickAbstractController.device
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final boolean getNextDeviceEvent(net.java.games.input.Event arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: net.java.games.input.LinuxJoystickDevice.getNextEvent
        // Доступ к полям: net.java.games.input.LinuxJoystickAbstractController.device
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public net.java.games.input.Controller$Type getType() {
        // Байткод инструкций: 2
        // Доступ к полям: net.java.games.input.Controller$Type.STICK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
