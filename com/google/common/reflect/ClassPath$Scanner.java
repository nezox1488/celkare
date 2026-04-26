package com.google.common.reflect;

// Декомпилировано с демаппингом из: com/google/common/reflect/ClassPath$Scanner.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class ClassPath$Scanner {

    // ========== ПОЛЯ ==========
    private final java.util.Set scannedUris;

    // ========== МЕТОДЫ ==========

    ClassPath$Scanner() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, com.google.common.collect.Sets.newHashSet
        // Доступ к полям: com.google.common.reflect.ClassPath$Scanner.scannedUris
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void scan(java.lang.ClassLoader arg0) throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: com.google.common.reflect.ClassPath$Scanner.getClassPathEntries, com.google.common.collect.ImmutableMap.entrySet, com.google.common.collect.ImmutableSet.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void scanDirectory(java.lang.ClassLoader arg0, java.io.File arg1) throws java.io.IOException;

    protected abstract void scanJarFile(java.lang.ClassLoader arg0, java.util.jar.JarFile arg1) throws java.io.IOException;

    final void scan(java.io.File arg0, java.lang.ClassLoader arg1) throws java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: java.io.File.getCanonicalFile, java.util.Set.add, com.google.common.reflect.ClassPath$Scanner.scanFrom
        // Доступ к полям: com.google.common.reflect.ClassPath$Scanner.scannedUris
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void scanFrom(java.io.File arg0, java.lang.ClassLoader arg1) throws java.io.IOException {
        // Байткод инструкций: 41
        // Строковые константы: "Cannot access ", ": "
        // Вызовы методов: java.io.File.exists, com.google.common.reflect.ClassPath.access$100, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void scanJar(java.io.File arg0, java.lang.ClassLoader arg1) throws java.io.IOException {
        // Байткод инструкций: 58
        // Вызовы методов: java.util.jar.JarFile.<init>, java.util.jar.JarFile.getManifest, com.google.common.reflect.ClassPath$Scanner.getClassPathFromManifest, com.google.common.collect.ImmutableSet.iterator, java.util.Iterator.hasNext и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.google.common.collect.ImmutableSet getClassPathFromManifest(java.io.File arg0, java.util.jar.Manifest arg1) {
        // Байткод инструкций: 68
        // Строковые константы: "Invalid Class-Path entry: ", "file"
        // Вызовы методов: com.google.common.collect.ImmutableSet.of, com.google.common.collect.ImmutableSet.builder, java.util.jar.Manifest.getMainAttributes, java.util.jar.Attributes$Name.toString, java.util.jar.Attributes.getValue и другие...
        // Доступ к полям: java.util.jar.Attributes$Name.CLASS_PATH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.google.common.collect.ImmutableMap getClassPathEntries(java.lang.ClassLoader arg0) {
        // Байткод инструкций: 61
        // Строковые константы: "file"
        // Вызовы методов: com.google.common.collect.Maps.newLinkedHashMap, java.lang.ClassLoader.getParent, com.google.common.reflect.ClassPath$Scanner.getClassPathEntries, java.util.LinkedHashMap.putAll, java.net.URLClassLoader.getURLs и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.net.URL getClassPathEntry(java.io.File arg0, java.lang.String arg1) throws java.net.MalformedURLException {
        // Байткод инструкций: 8
        // Вызовы методов: java.io.File.toURI, java.net.URI.toURL, java.net.URL.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
