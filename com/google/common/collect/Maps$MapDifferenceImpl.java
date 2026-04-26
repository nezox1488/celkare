package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Maps$MapDifferenceImpl.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Maps$MapDifferenceImpl implements com.google.common.collect.MapDifference {

    // ========== ПОЛЯ ==========
    final java.util.Map onlyOnLeft;
    final java.util.Map onlyOnRight;
    final java.util.Map onBoth;
    final java.util.Map differences;

    // ========== МЕТОДЫ ==========

    Maps$MapDifferenceImpl(java.util.Map arg0, java.util.Map arg1, java.util.Map arg2, java.util.Map arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Object.<init>, com.google.common.collect.Maps.access$100
        // Доступ к полям: com.google.common.collect.Maps$MapDifferenceImpl.onlyOnLeft, com.google.common.collect.Maps$MapDifferenceImpl.onlyOnRight, com.google.common.collect.Maps$MapDifferenceImpl.onBoth, com.google.common.collect.Maps$MapDifferenceImpl.differences
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean areEqual() {
        // Байткод инструкций: 18
        // Вызовы методов: java.util.Map.isEmpty
        // Доступ к полям: com.google.common.collect.Maps$MapDifferenceImpl.onlyOnLeft, com.google.common.collect.Maps$MapDifferenceImpl.onlyOnRight, com.google.common.collect.Maps$MapDifferenceImpl.differences
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Map entriesOnlyOnLeft() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.Maps$MapDifferenceImpl.onlyOnLeft
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map entriesOnlyOnRight() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.Maps$MapDifferenceImpl.onlyOnRight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map entriesInCommon() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.Maps$MapDifferenceImpl.onBoth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map entriesDiffering() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.Maps$MapDifferenceImpl.differences
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: com.google.common.collect.Maps$MapDifferenceImpl.entriesOnlyOnLeft, com.google.common.collect.MapDifference.entriesOnlyOnLeft, java.util.Map.equals, com.google.common.collect.Maps$MapDifferenceImpl.entriesOnlyOnRight, com.google.common.collect.MapDifference.entriesOnlyOnRight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 24
        // Вызовы методов: com.google.common.collect.Maps$MapDifferenceImpl.entriesOnlyOnLeft, com.google.common.collect.Maps$MapDifferenceImpl.entriesOnlyOnRight, com.google.common.collect.Maps$MapDifferenceImpl.entriesInCommon, com.google.common.collect.Maps$MapDifferenceImpl.entriesDiffering, com.google.common.base.Objects.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 50
        // Строковые константы: "equal", "not equal", ": only on left=" и еще 2
        // Вызовы методов: com.google.common.collect.Maps$MapDifferenceImpl.areEqual, java.lang.StringBuilder.<init>, java.util.Map.isEmpty, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.collect.Maps$MapDifferenceImpl.onlyOnLeft, com.google.common.collect.Maps$MapDifferenceImpl.onlyOnRight, com.google.common.collect.Maps$MapDifferenceImpl.differences
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
