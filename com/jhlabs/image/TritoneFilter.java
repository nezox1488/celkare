package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/TritoneFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class TritoneFilter extends com.jhlabs.image.PointFilter {

    // ========== ПОЛЯ ==========
    private int shadowColor;
    private int midColor;
    private int highColor;
    private int[] lut;

    // ========== МЕТОДЫ ==========

    public TritoneFilter() {
        // Байткод инструкций: 12
        // Числовые константы: -16777216, -7829368
        // Вызовы методов: com.jhlabs.image.PointFilter.<init>
        // Доступ к полям: com.jhlabs.image.TritoneFilter.shadowColor, com.jhlabs.image.TritoneFilter.midColor, com.jhlabs.image.TritoneFilter.highColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.awt.image.BufferedImage filter(java.awt.image.BufferedImage arg0, java.awt.image.BufferedImage arg1) {
        // Байткод инструкций: 64
        // Числовые константы: 127.0, 128.0
        // Вызовы методов: com.jhlabs.image.ImageMath.mixColors, com.jhlabs.image.PointFilter.filter и другие...
        // Доступ к полям: com.jhlabs.image.TritoneFilter.lut, com.jhlabs.image.TritoneFilter.shadowColor, com.jhlabs.image.TritoneFilter.midColor, com.jhlabs.image.TritoneFilter.highColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int filterRGB(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.jhlabs.image.PixelUtils.brightness
        // Доступ к полям: com.jhlabs.image.TritoneFilter.lut
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setShadowColor(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.TritoneFilter.shadowColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getShadowColor() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.TritoneFilter.shadowColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setMidColor(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.TritoneFilter.midColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getMidColor() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.TritoneFilter.midColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setHighColor(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.TritoneFilter.highColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getHighColor() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.TritoneFilter.highColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Colors/Tritone..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
