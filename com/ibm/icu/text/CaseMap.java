package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/CaseMap.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class CaseMap {

    // ========== ПОЛЯ ==========
    protected int internalOptions;

    // ========== МЕТОДЫ ==========

    private CaseMap(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.text.CaseMap.internalOptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int getCaseLocale(java.util.Locale arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Locale.getDefault, com.ibm.icu.impl.UCaseProps.getCaseLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static com.ibm.icu.text.CaseMap$Lower toLower() {
        // Байткод инструкций: 2
        // Вызовы методов: com.ibm.icu.text.CaseMap$Lower.access$000
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.CaseMap$Upper toUpper() {
        // Байткод инструкций: 2
        // Вызовы методов: com.ibm.icu.text.CaseMap$Upper.access$100
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.CaseMap$Title toTitle() {
        // Байткод инструкций: 2
        // Вызовы методов: com.ibm.icu.text.CaseMap$Title.access$200
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.CaseMap$Fold fold() {
        // Байткод инструкций: 2
        // Вызовы методов: com.ibm.icu.text.CaseMap$Fold.access$300
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.ibm.icu.text.CaseMap omitUnchangedText();

    CaseMap(int arg0, com.ibm.icu.text.CaseMap$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.CaseMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static int access$500(java.util.Locale arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.CaseMap.getCaseLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
