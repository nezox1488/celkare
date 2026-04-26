package com.sun.javafx.sg.prism;

// Декомпилировано с демаппингом из: com/sun/javafx/sg/prism/NGCanvas$RenderInput.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class NGCanvas$RenderInput extends com.sun.scenario.effect.Effect {

    // ========== ПОЛЯ ==========
    float x;
    float y;
    float field54;
    float field105;
    int token;
    com.sun.javafx.sg.prism.GrowableDataBuffer buf;
    com.sun.javafx.geom.transform.Affine2D savedBoundsTx;
    final com.sun.javafx.sg.prism.NGCanvas this$0;

    // ========== МЕТОДЫ ==========

    public NGCanvas$RenderInput(com.sun.javafx.sg.prism.NGCanvas arg0, int arg1, com.sun.javafx.sg.prism.GrowableDataBuffer arg2, com.sun.javafx.geom.transform.BaseTransform arg3, com.sun.javafx.geom.RectBounds arg4) {
        // Байткод инструкций: 37
        // Вызовы методов: com.sun.scenario.effect.Effect.<init>, com.sun.javafx.geom.transform.Affine2D.<init>, com.sun.javafx.geom.transform.Affine2D.setTransform, com.sun.javafx.geom.RectBounds.getMinX, com.sun.javafx.geom.RectBounds.getMinY
        // Доступ к полям: com.sun.javafx.sg.prism.NGCanvas$RenderInput.this$0, com.sun.javafx.sg.prism.NGCanvas$RenderInput.savedBoundsTx, com.sun.javafx.sg.prism.NGCanvas$RenderInput.token, com.sun.javafx.sg.prism.NGCanvas$RenderInput.buf, com.sun.javafx.sg.prism.NGCanvas$RenderInput.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.scenario.effect.ImageData filter(com.sun.scenario.effect.FilterContext arg0, com.sun.javafx.geom.transform.BaseTransform arg1, com.sun.javafx.geom.Rectangle arg2, java.lang.Object arg3, com.sun.scenario.effect.Effect arg4) {
        // Байткод инструкций: 86
        // Вызовы методов: com.sun.javafx.sg.prism.NGCanvas$RenderInput.getBounds, com.sun.javafx.geom.BaseBounds.intersectWith, com.sun.javafx.geom.Rectangle.<init>, com.sun.scenario.effect.Effect.getCompatibleImage, com.sun.scenario.effect.impl.prism.PrDrawable.createGraphics и другие...
        // Доступ к полям: com.sun.javafx.geom.Rectangle.width, com.sun.javafx.geom.Rectangle.height, com.sun.javafx.sg.prism.NGCanvas$RenderInput.this$0, com.sun.javafx.sg.prism.NGCanvas.globalAlpha, com.sun.javafx.geom.Rectangle.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.effect.Effect$AccelType getAccelType(com.sun.scenario.effect.FilterContext arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "Not supported yet."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.BaseBounds getBounds(com.sun.javafx.geom.transform.BaseTransform arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: com.sun.javafx.geom.RectBounds.<init>, com.sun.javafx.geom.transform.BaseTransform.equals, com.sun.javafx.sg.prism.NGCanvas.inverseTxBounds, com.sun.javafx.sg.prism.NGCanvas.txBounds
        // Доступ к полям: com.sun.javafx.sg.prism.NGCanvas$RenderInput.x, com.sun.javafx.sg.prism.NGCanvas$RenderInput.y, com.sun.javafx.sg.prism.NGCanvas$RenderInput.w, com.sun.javafx.sg.prism.NGCanvas$RenderInput.h, com.sun.javafx.sg.prism.NGCanvas$RenderInput.savedBoundsTx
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
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
