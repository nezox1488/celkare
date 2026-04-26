package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/CharacterPropertiesImpl.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class CharacterPropertiesImpl {

    // ========== ПОЛЯ ==========
    private static final int NUM_INCLUSIONS = 40;
    private static final com.ibm.icu.text.UnicodeSet[] inclusions;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public CharacterPropertiesImpl() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static synchronized void clear() {
        // Байткод инструкций: 15
        // Доступ к полям: com.ibm.icu.impl.CharacterPropertiesImpl.inclusions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.ibm.icu.text.UnicodeSet getInclusionsForSource(int arg0) {
        // Байткод инструкций: 105
        // Строковые константы: "getInclusions(unknown src ", ")"
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.<init>, com.ibm.icu.impl.UCharacterProperty.addPropertyStarts, com.ibm.icu.impl.UCharacterProperty.upropsvec_addPropertyStarts, com.ibm.icu.impl.Norm2AllModes.getNFCInstance, com.ibm.icu.impl.Normalizer2Impl.addPropertyStarts и другие...
        // Доступ к полям: com.ibm.icu.impl.CharacterPropertiesImpl.inclusions, com.ibm.icu.impl.UCharacterProperty.INSTANCE, com.ibm.icu.impl.Norm2AllModes.impl, com.ibm.icu.impl.UCaseProps.INSTANCE, com.ibm.icu.impl.UBiDiProps.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.ibm.icu.text.UnicodeSet getIntPropInclusions(int arg0) {
        // Байткод инструкций: 92
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.UCharacterProperty.getSource, com.ibm.icu.impl.CharacterPropertiesImpl.getInclusionsForSource, com.ibm.icu.text.UnicodeSet.<init>, com.ibm.icu.text.UnicodeSet.getRangeCount и другие...
        // Доступ к полям: com.ibm.icu.impl.CharacterPropertiesImpl.$assertionsDisabled, com.ibm.icu.impl.CharacterPropertiesImpl.inclusions, com.ibm.icu.impl.UCharacterProperty.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static synchronized com.ibm.icu.text.UnicodeSet getInclusionsForProperty(int arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.ibm.icu.impl.CharacterPropertiesImpl.getIntPropInclusions, com.ibm.icu.impl.UCharacterProperty.getSource, com.ibm.icu.impl.CharacterPropertiesImpl.getInclusionsForSource
        // Доступ к полям: com.ibm.icu.impl.UCharacterProperty.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
