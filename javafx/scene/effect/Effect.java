package javafx.scene.effect;

// Декомпилировано с демаппингом из: javafx/scene/effect/Effect.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class Effect {

    // ========== ПОЛЯ ==========
    private com.sun.scenario.effect.Effect peer;
    private javafx.beans.property.IntegerProperty effectDirty;

    // ========== МЕТОДЫ ==========

    protected Effect() {
        // Байткод инструкций: 13
        // Строковые константы: "effectDirty"
        // Вызовы методов: java.lang.Object.<init>, javafx.beans.property.SimpleIntegerProperty.<init>, javafx.scene.effect.Effect.markDirty
        // Доступ к полям: javafx.scene.effect.Effect.effectDirty, com.sun.javafx.effect.EffectDirtyBits.EFFECT_DIRTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void effectBoundsChanged() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.effect.Effect.toggleDirty
        // Доступ к полям: com.sun.javafx.effect.EffectDirtyBits.BOUNDS_CHANGED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract com.sun.scenario.effect.Effect createPeer();

    com.sun.scenario.effect.Effect getPeer() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.effect.Effect.createPeer
        // Доступ к полям: javafx.scene.effect.Effect.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void setEffectDirty(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.effect.Effect.effectDirtyProperty, javafx.beans.property.IntegerProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final javafx.beans.property.IntegerProperty effectDirtyProperty() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.effect.Effect.effectDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final boolean isEffectDirty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.effect.Effect.isEffectDirty
        // Доступ к полям: com.sun.javafx.effect.EffectDirtyBits.EFFECT_DIRTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    final void markDirty(com.sun.javafx.effect.EffectDirtyBits arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.beans.property.IntegerProperty.get, com.sun.javafx.effect.EffectDirtyBits.getMask, javafx.scene.effect.Effect.setEffectDirty
        // Доступ к полям: javafx.scene.effect.Effect.effectDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void toggleDirty(com.sun.javafx.effect.EffectDirtyBits arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.beans.property.IntegerProperty.get, com.sun.javafx.effect.EffectDirtyBits.getMask, javafx.scene.effect.Effect.setEffectDirty
        // Доступ к полям: javafx.scene.effect.Effect.effectDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean isEffectDirty(com.sun.javafx.effect.EffectDirtyBits arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.beans.property.IntegerProperty.get, com.sun.javafx.effect.EffectDirtyBits.getMask
        // Доступ к полям: javafx.scene.effect.Effect.effectDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void clearEffectDirty(com.sun.javafx.effect.EffectDirtyBits arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.IntegerProperty.get, com.sun.javafx.effect.EffectDirtyBits.getMask, javafx.scene.effect.Effect.setEffectDirty
        // Доступ к полям: javafx.scene.effect.Effect.effectDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void sync() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.effect.Effect.isEffectDirty, javafx.scene.effect.Effect.update, javafx.scene.effect.Effect.clearEffectDirty
        // Доступ к полям: com.sun.javafx.effect.EffectDirtyBits.EFFECT_DIRTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract void update();

    abstract boolean checkChainContains(javafx.scene.effect.Effect arg0);

    boolean containsCycles(javafx.scene.effect.Effect arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.effect.Effect.checkChainContains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    abstract com.sun.javafx.geom.BaseBounds getBounds(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1, javafx.scene.Node arg2, com.sun.javafx.scene.BoundsAccessor arg3);

    abstract javafx.scene.effect.Effect copy();

    static com.sun.javafx.geom.BaseBounds transformBounds(com.sun.javafx.geom.transform.BaseTransform arg0, com.sun.javafx.geom.BaseBounds arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.isIdentity, com.sun.javafx.geom.RectBounds.<init>, com.sun.javafx.geom.transform.BaseTransform.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int getKernelSize(float arg0, int arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Math.ceil
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static com.sun.javafx.geom.BaseBounds getShadowBounds(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1, float arg2, float arg3, javafx.scene.effect.BlurType arg4) {
        // Байткод инструкций: 115
        // Числовые константы: 3.0, 3.0, 3.0, 3.0, 3.0 и еще 1
        // Вызовы методов: javafx.scene.effect.BlurType.ordinal, java.lang.Math.ceil, java.lang.Math.round, javafx.scene.effect.Effect.getKernelSize, com.sun.javafx.geom.BaseBounds.deriveWithPadding и другие...
        // Доступ к полям: javafx.scene.effect.Effect$2.$SwitchMap$javafx$scene$effect$BlurType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.sun.javafx.geom.BaseBounds getInputBounds(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1, javafx.scene.Node arg2, com.sun.javafx.scene.BoundsAccessor arg3, javafx.scene.effect.Effect arg4) {
        // Байткод инструкций: 20
        // Вызовы методов: javafx.scene.effect.Effect.getBounds, com.sun.javafx.scene.BoundsAccessor.getGeomBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
