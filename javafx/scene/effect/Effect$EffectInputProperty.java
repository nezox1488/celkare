package javafx.scene.effect;

// Декомпилировано с демаппингом из: javafx/scene/effect/Effect$EffectInputProperty.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class Effect$EffectInputProperty extends javafx.beans.property.ObjectPropertyBase {

    // ========== ПОЛЯ ==========
    private final java.lang.String propertyName;
    private javafx.scene.effect.Effect validInput;
    private final javafx.scene.effect.Effect$EffectInputChangeListener effectChangeListener;
    final javafx.scene.effect.Effect this$0;

    // ========== МЕТОДЫ ==========

    public Effect$EffectInputProperty(javafx.scene.effect.Effect arg0, java.lang.String arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: javafx.beans.property.ObjectPropertyBase.<init>, javafx.scene.effect.Effect$EffectInputChangeListener.<init>
        // Доступ к полям: javafx.scene.effect.Effect$EffectInputProperty.this$0, javafx.scene.effect.Effect$EffectInputProperty.validInput, javafx.scene.effect.Effect$EffectInputProperty.effectChangeListener, javafx.scene.effect.Effect$EffectInputProperty.propertyName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void invalidated() {
        // Байткод инструкций: 49
        // Строковые константы: "Cycle in effect chain detected...", "Cycle in effect chain detected"
        // Вызовы методов: javafx.beans.property.ObjectPropertyBase.get, javafx.scene.effect.Effect.containsCycles, javafx.scene.effect.Effect$EffectInputProperty.isBound, javafx.scene.effect.Effect$EffectInputProperty.unbind, javafx.scene.effect.Effect$EffectInputProperty.set
        // Доступ к полям: javafx.scene.effect.Effect$EffectInputProperty.this$0, javafx.scene.effect.Effect$EffectInputProperty.validInput, javafx.scene.effect.Effect$EffectInputProperty.effectChangeListener, com.sun.javafx.effect.EffectDirtyBits.EFFECT_DIRTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getBean() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.effect.Effect$EffectInputProperty.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.effect.Effect$EffectInputProperty.propertyName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
