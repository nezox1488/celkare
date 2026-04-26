package com.sun.scenario.effect;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/DelegateEffect.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class DelegateEffect extends com.sun.scenario.effect.Effect {

    // ========== МЕТОДЫ ==========

    protected DelegateEffect(com.sun.scenario.effect.Effect arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.Effect.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected DelegateEffect(com.sun.scenario.effect.Effect arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.Effect.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract com.sun.scenario.effect.Effect getDelegate();

    public com.sun.javafx.geom.BaseBounds getBounds(com.sun.javafx.geom.transform.BaseTransform arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.DelegateEffect.getDelegate, com.sun.scenario.effect.Effect.getBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.effect.ImageData filter(com.sun.scenario.effect.FilterContext arg0, com.sun.javafx.geom.transform.BaseTransform arg1, com.sun.javafx.geom.Rectangle arg2, java.lang.Object arg3, com.sun.scenario.effect.Effect arg4) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.scenario.effect.DelegateEffect.getDelegate, com.sun.scenario.effect.Effect.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Point2D untransform(com.sun.javafx.geom.Point2D arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.DelegateEffect.getDelegate, com.sun.scenario.effect.Effect.untransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Point2D transform(com.sun.javafx.geom.Point2D arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.DelegateEffect.getDelegate, com.sun.scenario.effect.Effect.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.effect.Effect$AccelType getAccelType(com.sun.scenario.effect.FilterContext arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.DelegateEffect.getDelegate, com.sun.scenario.effect.Effect.getAccelType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean reducesOpaquePixels() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.DelegateEffect.getDelegate, com.sun.scenario.effect.Effect.reducesOpaquePixels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.javafx.geom.DirtyRegionContainer getDirtyRegions(com.sun.scenario.effect.Effect arg0, com.sun.javafx.geom.DirtyRegionPool arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.DelegateEffect.getDelegate, com.sun.scenario.effect.Effect.getDirtyRegions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
