package javafx.scene.effect;

// Декомпилировано с демаппингом из: javafx/scene/effect/Light.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class Light {

    // ========== ПОЛЯ ==========
    private com.sun.scenario.effect.light.Light peer;
    private javafx.beans.property.ObjectProperty color;
    private javafx.beans.property.BooleanProperty effectDirty;

    // ========== МЕТОДЫ ==========

    protected Light() {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Object.<init>, javafx.scene.effect.Light.markDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract com.sun.scenario.effect.light.Light createPeer();

    com.sun.scenario.effect.light.Light getPeer() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.effect.Light.createPeer
        // Доступ к полям: javafx.scene.effect.Light.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setColor(javafx.scene.paint.Color arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.Light.colorProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.scene.paint.Color getColor() {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.scene.effect.Light.color, javafx.scene.paint.Color.WHITE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty colorProperty() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.effect.Light$1.<init>
        // Доступ к полям: javafx.scene.effect.Light.color, javafx.scene.paint.Color.WHITE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void sync() {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.scene.effect.Light.isEffectDirty, javafx.scene.effect.Light.update, javafx.scene.effect.Light.clearDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private javafx.scene.paint.Color getColorInternal() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.effect.Light.getColor
        // Доступ к полям: javafx.scene.paint.Color.WHITE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void update() {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.effect.Light.getPeer, com.sun.javafx.tk.Toolkit.getToolkit, javafx.scene.effect.Light.getColorInternal, com.sun.javafx.tk.Toolkit.toColor4f, com.sun.scenario.effect.light.Light.setColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setEffectDirty(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.Light.effectDirtyProperty, javafx.beans.property.BooleanProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final javafx.beans.property.BooleanProperty effectDirtyProperty() {
        // Байткод инструкций: 14
        // Строковые константы: "effectDirty"
        // Вызовы методов: javafx.beans.property.SimpleBooleanProperty.<init>
        // Доступ к полям: javafx.scene.effect.Light.effectDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean isEffectDirty() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.BooleanProperty.get
        // Доступ к полям: javafx.scene.effect.Light.effectDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    final void markDirty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.effect.Light.setEffectDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void clearDirty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.effect.Light.setEffectDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
