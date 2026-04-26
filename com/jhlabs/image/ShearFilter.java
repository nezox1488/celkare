package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/ShearFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ShearFilter extends com.jhlabs.image.TransformFilter {

    // ========== ПОЛЯ ==========
    private float xangle;
    private float yangle;
    private float shx;
    private float shy;
    private float xoffset;
    private float yoffset;
    private boolean resize;

    // ========== МЕТОДЫ ==========

    public ShearFilter() {
        // Байткод инструкций: 24
        // Вызовы методов: com.jhlabs.image.TransformFilter.<init>
        // Доступ к полям: com.jhlabs.image.ShearFilter.xangle, com.jhlabs.image.ShearFilter.yangle, com.jhlabs.image.ShearFilter.shx, com.jhlabs.image.ShearFilter.shy, com.jhlabs.image.ShearFilter.xoffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setResize(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.ShearFilter.resize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isResize() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.ShearFilter.resize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setXAngle(float arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.jhlabs.image.ShearFilter.initialize
        // Доступ к полям: com.jhlabs.image.ShearFilter.xangle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getXAngle() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.ShearFilter.xangle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setYAngle(float arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.jhlabs.image.ShearFilter.initialize
        // Доступ к полям: com.jhlabs.image.ShearFilter.yangle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getYAngle() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.ShearFilter.yangle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private void initialize() {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Math.sin
        // Доступ к полям: com.jhlabs.image.ShearFilter.xangle, com.jhlabs.image.ShearFilter.shx, com.jhlabs.image.ShearFilter.yangle, com.jhlabs.image.ShearFilter.shy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void transformSpace(java.awt.Rectangle arg0) {
        // Байткод инструкций: 75
        // Числовые константы: 0.999999, 0.999999
        // Вызовы методов: java.lang.Math.tan и другие...
        // Доступ к полям: com.jhlabs.image.ShearFilter.xangle, java.awt.Rectangle.height, com.jhlabs.image.ShearFilter.xoffset, java.awt.Rectangle.width, com.jhlabs.image.ShearFilter.yangle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void transformInverse(int arg0, int arg1, float[] arg2) {
        // Байткод инструкций: 29
        // Доступ к полям: com.jhlabs.image.ShearFilter.xoffset, com.jhlabs.image.ShearFilter.shx, com.jhlabs.image.ShearFilter.yoffset, com.jhlabs.image.ShearFilter.shy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Distort/Shear..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
