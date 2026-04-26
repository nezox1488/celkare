package com.viaversion.viaversion.libs.gson.reflect;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/gson/reflect/TypeToken.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class TypeToken {

    // ========== ПОЛЯ ==========
    private final java.lang.Class rawType;
    private final java.lang.reflect.Type type;
    private final int hashCode;

    // ========== МЕТОДЫ ==========

    protected TypeToken() {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Object.<init>, com.viaversion.viaversion.libs.gson.reflect.TypeToken.getTypeTokenTypeArgument, com.viaversion.viaversion.libs.gson.internal.$Gson$Types.getRawType, java.lang.Object.hashCode
        // Доступ к полям: com.viaversion.viaversion.libs.gson.reflect.TypeToken.type, com.viaversion.viaversion.libs.gson.reflect.TypeToken.rawType, com.viaversion.viaversion.libs.gson.reflect.TypeToken.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private TypeToken(java.lang.reflect.Type arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Object.<init>, java.util.Objects.requireNonNull, com.viaversion.viaversion.libs.gson.internal.$Gson$Types.canonicalize, com.viaversion.viaversion.libs.gson.internal.$Gson$Types.getRawType, java.lang.Object.hashCode
        // Доступ к полям: com.viaversion.viaversion.libs.gson.reflect.TypeToken.type, com.viaversion.viaversion.libs.gson.reflect.TypeToken.rawType, com.viaversion.viaversion.libs.gson.reflect.TypeToken.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.reflect.Type getTypeTokenTypeArgument() {
        // Байткод инструкций: 37
        // Строковые константы: "TypeToken must be created with...", "Must only create direct subcla..."
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getGenericSuperclass, java.lang.reflect.ParameterizedType.getRawType, java.lang.reflect.ParameterizedType.getActualTypeArguments, com.viaversion.viaversion.libs.gson.internal.$Gson$Types.canonicalize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.Class getRawType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.gson.reflect.TypeToken.rawType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.reflect.Type getType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.gson.reflect.TypeToken.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isAssignableFrom(java.lang.Class arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.gson.reflect.TypeToken.isAssignableFrom
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isAssignableFrom(java.lang.reflect.Type arg0) {
        // Байткод инструкций: 79
        // Вызовы методов: java.lang.Object.equals, com.viaversion.viaversion.libs.gson.internal.$Gson$Types.getRawType, java.lang.Class.isAssignableFrom, java.util.HashMap.<init>, com.viaversion.viaversion.libs.gson.reflect.TypeToken.isAssignableFrom и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.gson.reflect.TypeToken.type, com.viaversion.viaversion.libs.gson.reflect.TypeToken.rawType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isAssignableFrom(com.viaversion.viaversion.libs.gson.reflect.TypeToken arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.gson.reflect.TypeToken.getType, com.viaversion.viaversion.libs.gson.reflect.TypeToken.isAssignableFrom
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isAssignableFrom(java.lang.reflect.Type arg0, java.lang.reflect.GenericArrayType arg1) {
        // Байткод инструкций: 46
        // Вызовы методов: java.lang.reflect.GenericArrayType.getGenericComponentType, java.lang.Class.isArray, java.lang.Class.getComponentType, java.util.HashMap.<init>, com.viaversion.viaversion.libs.gson.reflect.TypeToken.isAssignableFrom
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isAssignableFrom(java.lang.reflect.Type arg0, java.lang.reflect.ParameterizedType arg1, java.util.Map arg2) {
        // Байткод инструкций: 120
        // Вызовы методов: java.lang.Object.equals, com.viaversion.viaversion.libs.gson.internal.$Gson$Types.getRawType, java.lang.reflect.ParameterizedType.getActualTypeArguments, java.lang.Class.getTypeParameters, java.lang.reflect.TypeVariable.getName и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean typeEquals(java.lang.reflect.ParameterizedType arg0, java.lang.reflect.ParameterizedType arg1, java.util.Map arg2) {
        // Байткод инструкций: 39
        // Вызовы методов: java.lang.reflect.ParameterizedType.getRawType, java.lang.Object.equals, java.lang.reflect.ParameterizedType.getActualTypeArguments, com.viaversion.viaversion.libs.gson.reflect.TypeToken.matches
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
        // Доступ к полям: com.viaversion.viaversion.libs.gson.reflect.TypeToken.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.$Gson$Types.equals
        // Доступ к полям: com.viaversion.viaversion.libs.gson.reflect.TypeToken.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.$Gson$Types.typeToString
        // Доступ к полям: com.viaversion.viaversion.libs.gson.reflect.TypeToken.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.gson.reflect.TypeToken get(java.lang.reflect.Type arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.gson.reflect.TypeToken.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.gson.reflect.TypeToken get(java.lang.Class arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.gson.reflect.TypeToken.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.gson.reflect.TypeToken getParameterized(java.lang.reflect.Type arg0, java.lang.reflect.Type[] arg1) {
        // Байткод инструкций: 132
        // Строковые константы: "rawType must be of type Class,...", " requires ", " type arguments, but got " и еще 3
        // Вызовы методов: java.util.Objects.requireNonNull, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.gson.reflect.TypeToken getArray(java.lang.reflect.Type arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.$Gson$Types.arrayOf, com.viaversion.viaversion.libs.gson.reflect.TypeToken.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
