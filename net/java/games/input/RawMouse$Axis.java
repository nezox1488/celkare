package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/RawMouse$Axis.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

final class RawMouse$Axis extends net.java.games.input.AbstractComponent {

    // ========== ПОЛЯ ==========
    private final net.java.games.input.RawDevice device;

    // ========== МЕТОДЫ ==========

    public RawMouse$Axis(net.java.games.input.RawDevice arg0, net.java.games.input.Component$Identifier$Axis arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: net.java.games.input.Component$Identifier$Axis.getName, net.java.games.input.AbstractComponent.<init>
        // Доступ к полям: net.java.games.input.RawMouse$Axis.device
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
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final float poll() throws java.io.IOException {
        // Байткод инструкций: 43
        // Строковые константы: "Unknown raw axis: "
        // Вызовы методов: net.java.games.input.RawMouse$Axis.getIdentifier, net.java.games.input.RawDevice.getRelativeX, net.java.games.input.RawDevice.getRelativeY, net.java.games.input.RawDevice.getWheel, java.lang.StringBuffer.<init>
        // Доступ к полям: net.java.games.input.Component$Identifier$Axis.X, net.java.games.input.RawMouse$Axis.device, net.java.games.input.Component$Identifier$Axis.Y, net.java.games.input.Component$Identifier$Axis.Z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

}
