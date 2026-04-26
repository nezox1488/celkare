package com.google.common.reflect;

// Декомпилировано с демаппингом из: com/google/common/reflect/ClassPath$DefaultScanner.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class ClassPath$DefaultScanner extends com.google.common.reflect.ClassPath$Scanner {

    // ========== ПОЛЯ ==========
    private final com.google.common.collect.SetMultimap resources;

    // ========== МЕТОДЫ ==========

    ClassPath$DefaultScanner() {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.reflect.ClassPath$Scanner.<init>, com.google.common.collect.MultimapBuilder.hashKeys, com.google.common.collect.MultimapBuilder$MultimapBuilderWithKeys.linkedHashSetValues, com.google.common.collect.MultimapBuilder$SetMultimapBuilder.build
        // Доступ к полям: com.google.common.reflect.ClassPath$DefaultScanner.resources
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.google.common.collect.ImmutableSet getResources() {
        // Байткод инструкций: 30
        // Вызовы методов: com.google.common.collect.ImmutableSet.builder, com.google.common.collect.SetMultimap.entries, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: com.google.common.reflect.ClassPath$DefaultScanner.resources
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void scanJarFile(java.lang.ClassLoader arg0, java.util.jar.JarFile arg1) {
        // Байткод инструкций: 32
        // Строковые константы: "META-INF/MANIFEST.MF"
        // Вызовы методов: java.util.jar.JarFile.entries, java.util.Enumeration.hasMoreElements, java.util.Enumeration.nextElement, java.util.jar.JarEntry.isDirectory, java.util.jar.JarEntry.getName
        // Доступ к полям: com.google.common.reflect.ClassPath$DefaultScanner.resources
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void scanDirectory(java.lang.ClassLoader arg0, java.io.File arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Строковые константы: ""
        // Вызовы методов: com.google.common.reflect.ClassPath$DefaultScanner.scanDirectory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void scanDirectory(java.io.File arg0, java.lang.ClassLoader arg1, java.lang.String arg2) throws java.io.IOException {
        // Байткод инструкций: 79
        // Строковые константы: "Cannot read directory ", "/", "META-INF/MANIFEST.MF"
        // Вызовы методов: java.io.File.listFiles, com.google.common.reflect.ClassPath.access$100, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.google.common.reflect.ClassPath$DefaultScanner.resources
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
