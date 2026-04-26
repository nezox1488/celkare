package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/Gradient.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Gradient extends com.jhlabs.image.ArrayColormap implements java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    public static final int RGB = 0;
    public static final int HUE_CW = 1;
    public static final int HUE_CCW = 2;
    public static final int LINEAR = 16;
    public static final int SPLINE = 32;
    public static final int CIRCLE_UP = 48;
    public static final int CIRCLE_DOWN = 64;
    public static final int CONSTANT = 80;
    private static final int COLOR_MASK = 3;
    private static final int BLEND_MASK = 112;
    private int numKnots;
    private int[] xKnots;
    private int[] yKnots;
    private byte[] knotTypes;

    // ========== МЕТОДЫ ==========

    public Gradient() {
        // Байткод инструкций: 64
        // Числовые константы: -16777216, -16777216
        // Вызовы методов: com.jhlabs.image.ArrayColormap.<init>, com.jhlabs.image.Gradient.rebuildGradient и другие...
        // Доступ к полям: com.jhlabs.image.Gradient.numKnots, com.jhlabs.image.Gradient.xKnots, com.jhlabs.image.Gradient.yKnots, com.jhlabs.image.Gradient.knotTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Gradient(int[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.jhlabs.image.Gradient.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Gradient(int[] arg0, int[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.jhlabs.image.Gradient.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Gradient(int[] arg0, int[] arg1, byte[] arg2) {
        // Байткод инструкций: 67
        // Числовые константы: -16777216, -16777216
        // Вызовы методов: com.jhlabs.image.ArrayColormap.<init>, com.jhlabs.image.Gradient.setKnots и другие...
        // Доступ к полям: com.jhlabs.image.Gradient.numKnots, com.jhlabs.image.Gradient.xKnots, com.jhlabs.image.Gradient.yKnots, com.jhlabs.image.Gradient.knotTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 30
        // Вызовы методов: com.jhlabs.image.ArrayColormap.clone, [I.clone, [B.clone
        // Доступ к полям: com.jhlabs.image.Gradient.map, com.jhlabs.image.Gradient.xKnots, com.jhlabs.image.Gradient.yKnots, com.jhlabs.image.Gradient.knotTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void copyTo(com.jhlabs.image.Gradient arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: [I.clone, [B.clone
        // Доступ к полям: com.jhlabs.image.Gradient.numKnots, com.jhlabs.image.Gradient.map, com.jhlabs.image.Gradient.xKnots, com.jhlabs.image.Gradient.yKnots, com.jhlabs.image.Gradient.knotTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setColor(int arg0, int arg1) {
        // Байткод инструкций: 64
        // Вызовы методов: com.jhlabs.image.ImageMath.mixColors и другие...
        // Доступ к полям: com.jhlabs.image.Gradient.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getNumKnots() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.Gradient.numKnots
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setKnot(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.jhlabs.image.Gradient.rebuildGradient
        // Доступ к полям: com.jhlabs.image.Gradient.yKnots
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getKnot(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.jhlabs.image.Gradient.yKnots
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setKnotType(int arg0, int arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.jhlabs.image.Gradient.rebuildGradient
        // Доступ к полям: com.jhlabs.image.Gradient.knotTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getKnotType(int arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: com.jhlabs.image.Gradient.knotTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setKnotBlend(int arg0, int arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.jhlabs.image.Gradient.rebuildGradient
        // Доступ к полям: com.jhlabs.image.Gradient.knotTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte getKnotBlend(int arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: com.jhlabs.image.Gradient.knotTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void addKnot(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 123
        // Вызовы методов: java.lang.System.arraycopy, com.jhlabs.image.Gradient.sortKnots, com.jhlabs.image.Gradient.rebuildGradient и другие...
        // Доступ к полям: com.jhlabs.image.Gradient.numKnots, com.jhlabs.image.Gradient.xKnots, com.jhlabs.image.Gradient.yKnots, com.jhlabs.image.Gradient.knotTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeKnot(int arg0) {
        // Байткод инструкций: 78
        // Вызовы методов: java.lang.System.arraycopy, com.jhlabs.image.Gradient.rebuildGradient и другие...
        // Доступ к полям: com.jhlabs.image.Gradient.numKnots, com.jhlabs.image.Gradient.xKnots, com.jhlabs.image.Gradient.yKnots, com.jhlabs.image.Gradient.knotTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setKnots(int[] arg0, int[] arg1, byte[] arg2) {
        // Байткод инструкций: 105
        // Вызовы методов: java.lang.System.arraycopy, com.jhlabs.image.Gradient.sortKnots, com.jhlabs.image.Gradient.rebuildGradient и другие...
        // Доступ к полям: com.jhlabs.image.Gradient.numKnots, com.jhlabs.image.Gradient.xKnots, com.jhlabs.image.Gradient.yKnots, com.jhlabs.image.Gradient.knotTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setKnots(int[] arg0, int[] arg1, byte[] arg2, int arg3, int arg4) {
        // Байткод инструкций: 47
        // Вызовы методов: java.lang.System.arraycopy, com.jhlabs.image.Gradient.sortKnots, com.jhlabs.image.Gradient.rebuildGradient
        // Доступ к полям: com.jhlabs.image.Gradient.numKnots, com.jhlabs.image.Gradient.xKnots, com.jhlabs.image.Gradient.yKnots, com.jhlabs.image.Gradient.knotTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void splitSpan(int arg0) {
        // Байткод инструкций: 30
        // Числовые константы: 256.0
        // Вызовы методов: com.jhlabs.image.Gradient.getColor, com.jhlabs.image.Gradient.addKnot, com.jhlabs.image.Gradient.rebuildGradient
        // Доступ к полям: com.jhlabs.image.Gradient.xKnots, com.jhlabs.image.Gradient.knotTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setKnotPosition(int arg0, int arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.jhlabs.image.ImageMath.clamp, com.jhlabs.image.Gradient.sortKnots, com.jhlabs.image.Gradient.rebuildGradient
        // Доступ к полям: com.jhlabs.image.Gradient.xKnots
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getKnotPosition(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.jhlabs.image.Gradient.xKnots
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int knotAt(int arg0) {
        // Байткод инструкций: 25
        // Доступ к полям: com.jhlabs.image.Gradient.xKnots, com.jhlabs.image.Gradient.numKnots
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void rebuildGradient() {
        // Байткод инструкций: 289
        // Числовые константы: 0.15, 0.85, 6.2831855, -16777216
        // Вызовы методов: java.awt.Color.RGBtoHSB, com.jhlabs.image.Gradient.getKnotType, com.jhlabs.image.Gradient.getKnotBlend, com.jhlabs.image.ImageMath.smoothStep, java.lang.Math.sqrt и другие...
        // Доступ к полям: com.jhlabs.image.Gradient.xKnots, com.jhlabs.image.Gradient.numKnots, com.jhlabs.image.Gradient.yKnots, com.jhlabs.image.Gradient.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void sortKnots() {
        // Байткод инструкций: 86
        // Доступ к полям: com.jhlabs.image.Gradient.xKnots, com.jhlabs.image.Gradient.yKnots, com.jhlabs.image.Gradient.knotTypes, com.jhlabs.image.Gradient.numKnots
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void rebuild() {
        // Байткод инструкций: 5
        // Вызовы методов: com.jhlabs.image.Gradient.sortKnots, com.jhlabs.image.Gradient.rebuildGradient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void randomize() {
        // Байткод инструкций: 101
        // Числовые константы: 6.0, 255.0, -16777216, 255.0, 255.0 и еще 1
        // Вызовы методов: java.lang.Math.random, com.jhlabs.image.Gradient.sortKnots, com.jhlabs.image.Gradient.rebuildGradient и другие...
        // Доступ к полям: com.jhlabs.image.Gradient.numKnots, com.jhlabs.image.Gradient.xKnots, com.jhlabs.image.Gradient.yKnots, com.jhlabs.image.Gradient.knotTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void mutate(float arg0) {
        // Байткод инструкций: 98
        // Числовые константы: 255.0, 0.5, 255.0, 0.5, 255.0 и еще 2
        // Вызовы методов: java.lang.Math.random, com.jhlabs.image.PixelUtils.clamp, com.jhlabs.image.Gradient.sortKnots, com.jhlabs.image.Gradient.rebuildGradient и другие...
        // Доступ к полям: com.jhlabs.image.Gradient.yKnots, com.jhlabs.image.Gradient.knotTypes, com.jhlabs.image.Gradient.numKnots
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.jhlabs.image.Gradient randomGradient() {
        // Байткод инструкций: 8
        // Вызовы методов: com.jhlabs.image.Gradient.<init>, com.jhlabs.image.Gradient.randomize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
