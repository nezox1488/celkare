package javafx.scene.effect;

// Декомпилировано с демаппингом из: javafx/scene/effect/DisplacementMap$MapDataChangeListener.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class DisplacementMap$MapDataChangeListener extends javafx.scene.effect.EffectChangeListener {

    // ========== ПОЛЯ ==========
    javafx.scene.effect.FloatMap mapData;
    final javafx.scene.effect.DisplacementMap this$0;

    // ========== МЕТОДЫ ==========

    private DisplacementMap$MapDataChangeListener(javafx.scene.effect.DisplacementMap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.effect.EffectChangeListener.<init>
        // Доступ к полям: javafx.scene.effect.DisplacementMap$MapDataChangeListener.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void register(javafx.scene.effect.FloatMap arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: javafx.scene.effect.FloatMap.effectDirtyProperty, javafx.scene.effect.EffectChangeListener.register
        // Доступ к полям: javafx.scene.effect.DisplacementMap$MapDataChangeListener.mapData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void invalidated(javafx.beans.Observable arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.effect.FloatMap.isEffectDirty, javafx.scene.effect.DisplacementMap.markDirty, javafx.scene.effect.DisplacementMap.effectBoundsChanged
        // Доступ к полям: javafx.scene.effect.DisplacementMap$MapDataChangeListener.mapData, javafx.scene.effect.DisplacementMap$MapDataChangeListener.this$0, com.sun.javafx.effect.EffectDirtyBits.EFFECT_DIRTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
