package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/RotateFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class RotateFilter extends com.jhlabs.image.TransformFilter {

    // ========== ПОЛЯ ==========
    private float angle;
    private float cos;
    private float sin;
    private boolean resize;

    // ========== МЕТОДЫ ==========

    public RotateFilter() {
        // Байткод инструкций: 4
        // Числовые константы: 3.1415927
        // Вызовы методов: com.jhlabs.image.RotateFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RotateFilter(float arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.jhlabs.image.RotateFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RotateFilter(float arg0, boolean arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.jhlabs.image.TransformFilter.<init>, com.jhlabs.image.RotateFilter.setAngle
        // Доступ к полям: com.jhlabs.image.RotateFilter.resize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setAngle(float arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Math.cos, java.lang.Math.sin
        // Доступ к полям: com.jhlabs.image.RotateFilter.angle, com.jhlabs.image.RotateFilter.cos, com.jhlabs.image.RotateFilter.sin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getAngle() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.RotateFilter.angle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    protected void transformSpace(java.awt.Rectangle arg0) {
        // Байткод инструкций: 116
        // Числовые константы: 2147483647, 2147483647, -2147483648, -2147483648
        // Вызовы методов: java.awt.Point.<init>, com.jhlabs.image.RotateFilter.transform, java.lang.Math.min, java.lang.Math.max и другие...
        // Доступ к полям: com.jhlabs.image.RotateFilter.resize, java.awt.Rectangle.width, java.awt.Rectangle.height, java.awt.Rectangle.x, java.awt.Rectangle.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void transform(int arg0, int arg1, java.awt.Point arg2) {
        // Байткод инструкций: 29
        // Доступ к полям: com.jhlabs.image.RotateFilter.cos, com.jhlabs.image.RotateFilter.sin, java.awt.Point.x, java.awt.Point.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void transformInverse(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 29
        // Доступ к полям: com.jhlabs.image.RotateFilter.cos, com.jhlabs.image.RotateFilter.sin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 15
        // Строковые константы: "Rotate "
        // Числовые константы: 180.0, 3.141592653589793
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.jhlabs.image.RotateFilter.angle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
