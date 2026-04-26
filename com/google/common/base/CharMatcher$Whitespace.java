package com.google.common.base;

// Декомпилировано с демаппингом из: com/google/common/base/CharMatcher$Whitespace.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class CharMatcher$Whitespace extends com.google.common.base.CharMatcher$NamedFastMatcher {

    // ========== ПОЛЯ ==========
    static final java.lang.String TABLE = "??????????????	 ??? ??????
??";
    static final int MULTIPLIER = 1682554634;
    static final int SHIFT;
    static final com.google.common.base.CharMatcher$Whitespace INSTANCE;

    // ========== МЕТОДЫ ==========

    CharMatcher$Whitespace() {
        // Байткод инструкций: 4
        // Строковые константы: "CharMatcher.whitespace()"
        // Вызовы методов: com.google.common.base.CharMatcher$NamedFastMatcher.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean matches(char arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "??????????????	 ??? ??????\n..."
        // Числовые константы: 1682554634
        // Вызовы методов: java.lang.String.charAt
        // Доступ к полям: com.google.common.base.CharMatcher$Whitespace.SHIFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void setBits(java.util.BitSet arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "??????????????	 ??? ??????\n...", "??????????????	 ??? ??????\n..."
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, java.util.BitSet.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
