package com.google.common.reflect;

// Декомпилировано с демаппингом из: com/google/common/reflect/TypeToken$3.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class TypeToken$3 extends com.google.common.reflect.TypeVisitor {

    // ========== ПОЛЯ ==========
    final com.google.common.reflect.TypeToken this$0;

    // ========== МЕТОДЫ ==========

    TypeToken$3(com.google.common.reflect.TypeToken arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.reflect.TypeVisitor.<init>
        // Доступ к полям: com.google.common.reflect.TypeToken$3.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void visitTypeVariable(java.lang.reflect.TypeVariable arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "contains a type variable and i..."
        // Вызовы методов: java.lang.StringBuilder.<init>, com.google.common.reflect.TypeToken.access$400, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.google.common.reflect.TypeToken$3.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void visitWildcardType(java.lang.reflect.WildcardType arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.reflect.WildcardType.getLowerBounds, com.google.common.reflect.TypeToken$3.visit, java.lang.reflect.WildcardType.getUpperBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void visitParameterizedType(java.lang.reflect.ParameterizedType arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.reflect.ParameterizedType.getActualTypeArguments, com.google.common.reflect.TypeToken$3.visit, java.lang.reflect.ParameterizedType.getOwnerType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void visitGenericArrayType(java.lang.reflect.GenericArrayType arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.reflect.GenericArrayType.getGenericComponentType, com.google.common.reflect.TypeToken$3.visit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
