package javafx.scene.effect;

// Декомпилировано с демаппингом из: javafx/scene/effect/Lighting$LightChangeListener.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class Lighting$LightChangeListener extends javafx.scene.effect.EffectChangeListener {

    // ========== ПОЛЯ ==========
    javafx.scene.effect.Light light;
    final javafx.scene.effect.Lighting this$0;

    // ========== МЕТОДЫ ==========

    private Lighting$LightChangeListener(javafx.scene.effect.Lighting arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.effect.EffectChangeListener.<init>
        // Доступ к полям: javafx.scene.effect.Lighting$LightChangeListener.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void register(javafx.scene.effect.Light arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: javafx.scene.effect.Light.effectDirtyProperty, javafx.scene.effect.EffectChangeListener.register
        // Доступ к полям: javafx.scene.effect.Lighting$LightChangeListener.light
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void invalidated(javafx.beans.Observable arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.effect.Light.isEffectDirty, javafx.scene.effect.Lighting.markDirty, javafx.scene.effect.Lighting.effectBoundsChanged
        // Доступ к полям: javafx.scene.effect.Lighting$LightChangeListener.light, javafx.scene.effect.Lighting$LightChangeListener.this$0, com.sun.javafx.effect.EffectDirtyBits.EFFECT_DIRTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
