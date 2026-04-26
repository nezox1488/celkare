package com.ibm.icu.impl.number;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/number/AdoptingModifierStore.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class AdoptingModifierStore implements com.ibm.icu.impl.number.ModifierStore {

    // ========== ПОЛЯ ==========
    private final com.ibm.icu.impl.number.Modifier positive;
    private final com.ibm.icu.impl.number.Modifier zero;
    private final com.ibm.icu.impl.number.Modifier negative;
    final com.ibm.icu.impl.number.Modifier[] mods;
    boolean frozen;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public AdoptingModifierStore(com.ibm.icu.impl.number.Modifier arg0, com.ibm.icu.impl.number.Modifier arg1, com.ibm.icu.impl.number.Modifier arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.number.AdoptingModifierStore.positive, com.ibm.icu.impl.number.AdoptingModifierStore.zero, com.ibm.icu.impl.number.AdoptingModifierStore.negative, com.ibm.icu.impl.number.AdoptingModifierStore.mods, com.ibm.icu.impl.number.AdoptingModifierStore.frozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public AdoptingModifierStore() {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.number.AdoptingModifierStore.positive, com.ibm.icu.impl.number.AdoptingModifierStore.zero, com.ibm.icu.impl.number.AdoptingModifierStore.negative, com.ibm.icu.impl.StandardPlural.COUNT, com.ibm.icu.impl.number.AdoptingModifierStore.mods
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setModifier(int arg0, com.ibm.icu.impl.StandardPlural arg1, com.ibm.icu.impl.number.Modifier arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.number.AdoptingModifierStore.getModIndex
        // Доступ к полям: com.ibm.icu.impl.number.AdoptingModifierStore.$assertionsDisabled, com.ibm.icu.impl.number.AdoptingModifierStore.frozen, com.ibm.icu.impl.number.AdoptingModifierStore.mods
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void freeze() {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.impl.number.AdoptingModifierStore.frozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.impl.number.Modifier getModifierWithoutPlural(int arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.impl.number.AdoptingModifierStore.$assertionsDisabled, com.ibm.icu.impl.number.AdoptingModifierStore.frozen, com.ibm.icu.impl.number.AdoptingModifierStore.mods, com.ibm.icu.impl.number.AdoptingModifierStore.zero, com.ibm.icu.impl.number.AdoptingModifierStore.negative
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.impl.number.Modifier getModifier(int arg0, com.ibm.icu.impl.StandardPlural arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.number.AdoptingModifierStore.getModIndex
        // Доступ к полям: com.ibm.icu.impl.number.AdoptingModifierStore.$assertionsDisabled, com.ibm.icu.impl.number.AdoptingModifierStore.frozen, com.ibm.icu.impl.number.AdoptingModifierStore.positive, com.ibm.icu.impl.number.AdoptingModifierStore.mods
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int getModIndex(int arg0, com.ibm.icu.impl.StandardPlural arg1) {
        // Байткод инструкций: 32
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.impl.StandardPlural.ordinal
        // Доступ к полям: com.ibm.icu.impl.number.AdoptingModifierStore.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
