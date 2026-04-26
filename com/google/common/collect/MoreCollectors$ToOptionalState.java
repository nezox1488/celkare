package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/MoreCollectors$ToOptionalState.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class MoreCollectors$ToOptionalState {

    // ========== ПОЛЯ ==========
    static final int MAX_EXTRAS = 4;
    java.lang.Object element;
    java.util.List extras;

    // ========== МЕТОДЫ ==========

    MoreCollectors$ToOptionalState() {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.common.collect.MoreCollectors$ToOptionalState.element, com.google.common.collect.MoreCollectors$ToOptionalState.extras
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.lang.IllegalArgumentException multiples(boolean arg0) {
        // Байткод инструкций: 45
        // Строковые константы: "expected one element but was: ...", ", ", ", ..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: com.google.common.collect.MoreCollectors$ToOptionalState.element, com.google.common.collect.MoreCollectors$ToOptionalState.extras
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void add(java.lang.Object arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.ArrayList.<init>, java.util.List.add, java.util.List.size, com.google.common.collect.MoreCollectors$ToOptionalState.multiples
        // Доступ к полям: com.google.common.collect.MoreCollectors$ToOptionalState.element, com.google.common.collect.MoreCollectors$ToOptionalState.extras
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.google.common.collect.MoreCollectors$ToOptionalState combine(com.google.common.collect.MoreCollectors$ToOptionalState arg0) {
        // Байткод инструкций: 57
        // Вызовы методов: java.util.ArrayList.<init>, java.util.List.add, java.util.List.addAll, java.util.List.size, java.util.List.subList и другие...
        // Доступ к полям: com.google.common.collect.MoreCollectors$ToOptionalState.element, com.google.common.collect.MoreCollectors$ToOptionalState.extras
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Optional getOptional() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.Optional.ofNullable, com.google.common.collect.MoreCollectors$ToOptionalState.multiples
        // Доступ к полям: com.google.common.collect.MoreCollectors$ToOptionalState.extras, com.google.common.collect.MoreCollectors$ToOptionalState.element
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object getElement() {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.NoSuchElementException.<init>, com.google.common.collect.MoreCollectors$ToOptionalState.multiples
        // Доступ к полям: com.google.common.collect.MoreCollectors$ToOptionalState.element, com.google.common.collect.MoreCollectors$ToOptionalState.extras
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
