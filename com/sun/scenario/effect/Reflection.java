package com.sun.scenario.effect;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/Reflection.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class Reflection extends com.sun.scenario.effect.CoreEffect {

    // ========== ПОЛЯ ==========
    private float topOffset;
    private float topOpacity;
    private float bottomOpacity;
    private float fraction;

    // ========== МЕТОДЫ ==========

    public Reflection() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.Reflection.<init>
        // Доступ к полям: com.sun.scenario.effect.Reflection.DefaultInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Reflection(com.sun.scenario.effect.Effect arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "Reflection"
        // Числовые константы: 0.5, 0.75
        // Вызовы методов: com.sun.scenario.effect.CoreEffect.<init>, com.sun.scenario.effect.Reflection.updatePeerKey
        // Доступ к полям: com.sun.scenario.effect.Reflection.topOffset, com.sun.scenario.effect.Reflection.topOpacity, com.sun.scenario.effect.Reflection.bottomOpacity, com.sun.scenario.effect.Reflection.fraction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final com.sun.scenario.effect.Effect getInput() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.Reflection.getInputs, java.util.List.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setInput(com.sun.scenario.effect.Effect arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.Reflection.setInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getTopOffset() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.Reflection.topOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setTopOffset(float arg0) {
        // Байткод инструкций: 7
        // Доступ к полям: com.sun.scenario.effect.Reflection.topOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getTopOpacity() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.Reflection.topOpacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setTopOpacity(float arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "Top opacity must be in the ran..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.sun.scenario.effect.Reflection.topOpacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getBottomOpacity() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.Reflection.bottomOpacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setBottomOpacity(float arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "Bottom opacity must be in the ..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.sun.scenario.effect.Reflection.bottomOpacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getFraction() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.Reflection.fraction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setFraction(float arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "Fraction must be in the range ..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.sun.scenario.effect.Reflection.fraction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.BaseBounds getBounds(com.sun.javafx.geom.transform.BaseTransform arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 48
        // Вызовы методов: com.sun.scenario.effect.Reflection.getDefaultedInput, com.sun.scenario.effect.Effect.getBounds, com.sun.javafx.geom.BaseBounds.roundOut, com.sun.javafx.geom.BaseBounds.getMinX, com.sun.javafx.geom.BaseBounds.getMaxY
        // Доступ к полям: com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM, com.sun.scenario.effect.Reflection.topOffset, com.sun.scenario.effect.Reflection.fraction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Point2D transform(com.sun.javafx.geom.Point2D arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.scenario.effect.Reflection.getDefaultedInput, com.sun.scenario.effect.Effect.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Point2D untransform(com.sun.javafx.geom.Point2D arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.scenario.effect.Reflection.getDefaultedInput, com.sun.scenario.effect.Effect.untransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.effect.impl.state.RenderState getRenderState(com.sun.scenario.effect.FilterContext arg0, com.sun.javafx.geom.transform.BaseTransform arg1, com.sun.javafx.geom.Rectangle arg2, java.lang.Object arg3, com.sun.scenario.effect.Effect arg4) {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.scenario.effect.impl.state.RenderState.UnclippedUserSpaceRenderState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean reducesOpaquePixels() {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.scenario.effect.Reflection.getInput, com.sun.scenario.effect.Effect.reducesOpaquePixels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.javafx.geom.DirtyRegionContainer getDirtyRegions(com.sun.scenario.effect.Effect arg0, com.sun.javafx.geom.DirtyRegionPool arg1) {
        // Байткод инструкций: 84
        // Вызовы методов: com.sun.scenario.effect.Reflection.getDefaultedInput, com.sun.scenario.effect.Effect.getDirtyRegions, com.sun.scenario.effect.Effect.getBounds, com.sun.javafx.geom.BaseBounds.getMaxY, com.sun.scenario.effect.Reflection.getTopOffset и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM, com.sun.scenario.effect.Reflection.fraction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.effect.Effect$AccelType getAccelType(com.sun.scenario.effect.FilterContext arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.CoreEffect.getAccelType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.effect.ImageData filterImageDatas(com.sun.scenario.effect.FilterContext arg0, com.sun.javafx.geom.transform.BaseTransform arg1, com.sun.javafx.geom.Rectangle arg2, com.sun.scenario.effect.impl.state.RenderState arg3, com.sun.scenario.effect.ImageData[] arg4) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.scenario.effect.CoreEffect.filterImageDatas
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
