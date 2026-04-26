package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/RawMouse$Button.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

final class RawMouse$Button extends net.java.games.input.AbstractComponent {

    // ========== ПОЛЯ ==========
    private final net.java.games.input.RawDevice device;
    private final int button_id;

    // ========== МЕТОДЫ ==========

    public RawMouse$Button(net.java.games.input.RawDevice arg0, net.java.games.input.Component$Identifier$Button arg1, int arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: net.java.games.input.Component$Identifier$Button.getName, net.java.games.input.AbstractComponent.<init>
        // Доступ к полям: net.java.games.input.RawMouse$Button.device, net.java.games.input.RawMouse$Button.button_id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final float poll() throws java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: net.java.games.input.RawDevice.getButtonState
        // Доступ к полям: net.java.games.input.RawMouse$Button.device, net.java.games.input.RawMouse$Button.button_id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public final boolean isAnalog() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isRelative() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
