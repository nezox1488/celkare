package com.sun.scenario.effect.impl.state;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/impl/state/BoxRenderState.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class BoxRenderState extends com.sun.scenario.effect.impl.state.LinearConvolveRenderState {

    // ========== ПОЛЯ ==========
    private static final int[] MAX_BOX_SIZES;
    private final boolean isShadow;
    private final int blurPasses;
    private final float spread;
    private com.sun.scenario.effect.Color4f shadowColor;
    private com.sun.scenario.effect.impl.state.RenderState$EffectCoordinateSpace space;
    private com.sun.javafx.geom.transform.BaseTransform inputtx;
    private com.sun.javafx.geom.transform.BaseTransform resulttx;
    private final float inputSizeH;
    private final float inputSizeV;
    private final int spreadPass;
    private float[] samplevectors;
    private int validatedPass;
    private float passSize;
    private java.nio.FloatBuffer weights;
    private float weightsValidSize;
    private float weightsValidSpread;
    private boolean swCompatible;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public static int getMaxSizeForKernelSize(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Числовые константы: 2147483647
        // Вызовы методов: com.sun.scenario.effect.impl.state.BoxRenderState.getKernelSize, java.lang.AssertionError.<init>
        // Доступ к полям: com.sun.scenario.effect.impl.state.BoxRenderState.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int getKernelSize(int arg0, int arg1) {
        // Байткод инструкций: 23
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public BoxRenderState(float arg0, float arg1, int arg2, float arg3, boolean arg4, com.sun.scenario.effect.Color4f arg5, com.sun.javafx.geom.transform.BaseTransform arg6) {
        // Байткод инструкций: 156
        // Вызовы методов: com.sun.scenario.effect.impl.state.LinearConvolveRenderState.<init>, com.sun.javafx.geom.transform.BaseTransform.getMxx, com.sun.javafx.geom.transform.BaseTransform.getMyx, java.lang.Math.hypot, com.sun.javafx.geom.transform.BaseTransform.getMxy и другие...
        // Доступ к полям: com.sun.scenario.effect.impl.state.BoxRenderState.isShadow, com.sun.scenario.effect.impl.state.BoxRenderState.shadowColor, com.sun.scenario.effect.impl.state.BoxRenderState.spread, com.sun.scenario.effect.impl.state.BoxRenderState.blurPasses, com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getBoxPixelSize(int arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Math.ceil
        // Доступ к полям: com.sun.scenario.effect.impl.state.BoxRenderState.passSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getBlurPasses() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.impl.state.BoxRenderState.blurPasses
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public float getSpread() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.impl.state.BoxRenderState.spread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public boolean isShadow() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.impl.state.BoxRenderState.isShadow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.scenario.effect.Color4f getShadowColor() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.impl.state.BoxRenderState.shadowColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float[] getPassShadowColorComponents() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.scenario.effect.Color4f.getPremultipliedRGBComponents
        // Доступ к полям: com.sun.scenario.effect.impl.state.BoxRenderState.validatedPass, com.sun.scenario.effect.impl.state.BoxRenderState.BLACK_COMPONENTS, com.sun.scenario.effect.impl.state.BoxRenderState.shadowColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.effect.impl.state.RenderState$EffectCoordinateSpace getEffectTransformSpace() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.impl.state.BoxRenderState.space
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.transform.BaseTransform getInputTransform(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.impl.state.BoxRenderState.inputtx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.transform.BaseTransform getResultTransform(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.impl.state.BoxRenderState.resulttx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.effect.impl.EffectPeer getPassPeer(com.sun.scenario.effect.impl.Renderer arg0, com.sun.scenario.effect.FilterContext arg1) {
        // Байткод инструкций: 58
        // Строковые константы: "BoxShadow", "BoxBlur", "LinearConvolveShadow" и еще 1
        // Вызовы методов: com.sun.scenario.effect.impl.state.BoxRenderState.isPassNop, com.sun.scenario.effect.impl.state.BoxRenderState.getPassKernelSize, com.sun.scenario.effect.impl.state.BoxRenderState.getPeerSize, com.sun.scenario.effect.impl.Renderer.getAccelType, com.sun.scenario.effect.Effect$AccelType.ordinal и другие...
        // Доступ к полям: com.sun.scenario.effect.impl.state.BoxRenderState$1.$SwitchMap$com$sun$scenario$effect$Effect$AccelType, com.sun.scenario.effect.impl.state.BoxRenderState.swCompatible, com.sun.scenario.effect.impl.state.BoxRenderState.spread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Rectangle getInputClip(int arg0, com.sun.javafx.geom.Rectangle arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: com.sun.scenario.effect.impl.state.BoxRenderState.getInputKernelSize, com.sun.javafx.geom.Rectangle.<init>, com.sun.javafx.geom.Rectangle.grow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.effect.ImageData validatePassInput(com.sun.scenario.effect.ImageData arg0, int arg1) {
        // Байткод инструкций: 214
        // Вызовы методов: com.sun.scenario.effect.ImageData.getTransform, com.sun.javafx.geom.transform.BaseTransform.isTranslateOrIdentity, com.sun.javafx.geom.transform.BaseTransform.inverseDeltaTransform, java.lang.Math.hypot, com.sun.scenario.effect.ImageData.getUntransformedBounds и другие...
        // Доступ к полям: com.sun.scenario.effect.impl.state.BoxRenderState.validatedPass, com.sun.scenario.effect.impl.state.BoxRenderState.samplevectors, com.sun.scenario.effect.impl.state.BoxRenderState.inputSizeH, com.sun.scenario.effect.impl.state.BoxRenderState.inputSizeV, com.sun.scenario.effect.impl.state.BoxRenderState.swCompatible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Rectangle getPassResultBounds(com.sun.javafx.geom.Rectangle arg0, com.sun.javafx.geom.Rectangle arg1) {
        // Байткод инструкций: 52
        // Вызовы методов: com.sun.javafx.geom.Rectangle.<init>, com.sun.scenario.effect.impl.state.BoxRenderState.getInputKernelSize, com.sun.javafx.geom.Rectangle.grow, com.sun.javafx.geom.Rectangle.intersectWith и другие...
        // Доступ к полям: com.sun.scenario.effect.impl.state.BoxRenderState.validatedPass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float[] getPassVector() {
        // Байткод инструкций: 46
        // Вызовы методов: com.sun.scenario.effect.impl.state.BoxRenderState.getPassKernelSize
        // Доступ к полям: com.sun.scenario.effect.impl.state.BoxRenderState.samplevectors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getPassWeightsArrayLength() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.scenario.effect.impl.state.BoxRenderState.validateWeights, java.nio.FloatBuffer.limit
        // Доступ к полям: com.sun.scenario.effect.impl.state.BoxRenderState.weights
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.nio.FloatBuffer getPassWeights() {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.scenario.effect.impl.state.BoxRenderState.validateWeights, java.nio.FloatBuffer.rewind
        // Доступ к полям: com.sun.scenario.effect.impl.state.BoxRenderState.weights
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void validateWeights() {
        // Байткод инструкций: 287
        // Числовые константы: 0.5
        // Вызовы методов: java.lang.Math.ceil, com.sun.scenario.effect.impl.state.BoxRenderState.getPeerSize, com.sun.scenario.effect.impl.BufferUtil.newFloatBuffer, java.nio.FloatBuffer.clear, java.nio.FloatBuffer.put и другие...
        // Доступ к полям: com.sun.scenario.effect.impl.state.BoxRenderState.blurPasses, com.sun.scenario.effect.impl.state.BoxRenderState.passSize, com.sun.scenario.effect.impl.state.BoxRenderState.validatedPass, com.sun.scenario.effect.impl.state.BoxRenderState.spreadPass, com.sun.scenario.effect.impl.state.BoxRenderState.spread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getInputKernelSize(int arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: java.lang.Math.ceil
        // Доступ к полям: com.sun.scenario.effect.impl.state.BoxRenderState.inputSizeH, com.sun.scenario.effect.impl.state.BoxRenderState.inputSizeV, com.sun.scenario.effect.impl.state.BoxRenderState.blurPasses
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getPassKernelSize() {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.Math.ceil
        // Доступ к полям: com.sun.scenario.effect.impl.state.BoxRenderState.passSize, com.sun.scenario.effect.impl.state.BoxRenderState.blurPasses
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isNop() {
        // Байткод инструкций: 26
        // Доступ к полям: com.sun.scenario.effect.impl.state.BoxRenderState.isShadow, com.sun.scenario.effect.impl.state.BoxRenderState.blurPasses, com.sun.scenario.effect.impl.state.BoxRenderState.inputSizeH, com.sun.scenario.effect.impl.state.BoxRenderState.inputSizeV
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isPassNop() {
        // Байткод инструкций: 25
        // Доступ к полям: com.sun.scenario.effect.impl.state.BoxRenderState.isShadow, com.sun.scenario.effect.impl.state.BoxRenderState.validatedPass, com.sun.scenario.effect.impl.state.BoxRenderState.blurPasses, com.sun.scenario.effect.impl.state.BoxRenderState.passSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
