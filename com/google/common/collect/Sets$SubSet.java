package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Sets$SubSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Sets$SubSet extends java.util.AbstractSet {

    // ========== ПОЛЯ ==========
    private final com.google.common.collect.ImmutableMap inputSet;
    private final int mask;

    // ========== МЕТОДЫ ==========

    Sets$SubSet(com.google.common.collect.ImmutableMap arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.AbstractSet.<init>
        // Доступ к полям: com.google.common.collect.Sets$SubSet.inputSet, com.google.common.collect.Sets$SubSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.Sets$SubSet$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Integer.bitCount
        // Доступ к полям: com.google.common.collect.Sets$SubSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.google.common.collect.ImmutableMap.get, java.lang.Integer.intValue
        // Доступ к полям: com.google.common.collect.Sets$SubSet.inputSet, com.google.common.collect.Sets$SubSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static com.google.common.collect.ImmutableMap access$100(com.google.common.collect.Sets$SubSet arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.Sets$SubSet.inputSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$200(com.google.common.collect.Sets$SubSet arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.Sets$SubSet.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
