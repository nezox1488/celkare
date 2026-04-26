package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/URLHandler$JarURLHandler.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class URLHandler$JarURLHandler extends com.ibm.icu.impl.URLHandler {

    // ========== ПОЛЯ ==========
    java.util.jar.JarFile jarFile;
    java.lang.String prefix;

    // ========== МЕТОДЫ ==========

    URLHandler$JarURLHandler(java.net.URL arg0) {
        // Байткод инструкций: 95
        // Строковые константы: "!/", "jar", ":" и еще 3
        // Вызовы методов: com.ibm.icu.impl.URLHandler.<init>, java.net.URL.getPath, java.lang.String.lastIndexOf, java.lang.String.substring, java.net.URL.getProtocol и другие...
        // Доступ к полям: com.ibm.icu.impl.URLHandler$JarURLHandler.prefix, com.ibm.icu.impl.URLHandler$JarURLHandler.jarFile, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void guide(com.ibm.icu.impl.URLHandler$URLVisitor arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 75
        // Строковые константы: "icurb jar error: "
        // Вызовы методов: java.util.jar.JarFile.entries, java.util.Enumeration.hasMoreElements, java.util.Enumeration.nextElement, java.util.jar.JarEntry.isDirectory, java.util.jar.JarEntry.getName и другие...
        // Доступ к полям: com.ibm.icu.impl.URLHandler$JarURLHandler.jarFile, com.ibm.icu.impl.URLHandler$JarURLHandler.prefix, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
