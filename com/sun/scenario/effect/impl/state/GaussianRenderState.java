package com.sun.scenario.effect.impl.state;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/impl/state/GaussianRenderState.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class GaussianRenderState extends com.sun.scenario.effect.impl.state.LinearConvolveRenderState {

    // ========== ПОЛЯ ==========
    public static final float MAX_RADIUS;
    private boolean isShadow;
    private com.sun.scenario.effect.Color4f shadowColor;
    private float spread;
    private com.sun.scenario.effect.impl.state.RenderState$EffectCoordinateSpace space;
    private com.sun.javafx.geom.transform.BaseTransform inputtx;
    private com.sun.javafx.geom.transform.BaseTransform resulttx;
    private float inputRadiusX;
    private float inputRadiusY;
    private float spreadPass;
    private int validatedPass;
    private com.sun.scenario.effect.impl.state.LinearConvolveRenderState$PassType passType;
    private float passRadius;
    private java.nio.FloatBuffer weights;
    private float[] samplevectors;
    private float weightsValidRadius;
    private float weightsValidSpread;

    // ========== МЕТОДЫ ==========

    static java.nio.FloatBuffer getGaussianWeights(java.nio.FloatBuffer arg0, int arg1, float arg2, float arg3) {
        // Байткод инструкций: 116
        // Числовые константы: 3.0, 1.4E-45, 1.4E-45
        // Вызовы методов: com.sun.scenario.effect.impl.BufferUtil.newFloatBuffer, java.nio.FloatBuffer.clear, java.lang.Math.exp, java.nio.FloatBuffer.put, java.nio.FloatBuffer.get и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public GaussianRenderState(float arg0, float arg1, float arg2, boolean arg3, com.sun.scenario.effect.Color4f arg4, com.sun.javafx.geom.transform.BaseTransform arg5) {
        // Байткод инструкций: 262
        // Числовые константы: 0.00390625, 0.00390625
        // Вызовы методов: com.sun.scenario.effect.impl.state.LinearConvolveRenderState.<init>, com.sun.javafx.geom.transform.BaseTransform.getMxx, com.sun.javafx.geom.transform.BaseTransform.getMxy, com.sun.javafx.geom.transform.BaseTransform.getMyx, com.sun.javafx.geom.transform.BaseTransform.getMyy и другие...
        // Доступ к полям: com.sun.scenario.effect.impl.state.GaussianRenderState.isShadow, com.sun.scenario.effect.impl.state.GaussianRenderState.shadowColor, com.sun.scenario.effect.impl.state.GaussianRenderState.spread, com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM, com.sun.scenario.effect.impl.state.GaussianRenderState.inputRadiusX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public GaussianRenderState(float arg0, float arg1, float arg2, com.sun.javafx.geom.transform.BaseTransform arg3) {
        // Байткод инструкций: 271
        // Числовые константы: 0.00390625
        // Вызовы методов: com.sun.scenario.effect.impl.state.LinearConvolveRenderState.<init>, com.sun.javafx.geom.transform.BaseTransform.getMxx, com.sun.javafx.geom.transform.BaseTransform.getMxy, com.sun.javafx.geom.transform.BaseTransform.getMyx, com.sun.javafx.geom.transform.BaseTransform.getMyy и другие...
        // Доступ к полям: com.sun.scenario.effect.impl.state.GaussianRenderState.isShadow, com.sun.scenario.effect.impl.state.GaussianRenderState.spread, com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM, com.sun.scenario.effect.impl.state.GaussianRenderState.inputRadiusX, com.sun.scenario.effect.impl.state.GaussianRenderState.inputRadiusY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isShadow() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.impl.state.GaussianRenderState.isShadow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.scenario.effect.Color4f getShadowColor() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.impl.state.GaussianRenderState.shadowColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float[] getPassShadowColorComponents() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.scenario.effect.Color4f.getPremultipliedRGBComponents
        // Доступ к полям: com.sun.scenario.effect.impl.state.GaussianRenderState.validatedPass, com.sun.scenario.effect.impl.state.GaussianRenderState.BLACK_COMPONENTS, com.sun.scenario.effect.impl.state.GaussianRenderState.shadowColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.effect.impl.state.RenderState$EffectCoordinateSpace getEffectTransformSpace() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.impl.state.GaussianRenderState.space
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.transform.BaseTransform getInputTransform(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.impl.state.GaussianRenderState.inputtx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.transform.BaseTransform getResultTransform(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.impl.state.GaussianRenderState.resulttx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Rectangle getInputClip(int arg0, com.sun.javafx.geom.Rectangle arg1) {
        // Байткод инструкций: 66
        // Вызовы методов: java.lang.Math.ceil, com.sun.javafx.geom.Rectangle.<init>, com.sun.javafx.geom.Rectangle.grow и другие...
        // Доступ к полям: com.sun.scenario.effect.impl.state.GaussianRenderState.samplevectors, com.sun.scenario.effect.impl.state.GaussianRenderState.inputRadiusX, com.sun.scenario.effect.impl.state.GaussianRenderState.inputRadiusY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.effect.ImageData validatePassInput(com.sun.scenario.effect.ImageData arg0, int arg1) {
        // Байткод инструкций: 211
        // Вызовы методов: com.sun.scenario.effect.ImageData.getUntransformedImage, com.sun.scenario.effect.ImageData.getTransform, com.sun.javafx.geom.transform.BaseTransform.isTranslateOrIdentity, com.sun.scenario.effect.Filterable.getPhysicalWidth, com.sun.scenario.effect.impl.state.GaussianRenderState.nearOne и другие...
        // Доступ к полям: com.sun.scenario.effect.impl.state.GaussianRenderState.validatedPass, com.sun.scenario.effect.impl.state.GaussianRenderState.inputRadiusX, com.sun.scenario.effect.impl.state.GaussianRenderState.inputRadiusY, com.sun.scenario.effect.impl.state.GaussianRenderState.passRadius, com.sun.scenario.effect.impl.state.GaussianRenderState.samplevectors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Rectangle getPassResultBounds(com.sun.javafx.geom.Rectangle arg0, com.sun.javafx.geom.Rectangle arg1) {
        // Байткод инструкций: 108
        // Вызовы методов: java.lang.Math.abs, java.lang.Math.ceil, com.sun.javafx.geom.Rectangle.<init>, com.sun.javafx.geom.Rectangle.grow, com.sun.javafx.geom.Rectangle.intersectWith и другие...
        // Доступ к полям: com.sun.scenario.effect.impl.state.GaussianRenderState.validatedPass, com.sun.scenario.effect.impl.state.GaussianRenderState.inputRadiusX, com.sun.scenario.effect.impl.state.GaussianRenderState.inputRadiusY, com.sun.scenario.effect.impl.state.GaussianRenderState.samplevectors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.effect.impl.state.LinearConvolveRenderState$PassType getPassType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.impl.state.GaussianRenderState.passType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float[] getPassVector() {
        // Байткод инструкций: 46
        // Вызовы методов: com.sun.scenario.effect.impl.state.GaussianRenderState.getPassKernelSize
        // Доступ к полям: com.sun.scenario.effect.impl.state.GaussianRenderState.samplevectors
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getPassWeightsArrayLength() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.scenario.effect.impl.state.GaussianRenderState.validateWeights, java.nio.FloatBuffer.limit
        // Доступ к полям: com.sun.scenario.effect.impl.state.GaussianRenderState.weights
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.nio.FloatBuffer getPassWeights() {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.scenario.effect.impl.state.GaussianRenderState.validateWeights, java.nio.FloatBuffer.rewind
        // Доступ к полям: com.sun.scenario.effect.impl.state.GaussianRenderState.weights
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getInputKernelSize(int arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Math.ceil
        // Доступ к полям: com.sun.scenario.effect.impl.state.GaussianRenderState.inputRadiusX, com.sun.scenario.effect.impl.state.GaussianRenderState.inputRadiusY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getPassKernelSize() {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Math.ceil
        // Доступ к полям: com.sun.scenario.effect.impl.state.GaussianRenderState.passRadius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isNop() {
        // Байткод инструкций: 22
        // Числовые константы: 0.00390625, 0.00390625
        // Доступ к полям: com.sun.scenario.effect.impl.state.GaussianRenderState.isShadow, com.sun.scenario.effect.impl.state.GaussianRenderState.inputRadiusX, com.sun.scenario.effect.impl.state.GaussianRenderState.inputRadiusY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isPassNop() {
        // Байткод инструкций: 21
        // Числовые константы: 0.00390625
        // Доступ к полям: com.sun.scenario.effect.impl.state.GaussianRenderState.isShadow, com.sun.scenario.effect.impl.state.GaussianRenderState.validatedPass, com.sun.scenario.effect.impl.state.GaussianRenderState.passRadius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void validateWeights() {
        // Байткод инструкций: 50
        // Вызовы методов: java.lang.Math.ceil, com.sun.scenario.effect.impl.state.GaussianRenderState.getGaussianWeights
        // Доступ к полям: com.sun.scenario.effect.impl.state.GaussianRenderState.passRadius, com.sun.scenario.effect.impl.state.GaussianRenderState.validatedPass, com.sun.scenario.effect.impl.state.GaussianRenderState.spreadPass, com.sun.scenario.effect.impl.state.GaussianRenderState.spread, com.sun.scenario.effect.impl.state.GaussianRenderState.weights
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
