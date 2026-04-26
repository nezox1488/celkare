package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/Keyboard.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

public abstract class Keyboard extends net.java.games.input.AbstractController {

    // ========== МЕТОДЫ ==========

    protected Keyboard(java.lang.String arg0, net.java.games.input.Component[] arg1, net.java.games.input.Controller[] arg2, net.java.games.input.Rumbler[] arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: net.java.games.input.AbstractController.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public net.java.games.input.Controller$Type getType() {
        // Байткод инструкций: 2
        // Доступ к полям: net.java.games.input.Controller$Type.KEYBOARD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean isKeyDown(net.java.games.input.Component$Identifier$Key arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: net.java.games.input.Keyboard.getComponent, net.java.games.input.Component.getPollData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
