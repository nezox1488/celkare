package com.sun.scenario.effect;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/PerspectiveTransform.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class PerspectiveTransform extends com.sun.scenario.effect.CoreEffect {

    // ========== ПОЛЯ ==========
    private float[][] field148;
    private float ulx;
    private float uly;
    private float urx;
    private float ury;
    private float lrx;
    private float lry;
    private float llx;
    private float lly;
    private float[] devcoords;
    private final com.sun.scenario.effect.impl.state.PerspectiveTransformState state;

    // ========== МЕТОДЫ ==========

    public PerspectiveTransform() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.scenario.effect.PerspectiveTransform.<init>
        // Доступ к полям: com.sun.scenario.effect.PerspectiveTransform.DefaultInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PerspectiveTransform(com.sun.scenario.effect.Effect arg0) {
        // Байткод инструкций: 31
        // Строковые константы: "PerspectiveTransform"
        // Числовые константы: 100.0, 100.0, 100.0, 100.0
        // Вызовы методов: com.sun.scenario.effect.CoreEffect.<init>, com.sun.scenario.effect.impl.state.PerspectiveTransformState.<init>, com.sun.scenario.effect.PerspectiveTransform.setQuadMapping, com.sun.scenario.effect.PerspectiveTransform.updatePeerKey
        // Доступ к полям: com.sun.scenario.effect.PerspectiveTransform.tx, com.sun.scenario.effect.PerspectiveTransform.devcoords, com.sun.scenario.effect.PerspectiveTransform.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.lang.Object getState() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.PerspectiveTransform.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.sun.scenario.effect.Effect getInput() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.PerspectiveTransform.getInputs, java.util.List.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setInput(com.sun.scenario.effect.Effect arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.PerspectiveTransform.setInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setUnitQuadMapping(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7) {
        // Байткод инструкций: 246
        // Вызовы методов: com.sun.scenario.effect.impl.state.PerspectiveTransformState.updateTx и другие...
        // Доступ к полям: com.sun.scenario.effect.PerspectiveTransform.tx, com.sun.scenario.effect.PerspectiveTransform.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setQuadMapping(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5, float arg6, float arg7) {
        // Байткод инструкций: 25
        // Доступ к полям: com.sun.scenario.effect.PerspectiveTransform.ulx, com.sun.scenario.effect.PerspectiveTransform.uly, com.sun.scenario.effect.PerspectiveTransform.urx, com.sun.scenario.effect.PerspectiveTransform.ury, com.sun.scenario.effect.PerspectiveTransform.lrx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.RectBounds getBounds(com.sun.javafx.geom.transform.BaseTransform arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 98
        // Вызовы методов: com.sun.scenario.effect.PerspectiveTransform.setupDevCoords, com.sun.javafx.geom.RectBounds.<init> и другие...
        // Доступ к полям: com.sun.scenario.effect.PerspectiveTransform.devcoords
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void setupDevCoords(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 58
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.transform и другие...
        // Доступ к полям: com.sun.scenario.effect.PerspectiveTransform.devcoords, com.sun.scenario.effect.PerspectiveTransform.ulx, com.sun.scenario.effect.PerspectiveTransform.uly, com.sun.scenario.effect.PerspectiveTransform.urx, com.sun.scenario.effect.PerspectiveTransform.ury
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.scenario.effect.ImageData filter(com.sun.scenario.effect.FilterContext arg0, com.sun.javafx.geom.transform.BaseTransform arg1, com.sun.javafx.geom.Rectangle arg2, java.lang.Object arg3, com.sun.scenario.effect.Effect arg4) {
        // Байткод инструкций: 61
        // Вызовы методов: com.sun.scenario.effect.PerspectiveTransform.setupTransforms, com.sun.scenario.effect.PerspectiveTransform.getRenderState, com.sun.scenario.effect.PerspectiveTransform.getDefaultedInput, com.sun.scenario.effect.impl.state.RenderState.getInputClip, com.sun.scenario.effect.Effect.filter и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Rectangle getResultBounds(com.sun.javafx.geom.transform.BaseTransform arg0, com.sun.javafx.geom.Rectangle arg1, com.sun.scenario.effect.ImageData[] arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.scenario.effect.PerspectiveTransform.getBounds, com.sun.javafx.geom.Rectangle.<init>, com.sun.javafx.geom.Rectangle.intersectWith
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Point2D transform(com.sun.javafx.geom.Point2D arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 123
        // Вызовы методов: com.sun.scenario.effect.PerspectiveTransform.setupTransforms, com.sun.scenario.effect.PerspectiveTransform.getDefaultedInput, com.sun.scenario.effect.Effect.transform, com.sun.scenario.effect.Effect.getBounds, com.sun.javafx.geom.BaseBounds.getMinX и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM, com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Point2D.y, com.sun.scenario.effect.PerspectiveTransform.tx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Point2D untransform(com.sun.javafx.geom.Point2D arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 121
        // Вызовы методов: com.sun.scenario.effect.PerspectiveTransform.setupTransforms, com.sun.scenario.effect.PerspectiveTransform.getDefaultedInput, com.sun.scenario.effect.impl.state.PerspectiveTransformState.getITX, com.sun.scenario.effect.Effect.getBounds, com.sun.javafx.geom.BaseBounds.getMinX и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM, com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Point2D.y, com.sun.scenario.effect.PerspectiveTransform.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void setupTransforms(com.sun.javafx.geom.transform.BaseTransform arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: com.sun.scenario.effect.PerspectiveTransform.setupDevCoords, com.sun.scenario.effect.PerspectiveTransform.setUnitQuadMapping
        // Доступ к полям: com.sun.scenario.effect.PerspectiveTransform.devcoords
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.scenario.effect.impl.state.RenderState getRenderState(com.sun.scenario.effect.FilterContext arg0, com.sun.javafx.geom.transform.BaseTransform arg1, com.sun.javafx.geom.Rectangle arg2, java.lang.Object arg3, com.sun.scenario.effect.Effect arg4) {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.scenario.effect.impl.state.RenderState.UnclippedUserSpaceRenderState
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
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.geom.DirtyRegionPool.checkOut, com.sun.scenario.effect.PerspectiveTransform.getBounds, com.sun.javafx.geom.DirtyRegionContainer.deriveWithNewRegion
        // Доступ к полям: com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM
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

    public com.sun.javafx.geom.BaseBounds getBounds(com.sun.javafx.geom.transform.BaseTransform arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.PerspectiveTransform.getBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
