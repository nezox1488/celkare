package com.google.common.reflect;

// Декомпилировано с демаппингом из: com/google/common/reflect/ClassPath.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class ClassPath {

    // ========== ПОЛЯ ==========
    private static final java.util.logging.Logger logger;
    private static final com.google.common.base.Predicate IS_TOP_LEVEL;
    private static final com.google.common.base.Splitter CLASS_PATH_ATTRIBUTE_SEPARATOR;
    private static final java.lang.String CLASS_FILE_NAME_EXTENSION = ".class";
    private final com.google.common.collect.ImmutableSet resources;

    // ========== МЕТОДЫ ==========

    private ClassPath(com.google.common.collect.ImmutableSet arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.common.reflect.ClassPath.resources
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.google.common.reflect.ClassPath from(java.lang.ClassLoader arg0) throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.reflect.ClassPath$DefaultScanner.<init>, com.google.common.reflect.ClassPath$DefaultScanner.scan, com.google.common.reflect.ClassPath$DefaultScanner.getResources, com.google.common.reflect.ClassPath.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableSet getResources() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.reflect.ClassPath.resources
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableSet getAllClasses() {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.collect.FluentIterable.from, com.google.common.collect.FluentIterable.filter, com.google.common.collect.FluentIterable.toSet
        // Доступ к полям: com.google.common.reflect.ClassPath.resources
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableSet getTopLevelClasses() {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.FluentIterable.from, com.google.common.collect.FluentIterable.filter, com.google.common.collect.FluentIterable.toSet
        // Доступ к полям: com.google.common.reflect.ClassPath.resources, com.google.common.reflect.ClassPath.IS_TOP_LEVEL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableSet getTopLevelClasses(java.lang.String arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.ImmutableSet.builder, com.google.common.reflect.ClassPath.getTopLevelClasses, com.google.common.collect.ImmutableSet.iterator, java.util.Iterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.collect.ImmutableSet getTopLevelClassesRecursive(java.lang.String arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, com.google.common.collect.ImmutableSet.builder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String getClassName(java.lang.String arg0) {
        // Байткод инструкций: 14
        // Строковые константы: ".class"
        // Вызовы методов: java.lang.String.length, java.lang.String.substring, java.lang.String.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.logging.Logger access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.reflect.ClassPath.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.base.Splitter access$200() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.reflect.ClassPath.CLASS_PATH_ATTRIBUTE_SEPARATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
