package com.jhlabs.composite;

// Декомпилировано с демаппингом из: com/jhlabs/composite/MiscCompositeContext.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class MiscCompositeContext implements java.awt.CompositeContext {

    // ========== ПОЛЯ ==========
    private int rule;
    private float alpha;
    private java.awt.image.ColorModel srcColorModel;
    private java.awt.image.ColorModel dstColorModel;
    private java.awt.color.ColorSpace srcColorSpace;
    private java.awt.color.ColorSpace dstColorSpace;
    private boolean srcNeedsConverting;
    private boolean dstNeedsConverting;

    // ========== МЕТОДЫ ==========

    public MiscCompositeContext(int arg0, float arg1, java.awt.image.ColorModel arg2, java.awt.image.ColorModel arg3) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>, java.awt.image.ColorModel.getColorSpace, java.awt.image.ColorModel.getRGBdefault
        // Доступ к полям: com.jhlabs.composite.MiscCompositeContext.rule, com.jhlabs.composite.MiscCompositeContext.alpha, com.jhlabs.composite.MiscCompositeContext.srcColorModel, com.jhlabs.composite.MiscCompositeContext.dstColorModel, com.jhlabs.composite.MiscCompositeContext.srcColorSpace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void dispose() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static int multiply255(int arg0, int arg1) {
        // Байткод инструкций: 14
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int clamp(int arg0) {
        // Байткод инструкций: 14
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void compose(java.awt.image.Raster arg0, java.awt.image.Raster arg1, java.awt.image.WritableRaster arg2) {
        // Байткод инструкций: 1181
        // Числовые константы: 16711680, 65280, 255.0
        // Вызовы методов: java.awt.image.WritableRaster.getMinX, java.awt.image.WritableRaster.getWidth, java.awt.image.WritableRaster.getMinY, java.awt.image.WritableRaster.getHeight, java.awt.image.Raster.getPixels и другие...
        // Доступ к полям: com.jhlabs.composite.MiscCompositeContext.alpha, com.jhlabs.composite.MiscCompositeContext.rule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
