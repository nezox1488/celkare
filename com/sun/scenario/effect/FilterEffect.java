package com.sun.scenario.effect;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/FilterEffect.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class FilterEffect extends com.sun.scenario.effect.Effect {

    // ========== МЕТОДЫ ==========

    protected FilterEffect() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.scenario.effect.Effect.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected FilterEffect(com.sun.scenario.effect.Effect arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.Effect.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected FilterEffect(com.sun.scenario.effect.Effect arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.Effect.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.BaseBounds getBounds(com.sun.javafx.geom.transform.BaseTransform arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 64
        // Вызовы методов: com.sun.scenario.effect.FilterEffect.getNumInputs, com.sun.scenario.effect.FilterEffect.getRenderState, com.sun.scenario.effect.impl.state.RenderState.getInputTransform, com.sun.scenario.effect.FilterEffect.getDefaultedInput, com.sun.scenario.effect.Effect.getBounds и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static com.sun.javafx.geom.Rectangle untransformClip(com.sun.javafx.geom.transform.BaseTransform arg0, com.sun.javafx.geom.Rectangle arg1) {
        // Байткод инструкций: 99
        // Числовые константы: -0.5, -0.5, 0.5, 0.5
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.isIdentity, com.sun.javafx.geom.Rectangle.isEmpty, com.sun.javafx.geom.Rectangle.<init>, com.sun.javafx.geom.transform.BaseTransform.isTranslateOrIdentity, com.sun.javafx.geom.Rectangle.setBounds и другие...
        // Доступ к полям: com.sun.javafx.geom.Rectangle.width, com.sun.javafx.geom.Rectangle.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.sun.scenario.effect.impl.state.RenderState getRenderState(com.sun.scenario.effect.FilterContext arg0, com.sun.javafx.geom.transform.BaseTransform arg1, com.sun.javafx.geom.Rectangle arg2, java.lang.Object arg3, com.sun.scenario.effect.Effect arg4);

    public com.sun.scenario.effect.ImageData filter(com.sun.scenario.effect.FilterContext arg0, com.sun.javafx.geom.transform.BaseTransform arg1, com.sun.javafx.geom.Rectangle arg2, java.lang.Object arg3, com.sun.scenario.effect.Effect arg4) {
        // Байткод инструкций: 136
        // Вызовы методов: com.sun.scenario.effect.FilterEffect.getRenderState, com.sun.scenario.effect.FilterEffect.getNumInputs, com.sun.scenario.effect.impl.state.RenderState.getInputTransform, com.sun.scenario.effect.impl.state.RenderState.getResultTransform, com.sun.javafx.geom.transform.BaseTransform.isIdentity и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Point2D transform(com.sun.javafx.geom.Point2D arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.scenario.effect.FilterEffect.getDefaultedInput, com.sun.scenario.effect.Effect.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Point2D untransform(com.sun.javafx.geom.Point2D arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.scenario.effect.FilterEffect.getDefaultedInput, com.sun.scenario.effect.Effect.untransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract com.sun.scenario.effect.ImageData filterImageDatas(com.sun.scenario.effect.FilterContext arg0, com.sun.javafx.geom.transform.BaseTransform arg1, com.sun.javafx.geom.Rectangle arg2, com.sun.scenario.effect.impl.state.RenderState arg3, com.sun.scenario.effect.ImageData[] arg4);

}
