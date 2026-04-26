package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/PolarFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class PolarFilter extends com.jhlabs.image.TransformFilter {

    // ========== ПОЛЯ ==========
    public static final int RECT_TO_POLAR = 0;
    public static final int POLAR_TO_RECT = 1;
    public static final int INVERT_IN_CIRCLE = 2;
    private int type;
    private float width;
    private float height;
    private float centreX;
    private float centreY;
    private float radius;

    // ========== МЕТОДЫ ==========

    public PolarFilter() {
        // Байткод инструкций: 4
        // Вызовы методов: com.jhlabs.image.PolarFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PolarFilter(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.jhlabs.image.TransformFilter.<init>, com.jhlabs.image.PolarFilter.setEdgeAction
        // Доступ к полям: com.jhlabs.image.PolarFilter.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.awt.image.BufferedImage filter(java.awt.image.BufferedImage arg0, java.awt.image.BufferedImage arg1) {
        // Байткод инструкций: 34
        // Вызовы методов: java.awt.image.BufferedImage.getWidth, java.awt.image.BufferedImage.getHeight, java.lang.Math.max, com.jhlabs.image.TransformFilter.filter
        // Доступ к полям: com.jhlabs.image.PolarFilter.width, com.jhlabs.image.PolarFilter.height, com.jhlabs.image.PolarFilter.centreX, com.jhlabs.image.PolarFilter.centreY, com.jhlabs.image.PolarFilter.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setType(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.PolarFilter.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.PolarFilter.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private float sqr(float arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    protected void transformInverse(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 552
        // Числовые константы: 3.1415927, 1.5707964, 6.2831855, 3.1415927, 4.712389 и еще 11
        // Вызовы методов: java.lang.Math.atan, com.jhlabs.image.PolarFilter.sqr, java.lang.Math.sqrt, java.lang.Math.abs, java.lang.Math.tan и другие...
        // Доступ к полям: com.jhlabs.image.PolarFilter.type, com.jhlabs.image.PolarFilter.centreX, com.jhlabs.image.PolarFilter.centreY, com.jhlabs.image.PolarFilter.height, com.jhlabs.image.PolarFilter.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Distort/Polar Coordinates..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
