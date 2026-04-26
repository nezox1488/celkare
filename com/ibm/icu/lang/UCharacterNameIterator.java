package com.ibm.icu.lang;

// Декомпилировано с демаппингом из: com/ibm/icu/lang/UCharacterNameIterator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class UCharacterNameIterator implements com.ibm.icu.util.ValueIterator {

    // ========== ПОЛЯ ==========
    private com.ibm.icu.impl.UCharacterName m_name_;
    private int m_choice_;
    private int m_start_;
    private int m_limit_;
    private int m_current_;
    private int m_groupIndex_;
    private int m_algorithmIndex_;
    private static char[] GROUP_OFFSETS_;
    private static char[] GROUP_LENGTHS_;

    // ========== МЕТОДЫ ==========

    public boolean next(com.ibm.icu.util.ValueIterator$Element arg0) {
        // Байткод инструкций: 156
        // Вызовы методов: com.ibm.icu.impl.UCharacterName.getAlgorithmLength, com.ibm.icu.impl.UCharacterName.getAlgorithmEnd, com.ibm.icu.impl.UCharacterName.getAlgorithmStart, com.ibm.icu.lang.UCharacterNameIterator.iterateGroup, com.ibm.icu.impl.UCharacterName.getAlgorithmName и другие...
        // Доступ к полям: com.ibm.icu.lang.UCharacterNameIterator.m_current_, com.ibm.icu.lang.UCharacterNameIterator.m_limit_, com.ibm.icu.lang.UCharacterNameIterator.m_choice_, com.ibm.icu.lang.UCharacterNameIterator.m_name_, com.ibm.icu.lang.UCharacterNameIterator.m_algorithmIndex_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void reset() {
        // Байткод инструкций: 11
        // Доступ к полям: com.ibm.icu.lang.UCharacterNameIterator.m_start_, com.ibm.icu.lang.UCharacterNameIterator.m_current_, com.ibm.icu.lang.UCharacterNameIterator.m_groupIndex_, com.ibm.icu.lang.UCharacterNameIterator.m_algorithmIndex_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setRange(int arg0, int arg1) {
        // Байткод инструкций: 37
        // Строковые константы: "start or limit has to be valid..."
        // Числовые константы: 1114112, 1114112
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.lang.UCharacterNameIterator.m_start_, com.ibm.icu.lang.UCharacterNameIterator.m_limit_, com.ibm.icu.lang.UCharacterNameIterator.m_current_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected UCharacterNameIterator(com.ibm.icu.impl.UCharacterName arg0, int arg1) {
        // Байткод инструкций: 33
        // Строковые константы: "UCharacterName name argument c..."
        // Числовые константы: 1114112
        // Вызовы методов: java.lang.Object.<init>, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.lang.UCharacterNameIterator.m_groupIndex_, com.ibm.icu.lang.UCharacterNameIterator.m_algorithmIndex_, com.ibm.icu.lang.UCharacterNameIterator.m_name_, com.ibm.icu.lang.UCharacterNameIterator.m_choice_, com.ibm.icu.lang.UCharacterNameIterator.m_start_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean iterateSingleGroup(com.ibm.icu.util.ValueIterator$Element arg0, int arg1) {
        // Байткод инструкций: 113
        // Вызовы методов: com.ibm.icu.impl.UCharacterName.getGroupLengths, com.ibm.icu.impl.UCharacterName.getGroupOffset, com.ibm.icu.impl.UCharacterName.getGroupName, java.lang.String.length, com.ibm.icu.impl.UCharacterName.getExtendedName и другие...
        // Доступ к полям: com.ibm.icu.lang.UCharacterNameIterator.GROUP_OFFSETS_, com.ibm.icu.lang.UCharacterNameIterator.GROUP_LENGTHS_, com.ibm.icu.lang.UCharacterNameIterator.m_name_, com.ibm.icu.lang.UCharacterNameIterator.m_groupIndex_, com.ibm.icu.lang.UCharacterNameIterator.m_current_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean iterateGroup(com.ibm.icu.util.ValueIterator$Element arg0, int arg1) {
        // Байткод инструкций: 103
        // Вызовы методов: com.ibm.icu.impl.UCharacterName.getGroup, com.ibm.icu.impl.UCharacterName.getCodepointMSB, com.ibm.icu.impl.UCharacterName.getGroupMSB, com.ibm.icu.lang.UCharacterNameIterator.iterateSingleGroup, com.ibm.icu.impl.UCharacterName.getGroupLimit и другие...
        // Доступ к полям: com.ibm.icu.lang.UCharacterNameIterator.m_groupIndex_, com.ibm.icu.lang.UCharacterNameIterator.m_name_, com.ibm.icu.lang.UCharacterNameIterator.m_current_, com.ibm.icu.impl.UCharacterName.m_groupcount_, com.ibm.icu.lang.UCharacterNameIterator.m_choice_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean iterateExtended(com.ibm.icu.util.ValueIterator$Element arg0, int arg1) {
        // Байткод инструкций: 36
        // Вызовы методов: com.ibm.icu.impl.UCharacterName.getExtendedOr10Name, java.lang.String.length
        // Доступ к полям: com.ibm.icu.lang.UCharacterNameIterator.m_current_, com.ibm.icu.lang.UCharacterNameIterator.m_name_, com.ibm.icu.util.ValueIterator$Element.integer, com.ibm.icu.util.ValueIterator$Element.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
