package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/LinuxJoystickAxis.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

class LinuxJoystickAxis extends net.java.games.input.AbstractComponent {

    // ========== ПОЛЯ ==========
    private float value;
    private boolean analog;

    // ========== МЕТОДЫ ==========

    public LinuxJoystickAxis(net.java.games.input.Component$Identifier$Axis arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: net.java.games.input.LinuxJoystickAxis.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LinuxJoystickAxis(net.java.games.input.Component$Identifier$Axis arg0, boolean arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: net.java.games.input.Component$Identifier$Axis.getName, net.java.games.input.AbstractComponent.<init>
        // Доступ к полям: net.java.games.input.LinuxJoystickAxis.analog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isRelative() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isAnalog() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.LinuxJoystickAxis.analog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    final void setValue(float arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: net.java.games.input.LinuxJoystickAxis.resetHasPolled
        // Доступ к полям: net.java.games.input.LinuxJoystickAxis.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final float poll() throws java.io.IOException {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.LinuxJoystickAxis.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

}
