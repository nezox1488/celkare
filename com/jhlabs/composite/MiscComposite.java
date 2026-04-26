package com.jhlabs.composite;

// Декомпилировано с демаппингом из: com/jhlabs/composite/MiscComposite.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class MiscComposite implements java.awt.Composite {

    // ========== ПОЛЯ ==========
    public static final int BLEND = 0;
    public static final int ADD = 1;
    public static final int SUBTRACT = 2;
    public static final int DIFFERENCE = 3;
    public static final int MULTIPLY = 4;
    public static final int DARKEN = 5;
    public static final int BURN = 6;
    public static final int COLOR_BURN = 7;
    public static final int SCREEN = 8;
    public static final int LIGHTEN = 9;
    public static final int DODGE = 10;
    public static final int COLOR_DODGE = 11;
    public static final int HUE = 12;
    public static final int SATURATION = 13;
    public static final int VALUE = 14;
    public static final int COLOR = 15;
    public static final int OVERLAY = 16;
    public static final int SOFT_LIGHT = 17;
    public static final int HARD_LIGHT = 18;
    public static final int PIN_LIGHT = 19;
    public static final int EXCLUSION = 20;
    public static final int NEGATION = 21;
    public static final int AVERAGE = 22;
    public static final int STENCIL = 23;
    public static final int SILHOUETTE = 24;
    private static final int MIN_RULE = 0;
    private static final int MAX_RULE = 24;
    public static java.lang.String[] RULE_NAMES;
    protected float extraAlpha;
    protected int rule;

    // ========== МЕТОДЫ ==========

    private MiscComposite(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.jhlabs.composite.MiscComposite.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private MiscComposite(int arg0, float arg1) {
        // Байткод инструкций: 36
        // Строковые константы: "alpha value out of range", "unknown composite rule"
        // Вызовы методов: java.lang.Object.<init>, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.jhlabs.composite.MiscComposite.rule, com.jhlabs.composite.MiscComposite.extraAlpha
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.awt.Composite getInstance(int arg0, float arg1) {
        // Байткод инструкций: 156
        // Вызовы методов: java.awt.AlphaComposite.getInstance, com.jhlabs.composite.AddComposite.<init>, com.jhlabs.composite.SubtractComposite.<init>, com.jhlabs.composite.DifferenceComposite.<init>, com.jhlabs.composite.MultiplyComposite.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.awt.CompositeContext createContext(java.awt.image.ColorModel arg0, java.awt.image.ColorModel arg1, java.awt.RenderingHints arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: com.jhlabs.composite.MiscCompositeContext.<init>
        // Доступ к полям: com.jhlabs.composite.MiscComposite.rule, com.jhlabs.composite.MiscComposite.extraAlpha
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float getAlpha() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.composite.MiscComposite.extraAlpha
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public int getRule() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.composite.MiscComposite.rule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int hashCode() {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Float.floatToIntBits
        // Доступ к полям: com.jhlabs.composite.MiscComposite.extraAlpha, com.jhlabs.composite.MiscComposite.rule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 28
        // Доступ к полям: com.jhlabs.composite.MiscComposite.rule, com.jhlabs.composite.MiscComposite.extraAlpha
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
