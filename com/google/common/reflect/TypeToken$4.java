package com.google.common.reflect;

// Декомпилировано с демаппингом из: com/google/common/reflect/TypeToken$4.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class TypeToken$4 extends com.google.common.reflect.TypeVisitor {

    // ========== ПОЛЯ ==========
    final com.google.common.collect.ImmutableSet$Builder val$builder;
    final com.google.common.reflect.TypeToken this$0;

    // ========== МЕТОДЫ ==========

    TypeToken$4(com.google.common.reflect.TypeToken arg0, com.google.common.collect.ImmutableSet$Builder arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.reflect.TypeVisitor.<init>
        // Доступ к полям: com.google.common.reflect.TypeToken$4.this$0, com.google.common.reflect.TypeToken$4.val$builder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void visitTypeVariable(java.lang.reflect.TypeVariable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.reflect.TypeVariable.getBounds, com.google.common.reflect.TypeToken$4.visit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void visitWildcardType(java.lang.reflect.WildcardType arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.reflect.WildcardType.getUpperBounds, com.google.common.reflect.TypeToken$4.visit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void visitParameterizedType(java.lang.reflect.ParameterizedType arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.reflect.ParameterizedType.getRawType, com.google.common.collect.ImmutableSet$Builder.add
        // Доступ к полям: com.google.common.reflect.TypeToken$4.val$builder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void visitClass(java.lang.Class arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ImmutableSet$Builder.add
        // Доступ к полям: com.google.common.reflect.TypeToken$4.val$builder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void visitGenericArrayType(java.lang.reflect.GenericArrayType arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.reflect.GenericArrayType.getGenericComponentType, com.google.common.reflect.TypeToken.of, com.google.common.reflect.TypeToken.getRawType, com.google.common.reflect.Types.getArrayClass, com.google.common.collect.ImmutableSet$Builder.add
        // Доступ к полям: com.google.common.reflect.TypeToken$4.val$builder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
