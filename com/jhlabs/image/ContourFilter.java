package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/ContourFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ContourFilter extends com.jhlabs.image.WholeImageFilter {

    // ========== ПОЛЯ ==========
    private float levels;
    private float scale;
    private float offset;
    private int contourColor;

    // ========== МЕТОДЫ ==========

    public ContourFilter() {
        // Байткод инструкций: 15
        // Числовые константы: 5.0, -16777216
        // Вызовы методов: com.jhlabs.image.WholeImageFilter.<init>
        // Доступ к полям: com.jhlabs.image.ContourFilter.levels, com.jhlabs.image.ContourFilter.scale, com.jhlabs.image.ContourFilter.offset, com.jhlabs.image.ContourFilter.contourColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setLevels(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.ContourFilter.levels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getLevels() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.ContourFilter.levels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setScale(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.ContourFilter.scale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getScale() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.ContourFilter.scale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setOffset(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.ContourFilter.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getOffset() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.ContourFilter.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setContourColor(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.ContourFilter.contourColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getContourColor() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.ContourFilter.contourColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int[] filterPixels(int arg0, int arg1, int[] arg2, java.awt.Rectangle arg3) {
        // Байткод инструкций: 300
        // Числовые константы: 256.0, 255.0, 256.0
        // Вызовы методов: java.lang.Math.floor, com.jhlabs.image.PixelUtils.clamp, com.jhlabs.image.PixelUtils.brightness, java.lang.Math.abs, com.jhlabs.image.PixelUtils.combinePixels и другие...
        // Доступ к полям: com.jhlabs.image.ContourFilter.offset, com.jhlabs.image.ContourFilter.levels, com.jhlabs.image.ContourFilter.scale, com.jhlabs.image.ContourFilter.contourColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Stylize/Contour..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
