package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/FunctionReplacer.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class FunctionReplacer implements com.ibm.icu.text.UnicodeReplacer {

    // ========== ПОЛЯ ==========
    private com.ibm.icu.text.Transliterator translit;
    private com.ibm.icu.text.UnicodeReplacer replacer;

    // ========== МЕТОДЫ ==========

    public FunctionReplacer(com.ibm.icu.text.Transliterator arg0, com.ibm.icu.text.UnicodeReplacer arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.text.FunctionReplacer.translit, com.ibm.icu.text.FunctionReplacer.replacer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int replace(com.ibm.icu.text.Replaceable arg0, int arg1, int arg2, int[] arg3) {
        // Байткод инструкций: 23
        // Вызовы методов: com.ibm.icu.text.UnicodeReplacer.replace, com.ibm.icu.text.Transliterator.transliterate
        // Доступ к полям: com.ibm.icu.text.FunctionReplacer.replacer, com.ibm.icu.text.FunctionReplacer.translit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toReplacerPattern(boolean arg0) {
        // Байткод инструкций: 29
        // Строковые константы: "&", "( ", " )"
        // Вызовы методов: java.lang.StringBuilder.<init>, com.ibm.icu.text.Transliterator.getID, java.lang.StringBuilder.append, com.ibm.icu.text.UnicodeReplacer.toReplacerPattern, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.text.FunctionReplacer.translit, com.ibm.icu.text.FunctionReplacer.replacer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void addReplacementSetTo(com.ibm.icu.text.UnicodeSet arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.text.Transliterator.getTargetSet, com.ibm.icu.text.UnicodeSet.addAll
        // Доступ к полям: com.ibm.icu.text.FunctionReplacer.translit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
