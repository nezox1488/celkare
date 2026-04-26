package com.sun.scenario.effect.impl;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/impl/EffectPeer.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class EffectPeer {

    // ========== ПОЛЯ ==========
    private final com.sun.scenario.effect.FilterContext fctx;
    private final com.sun.scenario.effect.impl.Renderer renderer;
    private final java.lang.String uniqueName;
    private com.sun.scenario.effect.Effect effect;
    private com.sun.scenario.effect.impl.state.RenderState renderState;
    private int pass;
    private final com.sun.javafx.geom.Rectangle[] inputBounds;
    private final com.sun.javafx.geom.transform.BaseTransform[] inputTransforms;
    private final com.sun.javafx.geom.Rectangle[] inputNativeBounds;
    private com.sun.javafx.geom.Rectangle destBounds;
    private final com.sun.javafx.geom.Rectangle destNativeBounds;

    // ========== МЕТОДЫ ==========

    protected EffectPeer(com.sun.scenario.effect.FilterContext arg0, com.sun.scenario.effect.impl.Renderer arg1, java.lang.String arg2) {
        // Байткод инструкций: 37
        // Строковые константы: "FilterContext must be non-null"
        // Вызовы методов: java.lang.Object.<init>, com.sun.javafx.geom.Rectangle.<init>, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.sun.scenario.effect.impl.EffectPeer.inputBounds, com.sun.scenario.effect.impl.EffectPeer.inputTransforms, com.sun.scenario.effect.impl.EffectPeer.inputNativeBounds, com.sun.scenario.effect.impl.EffectPeer.destNativeBounds, com.sun.scenario.effect.impl.EffectPeer.fctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isImageDataCompatible(com.sun.scenario.effect.ImageData arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.impl.EffectPeer.getRenderer, com.sun.scenario.effect.impl.Renderer.isImageDataCompatible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract com.sun.scenario.effect.ImageData filter(com.sun.scenario.effect.Effect arg0, com.sun.scenario.effect.impl.state.RenderState arg1, com.sun.javafx.geom.transform.BaseTransform arg2, com.sun.javafx.geom.Rectangle arg3, com.sun.scenario.effect.ImageData[] arg4);

    public void dispose() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.scenario.effect.Effect$AccelType getAccelType() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.impl.Renderer.getAccelType
        // Доступ к полям: com.sun.scenario.effect.impl.EffectPeer.renderer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final com.sun.scenario.effect.FilterContext getFilterContext() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.impl.EffectPeer.fctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.sun.scenario.effect.impl.Renderer getRenderer() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.impl.EffectPeer.renderer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getUniqueName() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.impl.EffectPeer.uniqueName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.sun.scenario.effect.Effect getEffect() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.impl.EffectPeer.effect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void setEffect(com.sun.scenario.effect.Effect arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.scenario.effect.impl.EffectPeer.effect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.sun.scenario.effect.impl.state.RenderState getRenderState() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.impl.EffectPeer.renderState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void setRenderState(com.sun.scenario.effect.impl.state.RenderState arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.scenario.effect.impl.EffectPeer.renderState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int getPass() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.impl.EffectPeer.pass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setPass(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.scenario.effect.impl.EffectPeer.pass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final com.sun.javafx.geom.Rectangle getInputBounds(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.sun.scenario.effect.impl.EffectPeer.inputBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void setInputBounds(int arg0, com.sun.javafx.geom.Rectangle arg1) {
        // Байткод инструкций: 6
        // Доступ к полям: com.sun.scenario.effect.impl.EffectPeer.inputBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final com.sun.javafx.geom.transform.BaseTransform getInputTransform(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.sun.scenario.effect.impl.EffectPeer.inputTransforms
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void setInputTransform(int arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 6
        // Доступ к полям: com.sun.scenario.effect.impl.EffectPeer.inputTransforms
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final com.sun.javafx.geom.Rectangle getInputNativeBounds(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.sun.scenario.effect.impl.EffectPeer.inputNativeBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void setInputNativeBounds(int arg0, com.sun.javafx.geom.Rectangle arg1) {
        // Байткод инструкций: 6
        // Доступ к полям: com.sun.scenario.effect.impl.EffectPeer.inputNativeBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.Rectangle getResultBounds(com.sun.javafx.geom.transform.BaseTransform arg0, com.sun.javafx.geom.Rectangle arg1, com.sun.scenario.effect.ImageData[] arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.scenario.effect.impl.EffectPeer.getEffect, com.sun.scenario.effect.Effect.getResultBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected float[] getSourceRegion(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.scenario.effect.impl.EffectPeer.getInputBounds, com.sun.scenario.effect.impl.EffectPeer.getInputNativeBounds, com.sun.scenario.effect.impl.EffectPeer.getDestBounds, com.sun.scenario.effect.impl.EffectPeer.getSourceRegion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static float[] getSourceRegion(com.sun.javafx.geom.Rectangle arg0, com.sun.javafx.geom.Rectangle arg1, com.sun.javafx.geom.Rectangle arg2) {
        // Байткод инструкций: 61
        // Доступ к полям: com.sun.javafx.geom.Rectangle.x, com.sun.javafx.geom.Rectangle.y, com.sun.javafx.geom.Rectangle.width, com.sun.javafx.geom.Rectangle.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getTextureCoordinates(int arg0, float[] arg1, float arg2, float arg3, float arg4, float arg5, com.sun.javafx.geom.Rectangle arg6, com.sun.javafx.geom.transform.BaseTransform arg7) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.scenario.effect.impl.EffectPeer.getTextureCoordinates
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int getTextureCoordinates(float[] arg0, float arg1, float arg2, float arg3, float arg4, com.sun.javafx.geom.Rectangle arg5, com.sun.javafx.geom.transform.BaseTransform arg6) {
        // Байткод инструкций: 143
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.isTranslateOrIdentity, com.sun.javafx.geom.transform.BaseTransform.getMxt, com.sun.javafx.geom.transform.BaseTransform.getMyt, com.sun.javafx.geom.transform.BaseTransform.inverseTransform и другие...
        // Доступ к полям: com.sun.javafx.geom.Rectangle.x, com.sun.javafx.geom.Rectangle.y, com.sun.javafx.geom.Rectangle.width, com.sun.javafx.geom.Rectangle.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final void setDestBounds(com.sun.javafx.geom.Rectangle arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.scenario.effect.impl.EffectPeer.destBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final com.sun.javafx.geom.Rectangle getDestBounds() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.impl.EffectPeer.destBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final com.sun.javafx.geom.Rectangle getDestNativeBounds() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.impl.EffectPeer.destNativeBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void setDestNativeBounds(int arg0, int arg1) {
        // Байткод инструкций: 9
        // Доступ к полям: com.sun.scenario.effect.impl.EffectPeer.destNativeBounds, com.sun.javafx.geom.Rectangle.width, com.sun.javafx.geom.Rectangle.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.Object getSamplerData(int arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean isOriginUpperLeft() {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.scenario.effect.impl.EffectPeer.getAccelType
        // Доступ к полям: com.sun.scenario.effect.Effect$AccelType.OPENGL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
