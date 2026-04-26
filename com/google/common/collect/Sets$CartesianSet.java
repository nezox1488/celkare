package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Sets$CartesianSet.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Sets$CartesianSet extends com.google.common.collect.ForwardingCollection implements java.util.Set {

    // ========== ПОЛЯ ==========
    private final transient com.google.common.collect.ImmutableList axes;
    private final transient com.google.common.collect.CartesianList delegate;

    // ========== МЕТОДЫ ==========

    static java.util.Set create(java.util.List arg0) {
        // Байткод инструкций: 49
        // Вызовы методов: java.util.List.size, com.google.common.collect.ImmutableList$Builder.<init>, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private Sets$CartesianSet(com.google.common.collect.ImmutableList arg0, com.google.common.collect.CartesianList arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.ForwardingCollection.<init>
        // Доступ к полям: com.google.common.collect.Sets$CartesianSet.axes, com.google.common.collect.Sets$CartesianSet.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.util.Collection delegate() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.Sets$CartesianSet.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.collect.ImmutableList.equals, java.lang.Object.equals
        // Доступ к полям: com.google.common.collect.Sets$CartesianSet.axes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 71
        // Вызовы методов: com.google.common.collect.Sets$CartesianSet.size, com.google.common.collect.ImmutableList.size, com.google.common.collect.ImmutableList.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: com.google.common.collect.Sets$CartesianSet.axes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected java.lang.Object delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Sets$CartesianSet.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
