package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/DIComponent.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

final class DIComponent extends net.java.games.input.AbstractComponent {

    // ========== ПОЛЯ ==========
    private final net.java.games.input.DIDeviceObject object;

    // ========== МЕТОДЫ ==========

    public DIComponent(net.java.games.input.Component$Identifier arg0, net.java.games.input.DIDeviceObject arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: net.java.games.input.DIDeviceObject.getName, net.java.games.input.AbstractComponent.<init>
        // Доступ к полям: net.java.games.input.DIComponent.object
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isRelative() {
        // Байткод инструкций: 4
        // Вызовы методов: net.java.games.input.DIDeviceObject.isRelative
        // Доступ к полям: net.java.games.input.DIComponent.object
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isAnalog() {
        // Байткод инструкций: 4
        // Вызовы методов: net.java.games.input.DIDeviceObject.isAnalog
        // Доступ к полям: net.java.games.input.DIComponent.object
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final float getDeadZone() {
        // Байткод инструкций: 4
        // Вызовы методов: net.java.games.input.DIDeviceObject.getDeadzone
        // Доступ к полям: net.java.games.input.DIComponent.object
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public final net.java.games.input.DIDeviceObject getDeviceObject() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.DIComponent.object
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final float poll() throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: net.java.games.input.DIControllers.poll
        // Доступ к полям: net.java.games.input.DIComponent.object
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

}
