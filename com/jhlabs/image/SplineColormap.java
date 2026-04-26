package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/SplineColormap.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class SplineColormap extends com.jhlabs.image.ArrayColormap {

    // ========== ПОЛЯ ==========
    private int numKnots;
    private int[] xKnots;
    private int[] yKnots;

    // ========== МЕТОДЫ ==========

    public SplineColormap() {
        // Байткод инструкций: 40
        // Числовые константы: -16777216, -16777216
        // Вызовы методов: com.jhlabs.image.ArrayColormap.<init>, com.jhlabs.image.SplineColormap.rebuildGradient
        // Доступ к полям: com.jhlabs.image.SplineColormap.numKnots, com.jhlabs.image.SplineColormap.xKnots, com.jhlabs.image.SplineColormap.yKnots
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SplineColormap(int[] arg0, int[] arg1) {
        // Байткод инструкций: 50
        // Числовые константы: -16777216, -16777216
        // Вызовы методов: com.jhlabs.image.ArrayColormap.<init>, com.jhlabs.image.SplineColormap.rebuildGradient
        // Доступ к полям: com.jhlabs.image.SplineColormap.numKnots, com.jhlabs.image.SplineColormap.xKnots, com.jhlabs.image.SplineColormap.yKnots
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setKnot(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.jhlabs.image.SplineColormap.rebuildGradient
        // Доступ к полям: com.jhlabs.image.SplineColormap.yKnots
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getKnot(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.jhlabs.image.SplineColormap.yKnots
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void addKnot(int arg0, int arg1) {
        // Байткод инструкций: 57
        // Вызовы методов: java.lang.System.arraycopy, com.jhlabs.image.SplineColormap.sortKnots, com.jhlabs.image.SplineColormap.rebuildGradient и другие...
        // Доступ к полям: com.jhlabs.image.SplineColormap.numKnots, com.jhlabs.image.SplineColormap.xKnots, com.jhlabs.image.SplineColormap.yKnots
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeKnot(int arg0) {
        // Байткод инструкций: 52
        // Вызовы методов: java.lang.System.arraycopy, com.jhlabs.image.SplineColormap.rebuildGradient и другие...
        // Доступ к полям: com.jhlabs.image.SplineColormap.numKnots, com.jhlabs.image.SplineColormap.xKnots, com.jhlabs.image.SplineColormap.yKnots
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setKnotPosition(int arg0, int arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.jhlabs.image.PixelUtils.clamp, com.jhlabs.image.SplineColormap.sortKnots, com.jhlabs.image.SplineColormap.rebuildGradient
        // Доступ к полям: com.jhlabs.image.SplineColormap.xKnots
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void rebuildGradient() {
        // Байткод инструкций: 57
        // Вызовы методов: com.jhlabs.image.ImageMath.colorSpline и другие...
        // Доступ к полям: com.jhlabs.image.SplineColormap.xKnots, com.jhlabs.image.SplineColormap.numKnots, com.jhlabs.image.SplineColormap.yKnots, com.jhlabs.image.SplineColormap.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void sortKnots() {
        // Байткод инструкций: 66
        // Доступ к полям: com.jhlabs.image.SplineColormap.xKnots, com.jhlabs.image.SplineColormap.yKnots, com.jhlabs.image.SplineColormap.numKnots
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
