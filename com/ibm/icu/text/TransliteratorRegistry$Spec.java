package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/TransliteratorRegistry$Spec.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class TransliteratorRegistry$Spec {

    // ========== ПОЛЯ ==========
    private java.lang.String top;
    private java.lang.String spec;
    private java.lang.String nextSpec;
    private java.lang.String scriptName;
    private boolean isSpecLocale;
    private boolean isNextLocale;
    private com.ibm.icu.impl.ICUResourceBundle res;

    // ========== МЕТОДЫ ==========

    public TransliteratorRegistry$Spec(java.lang.String arg0) {
        // Байткод инструкций: 82
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b..."
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.lang.UScript.getCodeFromName, com.ibm.icu.lang.UScript.getCode, com.ibm.icu.lang.UScript.getName, java.lang.String.equalsIgnoreCase и другие...
        // Доступ к полям: com.ibm.icu.text.TransliteratorRegistry$Spec.top, com.ibm.icu.text.TransliteratorRegistry$Spec.spec, com.ibm.icu.text.TransliteratorRegistry$Spec.scriptName, com.ibm.icu.text.TransliteratorRegistry$Spec.isSpecLocale, com.ibm.icu.text.TransliteratorRegistry$Spec.res
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasFallback() {
        // Байткод инструкций: 9
        // Доступ к полям: com.ibm.icu.text.TransliteratorRegistry$Spec.nextSpec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void reset() {
        // Байткод инструкций: 24
        // Вызовы методов: com.ibm.icu.impl.Utility.sameObjects, com.ibm.icu.text.TransliteratorRegistry$Spec.setupNext
        // Доступ к полям: com.ibm.icu.text.TransliteratorRegistry$Spec.spec, com.ibm.icu.text.TransliteratorRegistry$Spec.top, com.ibm.icu.text.TransliteratorRegistry$Spec.res, com.ibm.icu.text.TransliteratorRegistry$Spec.isSpecLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setupNext() {
        // Байткод инструкций: 53
        // Вызовы методов: java.lang.String.lastIndexOf, java.lang.String.substring, com.ibm.icu.impl.Utility.sameObjects и другие...
        // Доступ к полям: com.ibm.icu.text.TransliteratorRegistry$Spec.isNextLocale, com.ibm.icu.text.TransliteratorRegistry$Spec.isSpecLocale, com.ibm.icu.text.TransliteratorRegistry$Spec.spec, com.ibm.icu.text.TransliteratorRegistry$Spec.nextSpec, com.ibm.icu.text.TransliteratorRegistry$Spec.scriptName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String next() {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.text.TransliteratorRegistry$Spec.setupNext
        // Доступ к полям: com.ibm.icu.text.TransliteratorRegistry$Spec.nextSpec, com.ibm.icu.text.TransliteratorRegistry$Spec.spec, com.ibm.icu.text.TransliteratorRegistry$Spec.isNextLocale, com.ibm.icu.text.TransliteratorRegistry$Spec.isSpecLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String get() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.TransliteratorRegistry$Spec.spec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isLocale() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.TransliteratorRegistry$Spec.isSpecLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.ResourceBundle getBundle() {
        // Байткод инструкций: 17
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundle.getULocale, com.ibm.icu.util.ULocale.toString, java.lang.String.equals
        // Доступ к полям: com.ibm.icu.text.TransliteratorRegistry$Spec.res, com.ibm.icu.text.TransliteratorRegistry$Spec.spec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getTop() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.TransliteratorRegistry$Spec.top
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
