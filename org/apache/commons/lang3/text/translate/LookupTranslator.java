package org.apache.commons.lang3.text.translate;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/text/translate/LookupTranslator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class LookupTranslator extends org.apache.commons.lang3.text.translate.CharSequenceTranslator {

    // ========== ПОЛЯ ==========
    private final java.util.HashMap lookupMap;
    private final java.util.HashSet prefixSet;
    private final int shortest;
    private final int longest;

    // ========== МЕТОДЫ ==========

    public LookupTranslator(java.lang.CharSequence[][] arg0) {
        // Байткод инструкций: 82
        // Числовые константы: 2147483647
        // Вызовы методов: org.apache.commons.lang3.text.translate.CharSequenceTranslator.<init>, java.util.HashMap.<init>, java.util.HashSet.<init>, java.lang.CharSequence.toString, java.util.HashMap.put и другие...
        // Доступ к полям: org.apache.commons.lang3.text.translate.LookupTranslator.lookupMap, org.apache.commons.lang3.text.translate.LookupTranslator.prefixSet, org.apache.commons.lang3.text.translate.LookupTranslator.shortest, org.apache.commons.lang3.text.translate.LookupTranslator.longest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int translate(java.lang.CharSequence arg0, int arg1, java.io.Writer arg2) throws java.io.IOException {
        // Байткод инструкций: 58
        // Вызовы методов: java.lang.CharSequence.charAt, java.lang.Character.valueOf, java.util.HashSet.contains, java.lang.CharSequence.length, java.lang.CharSequence.subSequence и другие...
        // Доступ к полям: org.apache.commons.lang3.text.translate.LookupTranslator.prefixSet, org.apache.commons.lang3.text.translate.LookupTranslator.longest, org.apache.commons.lang3.text.translate.LookupTranslator.shortest, org.apache.commons.lang3.text.translate.LookupTranslator.lookupMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
