package com.sun.javafx.font;

// Декомпилировано с демаппингом из: com/sun/javafx/font/PrismMetrics.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class PrismMetrics implements com.sun.javafx.font.Metrics {

    // ========== ПОЛЯ ==========
    com.sun.javafx.font.PrismFontFile fontResource;
    float ascent;
    float descent;
    float linegap;
    private float[] styleMetrics;
    float size;
    static final int XHEIGHT = 0;
    static final int CAPHEIGHT = 1;
    static final int TYPO_ASCENT = 2;
    static final int TYPO_DESCENT = 3;
    static final int TYPO_LINEGAP = 4;
    static final int STRIKETHROUGH_THICKNESS = 5;
    static final int STRIKETHROUGH_OFFSET = 6;
    static final int UNDERLINE_THICKESS = 7;
    static final int UNDERLINE_OFFSET = 8;
    static final int METRICS_TOTAL = 9;

    // ========== МЕТОДЫ ==========

    PrismMetrics(float arg0, float arg1, float arg2, com.sun.javafx.font.PrismFontFile arg3, float arg4) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.javafx.font.PrismMetrics.ascent, com.sun.javafx.font.PrismMetrics.descent, com.sun.javafx.font.PrismMetrics.linegap, com.sun.javafx.font.PrismMetrics.fontResource, com.sun.javafx.font.PrismMetrics.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getAscent() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.PrismMetrics.ascent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getDescent() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.PrismMetrics.descent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getLineGap() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.font.PrismMetrics.linegap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getLineHeight() {
        // Байткод инструкций: 10
        // Доступ к полям: com.sun.javafx.font.PrismMetrics.ascent, com.sun.javafx.font.PrismMetrics.descent, com.sun.javafx.font.PrismMetrics.linegap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private void checkStyleMetrics() {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.font.PrismFontFile.getStyleMetrics
        // Доступ к полям: com.sun.javafx.font.PrismMetrics.styleMetrics, com.sun.javafx.font.PrismMetrics.fontResource, com.sun.javafx.font.PrismMetrics.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getTypoAscent() {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.font.PrismMetrics.checkStyleMetrics
        // Доступ к полям: com.sun.javafx.font.PrismMetrics.styleMetrics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getTypoDescent() {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.font.PrismMetrics.checkStyleMetrics
        // Доступ к полям: com.sun.javafx.font.PrismMetrics.styleMetrics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getTypoLineGap() {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.font.PrismMetrics.checkStyleMetrics
        // Доступ к полям: com.sun.javafx.font.PrismMetrics.styleMetrics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getCapHeight() {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.font.PrismMetrics.checkStyleMetrics
        // Доступ к полям: com.sun.javafx.font.PrismMetrics.styleMetrics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getXHeight() {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.font.PrismMetrics.checkStyleMetrics
        // Доступ к полям: com.sun.javafx.font.PrismMetrics.styleMetrics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getStrikethroughOffset() {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.font.PrismMetrics.checkStyleMetrics
        // Доступ к полям: com.sun.javafx.font.PrismMetrics.styleMetrics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getStrikethroughThickness() {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.font.PrismMetrics.checkStyleMetrics
        // Доступ к полям: com.sun.javafx.font.PrismMetrics.styleMetrics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getUnderLineOffset() {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.font.PrismMetrics.checkStyleMetrics
        // Доступ к полям: com.sun.javafx.font.PrismMetrics.styleMetrics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getUnderLineThickness() {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.font.PrismMetrics.checkStyleMetrics
        // Доступ к полям: com.sun.javafx.font.PrismMetrics.styleMetrics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.javafx.font.PrismMetrics.getAscent, com.sun.javafx.font.PrismMetrics.getDescent, com.sun.javafx.font.PrismMetrics.getLineGap, com.sun.javafx.font.PrismMetrics.getLineHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
