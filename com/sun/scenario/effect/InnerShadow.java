package com.sun.scenario.effect;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/InnerShadow.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class InnerShadow extends com.sun.scenario.effect.DelegateEffect {

    // ========== ПОЛЯ ==========
    private final com.sun.scenario.effect.InvertMask invert;
    private com.sun.scenario.effect.AbstractShadow shadow;
    private final com.sun.scenario.effect.Blend blend;

    // ========== МЕТОДЫ ==========

    public InnerShadow() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.InnerShadow.<init>
        // Доступ к полям: com.sun.scenario.effect.InnerShadow.DefaultInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public InnerShadow(com.sun.scenario.effect.Effect arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.InnerShadow.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public InnerShadow(com.sun.scenario.effect.Effect arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 30
        // Числовые константы: 10.0
        // Вызовы методов: com.sun.scenario.effect.DelegateEffect.<init>, com.sun.scenario.effect.InvertMask.<init>, com.sun.scenario.effect.GaussianShadow.<init>, com.sun.scenario.effect.Blend.<init>
        // Доступ к полям: com.sun.scenario.effect.InnerShadow.invert, com.sun.scenario.effect.Color4f.BLACK, com.sun.scenario.effect.InnerShadow.shadow, com.sun.scenario.effect.Blend$Mode.SRC_ATOP, com.sun.scenario.effect.InnerShadow.blend
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.scenario.effect.AbstractShadow$ShadowMode getShadowMode() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.AbstractShadow.getMode
        // Доступ к полям: com.sun.scenario.effect.InnerShadow.shadow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setShadowMode(com.sun.scenario.effect.AbstractShadow$ShadowMode arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.scenario.effect.AbstractShadow.getMode, com.sun.scenario.effect.AbstractShadow.implFor, com.sun.scenario.effect.Blend.setTopInput
        // Доступ к полям: com.sun.scenario.effect.InnerShadow.shadow, com.sun.scenario.effect.InnerShadow.blend
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.sun.scenario.effect.Effect getDelegate() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.InnerShadow.blend
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.BaseBounds getBounds(com.sun.javafx.geom.transform.BaseTransform arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.scenario.effect.InnerShadow.getContentInput, com.sun.scenario.effect.InnerShadow.getDefaultedInput, com.sun.scenario.effect.Effect.getBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.sun.scenario.effect.Effect getShadowSourceInput() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.InvertMask.getInput
        // Доступ к полям: com.sun.scenario.effect.InnerShadow.invert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setShadowSourceInput(com.sun.scenario.effect.Effect arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.InvertMask.setInput
        // Доступ к полям: com.sun.scenario.effect.InnerShadow.invert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final com.sun.scenario.effect.Effect getContentInput() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.Blend.getBottomInput
        // Доступ к полям: com.sun.scenario.effect.InnerShadow.blend
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setContentInput(com.sun.scenario.effect.Effect arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.Blend.setBottomInput
        // Доступ к полям: com.sun.scenario.effect.InnerShadow.blend
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getRadius() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.AbstractShadow.getGaussianRadius
        // Доступ к полям: com.sun.scenario.effect.InnerShadow.shadow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setRadius(float arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.scenario.effect.AbstractShadow.getGaussianRadius, java.lang.Math.ceil, com.sun.scenario.effect.InvertMask.setPad, com.sun.scenario.effect.AbstractShadow.setGaussianRadius
        // Доступ к полям: com.sun.scenario.effect.InnerShadow.shadow, com.sun.scenario.effect.InnerShadow.invert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getGaussianRadius() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.AbstractShadow.getGaussianRadius
        // Доступ к полям: com.sun.scenario.effect.InnerShadow.shadow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getGaussianWidth() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.AbstractShadow.getGaussianWidth
        // Доступ к полям: com.sun.scenario.effect.InnerShadow.shadow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getGaussianHeight() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.AbstractShadow.getGaussianHeight
        // Доступ к полям: com.sun.scenario.effect.InnerShadow.shadow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setGaussianRadius(float arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.InnerShadow.setRadius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setGaussianWidth(float arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: com.sun.scenario.effect.AbstractShadow.getGaussianWidth, com.sun.scenario.effect.AbstractShadow.getGaussianHeight, java.lang.Math.max, java.lang.Math.ceil, com.sun.scenario.effect.InvertMask.setPad
        // Доступ к полям: com.sun.scenario.effect.InnerShadow.shadow, com.sun.scenario.effect.InnerShadow.invert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setGaussianHeight(float arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: com.sun.scenario.effect.AbstractShadow.getGaussianHeight, com.sun.scenario.effect.AbstractShadow.getGaussianWidth, java.lang.Math.max, java.lang.Math.ceil, com.sun.scenario.effect.InvertMask.setPad
        // Доступ к полям: com.sun.scenario.effect.InnerShadow.shadow, com.sun.scenario.effect.InnerShadow.invert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getChoke() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.AbstractShadow.getSpread
        // Доступ к полям: com.sun.scenario.effect.InnerShadow.shadow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setChoke(float arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.scenario.effect.AbstractShadow.getSpread, com.sun.scenario.effect.AbstractShadow.setSpread
        // Доступ к полям: com.sun.scenario.effect.InnerShadow.shadow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.scenario.effect.Color4f getColor() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.AbstractShadow.getColor
        // Доступ к полям: com.sun.scenario.effect.InnerShadow.shadow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setColor(com.sun.scenario.effect.Color4f arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.scenario.effect.AbstractShadow.getColor, com.sun.scenario.effect.AbstractShadow.setColor
        // Доступ к полям: com.sun.scenario.effect.InnerShadow.shadow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getOffsetX() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.InvertMask.getOffsetX
        // Доступ к полям: com.sun.scenario.effect.InnerShadow.invert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setOffsetX(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.scenario.effect.InvertMask.getOffsetX, com.sun.scenario.effect.InvertMask.setOffsetX
        // Доступ к полям: com.sun.scenario.effect.InnerShadow.invert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getOffsetY() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.InvertMask.getOffsetY
        // Доступ к полям: com.sun.scenario.effect.InnerShadow.invert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setOffsetY(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.scenario.effect.InvertMask.getOffsetY, com.sun.scenario.effect.InvertMask.setOffsetY
        // Доступ к полям: com.sun.scenario.effect.InnerShadow.invert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.Point2D transform(com.sun.javafx.geom.Point2D arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.scenario.effect.InnerShadow.getDefaultedInput, com.sun.scenario.effect.Effect.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Point2D untransform(com.sun.javafx.geom.Point2D arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.scenario.effect.InnerShadow.getDefaultedInput, com.sun.scenario.effect.Effect.untransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
