package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/DiffuseFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DiffuseFilter extends com.jhlabs.image.TransformFilter {

    // ========== ПОЛЯ ==========
    private float[] sinTable;
    private float[] cosTable;
    private float scale;

    // ========== МЕТОДЫ ==========

    public DiffuseFilter() {
        // Байткод инструкций: 9
        // Числовые константы: 4.0
        // Вызовы методов: com.jhlabs.image.TransformFilter.<init>, com.jhlabs.image.DiffuseFilter.setEdgeAction
        // Доступ к полям: com.jhlabs.image.DiffuseFilter.scale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setScale(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.DiffuseFilter.scale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getScale() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.DiffuseFilter.scale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    protected void transformInverse(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 33
        // Числовые константы: 255.0
        // Вызовы методов: java.lang.Math.random
        // Доступ к полям: com.jhlabs.image.DiffuseFilter.sinTable, com.jhlabs.image.DiffuseFilter.cosTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.awt.image.BufferedImage filter(java.awt.image.BufferedImage arg0, java.awt.image.BufferedImage arg1) {
        // Байткод инструкций: 53
        // Числовые константы: 6.2831855, 256.0
        // Вызовы методов: java.lang.Math.sin, java.lang.Math.cos, com.jhlabs.image.TransformFilter.filter и другие...
        // Доступ к полям: com.jhlabs.image.DiffuseFilter.sinTable, com.jhlabs.image.DiffuseFilter.cosTable, com.jhlabs.image.DiffuseFilter.scale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Distort/Diffuse..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
