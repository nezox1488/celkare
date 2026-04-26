package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/LinuxComponent.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

class LinuxComponent extends net.java.games.input.AbstractComponent {

    // ========== ПОЛЯ ==========
    private final net.java.games.input.LinuxEventComponent component;

    // ========== МЕТОДЫ ==========

    public LinuxComponent(net.java.games.input.LinuxEventComponent arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: net.java.games.input.LinuxEventComponent.getIdentifier, net.java.games.input.Component$Identifier.getName, net.java.games.input.AbstractComponent.<init>
        // Доступ к полям: net.java.games.input.LinuxComponent.component
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isRelative() {
        // Байткод инструкций: 4
        // Вызовы методов: net.java.games.input.LinuxEventComponent.isRelative
        // Доступ к полям: net.java.games.input.LinuxComponent.component
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isAnalog() {
        // Байткод инструкций: 4
        // Вызовы методов: net.java.games.input.LinuxEventComponent.isAnalog
        // Доступ к полям: net.java.games.input.LinuxComponent.component
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected float poll() throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: net.java.games.input.LinuxControllers.poll, net.java.games.input.LinuxEventComponent.getDescriptor, net.java.games.input.LinuxComponent.convertValue
        // Доступ к полям: net.java.games.input.LinuxComponent.component
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    float convertValue(float arg0, net.java.games.input.LinuxAxisDescriptor arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: net.java.games.input.LinuxComponent.getComponent, net.java.games.input.LinuxEventComponent.convertValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public final float getDeadZone() {
        // Байткод инструкций: 4
        // Вызовы методов: net.java.games.input.LinuxEventComponent.getDeadZone
        // Доступ к полям: net.java.games.input.LinuxComponent.component
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public final net.java.games.input.LinuxEventComponent getComponent() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.LinuxComponent.component
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
