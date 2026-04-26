package com.google.common.reflect;

// Декомпилировано с демаппингом из: com/google/common/reflect/Types.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Types {

    // ========== ПОЛЯ ==========
    private static final com.google.common.base.Function TYPE_NAME;
    private static final com.google.common.base.Joiner COMMA_JOINER;

    // ========== МЕТОДЫ ==========

    static java.lang.reflect.Type newArrayType(java.lang.reflect.Type arg0) {
        // Байткод инструкций: 56
        // Строковые константы: "Wildcard cannot have more than...", "Wildcard should have only one ..."
        // Вызовы методов: java.lang.reflect.WildcardType.getLowerBounds, com.google.common.base.Preconditions.checkArgument, com.google.common.reflect.Types.newArrayType, com.google.common.reflect.Types.supertypeOf, java.lang.reflect.WildcardType.getUpperBounds и другие...
        // Доступ к полям: com.google.common.reflect.Types$JavaVersion.CURRENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.reflect.ParameterizedType newParameterizedTypeWithOwner(java.lang.reflect.Type arg0, java.lang.Class arg1, java.lang.reflect.Type[] arg2) {
        // Байткод инструкций: 28
        // Строковые константы: "Owner type for unenclosed %s"
        // Вызовы методов: com.google.common.reflect.Types.newParameterizedType, com.google.common.base.Preconditions.checkNotNull, java.lang.Class.getEnclosingClass, com.google.common.base.Preconditions.checkArgument, com.google.common.reflect.Types$ParameterizedTypeImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.reflect.ParameterizedType newParameterizedType(java.lang.Class arg0, java.lang.reflect.Type[] arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.reflect.Types$ClassOwnership.getOwnerType, com.google.common.reflect.Types$ParameterizedTypeImpl.<init>
        // Доступ к полям: com.google.common.reflect.Types$ClassOwnership.JVM_BEHAVIOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.reflect.TypeVariable newArtificialTypeVariable(java.lang.reflect.GenericDeclaration arg0, java.lang.String arg1, java.lang.reflect.Type[] arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.reflect.Types.newTypeVariableImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.reflect.WildcardType subtypeOf(java.lang.reflect.Type arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.reflect.Types$WildcardTypeImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.reflect.WildcardType supertypeOf(java.lang.reflect.Type arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.reflect.Types$WildcardTypeImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String toString(java.lang.reflect.Type arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Class.getName, java.lang.Object.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.reflect.Type getComponentType(java.lang.reflect.Type arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.concurrent.atomic.AtomicReference.<init>, com.google.common.reflect.Types$2.<init>, com.google.common.reflect.Types$2.visit, java.util.concurrent.atomic.AtomicReference.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.reflect.Type subtypeOfComponentType(java.lang.reflect.Type[] arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: com.google.common.reflect.Types.getComponentType, java.lang.Class.isPrimitive, com.google.common.reflect.Types.subtypeOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.reflect.TypeVariable newTypeVariableImpl(java.lang.reflect.GenericDeclaration arg0, java.lang.String arg1, java.lang.reflect.Type[] arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.common.reflect.Types$TypeVariableImpl.<init>, com.google.common.reflect.Types$TypeVariableInvocationHandler.<init>, com.google.common.reflect.Reflection.newProxy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.reflect.Type[] toArray(java.util.Collection arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Collection.size, java.util.Collection.toArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Iterable filterUpperBounds(java.lang.Iterable arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.base.Predicates.equalTo, com.google.common.base.Predicates.not, com.google.common.collect.Iterables.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void disallowPrimitiveType(java.lang.reflect.Type[] arg0, java.lang.String arg1) {
        // Байткод инструкций: 38
        // Строковые константы: "Primitive type '%s' used as %s"
        // Вызовы методов: java.lang.Class.isPrimitive, com.google.common.base.Preconditions.checkArgument
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.Class getArrayClass(java.lang.Class arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.reflect.Array.newInstance, java.lang.Object.getClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private Types() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.reflect.Type access$100(java.lang.reflect.Type[] arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.reflect.Types.subtypeOfComponentType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$200(java.lang.reflect.Type[] arg0, java.lang.String arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.reflect.Types.disallowPrimitiveType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.reflect.Type[] access$300(java.util.Collection arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.reflect.Types.toArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.base.Function access$400() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.reflect.Types.TYPE_NAME
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.base.Joiner access$500() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.reflect.Types.COMMA_JOINER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Iterable access$700(java.lang.Iterable arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.reflect.Types.filterUpperBounds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
