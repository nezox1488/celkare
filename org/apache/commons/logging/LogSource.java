package org.apache.commons.logging;

// Декомпилировано с демаппингом из: org/apache/commons/logging/LogSource.class
// Версия Java: 196653
// Обфусцированные имена заменены на читаемые

public class LogSource {

    // ========== ПОЛЯ ==========
    protected static java.util.Hashtable logs;
    protected static boolean log4jIsAvailable;
    protected static boolean jdk14IsAvailable;
    protected static java.lang.reflect.Constructor logImplctor;

    // ========== МЕТОДЫ ==========

    private LogSource() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void setLogImplementation(java.lang.String arg0) throws java.lang.LinkageError, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 24
        // Строковые константы: ""
        // Вызовы методов: java.lang.Class.forName, java.lang.Object.getClass, java.lang.Class.getConstructor
        // Доступ к полям: org.apache.commons.logging.LogSource.logImplctor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void setLogImplementation(java.lang.Class arg0) throws java.lang.LinkageError, java.lang.ExceptionInInitializerError, java.lang.NoSuchMethodException, java.lang.SecurityException {
        // Байткод инструкций: 13
        // Строковые константы: ""
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getConstructor
        // Доступ к полям: org.apache.commons.logging.LogSource.logImplctor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.commons.logging.Log getInstance(java.lang.String arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.Hashtable.get, org.apache.commons.logging.LogSource.makeNewLogInstance, java.util.Hashtable.put
        // Доступ к полям: org.apache.commons.logging.LogSource.logs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.logging.Log getInstance(java.lang.Class arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Class.getName, org.apache.commons.logging.LogSource.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.logging.Log makeNewLogInstance(java.lang.String arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: java.lang.reflect.Constructor.newInstance, org.apache.commons.logging.impl.NoOpLog.<init>
        // Доступ к полям: org.apache.commons.logging.LogSource.logImplctor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String[] getLogNames() {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.Hashtable.keySet, java.util.Hashtable.size, java.util.Set.toArray
        // Доступ к полям: org.apache.commons.logging.LogSource.logs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
