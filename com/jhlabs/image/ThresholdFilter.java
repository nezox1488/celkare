package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/ThresholdFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ThresholdFilter extends com.jhlabs.image.PointFilter {

    // ========== ПОЛЯ ==========
    private int lowerThreshold;
    private int upperThreshold;
    private int white;
    private int black;

    // ========== МЕТОДЫ ==========

    public ThresholdFilter() {
        // Байткод инструкций: 4
        // Вызовы методов: com.jhlabs.image.ThresholdFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ThresholdFilter(int arg0) {
        // Байткод инструкций: 15
        // Числовые константы: 16777215
        // Вызовы методов: com.jhlabs.image.PointFilter.<init>, com.jhlabs.image.ThresholdFilter.setLowerThreshold, com.jhlabs.image.ThresholdFilter.setUpperThreshold
        // Доступ к полям: com.jhlabs.image.ThresholdFilter.white, com.jhlabs.image.ThresholdFilter.black
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setLowerThreshold(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.ThresholdFilter.lowerThreshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getLowerThreshold() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.ThresholdFilter.lowerThreshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setUpperThreshold(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.ThresholdFilter.upperThreshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getUpperThreshold() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.ThresholdFilter.upperThreshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setWhite(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.ThresholdFilter.white
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getWhite() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.ThresholdFilter.white
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setBlack(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.ThresholdFilter.black
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getBlack() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.ThresholdFilter.black
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int filterRGB(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 26
        // Числовые константы: -16777216, 16777215
        // Вызовы методов: com.jhlabs.image.PixelUtils.brightness, com.jhlabs.image.ImageMath.smoothStep, com.jhlabs.image.ImageMath.mixColors
        // Доступ к полям: com.jhlabs.image.ThresholdFilter.lowerThreshold, com.jhlabs.image.ThresholdFilter.upperThreshold, com.jhlabs.image.ThresholdFilter.black, com.jhlabs.image.ThresholdFilter.white
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Stylize/Threshold..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
