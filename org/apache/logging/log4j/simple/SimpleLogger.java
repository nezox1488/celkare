package org.apache.logging.log4j.simple;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/simple/SimpleLogger.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class SimpleLogger extends org.apache.logging.log4j.spi.AbstractLogger {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    private static final char SPACE = 32;
    private final java.text.DateFormat dateFormatter;
    private org.apache.logging.log4j.Level level;
    private final boolean showDateTime;
    private final boolean showContextMap;
    private java.io.PrintStream stream;
    private final java.lang.String logName;

    // ========== МЕТОДЫ ==========

    public SimpleLogger(java.lang.String arg0, org.apache.logging.log4j.Level arg1, boolean arg2, boolean arg3, boolean arg4, boolean arg5, java.lang.String arg6, org.apache.logging.log4j.message.MessageFactory arg7, org.apache.logging.log4j.util.PropertiesUtil arg8, java.io.PrintStream arg9) {
        // Байткод инструкций: 97
        // Строковые константы: "org.apache.logging.log4j.simpl...", ".level", "." и еще 1
        // Вызовы методов: org.apache.logging.log4j.spi.AbstractLogger.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, org.apache.logging.log4j.util.PropertiesUtil.getStringProperty и другие...
        // Доступ к полям: org.apache.logging.log4j.simple.SimpleLogger.level, org.apache.logging.log4j.simple.SimpleLogger.logName, org.apache.logging.log4j.simple.SimpleLogger.showDateTime, org.apache.logging.log4j.simple.SimpleLogger.showContextMap, org.apache.logging.log4j.simple.SimpleLogger.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.Level getLevel() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.simple.SimpleLogger.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, org.apache.logging.log4j.message.Message arg2, java.lang.Throwable arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.Level.intLevel
        // Доступ к полям: org.apache.logging.log4j.simple.SimpleLogger.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.CharSequence arg2, java.lang.Throwable arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.Level.intLevel
        // Доступ к полям: org.apache.logging.log4j.simple.SimpleLogger.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.Object arg2, java.lang.Throwable arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.Level.intLevel
        // Доступ к полям: org.apache.logging.log4j.simple.SimpleLogger.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.Level.intLevel
        // Доступ к полям: org.apache.logging.log4j.simple.SimpleLogger.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object[] arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.Level.intLevel
        // Доступ к полям: org.apache.logging.log4j.simple.SimpleLogger.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.Level.intLevel
        // Доступ к полям: org.apache.logging.log4j.simple.SimpleLogger.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.Level.intLevel
        // Доступ к полям: org.apache.logging.log4j.simple.SimpleLogger.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.Level.intLevel
        // Доступ к полям: org.apache.logging.log4j.simple.SimpleLogger.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.Level.intLevel
        // Доступ к полям: org.apache.logging.log4j.simple.SimpleLogger.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.Level.intLevel
        // Доступ к полям: org.apache.logging.log4j.simple.SimpleLogger.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.Level.intLevel
        // Доступ к полям: org.apache.logging.log4j.simple.SimpleLogger.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.Level.intLevel
        // Доступ к полям: org.apache.logging.log4j.simple.SimpleLogger.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.Level.intLevel
        // Доступ к полям: org.apache.logging.log4j.simple.SimpleLogger.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.Level.intLevel
        // Доступ к полям: org.apache.logging.log4j.simple.SimpleLogger.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11, java.lang.Object arg12) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.Level.intLevel
        // Доступ к полям: org.apache.logging.log4j.simple.SimpleLogger.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Throwable arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.Level.intLevel
        // Доступ к полям: org.apache.logging.log4j.simple.SimpleLogger.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void logMessage(java.lang.String arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, org.apache.logging.log4j.message.Message arg3, java.lang.Throwable arg4) {
        // Байткод инструкций: 141
        // Вызовы методов: java.lang.StringBuilder.<init>, java.util.Date.<init>, java.text.DateFormat.format, java.lang.StringBuilder.append, org.apache.logging.log4j.Level.toString и другие...
        // Доступ к полям: org.apache.logging.log4j.simple.SimpleLogger.showDateTime, org.apache.logging.log4j.simple.SimpleLogger.dateFormatter, org.apache.logging.log4j.simple.SimpleLogger.logName, org.apache.logging.log4j.simple.SimpleLogger.showContextMap, org.apache.logging.log4j.simple.SimpleLogger.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setLevel(org.apache.logging.log4j.Level arg0) {
        // Байткод инструкций: 7
        // Доступ к полям: org.apache.logging.log4j.simple.SimpleLogger.level
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setStream(java.io.PrintStream arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.simple.SimpleLogger.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
