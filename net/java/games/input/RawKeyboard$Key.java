package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/RawKeyboard$Key.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

final class RawKeyboard$Key extends net.java.games.input.AbstractComponent {

    // ========== ПОЛЯ ==========
    private final net.java.games.input.RawDevice device;
    private final int vkey_code;

    // ========== МЕТОДЫ ==========

    public RawKeyboard$Key(net.java.games.input.RawDevice arg0, int arg1, net.java.games.input.Component$Identifier$Key arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: net.java.games.input.Component$Identifier$Key.getName, net.java.games.input.AbstractComponent.<init>
        // Доступ к полям: net.java.games.input.RawKeyboard$Key.device, net.java.games.input.RawKeyboard$Key.vkey_code
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final float poll() throws java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: net.java.games.input.RawDevice.isKeyDown
        // Доступ к полям: net.java.games.input.RawKeyboard$Key.device, net.java.games.input.RawKeyboard$Key.vkey_code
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
