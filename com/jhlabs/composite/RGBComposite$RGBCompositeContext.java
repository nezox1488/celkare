package com.jhlabs.composite;

// Декомпилировано с демаппингом из: com/jhlabs/composite/RGBComposite$RGBCompositeContext.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class RGBComposite$RGBCompositeContext implements java.awt.CompositeContext {

    // ========== ПОЛЯ ==========
    private float alpha;
    private java.awt.image.ColorModel srcColorModel;
    private java.awt.image.ColorModel dstColorModel;

    // ========== МЕТОДЫ ==========

    public RGBComposite$RGBCompositeContext(float arg0, java.awt.image.ColorModel arg1, java.awt.image.ColorModel arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.jhlabs.composite.RGBComposite$RGBCompositeContext.alpha, com.jhlabs.composite.RGBComposite$RGBCompositeContext.srcColorModel, com.jhlabs.composite.RGBComposite$RGBCompositeContext.dstColorModel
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

    public abstract void composeRGB(int[] arg0, int[] arg1, float arg2);

    public void compose(java.awt.image.Raster arg0, java.awt.image.Raster arg1, java.awt.image.WritableRaster arg2) {
        // Байткод инструкций: 59
        // Вызовы методов: java.awt.image.WritableRaster.getMinX, java.awt.image.WritableRaster.getWidth, java.awt.image.WritableRaster.getMinY, java.awt.image.WritableRaster.getHeight, java.awt.image.Raster.getPixels и другие...
        // Доступ к полям: com.jhlabs.composite.RGBComposite$RGBCompositeContext.alpha
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
