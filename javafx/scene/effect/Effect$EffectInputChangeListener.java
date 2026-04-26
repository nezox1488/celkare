package javafx.scene.effect;

// Декомпилировано с демаппингом из: javafx/scene/effect/Effect$EffectInputChangeListener.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class Effect$EffectInputChangeListener extends javafx.scene.effect.EffectChangeListener {

    // ========== ПОЛЯ ==========
    private int oldBits;
    final javafx.scene.effect.Effect this$0;

    // ========== МЕТОДЫ ==========

    Effect$EffectInputChangeListener(javafx.scene.effect.Effect arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.effect.EffectChangeListener.<init>
        // Доступ к полям: javafx.scene.effect.Effect$EffectInputChangeListener.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void register(javafx.scene.effect.Effect arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: javafx.scene.effect.Effect.effectDirtyProperty, javafx.scene.effect.EffectChangeListener.register, javafx.beans.property.IntegerProperty.get
        // Доступ к полям: javafx.scene.effect.Effect$EffectInputChangeListener.oldBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void invalidated(javafx.beans.Observable arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: javafx.beans.property.IntegerProperty.get, com.sun.javafx.effect.EffectDirtyBits.isSet, javafx.scene.effect.Effect.markDirty, javafx.scene.effect.Effect.toggleDirty
        // Доступ к полям: javafx.scene.effect.Effect$EffectInputChangeListener.oldBits, com.sun.javafx.effect.EffectDirtyBits.EFFECT_DIRTY, javafx.scene.effect.Effect$EffectInputChangeListener.this$0, com.sun.javafx.effect.EffectDirtyBits.BOUNDS_CHANGED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
