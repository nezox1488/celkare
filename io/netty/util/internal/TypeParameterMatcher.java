package io.netty.util.internal;

// Декомпилировано с демаппингом из: io/netty/util/internal/TypeParameterMatcher.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class TypeParameterMatcher {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.TypeParameterMatcher NOOP;

    // ========== МЕТОДЫ ==========

    public static io.netty.util.internal.TypeParameterMatcher get(java.lang.Class arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: io.netty.util.internal.InternalThreadLocalMap.get, io.netty.util.internal.InternalThreadLocalMap.typeParameterMatcherGetCache, java.util.Map.get, io.netty.util.internal.TypeParameterMatcher$ReflectiveMatcher.<init>, java.util.Map.put
        // Доступ к полям: io.netty.util.internal.TypeParameterMatcher.NOOP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.util.internal.TypeParameterMatcher find(java.lang.Object arg0, java.lang.Class arg1, java.lang.String arg2) {
        // Байткод инструкций: 44
        // Вызовы методов: io.netty.util.internal.InternalThreadLocalMap.get, io.netty.util.internal.InternalThreadLocalMap.typeParameterMatcherFindCache, java.lang.Object.getClass, java.util.Map.get, java.util.HashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Class find0(java.lang.Object arg0, java.lang.Class arg1, java.lang.String arg2) {
        // Байткод инструкций: 158
        // Строковые константы: "unknown type parameter '", "': "
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getSuperclass, java.lang.Class.getTypeParameters, java.lang.reflect.TypeVariable.getName, java.lang.String.equals и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Class fail(java.lang.Class arg0, java.lang.String arg1) {
        // Байткод инструкций: 16
        // Строковые константы: "cannot determine the type of t...", "': "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract boolean match(java.lang.Object arg0);

    TypeParameterMatcher() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
