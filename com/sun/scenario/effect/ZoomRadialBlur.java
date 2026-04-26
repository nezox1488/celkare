package com.sun.scenario.effect;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/ZoomRadialBlur.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class ZoomRadialBlur extends com.sun.scenario.effect.CoreEffect {

    // ========== ПОЛЯ ==========
    private int field53;
    private float centerX;
    private float centerY;
    private final com.sun.scenario.effect.impl.state.ZoomRadialBlurState state;

    // ========== МЕТОДЫ ==========

    public ZoomRadialBlur() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.ZoomRadialBlur.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ZoomRadialBlur(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.ZoomRadialBlur.<init>
        // Доступ к полям: com.sun.scenario.effect.ZoomRadialBlur.DefaultInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ZoomRadialBlur(int arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.scenario.effect.CoreEffect.<init>, com.sun.scenario.effect.impl.state.ZoomRadialBlurState.<init>, com.sun.scenario.effect.ZoomRadialBlur.setRadius
        // Доступ к полям: com.sun.scenario.effect.ZoomRadialBlur.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.lang.Object getState() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.ZoomRadialBlur.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.sun.scenario.effect.Effect getInput() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.ZoomRadialBlur.getInputs, java.util.List.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setInput(com.sun.scenario.effect.Effect arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.ZoomRadialBlur.setInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getRadius() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.ZoomRadialBlur.r
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setRadius(int arg0) {
        // Байткод инструкций: 25
        // Строковые константы: "Radius must be in the range [1..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.sun.scenario.effect.impl.state.ZoomRadialBlurState.invalidateDeltas, com.sun.scenario.effect.ZoomRadialBlur.updatePeer
        // Доступ к полям: com.sun.scenario.effect.ZoomRadialBlur.r, com.sun.scenario.effect.ZoomRadialBlur.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void updatePeer() {
        // Байткод инструкций: 15
        // Строковые константы: "ZoomRadialBlur"
        // Вызовы методов: com.sun.scenario.effect.ZoomRadialBlur.updatePeerKey
        // Доступ к полям: com.sun.scenario.effect.ZoomRadialBlur.r
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getCenterX() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.ZoomRadialBlur.centerX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setCenterX(float arg0) {
        // Байткод инструкций: 7
        // Доступ к полям: com.sun.scenario.effect.ZoomRadialBlur.centerX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getCenterY() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.ZoomRadialBlur.centerY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setCenterY(float arg0) {
        // Байткод инструкций: 7
        // Доступ к полям: com.sun.scenario.effect.ZoomRadialBlur.centerY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.scenario.effect.ImageData filterImageDatas(com.sun.scenario.effect.FilterContext arg0, com.sun.javafx.geom.transform.BaseTransform arg1, com.sun.javafx.geom.Rectangle arg2, com.sun.scenario.effect.impl.state.RenderState arg3, com.sun.scenario.effect.ImageData[] arg4) {
        // Байткод инструкций: 26
        // Вызовы методов: com.sun.scenario.effect.ImageData.getUntransformedBounds, com.sun.scenario.effect.impl.state.ZoomRadialBlurState.updateDeltas, com.sun.scenario.effect.CoreEffect.filterImageDatas
        // Доступ к полям: com.sun.scenario.effect.ZoomRadialBlur.state, com.sun.javafx.geom.Rectangle.width, com.sun.javafx.geom.Rectangle.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.effect.impl.state.RenderState getRenderState(com.sun.scenario.effect.FilterContext arg0, com.sun.javafx.geom.transform.BaseTransform arg1, com.sun.javafx.geom.Rectangle arg2, java.lang.Object arg3, com.sun.scenario.effect.Effect arg4) {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.scenario.effect.impl.state.RenderState.UserSpaceRenderState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean reducesOpaquePixels() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.javafx.geom.DirtyRegionContainer getDirtyRegions(com.sun.scenario.effect.Effect arg0, com.sun.javafx.geom.DirtyRegionPool arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.scenario.effect.ZoomRadialBlur.getDefaultedInput, com.sun.scenario.effect.Effect.getDirtyRegions, com.sun.scenario.effect.ZoomRadialBlur.getRadius, com.sun.javafx.geom.DirtyRegionContainer.grow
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

}
