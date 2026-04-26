package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/OSXComponent.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

class OSXComponent extends net.java.games.input.AbstractComponent {

    // ========== ПОЛЯ ==========
    private final net.java.games.input.OSXHIDElement element;

    // ========== МЕТОДЫ ==========

    public OSXComponent(net.java.games.input.Component$Identifier arg0, net.java.games.input.OSXHIDElement arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: net.java.games.input.Component$Identifier.getName, net.java.games.input.AbstractComponent.<init>
        // Доступ к полям: net.java.games.input.OSXComponent.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isRelative() {
        // Байткод инструкций: 4
        // Вызовы методов: net.java.games.input.OSXHIDElement.isRelative
        // Доступ к полям: net.java.games.input.OSXComponent.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isAnalog() {
        // Байткод инструкций: 4
        // Вызовы методов: net.java.games.input.OSXHIDElement.isAnalog
        // Доступ к полям: net.java.games.input.OSXComponent.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final net.java.games.input.OSXHIDElement getElement() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.OSXComponent.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected float poll() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: net.java.games.input.OSXControllers.poll
        // Доступ к полям: net.java.games.input.OSXComponent.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

}
