package com.google.common.reflect;

// Декомпилировано с демаппингом из: com/google/common/reflect/TypeVisitor.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class TypeVisitor {

    // ========== ПОЛЯ ==========
    private final java.util.Set visited;

    // ========== МЕТОДЫ ==========

    TypeVisitor() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, com.google.common.collect.Sets.newHashSet
        // Доступ к полям: com.google.common.reflect.TypeVisitor.visited
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void visit(java.lang.reflect.Type[] arg0) {
        // Байткод инструкций: 114
        // Строковые константы: "Unknown type: "
        // Вызовы методов: java.util.Set.add, com.google.common.reflect.TypeVisitor.visitTypeVariable, com.google.common.reflect.TypeVisitor.visitWildcardType, com.google.common.reflect.TypeVisitor.visitParameterizedType, com.google.common.reflect.TypeVisitor.visitClass и другие...
        // Доступ к полям: com.google.common.reflect.TypeVisitor.visited
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void visitClass(java.lang.Class arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void visitGenericArrayType(java.lang.reflect.GenericArrayType arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void visitParameterizedType(java.lang.reflect.ParameterizedType arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void visitTypeVariable(java.lang.reflect.TypeVariable arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void visitWildcardType(java.lang.reflect.WildcardType arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
