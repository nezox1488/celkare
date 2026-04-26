package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/FieldWarpFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class FieldWarpFilter extends com.jhlabs.image.TransformFilter {

    // ========== ПОЛЯ ==========
    private float amount;
    private float power;
    private float strength;
    private com.jhlabs.image.FieldWarpFilter$Line[] inLines;
    private com.jhlabs.image.FieldWarpFilter$Line[] outLines;
    private com.jhlabs.image.FieldWarpFilter$Line[] intermediateLines;
    private float width;
    private float height;

    // ========== МЕТОДЫ ==========

    public FieldWarpFilter() {
        // Байткод инструкций: 12
        // Вызовы методов: com.jhlabs.image.TransformFilter.<init>
        // Доступ к полям: com.jhlabs.image.FieldWarpFilter.amount, com.jhlabs.image.FieldWarpFilter.power, com.jhlabs.image.FieldWarpFilter.strength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setAmount(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.FieldWarpFilter.amount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getAmount() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.FieldWarpFilter.amount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setPower(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.FieldWarpFilter.power
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getPower() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.FieldWarpFilter.power
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setStrength(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.FieldWarpFilter.strength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getStrength() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.FieldWarpFilter.strength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setInLines(com.jhlabs.image.FieldWarpFilter$Line[] arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.FieldWarpFilter.inLines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.jhlabs.image.FieldWarpFilter$Line[] getInLines() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.FieldWarpFilter.inLines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setOutLines(com.jhlabs.image.FieldWarpFilter$Line[] arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.FieldWarpFilter.outLines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.jhlabs.image.FieldWarpFilter$Line[] getOutLines() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.FieldWarpFilter.outLines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void transform(int arg0, int arg1, java.awt.Point arg2) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void transformInverse(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 244
        // Числовые константы: 0.001, 1.5, 0.5, 0.5, 0.5
        // Вызовы методов: java.lang.Math.sqrt, java.lang.Math.pow и другие...
        // Доступ к полям: com.jhlabs.image.FieldWarpFilter.strength, com.jhlabs.image.FieldWarpFilter.power, com.jhlabs.image.FieldWarpFilter.inLines, com.jhlabs.image.FieldWarpFilter.intermediateLines, com.jhlabs.image.FieldWarpFilter$Line.x1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.awt.image.BufferedImage filter(java.awt.image.BufferedImage arg0, java.awt.image.BufferedImage arg1) {
        // Байткод инструкций: 112
        // Вызовы методов: com.jhlabs.image.ImageMath.lerp, com.jhlabs.image.FieldWarpFilter$Line.<init>, com.jhlabs.image.FieldWarpFilter$Line.setup, com.jhlabs.image.TransformFilter.filter и другие...
        // Доступ к полям: com.jhlabs.image.FieldWarpFilter.width, com.jhlabs.image.FieldWarpFilter.height, com.jhlabs.image.FieldWarpFilter.inLines, com.jhlabs.image.FieldWarpFilter.outLines, com.jhlabs.image.FieldWarpFilter.intermediateLines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Distort/Field Warp..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
