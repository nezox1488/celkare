package com.google.common.reflect;

// Декомпилировано с демаппингом из: com/google/common/reflect/Types$ParameterizedTypeImpl.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class Types$ParameterizedTypeImpl implements java.lang.reflect.ParameterizedType, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private final java.lang.reflect.Type ownerType;
    private final com.google.common.collect.ImmutableList argumentsList;
    private final java.lang.Class rawType;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    Types$ParameterizedTypeImpl(java.lang.reflect.Type arg0, java.lang.Class arg1, java.lang.reflect.Type[] arg2) {
        // Байткод инструкций: 32
        // Строковые константы: "type parameter"
        // Вызовы методов: java.lang.Object.<init>, com.google.common.base.Preconditions.checkNotNull, java.lang.Class.getTypeParameters, com.google.common.base.Preconditions.checkArgument, com.google.common.reflect.Types.access$200
        // Доступ к полям: com.google.common.reflect.Types$ParameterizedTypeImpl.ownerType, com.google.common.reflect.Types$ParameterizedTypeImpl.rawType, com.google.common.reflect.Types$JavaVersion.CURRENT, com.google.common.reflect.Types$ParameterizedTypeImpl.argumentsList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.reflect.Type[] getActualTypeArguments() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.reflect.Types.access$300
        // Доступ к полям: com.google.common.reflect.Types$ParameterizedTypeImpl.argumentsList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.reflect.Type getRawType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.reflect.Types$ParameterizedTypeImpl.rawType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.reflect.Type getOwnerType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.reflect.Types$ParameterizedTypeImpl.ownerType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 35
        // Вызовы методов: java.lang.StringBuilder.<init>, com.google.common.reflect.Types$JavaVersion.typeName, java.lang.StringBuilder.append, java.lang.Class.getName, com.google.common.reflect.Types.access$500
        // Доступ к полям: com.google.common.reflect.Types$ParameterizedTypeImpl.ownerType, com.google.common.reflect.Types$JavaVersion.CURRENT, com.google.common.reflect.Types$ParameterizedTypeImpl.rawType, com.google.common.reflect.Types$ParameterizedTypeImpl.argumentsList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Object.hashCode, com.google.common.collect.ImmutableList.hashCode
        // Доступ к полям: com.google.common.reflect.Types$ParameterizedTypeImpl.ownerType, com.google.common.reflect.Types$ParameterizedTypeImpl.argumentsList, com.google.common.reflect.Types$ParameterizedTypeImpl.rawType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: com.google.common.reflect.Types$ParameterizedTypeImpl.getRawType, java.lang.reflect.ParameterizedType.getRawType, java.lang.Object.equals, com.google.common.reflect.Types$ParameterizedTypeImpl.getOwnerType, java.lang.reflect.ParameterizedType.getOwnerType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
