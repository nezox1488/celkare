package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/LinuxCombinedController.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

public class LinuxCombinedController extends net.java.games.input.AbstractController {

    // ========== ПОЛЯ ==========
    private net.java.games.input.LinuxAbstractController eventController;
    private net.java.games.input.LinuxJoystickAbstractController joystickController;

    // ========== МЕТОДЫ ==========

    LinuxCombinedController(net.java.games.input.LinuxAbstractController arg0, net.java.games.input.LinuxJoystickAbstractController arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: net.java.games.input.LinuxAbstractController.getName, net.java.games.input.LinuxJoystickAbstractController.getComponents, net.java.games.input.LinuxAbstractController.getControllers, net.java.games.input.LinuxAbstractController.getRumblers, net.java.games.input.AbstractController.<init>
        // Доступ к полям: net.java.games.input.LinuxCombinedController.eventController, net.java.games.input.LinuxCombinedController.joystickController
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean getNextDeviceEvent(net.java.games.input.Event arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: net.java.games.input.LinuxJoystickAbstractController.getNextDeviceEvent
        // Доступ к полям: net.java.games.input.LinuxCombinedController.joystickController
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final net.java.games.input.Controller$PortType getPortType() {
        // Байткод инструкций: 4
        // Вызовы методов: net.java.games.input.LinuxAbstractController.getPortType
        // Доступ к полям: net.java.games.input.LinuxCombinedController.eventController
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void pollDevice() throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: net.java.games.input.LinuxAbstractController.pollDevice, net.java.games.input.LinuxJoystickAbstractController.pollDevice
        // Доступ к полям: net.java.games.input.LinuxCombinedController.eventController, net.java.games.input.LinuxCombinedController.joystickController
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public net.java.games.input.Controller$Type getType() {
        // Байткод инструкций: 4
        // Вызовы методов: net.java.games.input.LinuxAbstractController.getType
        // Доступ к полям: net.java.games.input.LinuxCombinedController.eventController
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
