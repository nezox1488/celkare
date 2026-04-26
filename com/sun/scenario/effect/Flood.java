package com.sun.scenario.effect;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/Flood.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class Flood extends com.sun.scenario.effect.CoreEffect {

    // ========== ПОЛЯ ==========
    private java.lang.Object paint;
    private com.sun.javafx.geom.RectBounds bounds;

    // ========== МЕТОДЫ ==========

    public Flood(java.lang.Object arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "Paint must be non-null", "Flood"
        // Вызовы методов: com.sun.scenario.effect.CoreEffect.<init>, com.sun.javafx.geom.RectBounds.<init>, java.lang.IllegalArgumentException.<init>, com.sun.scenario.effect.Flood.updatePeerKey
        // Доступ к полям: com.sun.scenario.effect.Flood.bounds, com.sun.scenario.effect.Flood.paint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Flood(java.lang.Object arg0, com.sun.javafx.geom.RectBounds arg1) {
        // Байткод инструкций: 16
        // Строковые константы: "Bounds must be non-null"
        // Вызовы методов: com.sun.scenario.effect.Flood.<init>, java.lang.IllegalArgumentException.<init>, com.sun.javafx.geom.RectBounds.setBounds
        // Доступ к полям: com.sun.scenario.effect.Flood.bounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getPaint() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.Flood.paint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPaint(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "Paint must be non-null"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.sun.scenario.effect.Flood.paint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.RectBounds getFloodBounds() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.geom.RectBounds.<init>
        // Доступ к полям: com.sun.scenario.effect.Flood.bounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setFloodBounds(com.sun.javafx.geom.RectBounds arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "Bounds must be non-null"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.sun.javafx.geom.RectBounds.<init>, com.sun.javafx.geom.RectBounds.setBounds
        // Доступ к полям: com.sun.scenario.effect.Flood.bounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.BaseBounds getBounds(com.sun.javafx.geom.transform.BaseTransform arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.scenario.effect.Flood.transformBounds
        // Доступ к полям: com.sun.scenario.effect.Flood.bounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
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
        // Байткод инструкций: 6
        // Числовые константы: NaN, NaN
        // Вызовы методов: com.sun.javafx.geom.Point2D.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.effect.impl.state.RenderState getRenderState(com.sun.scenario.effect.FilterContext arg0, com.sun.javafx.geom.transform.BaseTransform arg1, com.sun.javafx.geom.Rectangle arg2, java.lang.Object arg3, com.sun.scenario.effect.Effect arg4) {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.scenario.effect.impl.state.RenderState.RenderSpaceRenderState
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
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.geom.DirtyRegionPool.checkOut, com.sun.javafx.geom.DirtyRegionContainer.reset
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
