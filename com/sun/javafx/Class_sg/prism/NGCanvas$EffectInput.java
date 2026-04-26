package com.sun.javafx.sg.prism;

// Декомпилировано с демаппингом из: com/sun/javafx/sg/prism/NGCanvas$EffectInput.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class NGCanvas$EffectInput extends com.sun.scenario.effect.Effect {

    // ========== ПОЛЯ ==========
    com.sun.prism.RTTexture tex;
    float pixelscale;

    // ========== МЕТОДЫ ==========

    NGCanvas$EffectInput(com.sun.prism.RTTexture arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.scenario.effect.Effect.<init>
        // Доступ к полям: com.sun.javafx.sg.prism.NGCanvas$EffectInput.tex, com.sun.javafx.sg.prism.NGCanvas$EffectInput.pixelscale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setPixelScale(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.sg.prism.NGCanvas$EffectInput.pixelscale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.scenario.effect.ImageData filter(com.sun.scenario.effect.FilterContext arg0, com.sun.javafx.geom.transform.BaseTransform arg1, com.sun.javafx.geom.Rectangle arg2, java.lang.Object arg3, com.sun.scenario.effect.Effect arg4) {
        // Байткод инструкций: 62
        // Вызовы методов: com.sun.scenario.effect.impl.prism.PrDrawable.create, com.sun.prism.RTTexture.getContentWidth, com.sun.prism.RTTexture.getContentHeight, com.sun.javafx.geom.Rectangle.<init>, com.sun.scenario.effect.Filterable.lock и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGCanvas$EffectInput.tex, com.sun.javafx.sg.prism.NGCanvas$EffectInput.pixelscale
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
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.prism.RTTexture.getContentWidth, com.sun.prism.RTTexture.getContentHeight, com.sun.javafx.geom.Rectangle.<init>, com.sun.javafx.geom.RectBounds.<init>, com.sun.javafx.sg.prism.NGCanvas$EffectInput.transformBounds
        // Доступ к полям: com.sun.javafx.sg.prism.NGCanvas$EffectInput.tex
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
