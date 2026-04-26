package org.apache.commons.logging.impl;

// Декомпилировано с демаппингом из: org/apache/commons/logging/impl/SimpleLog.class
// Версия Java: 196653
// Обфусцированные имена заменены на читаемые

public class SimpleLog implements org.apache.commons.logging.Log, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 136942970684951178;
    protected static final java.lang.String systemPrefix = "org.apache.commons.logging.simplelog.";
    protected static final java.util.Properties simpleLogProps;
    protected static final java.lang.String DEFAULT_DATE_TIME_FORMAT = "yyyy/MM/dd HH:mm:ss:SSS zzz";
    protected static volatile boolean showLogName;
    protected static volatile boolean showShortName;
    protected static volatile boolean showDateTime;
    protected static volatile java.lang.String dateTimeFormat;
    protected static java.text.DateFormat dateFormatter;
    public static final int LOG_LEVEL_TRACE = 1;
    public static final int LOG_LEVEL_DEBUG = 2;
    public static final int LOG_LEVEL_INFO = 3;
    public static final int LOG_LEVEL_WARN = 4;
    public static final int LOG_LEVEL_ERROR = 5;
    public static final int LOG_LEVEL_FATAL = 6;
    public static final int LOG_LEVEL_ALL = 0;
    public static final int LOG_LEVEL_OFF = 7;
    protected volatile java.lang.String logName;
    protected volatile int currentLogLevel;
    private volatile java.lang.String shortLogName;
    static java.lang.Class class$java$lang$Thread;
    static java.lang.Class class$org$apache$commons$logging$impl$SimpleLog;

    // ========== МЕТОДЫ ==========

    private static java.lang.String getStringProperty(java.lang.String arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.System.getProperty, java.util.Properties.getProperty
        // Доступ к полям: org.apache.commons.logging.impl.SimpleLog.simpleLogProps
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String getStringProperty(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.logging.impl.SimpleLog.getStringProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean getBooleanProperty(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 13
        // Строковые константы: "true"
        // Вызовы методов: org.apache.commons.logging.impl.SimpleLog.getStringProperty, java.lang.String.equalsIgnoreCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public SimpleLog(java.lang.String arg0) {
        // Байткод инструкций: 138
        // Строковые константы: "org.apache.commons.logging.sim...", ".", "org.apache.commons.logging.sim..." и еще 10
        // Вызовы методов: java.lang.Object.<init>, org.apache.commons.logging.impl.SimpleLog.setLevel, java.lang.StringBuffer.<init>, java.lang.StringBuffer.append, java.lang.StringBuffer.toString и другие...
        // Доступ к полям: org.apache.commons.logging.impl.SimpleLog.logName, org.apache.commons.logging.impl.SimpleLog.shortLogName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setLevel(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.logging.impl.SimpleLog.currentLogLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getLevel() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.logging.impl.SimpleLog.currentLogLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void log(int arg0, java.lang.Object arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 169
        // Строковые константы: " ", "[TRACE] ", "[DEBUG] " и еще 10
        // Вызовы методов: java.lang.StringBuffer.<init>, java.util.Date.<init>, java.text.DateFormat.format, java.lang.StringBuffer.append, java.lang.String.lastIndexOf и другие...
        // Доступ к полям: org.apache.commons.logging.impl.SimpleLog.showDateTime, org.apache.commons.logging.impl.SimpleLog.dateFormatter, org.apache.commons.logging.impl.SimpleLog.showShortName, org.apache.commons.logging.impl.SimpleLog.shortLogName, org.apache.commons.logging.impl.SimpleLog.logName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void write(java.lang.StringBuffer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.StringBuffer.toString, java.io.PrintStream.println
        // Доступ к полям: java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean isLevelEnabled(int arg0) {
        // Байткод инструкций: 10
        // Доступ к полям: org.apache.commons.logging.impl.SimpleLog.currentLogLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final void debug(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.logging.impl.SimpleLog.isLevelEnabled, org.apache.commons.logging.impl.SimpleLog.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void debug(java.lang.Object arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.logging.impl.SimpleLog.isLevelEnabled, org.apache.commons.logging.impl.SimpleLog.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void trace(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.logging.impl.SimpleLog.isLevelEnabled, org.apache.commons.logging.impl.SimpleLog.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void trace(java.lang.Object arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.logging.impl.SimpleLog.isLevelEnabled, org.apache.commons.logging.impl.SimpleLog.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void info(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.logging.impl.SimpleLog.isLevelEnabled, org.apache.commons.logging.impl.SimpleLog.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void info(java.lang.Object arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.logging.impl.SimpleLog.isLevelEnabled, org.apache.commons.logging.impl.SimpleLog.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void warn(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.logging.impl.SimpleLog.isLevelEnabled, org.apache.commons.logging.impl.SimpleLog.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void warn(java.lang.Object arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.logging.impl.SimpleLog.isLevelEnabled, org.apache.commons.logging.impl.SimpleLog.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void error(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.logging.impl.SimpleLog.isLevelEnabled, org.apache.commons.logging.impl.SimpleLog.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void error(java.lang.Object arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.logging.impl.SimpleLog.isLevelEnabled, org.apache.commons.logging.impl.SimpleLog.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void fatal(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.logging.impl.SimpleLog.isLevelEnabled, org.apache.commons.logging.impl.SimpleLog.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void fatal(java.lang.Object arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.logging.impl.SimpleLog.isLevelEnabled, org.apache.commons.logging.impl.SimpleLog.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isDebugEnabled() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.logging.impl.SimpleLog.isLevelEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isErrorEnabled() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.logging.impl.SimpleLog.isLevelEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isFatalEnabled() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.logging.impl.SimpleLog.isLevelEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isInfoEnabled() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.logging.impl.SimpleLog.isLevelEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isTraceEnabled() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.logging.impl.SimpleLog.isLevelEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean isWarnEnabled() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.logging.impl.SimpleLog.isLevelEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.lang.ClassLoader getContextClassLoader() {
        // Байткод инструкций: 68
        // Строковые константы: "java.lang.Thread", "getContextClassLoader", "Unexpected InvocationTargetExc..." и еще 1
        // Вызовы методов: org.apache.commons.logging.impl.SimpleLog.class$, java.lang.Class.getMethod, java.lang.Thread.currentThread, java.lang.reflect.Method.invoke, java.lang.reflect.InvocationTargetException.getTargetException и другие...
        // Доступ к полям: org.apache.commons.logging.impl.SimpleLog.class$java$lang$Thread, org.apache.commons.logging.impl.SimpleLog.class$org$apache$commons$logging$impl$SimpleLog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.io.InputStream getResourceAsStream(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.logging.impl.SimpleLog$1.<init>, java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Class class$(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Class.forName, java.lang.Throwable.getMessage, java.lang.NoClassDefFoundError.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.ClassLoader access$000() {
        // Байткод инструкций: 2
        // Вызовы методов: org.apache.commons.logging.impl.SimpleLog.getContextClassLoader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
