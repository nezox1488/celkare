package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/BidiTransform.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class BidiTransform {

    // ========== ПОЛЯ ==========
    private com.ibm.icu.text.Bidi bidi;
    private java.lang.String text;
    private int reorderingOptions;
    private int shapingOptions;

    // ========== МЕТОДЫ ==========

    public BidiTransform() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String transform(java.lang.CharSequence arg0, byte arg1, com.ibm.icu.text.BidiTransform$Order arg2, byte arg3, com.ibm.icu.text.BidiTransform$Order arg4, com.ibm.icu.text.BidiTransform$Mirroring arg5, int arg6) {
        // Байткод инструкций: 73
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.lang.CharSequence.toString, com.ibm.icu.text.BidiTransform.resolveBaseDirection, com.ibm.icu.text.BidiTransform.findMatchingScheme, com.ibm.icu.text.Bidi.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.BidiTransform.text, com.ibm.icu.text.BidiTransform.bidi, com.ibm.icu.text.BidiTransform$Mirroring.ON, com.ibm.icu.text.BidiTransform.reorderingOptions, com.ibm.icu.text.BidiTransform.shapingOptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void resolveBaseDirection(byte[] arg0) {
        // Байткод инструкций: 62
        // Вызовы методов: com.ibm.icu.text.Bidi.IsDefaultLevel, com.ibm.icu.text.Bidi.getBaseDirection и другие...
        // Доступ к полям: com.ibm.icu.text.BidiTransform.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.ibm.icu.text.BidiTransform$ReorderingScheme findMatchingScheme(byte arg0, com.ibm.icu.text.BidiTransform$Order arg1, byte arg2, com.ibm.icu.text.BidiTransform$Order arg3) {
        // Байткод инструкций: 30
        // Вызовы методов: com.ibm.icu.text.BidiTransform$ReorderingScheme.values, com.ibm.icu.text.BidiTransform$ReorderingScheme.matches
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void resolve(byte arg0, int arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: com.ibm.icu.text.Bidi.setInverse, com.ibm.icu.text.Bidi.setReorderingMode, com.ibm.icu.text.Bidi.setPara
        // Доступ к полям: com.ibm.icu.text.BidiTransform.bidi, com.ibm.icu.text.BidiTransform.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void reorder() {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.text.Bidi.writeReordered
        // Доступ к полям: com.ibm.icu.text.BidiTransform.bidi, com.ibm.icu.text.BidiTransform.reorderingOptions, com.ibm.icu.text.BidiTransform.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void reverse() {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.text.Bidi.writeReverse
        // Доступ к полям: com.ibm.icu.text.BidiTransform.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void mirror() {
        // Байткод инструкций: 60
        // Вызовы методов: java.lang.StringBuffer.<init>, com.ibm.icu.text.Bidi.getLevels, com.ibm.icu.text.UTF16.charAt, com.ibm.icu.lang.UCharacter.getMirror, com.ibm.icu.text.UTF16.setCharAt и другие...
        // Доступ к полям: com.ibm.icu.text.BidiTransform.reorderingOptions, com.ibm.icu.text.BidiTransform.text, com.ibm.icu.text.BidiTransform.bidi
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void shapeArabic(int arg0, int arg1) {
        // Байткод инструкций: 29
        // Вызовы методов: com.ibm.icu.text.BidiTransform.shapeArabic
        // Доступ к полям: com.ibm.icu.text.BidiTransform.shapingOptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void shapeArabic(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: com.ibm.icu.text.ArabicShaping.<init>, com.ibm.icu.text.ArabicShaping.shape
        // Доступ к полям: com.ibm.icu.text.BidiTransform.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean IsLTR(byte arg0) {
        // Байткод инструкций: 10
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean IsRTL(byte arg0) {
        // Байткод инструкций: 11
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean IsLogical(com.ibm.icu.text.BidiTransform$Order arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.BidiTransform$Order.equals
        // Доступ к полям: com.ibm.icu.text.BidiTransform$Order.LOGICAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean IsVisual(com.ibm.icu.text.BidiTransform$Order arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.BidiTransform$Order.equals
        // Доступ к полям: com.ibm.icu.text.BidiTransform$Order.VISUAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$100(byte arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.BidiTransform.IsLTR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$200(com.ibm.icu.text.BidiTransform$Order arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.BidiTransform.IsLogical
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$300(com.ibm.icu.text.BidiTransform$Order arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.BidiTransform.IsVisual
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static void access$400(com.ibm.icu.text.BidiTransform arg0, int arg1, int arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.BidiTransform.shapeArabic
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$500(com.ibm.icu.text.BidiTransform arg0, byte arg1, int arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.BidiTransform.resolve
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$600(com.ibm.icu.text.BidiTransform arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.BidiTransform.reorder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean access$700(byte arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.BidiTransform.IsRTL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static void access$800(com.ibm.icu.text.BidiTransform arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.BidiTransform.reverse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$900(com.ibm.icu.text.BidiTransform arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.BidiTransform.mirror
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
