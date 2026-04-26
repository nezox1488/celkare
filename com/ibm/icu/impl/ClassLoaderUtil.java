package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/ClassLoaderUtil.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ClassLoaderUtil {

    // ========== ПОЛЯ ==========
    private static volatile java.lang.ClassLoader BOOTSTRAP_CLASSLOADER;

    // ========== МЕТОДЫ ==========

    public ClassLoaderUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.ClassLoader getBootstrapClassLoader() {
        // Байткод инструкций: 43
        // Вызовы методов: java.lang.System.getSecurityManager, com.ibm.icu.impl.ClassLoaderUtil$1.<init>, java.security.AccessController.doPrivileged, com.ibm.icu.impl.ClassLoaderUtil$BootstrapClassLoader.<init>
        // Доступ к полям: com.ibm.icu.impl.ClassLoaderUtil.BOOTSTRAP_CLASSLOADER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.ClassLoader getClassLoader(java.lang.Class arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Class.getClassLoader, com.ibm.icu.impl.ClassLoaderUtil.getClassLoader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.ClassLoader getClassLoader() {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Thread.currentThread, java.lang.Thread.getContextClassLoader, java.lang.ClassLoader.getSystemClassLoader, com.ibm.icu.impl.ClassLoaderUtil.getBootstrapClassLoader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
