package net.java.games.input;

// Декомпилировано с демаппингом из: net/java/games/input/AbstractComponent.class
// Версия Java: 48
// Обфусцированные имена заменены на читаемые

public abstract class AbstractComponent implements net.java.games.input.Component {

    // ========== ПОЛЯ ==========
    private final java.lang.String name;
    private final net.java.games.input.Component$Identifier field4;
    private boolean has_polled;
    private float value;
    private float event_value;

    // ========== МЕТОДЫ ==========

    protected AbstractComponent(java.lang.String arg0, net.java.games.input.Component$Identifier arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: net.java.games.input.AbstractComponent.name, net.java.games.input.AbstractComponent.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public net.java.games.input.Component$Identifier getIdentifier() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.AbstractComponent.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isAnalog() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public float getDeadZone() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public final float getPollData() {
        // Байткод инструкций: 31
        // Строковые константы: "Failed to poll component: "
        // Вызовы методов: net.java.games.input.AbstractComponent.isRelative, net.java.games.input.AbstractComponent.poll, net.java.games.input.AbstractComponent.setPollData, java.lang.StringBuffer.<init>, java.lang.StringBuffer.append
        // Доступ к полям: net.java.games.input.AbstractComponent.has_polled, net.java.games.input.AbstractComponent.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    final void resetHasPolled() {
        // Байткод инструкций: 4
        // Доступ к полям: net.java.games.input.AbstractComponent.has_polled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void setPollData(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: net.java.games.input.AbstractComponent.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final float getEventValue() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.AbstractComponent.event_value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    final void setEventValue(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: net.java.games.input.AbstractComponent.event_value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.AbstractComponent.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Доступ к полям: net.java.games.input.AbstractComponent.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract float poll() throws java.io.IOException;

}
