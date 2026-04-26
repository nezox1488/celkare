package org.apache.logging.log4j.core.util;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/util/Loader.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class Loader {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.Logger LOGGER;
    private static final java.lang.String TSTR = "Caught Exception while in Loader.getResource. This may be innocuous.";

    // ========== МЕТОДЫ ==========

    private Loader() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.ClassLoader getClassLoader() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.util.Loader.getClassLoader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.ClassLoader getThreadContextClassLoader() {
        // Байткод инструкций: 2
        // Вызовы методов: org.apache.logging.log4j.util.LoaderUtil.getThreadContextClassLoader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.ClassLoader getClassLoader(java.lang.Class arg0, java.lang.Class arg1) {
        // Байткод инструкций: 45
        // Вызовы методов: org.apache.logging.log4j.core.util.Loader.getThreadContextClassLoader, java.lang.Class.getClassLoader, org.apache.logging.log4j.core.util.Loader.isChild
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.net.URL getResource(java.lang.String arg0, java.lang.ClassLoader arg1) {
        // Байткод инструкций: 72
        // Строковые константы: "Trying to find [{}] using cont...", "Trying to find [{}] using {} c...", "Trying to find [{}] using {} c..." и еще 2
        // Вызовы методов: org.apache.logging.log4j.core.util.Loader.getThreadContextClassLoader, org.apache.logging.log4j.Logger.trace, java.lang.ClassLoader.getResource, java.lang.Class.getClassLoader, org.apache.logging.log4j.Logger.warn и другие...
        // Доступ к полям: org.apache.logging.log4j.core.util.Loader.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.io.InputStream getResourceAsStream(java.lang.String arg0, java.lang.ClassLoader arg1) {
        // Байткод инструкций: 72
        // Строковые константы: "Trying to find [{}] using cont...", "Trying to find [{}] using {} c...", "Trying to find [{}] using {} c..." и еще 2
        // Вызовы методов: org.apache.logging.log4j.core.util.Loader.getThreadContextClassLoader, org.apache.logging.log4j.Logger.trace, java.lang.ClassLoader.getResourceAsStream, java.lang.Class.getClassLoader, org.apache.logging.log4j.Logger.warn и другие...
        // Доступ к полям: org.apache.logging.log4j.core.util.Loader.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isChild(java.lang.ClassLoader arg0, java.lang.ClassLoader arg1) {
        // Байткод инструкций: 35
        // Вызовы методов: java.lang.ClassLoader.getParent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.Class initializeClass(java.lang.String arg0, java.lang.ClassLoader arg1) throws java.lang.ClassNotFoundException {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Class.forName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Class loadClass(java.lang.String arg0, java.lang.ClassLoader arg1) throws java.lang.ClassNotFoundException {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.ClassLoader.loadClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Class loadSystemClass(java.lang.String arg0) throws java.lang.ClassNotFoundException {
        // Байткод инструкций: 17
        // Строковые константы: "Couldn't use SystemClassLoader..."
        // Вызовы методов: java.lang.ClassLoader.getSystemClassLoader, java.lang.Class.forName, org.apache.logging.log4j.Logger.trace
        // Доступ к полям: org.apache.logging.log4j.core.util.Loader.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object newInstanceOf(java.lang.String arg0) throws java.lang.ClassNotFoundException, java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.NoSuchMethodException, java.lang.reflect.InvocationTargetException {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.util.LoaderUtil.newInstanceOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object newCheckedInstanceOf(java.lang.String arg0, java.lang.Class arg1) throws java.lang.ClassNotFoundException, java.lang.NoSuchMethodException, java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException, java.lang.InstantiationException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.util.LoaderUtil.newCheckedInstanceOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isClassAvailable(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.util.LoaderUtil.isClassAvailable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isJansiAvailable() {
        // Байткод инструкций: 3
        // Строковые константы: "org.fusesource.jansi.AnsiRende..."
        // Вызовы методов: org.apache.logging.log4j.core.util.Loader.isClassAvailable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
