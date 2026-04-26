package com.sun.scenario.effect;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/PhongLighting.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class PhongLighting extends com.sun.scenario.effect.CoreEffect {

    // ========== ПОЛЯ ==========
    private float surfaceScale;
    private float diffuseConstant;
    private float specularConstant;
    private float specularExponent;
    private com.sun.scenario.effect.light.Light light;

    // ========== МЕТОДЫ ==========

    public PhongLighting(com.sun.scenario.effect.light.Light arg0) {
        // Байткод инструкций: 9
        // Числовые константы: 10.0
        // Вызовы методов: com.sun.scenario.effect.GaussianShadow.<init>, com.sun.scenario.effect.PhongLighting.<init>
        // Доступ к полям: com.sun.scenario.effect.PhongLighting.DefaultInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PhongLighting(com.sun.scenario.effect.light.Light arg0, com.sun.scenario.effect.Effect arg1, com.sun.scenario.effect.Effect arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.scenario.effect.CoreEffect.<init>, com.sun.scenario.effect.PhongLighting.setLight
        // Доступ к полям: com.sun.scenario.effect.PhongLighting.surfaceScale, com.sun.scenario.effect.PhongLighting.diffuseConstant, com.sun.scenario.effect.PhongLighting.specularConstant, com.sun.scenario.effect.PhongLighting.specularExponent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final com.sun.scenario.effect.Effect getBumpInput() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.PhongLighting.getInputs, java.util.List.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setBumpInput(com.sun.scenario.effect.Effect arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.PhongLighting.setInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final com.sun.scenario.effect.Effect getContentInput() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.PhongLighting.getInputs, java.util.List.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.scenario.effect.Effect getContentInput(com.sun.scenario.effect.Effect arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.PhongLighting.getDefaultedInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setContentInput(com.sun.scenario.effect.Effect arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.PhongLighting.setInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.scenario.effect.light.Light getLight() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.PhongLighting.light
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setLight(com.sun.scenario.effect.light.Light arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "Light must be non-null"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.sun.scenario.effect.light.Light.getType, com.sun.scenario.effect.light.Light$Type.name, com.sun.scenario.effect.PhongLighting.updatePeerKey
        // Доступ к полям: com.sun.scenario.effect.PhongLighting.light
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getDiffuseConstant() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.PhongLighting.diffuseConstant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setDiffuseConstant(float arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "Diffuse constant must be in th..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.sun.scenario.effect.PhongLighting.diffuseConstant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getSpecularConstant() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.PhongLighting.specularConstant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setSpecularConstant(float arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "Specular constant must be in t..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.sun.scenario.effect.PhongLighting.specularConstant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getSpecularExponent() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.PhongLighting.specularExponent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setSpecularExponent(float arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "Specular exponent must be in t..."
        // Числовые константы: 40.0
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.sun.scenario.effect.PhongLighting.specularExponent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getSurfaceScale() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.PhongLighting.surfaceScale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setSurfaceScale(float arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "Surface scale must be in the r..."
        // Числовые константы: 10.0
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.sun.scenario.effect.PhongLighting.surfaceScale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.BaseBounds getBounds(com.sun.javafx.geom.transform.BaseTransform arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.scenario.effect.PhongLighting.getContentInput, com.sun.scenario.effect.Effect.getBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Rectangle getResultBounds(com.sun.javafx.geom.transform.BaseTransform arg0, com.sun.javafx.geom.Rectangle arg1, com.sun.scenario.effect.ImageData[] arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.scenario.effect.CoreEffect.getResultBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Point2D transform(com.sun.javafx.geom.Point2D arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.scenario.effect.PhongLighting.getContentInput, com.sun.scenario.effect.Effect.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Point2D untransform(com.sun.javafx.geom.Point2D arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.scenario.effect.PhongLighting.getContentInput, com.sun.scenario.effect.Effect.untransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.effect.impl.state.RenderState getRenderState(com.sun.scenario.effect.FilterContext arg0, com.sun.javafx.geom.transform.BaseTransform arg1, com.sun.javafx.geom.Rectangle arg2, java.lang.Object arg3, com.sun.scenario.effect.Effect arg4) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.PhongLighting$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean reducesOpaquePixels() {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.scenario.effect.PhongLighting.getContentInput, com.sun.scenario.effect.Effect.reducesOpaquePixels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.javafx.geom.DirtyRegionContainer getDirtyRegions(com.sun.scenario.effect.Effect arg0, com.sun.javafx.geom.DirtyRegionPool arg1) {
        // Байткод инструкций: 32
        // Вызовы методов: com.sun.scenario.effect.PhongLighting.getDefaultedInput, com.sun.scenario.effect.Effect.getDirtyRegions, com.sun.javafx.geom.DirtyRegionContainer.grow, com.sun.javafx.geom.DirtyRegionContainer.merge, com.sun.javafx.geom.DirtyRegionPool.checkIn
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
