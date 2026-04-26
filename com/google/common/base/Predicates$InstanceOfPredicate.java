package com.google.common.base;

// Декомпилировано с демаппингом из: com/google/common/base/Predicates$InstanceOfPredicate.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Predicates$InstanceOfPredicate implements com.google.common.base.Predicate, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private final java.lang.Class clazz;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    private Predicates$InstanceOfPredicate(java.lang.Class arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.base.Predicates$InstanceOfPredicate.clazz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean apply(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Class.isInstance
        // Доступ к полям: com.google.common.base.Predicates$InstanceOfPredicate.clazz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Object.hashCode
        // Доступ к полям: com.google.common.base.Predicates$InstanceOfPredicate.clazz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 20
        // Доступ к полям: com.google.common.base.Predicates$InstanceOfPredicate.clazz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 13
        // Строковые константы: "Predicates.instanceOf(", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Class.getName, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.base.Predicates$InstanceOfPredicate.clazz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    Predicates$InstanceOfPredicate(java.lang.Class arg0, com.google.common.base.Predicates$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.base.Predicates$InstanceOfPredicate.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
