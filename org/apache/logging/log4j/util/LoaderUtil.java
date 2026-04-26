package org.apache.logging.log4j.util;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/util/LoaderUtil.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class LoaderUtil {

    // ========== ПОЛЯ ==========
    public static final java.lang.String IGNORE_TCCL_PROPERTY = "log4j.ignoreTCL";
    private static final java.lang.SecurityManager SECURITY_MANAGER;
    private static java.lang.Boolean ignoreTCCL;
    private static final boolean GET_CLASS_LOADER_DISABLED;
    private static final java.security.PrivilegedAction TCCL_GETTER;

    // ========== МЕТОДЫ ==========

    private LoaderUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.ClassLoader getThreadContextClassLoader() {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Class.getClassLoader, java.security.PrivilegedAction.run, java.security.AccessController.doPrivileged
        // Доступ к полям: org.apache.logging.log4j.util.LoaderUtil.GET_CLASS_LOADER_DISABLED, org.apache.logging.log4j.util.LoaderUtil.SECURITY_MANAGER, org.apache.logging.log4j.util.LoaderUtil.TCCL_GETTER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isClassAvailable(java.lang.String arg0) {
        // Байткод инструкций: 30
        // Строковые константы: "Unknown error checking for exi..."
        // Вызовы методов: org.apache.logging.log4j.util.LoaderUtil.loadClass, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, org.apache.logging.log4j.util.LowLevelLogUtil.logException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.Class loadClass(java.lang.String arg0) throws java.lang.ClassNotFoundException {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.logging.log4j.util.LoaderUtil.isIgnoreTccl, java.lang.Class.forName, org.apache.logging.log4j.util.LoaderUtil.getThreadContextClassLoader, java.lang.ClassLoader.loadClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object newInstanceOf(java.lang.Class arg0) throws java.lang.InstantiationException, java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Class.getConstructor, java.lang.reflect.Constructor.newInstance, java.lang.Class.newInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object newInstanceOf(java.lang.String arg0) throws java.lang.ClassNotFoundException, java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.NoSuchMethodException, java.lang.reflect.InvocationTargetException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.util.LoaderUtil.loadClass, org.apache.logging.log4j.util.LoaderUtil.newInstanceOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object newCheckedInstanceOf(java.lang.String arg0, java.lang.Class arg1) throws java.lang.ClassNotFoundException, java.lang.NoSuchMethodException, java.lang.reflect.InvocationTargetException, java.lang.InstantiationException, java.lang.IllegalAccessException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.util.LoaderUtil.newInstanceOf, java.lang.Class.cast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object newCheckedInstanceOfProperty(java.lang.String arg0, java.lang.Class arg1) throws java.lang.ClassNotFoundException, java.lang.NoSuchMethodException, java.lang.reflect.InvocationTargetException, java.lang.InstantiationException, java.lang.IllegalAccessException {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.logging.log4j.util.PropertiesUtil.getProperties, org.apache.logging.log4j.util.PropertiesUtil.getStringProperty, org.apache.logging.log4j.util.LoaderUtil.newCheckedInstanceOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isIgnoreTccl() {
        // Байткод инструкций: 25
        // Строковые константы: "log4j.ignoreTCL", "false"
        // Вызовы методов: org.apache.logging.log4j.util.PropertiesUtil.getProperties, org.apache.logging.log4j.util.PropertiesUtil.getStringProperty, java.lang.String.trim, java.lang.String.equalsIgnoreCase, java.lang.Boolean.valueOf
        // Доступ к полям: org.apache.logging.log4j.util.LoaderUtil.ignoreTCCL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.util.Collection findResources(java.lang.String arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: org.apache.logging.log4j.util.LoaderUtil.findUrlResources, java.util.Collection.size, java.util.LinkedHashSet.<init>, java.util.Collection.iterator, java.util.Iterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Collection findUrlResources(java.lang.String arg0) {
        // Байткод инструкций: 75
        // Вызовы методов: org.apache.logging.log4j.util.LoaderUtil.getThreadContextClassLoader, java.lang.Class.getClassLoader, java.lang.ClassLoader.getSystemClassLoader, java.util.LinkedHashSet.<init>, java.lang.ClassLoader.getResources и другие...
        // Доступ к полям: org.apache.logging.log4j.util.LoaderUtil.GET_CLASS_LOADER_DISABLED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.util.LoaderUtil.GET_CLASS_LOADER_DISABLED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
