package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/RuleBasedCollator$CollationKeyByteSink.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class RuleBasedCollator$CollationKeyByteSink extends com.ibm.icu.impl.coll.CollationKeys$SortKeyByteSink {

    // ========== ПОЛЯ ==========
    private com.ibm.icu.text.RawCollationKey key_;

    // ========== МЕТОДЫ ==========

    RuleBasedCollator$CollationKeyByteSink(com.ibm.icu.text.RawCollationKey arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.coll.CollationKeys$SortKeyByteSink.<init>
        // Доступ к полям: com.ibm.icu.text.RawCollationKey.bytes, com.ibm.icu.text.RuleBasedCollator$CollationKeyByteSink.key_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void AppendBeyondCapacity(byte[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.text.RuleBasedCollator$CollationKeyByteSink.Resize, java.lang.System.arraycopy
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator$CollationKeyByteSink.buffer_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean Resize(int arg0, int arg1) {
        // Байткод инструкций: 43
        // Вызовы методов: java.lang.System.arraycopy
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator$CollationKeyByteSink.buffer_, com.ibm.icu.text.RuleBasedCollator$CollationKeyByteSink.key_, com.ibm.icu.text.RawCollationKey.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static com.ibm.icu.text.RawCollationKey access$100(com.ibm.icu.text.RuleBasedCollator$CollationKeyByteSink arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.RuleBasedCollator$CollationKeyByteSink.key_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
