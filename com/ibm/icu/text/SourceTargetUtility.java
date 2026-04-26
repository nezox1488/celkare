package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/SourceTargetUtility.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class SourceTargetUtility {

    // ========== ПОЛЯ ==========
    final com.ibm.icu.text.Transform transform;
    final com.ibm.icu.text.UnicodeSet sourceCache;
    final java.util.Set sourceStrings;
    static final com.ibm.icu.text.UnicodeSet NON_STARTERS;
    static com.ibm.icu.text.Normalizer2 NFC;

    // ========== МЕТОДЫ ==========

    public SourceTargetUtility(com.ibm.icu.text.Transform arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.SourceTargetUtility.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SourceTargetUtility(com.ibm.icu.text.Transform arg0, com.ibm.icu.text.Normalizer2 arg1) {
        // Байткод инструкций: 102
        // Строковые константы: "[:^ccc=0:]"
        // Числовые константы: 1114111
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.text.UnicodeSet.<init>, java.util.HashSet.<init>, com.ibm.icu.text.UTF16.valueOf, com.ibm.icu.text.Transform.transform и другие...
        // Доступ к полям: com.ibm.icu.text.SourceTargetUtility.transform, com.ibm.icu.text.SourceTargetUtility.sourceCache, com.ibm.icu.text.SourceTargetUtility.sourceStrings, com.ibm.icu.text.SourceTargetUtility.NFC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addSourceTargetSet(com.ibm.icu.text.Transliterator arg0, com.ibm.icu.text.UnicodeSet arg1, com.ibm.icu.text.UnicodeSet arg2, com.ibm.icu.text.UnicodeSet arg3) {
        // Байткод инструкций: 75
        // Вызовы методов: com.ibm.icu.text.Transliterator.getFilterAsUnicodeSet, com.ibm.icu.text.UnicodeSet.<init>, com.ibm.icu.text.UnicodeSet.retainAll, com.ibm.icu.text.UnicodeSet.addAll, com.ibm.icu.text.UnicodeSet.iterator и другие...
        // Доступ к полям: com.ibm.icu.text.SourceTargetUtility.sourceCache, com.ibm.icu.text.SourceTargetUtility.transform, com.ibm.icu.text.SourceTargetUtility.sourceStrings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
