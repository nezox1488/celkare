package com.google.common.reflect;

// Декомпилировано с демаппингом из: com/google/common/reflect/ClassPath$ResourceInfo.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ClassPath$ResourceInfo {

    // ========== ПОЛЯ ==========
    private final java.lang.String resourceName;
    final java.lang.ClassLoader loader;

    // ========== МЕТОДЫ ==========

    static com.google.common.reflect.ClassPath$ResourceInfo method7(java.lang.String arg0, java.lang.ClassLoader arg1) {
        // Байткод инструкций: 17
        // Строковые константы: ".class"
        // Вызовы методов: java.lang.String.endsWith, com.google.common.reflect.ClassPath$ClassInfo.<init>, com.google.common.reflect.ClassPath$ResourceInfo.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    ClassPath$ResourceInfo(java.lang.String arg0, java.lang.ClassLoader arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.reflect.ClassPath$ResourceInfo.resourceName, com.google.common.reflect.ClassPath$ResourceInfo.loader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.net.URL url() {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.ClassLoader.getResource, java.util.NoSuchElementException.<init>
        // Доступ к полям: com.google.common.reflect.ClassPath$ResourceInfo.loader, com.google.common.reflect.ClassPath$ResourceInfo.resourceName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.io.ByteSource asByteSource() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.reflect.ClassPath$ResourceInfo.url, com.google.common.io.Resources.asByteSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.google.common.io.CharSource asCharSource(java.nio.charset.Charset arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.reflect.ClassPath$ResourceInfo.url, com.google.common.io.Resources.asCharSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String getResourceName() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.reflect.ClassPath$ResourceInfo.resourceName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.String.hashCode
        // Доступ к полям: com.google.common.reflect.ClassPath$ResourceInfo.resourceName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.String.equals
        // Доступ к полям: com.google.common.reflect.ClassPath$ResourceInfo.resourceName, com.google.common.reflect.ClassPath$ResourceInfo.loader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.reflect.ClassPath$ResourceInfo.resourceName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
