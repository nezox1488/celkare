package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/SpoofChecker$Builder$ConfusabledataBuilder.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class SpoofChecker$Builder$ConfusabledataBuilder {

    // ========== ПОЛЯ ==========
    private java.util.Hashtable fTable;
    private com.ibm.icu.text.UnicodeSet fKeySet;
    private java.lang.StringBuffer fStringTable;
    private java.util.ArrayList fKeyVec;
    private java.util.ArrayList fValueVec;
    private com.ibm.icu.text.SpoofChecker$Builder$ConfusabledataBuilder$SPUStringPool stringPool;
    private java.util.regex.Pattern fParseLine;
    private java.util.regex.Pattern fParseHexNum;
    private int fLineNum;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    SpoofChecker$Builder$ConfusabledataBuilder() {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.Object.<init>, java.util.Hashtable.<init>, com.ibm.icu.text.UnicodeSet.<init>, java.util.ArrayList.<init>, com.ibm.icu.text.SpoofChecker$Builder$ConfusabledataBuilder$SPUStringPool.<init>
        // Доступ к полям: com.ibm.icu.text.SpoofChecker$Builder$ConfusabledataBuilder.fTable, com.ibm.icu.text.SpoofChecker$Builder$ConfusabledataBuilder.fKeySet, com.ibm.icu.text.SpoofChecker$Builder$ConfusabledataBuilder.fKeyVec, com.ibm.icu.text.SpoofChecker$Builder$ConfusabledataBuilder.fValueVec, com.ibm.icu.text.SpoofChecker$Builder$ConfusabledataBuilder.stringPool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void build(java.io.Reader arg0, com.ibm.icu.text.SpoofChecker$SpoofData arg1) throws java.text.ParseException, java.io.IOException {
        // Байткод инструкций: 434
        // Строковые константы: "(?m)^[ \t]*([0-9A-Fa-f]+)[ \t]...", "\s*([0-9A-F]+)", "Confusables, line " и еще 6
        // Числовые константы: 65279, 1114111, 1114111, 65535
        // Вызовы методов: java.lang.StringBuffer.<init>, java.io.LineNumberReader.<init>, java.io.LineNumberReader.readLine, java.lang.StringBuffer.append, java.util.regex.Pattern.compile и другие...
        // Доступ к полям: com.ibm.icu.text.SpoofChecker$Builder$ConfusabledataBuilder.fParseLine, com.ibm.icu.text.SpoofChecker$Builder$ConfusabledataBuilder.fParseHexNum, com.ibm.icu.text.SpoofChecker$Builder$ConfusabledataBuilder.fLineNum, com.ibm.icu.text.SpoofChecker$Builder$ConfusabledataBuilder.$assertionsDisabled, com.ibm.icu.text.SpoofChecker$Builder$ConfusabledataBuilder.stringPool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void buildConfusableData(java.io.Reader arg0, com.ibm.icu.text.SpoofChecker$SpoofData arg1) throws java.io.IOException, java.text.ParseException {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.text.SpoofChecker$Builder$ConfusabledataBuilder.<init>, com.ibm.icu.text.SpoofChecker$Builder$ConfusabledataBuilder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
