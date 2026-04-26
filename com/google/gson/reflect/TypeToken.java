package com.google.gson.reflect;

// Декомпилировано с демаппингом из: com/google/gson/reflect/TypeToken.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class TypeToken {

    // ========== ПОЛЯ ==========
    final java.lang.Class rawType;
    final java.lang.reflect.Type type;
    final int hashCode;

    // ========== МЕТОДЫ ==========

    protected TypeToken() {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>, java.lang.Object.getClass, com.google.gson.reflect.TypeToken.getSuperclassTypeParameter, com.google.gson.internal.$Gson$Types.getRawType, java.lang.Object.hashCode
        // Доступ к полям: com.google.gson.reflect.TypeToken.type, com.google.gson.reflect.TypeToken.rawType, com.google.gson.reflect.TypeToken.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    TypeToken(java.lang.reflect.Type arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Object.<init>, com.google.gson.internal.$Gson$Preconditions.checkNotNull, com.google.gson.internal.$Gson$Types.canonicalize, com.google.gson.internal.$Gson$Types.getRawType, java.lang.Object.hashCode
        // Доступ к полям: com.google.gson.reflect.TypeToken.type, com.google.gson.reflect.TypeToken.rawType, com.google.gson.reflect.TypeToken.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.reflect.Type getSuperclassTypeParameter(java.lang.Class arg0) {
        // Байткод инструкций: 21
        // Строковые константы: "Missing type parameter."
        // Вызовы методов: java.lang.Class.getGenericSuperclass, java.lang.RuntimeException.<init>, java.lang.reflect.ParameterizedType.getActualTypeArguments, com.google.gson.internal.$Gson$Types.canonicalize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.Class getRawType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.gson.reflect.TypeToken.rawType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.reflect.Type getType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.gson.reflect.TypeToken.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isAssignableFrom(java.lang.Class arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.gson.reflect.TypeToken.isAssignableFrom
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isAssignableFrom(java.lang.reflect.Type arg0) {
        // Байткод инструкций: 79
        // Вызовы методов: java.lang.Object.equals, com.google.gson.internal.$Gson$Types.getRawType, java.lang.Class.isAssignableFrom, java.util.HashMap.<init>, com.google.gson.reflect.TypeToken.isAssignableFrom и другие...
        // Доступ к полям: com.google.gson.reflect.TypeToken.type, com.google.gson.reflect.TypeToken.rawType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isAssignableFrom(com.google.gson.reflect.TypeToken arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.gson.reflect.TypeToken.getType, com.google.gson.reflect.TypeToken.isAssignableFrom
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isAssignableFrom(java.lang.reflect.Type arg0, java.lang.reflect.GenericArrayType arg1) {
        // Байткод инструкций: 46
        // Вызовы методов: java.lang.reflect.GenericArrayType.getGenericComponentType, java.lang.Class.isArray, java.lang.Class.getComponentType, java.util.HashMap.<init>, com.google.gson.reflect.TypeToken.isAssignableFrom
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isAssignableFrom(java.lang.reflect.Type arg0, java.lang.reflect.ParameterizedType arg1, java.util.Map arg2) {
        // Байткод инструкций: 120
        // Вызовы методов: java.lang.Object.equals, com.google.gson.internal.$Gson$Types.getRawType, java.lang.reflect.ParameterizedType.getActualTypeArguments, java.lang.Class.getTypeParameters, java.lang.reflect.TypeVariable.getName и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean typeEquals(java.lang.reflect.ParameterizedType arg0, java.lang.reflect.ParameterizedType arg1, java.util.Map arg2) {
        // Байткод инструкций: 39
        // Вызовы методов: java.lang.reflect.ParameterizedType.getRawType, java.lang.Object.equals, java.lang.reflect.ParameterizedType.getActualTypeArguments, com.google.gson.reflect.TypeToken.matches
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.lang.AssertionError buildUnexpectedTypeError(java.lang.reflect.Type arg0, java.lang.Class[] arg1) {
        // Байткод инструкций: 51
        // Строковые константы: "Unexpected type. Expected one ...", ", ", "but got: " и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Class.getName, java.lang.StringBuilder.append, java.lang.Object.getClass, java.lang.Object.toString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean matches(java.lang.reflect.Type arg0, java.lang.reflect.Type arg1, java.util.Map arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.Object.equals, java.lang.reflect.TypeVariable.getName, java.util.Map.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final int hashCode() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.gson.reflect.TypeToken.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.gson.internal.$Gson$Types.equals
        // Доступ к полям: com.google.gson.reflect.TypeToken.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.gson.internal.$Gson$Types.typeToString
        // Доступ к полям: com.google.gson.reflect.TypeToken.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.gson.reflect.TypeToken get(java.lang.reflect.Type arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.gson.reflect.TypeToken.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.gson.reflect.TypeToken get(java.lang.Class arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.gson.reflect.TypeToken.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.gson.reflect.TypeToken getParameterized(java.lang.reflect.Type arg0, java.lang.reflect.Type[] arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.gson.internal.$Gson$Types.newParameterizedTypeWithOwner, com.google.gson.reflect.TypeToken.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.gson.reflect.TypeToken getArray(java.lang.reflect.Type arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.gson.internal.$Gson$Types.arrayOf, com.google.gson.reflect.TypeToken.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
