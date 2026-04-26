package com.ibm.icu.math;

// Декомпилировано с демаппингом из: com/ibm/icu/math/MathContext.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class MathContext implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    public static final int PLAIN = 0;
    public static final int SCIENTIFIC = 1;
    public static final int ENGINEERING = 2;
    public static final int ROUND_CEILING = 2;
    public static final int ROUND_DOWN = 1;
    public static final int ROUND_FLOOR = 3;
    public static final int ROUND_HALF_DOWN = 5;
    public static final int ROUND_HALF_EVEN = 6;
    public static final int ROUND_HALF_UP = 4;
    public static final int ROUND_UNNECESSARY = 7;
    public static final int ROUND_UP = 0;
    int digits;
    int form;
    boolean lostDigits;
    int roundingMode;
    private static final int DEFAULT_FORM = 1;
    private static final int DEFAULT_DIGITS = 9;
    private static final boolean DEFAULT_LOSTDIGITS = 0;
    private static final int DEFAULT_ROUNDINGMODE = 4;
    private static final int MIN_DIGITS = 0;
    private static final int MAX_DIGITS = 999999999;
    private static final int[] ROUNDS;
    private static final java.lang.String[] ROUNDWORDS;
    private static final long serialVersionUID = 7163376998892515376;
    public static final com.ibm.icu.math.MathContext DEFAULT;

    // ========== МЕТОДЫ ==========

    public MathContext(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.math.MathContext.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public MathContext(int arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.math.MathContext.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public MathContext(int arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.math.MathContext.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public MathContext(int arg0, int arg1, boolean arg2, int arg3) {
        // Байткод инструкций: 92
        // Строковые константы: "Digits too small: ", "Digits too large: ", "Bad form value: " и еще 1
        // Числовые константы: 999999999
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: com.ibm.icu.math.MathContext.digits, com.ibm.icu.math.MathContext.form, com.ibm.icu.math.MathContext.lostDigits, com.ibm.icu.math.MathContext.roundingMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getDigits() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.math.MathContext.digits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getForm() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.math.MathContext.form
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean getLostDigits() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.math.MathContext.lostDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getRoundingMode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.math.MathContext.roundingMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 78
        // Строковые константы: "SCIENTIFIC", "ENGINEERING", "PLAIN" и еще 6
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.ibm.icu.math.MathContext.form, com.ibm.icu.math.MathContext.ROUNDS, com.ibm.icu.math.MathContext.roundingMode, com.ibm.icu.math.MathContext.ROUNDWORDS, com.ibm.icu.math.MathContext.digits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isValidRound(int arg0) {
        // Байткод инструкций: 24
        // Доступ к полям: com.ibm.icu.math.MathContext.ROUNDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
