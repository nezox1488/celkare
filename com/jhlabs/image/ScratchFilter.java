package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/ScratchFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ScratchFilter extends com.jhlabs.image.AbstractBufferedImageOp {

    // ========== ПОЛЯ ==========
    private float density;
    private float angle;
    private float angleVariation;
    private float width;
    private float length;
    private int color;
    private int seed;

    // ========== МЕТОДЫ ==========

    public ScratchFilter() {
        // Байткод инструкций: 21
        // Числовые константы: 0.1, 0.5, 0.5
        // Вызовы методов: com.jhlabs.image.AbstractBufferedImageOp.<init>
        // Доступ к полям: com.jhlabs.image.ScratchFilter.density, com.jhlabs.image.ScratchFilter.angleVariation, com.jhlabs.image.ScratchFilter.width, com.jhlabs.image.ScratchFilter.length, com.jhlabs.image.ScratchFilter.color
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setAngle(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.ScratchFilter.angle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getAngle() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.ScratchFilter.angle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setAngleVariation(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.ScratchFilter.angleVariation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getAngleVariation() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.ScratchFilter.angleVariation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setDensity(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.ScratchFilter.density
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getDensity() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.ScratchFilter.density
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setLength(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.ScratchFilter.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getLength() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.ScratchFilter.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setWidth(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.ScratchFilter.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getWidth() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.ScratchFilter.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setColor(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.ScratchFilter.color
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getColor() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.ScratchFilter.color
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setSeed(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.ScratchFilter.seed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getSeed() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.ScratchFilter.seed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.awt.image.BufferedImage filter(java.awt.image.BufferedImage arg0, java.awt.image.BufferedImage arg1) {
        // Байткод инструкций: 138
        // Числовые константы: 100.0, 6.2831855, 0.5
        // Вызовы методов: com.jhlabs.image.ScratchFilter.createCompatibleDestImage, java.awt.image.BufferedImage.getWidth, java.awt.image.BufferedImage.getHeight, java.util.Random.<init>, java.awt.image.BufferedImage.createGraphics и другие...
        // Доступ к полям: com.jhlabs.image.ScratchFilter.density, com.jhlabs.image.ScratchFilter.length, com.jhlabs.image.ScratchFilter.seed, java.awt.RenderingHints.KEY_ANTIALIASING, java.awt.RenderingHints.VALUE_ANTIALIAS_ON
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Render/Scratches..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
