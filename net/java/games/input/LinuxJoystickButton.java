package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/LinuxJoystickButton.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

final class LinuxJoystickButton extends net.java.games.input.AbstractComponent {

    // ========== ПОЛЯ ==========
    private float value;

    // ========== МЕТОДЫ ==========

    public LinuxJoystickButton(net.java.games.input.Component$Identifier arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: net.java.games.input.Component$Identifier.getName, net.java.games.input.AbstractComponent.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isRelative() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    final void setValue(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: net.java.games.input.LinuxJoystickButton.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final float poll() throws java.io.IOException {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.LinuxJoystickButton.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

}
