package com.sun.javafx.sg.prism;

// Декомпилировано с демаппингом из: com/sun/javafx/sg/prism/NGNode$EffectDirtyBoundsHelper.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class NGNode$EffectDirtyBoundsHelper extends com.sun.scenario.effect.Effect {

    // ========== ПОЛЯ ==========
    private com.sun.javafx.geom.BaseBounds bounds;
    private static com.sun.javafx.sg.prism.NGNode$EffectDirtyBoundsHelper instance;
    private com.sun.javafx.geom.DirtyRegionContainer drc;

    // ========== МЕТОДЫ ==========

    private NGNode$EffectDirtyBoundsHelper() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.scenario.effect.Effect.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setInputBounds(com.sun.javafx.geom.BaseBounds arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode$EffectDirtyBoundsHelper.bounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.scenario.effect.ImageData filter(com.sun.scenario.effect.FilterContext arg0, com.sun.javafx.geom.transform.BaseTransform arg1, com.sun.javafx.geom.Rectangle arg2, java.lang.Object arg3, com.sun.scenario.effect.Effect arg4) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.BaseBounds getBounds(com.sun.javafx.geom.transform.BaseTransform arg0, com.sun.scenario.effect.Effect arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: com.sun.javafx.geom.BaseBounds.getBoundsType, com.sun.javafx.geom.BaseBounds.getMinX, com.sun.javafx.geom.BaseBounds.getMinY, com.sun.javafx.geom.BaseBounds.getMaxX, com.sun.javafx.geom.BaseBounds.getMaxY
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode$EffectDirtyBoundsHelper.bounds, com.sun.javafx.geom.BaseBounds$BoundsType.RECTANGLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.scenario.effect.Effect$AccelType getAccelType(com.sun.scenario.effect.FilterContext arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.javafx.sg.prism.NGNode$EffectDirtyBoundsHelper getInstance() {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode$EffectDirtyBoundsHelper.<init>
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode$EffectDirtyBoundsHelper.instance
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

    private void setDirtyRegions(com.sun.javafx.geom.DirtyRegionContainer arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode$EffectDirtyBoundsHelper.drc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.DirtyRegionContainer getDirtyRegions(com.sun.scenario.effect.Effect arg0, com.sun.javafx.geom.DirtyRegionPool arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.javafx.geom.DirtyRegionPool.checkOut, com.sun.javafx.geom.DirtyRegionContainer.deriveWithNewContainer
        // Доступ к полям: com.sun.javafx.sg.prism.NGNode$EffectDirtyBoundsHelper.drc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
