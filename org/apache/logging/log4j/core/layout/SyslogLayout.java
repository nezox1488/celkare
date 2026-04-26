package org.apache.logging.log4j.core.layout;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/layout/SyslogLayout.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class SyslogLayout extends org.apache.logging.log4j.core.layout.AbstractStringLayout {

    // ========== ПОЛЯ ==========
    public static final java.util.regex.Pattern NEWLINE_PATTERN;
    private final org.apache.logging.log4j.core.net.Facility facility;
    private final boolean includeNewLine;
    private final java.lang.String escapeNewLine;
    private final java.text.SimpleDateFormat dateFormat;
    private final java.lang.String localHostname;

    // ========== МЕТОДЫ ==========

    public static org.apache.logging.log4j.core.layout.SyslogLayout$Builder newBuilder() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.layout.SyslogLayout$Builder.<init>, org.apache.logging.log4j.core.layout.SyslogLayout$Builder.asBuilder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected SyslogLayout(org.apache.logging.log4j.core.net.Facility arg0, boolean arg1, java.lang.String arg2, java.nio.charset.Charset arg3) {
        // Байткод инструкций: 30
        // Строковые константы: "MMM dd HH:mm:ss"
        // Вызовы методов: org.apache.logging.log4j.core.layout.AbstractStringLayout.<init>, java.text.SimpleDateFormat.<init>, org.apache.logging.log4j.core.util.NetUtils.getLocalHostname, java.util.regex.Matcher.quoteReplacement
        // Доступ к полям: java.util.Locale.ENGLISH, org.apache.logging.log4j.core.layout.SyslogLayout.dateFormat, org.apache.logging.log4j.core.layout.SyslogLayout.localHostname, org.apache.logging.log4j.core.layout.SyslogLayout.facility, org.apache.logging.log4j.core.layout.SyslogLayout.includeNewLine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toSerializable(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 67
        // Вызовы методов: org.apache.logging.log4j.core.layout.SyslogLayout.getStringBuilder, java.lang.StringBuilder.append, org.apache.logging.log4j.core.LogEvent.getLevel, org.apache.logging.log4j.core.net.Priority.getPriority, org.apache.logging.log4j.core.LogEvent.getTimeMillis и другие...
        // Доступ к полям: org.apache.logging.log4j.core.layout.SyslogLayout.facility, org.apache.logging.log4j.core.layout.SyslogLayout.localHostname, org.apache.logging.log4j.core.layout.SyslogLayout.escapeNewLine, org.apache.logging.log4j.core.layout.SyslogLayout.NEWLINE_PATTERN, org.apache.logging.log4j.core.layout.SyslogLayout.includeNewLine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private synchronized void addDate(long arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.StringBuilder.length, java.util.Date.<init>, java.text.SimpleDateFormat.format, java.lang.StringBuilder.append, java.lang.StringBuilder.charAt
        // Доступ к полям: org.apache.logging.log4j.core.layout.SyslogLayout.dateFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Map getContentFormat() {
        // Байткод инструкций: 28
        // Строковые константы: "structured", "false", "formatType" и еще 4
        // Вызовы методов: java.util.HashMap.<init>, java.util.Map.put, java.text.SimpleDateFormat.toPattern
        // Доступ к полям: org.apache.logging.log4j.core.layout.SyslogLayout.dateFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.layout.SyslogLayout createLayout(org.apache.logging.log4j.core.net.Facility arg0, boolean arg1, java.lang.String arg2, java.nio.charset.Charset arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.core.layout.SyslogLayout.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.net.Facility getFacility() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.layout.SyslogLayout.facility
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.io.Serializable toSerializable(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.layout.SyslogLayout.toSerializable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
