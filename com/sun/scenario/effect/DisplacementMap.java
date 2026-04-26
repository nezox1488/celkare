package com.sun.scenario.effect;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/DisplacementMap.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class DisplacementMap extends com.sun.scenario.effect.CoreEffect {

    // ========== ПОЛЯ ==========
    private com.sun.scenario.effect.FloatMap mapData;
    private float scaleX;
    private float scaleY;
    private float offsetX;
    private float offsetY;
    private boolean wrap;

    // ========== МЕТОДЫ ==========

    public DisplacementMap(com.sun.scenario.effect.FloatMap arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.DisplacementMap.<init>
        // Доступ к полям: com.sun.scenario.effect.DisplacementMap.DefaultInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DisplacementMap(com.sun.scenario.effect.FloatMap arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 22
        // Строковые константы: "DisplacementMap"
        // Вызовы методов: com.sun.scenario.effect.CoreEffect.<init>, com.sun.scenario.effect.DisplacementMap.setMapData, com.sun.scenario.effect.DisplacementMap.updatePeerKey
        // Доступ к полям: com.sun.scenario.effect.DisplacementMap.scaleX, com.sun.scenario.effect.DisplacementMap.scaleY, com.sun.scenario.effect.DisplacementMap.offsetX, com.sun.scenario.effect.DisplacementMap.offsetY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final com.sun.scenario.effect.FloatMap getMapData() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.DisplacementMap.mapData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setMapData(com.sun.scenario.effect.FloatMap arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "Map data must be non-null"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.sun.scenario.effect.DisplacementMap.mapData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final com.sun.scenario.effect.Effect getContentInput() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.effect.DisplacementMap.getInputs, java.util.List.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setContentInput(com.sun.scenario.effect.Effect arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.DisplacementMap.setInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getScaleX() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.DisplacementMap.scaleX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setScaleX(float arg0) {
        // Байткод инструкций: 7
        // Доступ к полям: com.sun.scenario.effect.DisplacementMap.scaleX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getScaleY() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.DisplacementMap.scaleY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setScaleY(float arg0) {
        // Байткод инструкций: 7
        // Доступ к полям: com.sun.scenario.effect.DisplacementMap.scaleY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getOffsetX() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.DisplacementMap.offsetX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setOffsetX(float arg0) {
        // Байткод инструкций: 7
        // Доступ к полям: com.sun.scenario.effect.DisplacementMap.offsetX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getOffsetY() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.DisplacementMap.offsetY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setOffsetY(float arg0) {
        // Байткод инструкций: 7
        // Доступ к полям: com.sun.scenario.effect.DisplacementMap.offsetY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getWrap() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.DisplacementMap.wrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setWrap(boolean arg0) {
        // Байткод инструкций: 7
        // Доступ к полям: com.sun.scenario.effect.DisplacementMap.wrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.Point2D transform(com.sun.javafx.geom.Point2D arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 6
        // Числовые константы: NaN, NaN
        // Вызовы методов: com.sun.javafx.geom.Point2D.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Point2D untransform(com.sun.javafx.geom.Point2D arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 138
        // Вызовы методов: com.sun.scenario.effect.DisplacementMap.getBounds, com.sun.javafx.geom.BaseBounds.getWidth, com.sun.javafx.geom.BaseBounds.getHeight, com.sun.javafx.geom.BaseBounds.getMinX, com.sun.javafx.geom.BaseBounds.getMinY и другие...
        // Доступ к полям: com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM, com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Point2D.y, com.sun.scenario.effect.DisplacementMap.mapData, com.sun.scenario.effect.DisplacementMap.scaleX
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
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.geom.DirtyRegionPool.checkOut, com.sun.scenario.effect.DisplacementMap.getBounds, com.sun.javafx.geom.DirtyRegionContainer.deriveWithNewRegion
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

}
