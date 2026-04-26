package org.apache.logging.log4j.core.appender;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/SyslogAppender$Builder.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class SyslogAppender$Builder extends org.apache.logging.log4j.core.appender.SocketAppender$AbstractBuilder implements org.apache.logging.log4j.core.util.Builder {

    // ========== ПОЛЯ ==========
    private org.apache.logging.log4j.core.net.Facility facility;
    private java.lang.String field4;
    private int enterpriseNumber;
    private boolean includeMdc;
    private java.lang.String mdcId;
    private java.lang.String mdcPrefix;
    private java.lang.String eventPrefix;
    private boolean newLine;
    private java.lang.String escapeNL;
    private java.lang.String appName;
    private java.lang.String msgId;
    private java.lang.String excludes;
    private java.lang.String includes;
    private java.lang.String required;
    private java.lang.String format;
    private java.nio.charset.Charset charsetName;
    private java.lang.String exceptionPattern;
    private org.apache.logging.log4j.core.layout.LoggerFields[] loggerFields;

    // ========== МЕТОДЫ ==========

    public SyslogAppender$Builder() {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.core.appender.SocketAppender$AbstractBuilder.<init>
        // Доступ к полям: org.apache.logging.log4j.core.net.Facility.LOCAL0, org.apache.logging.log4j.core.appender.SyslogAppender$Builder.facility, org.apache.logging.log4j.core.appender.SyslogAppender$Builder.enterpriseNumber, org.apache.logging.log4j.core.appender.SyslogAppender$Builder.includeMdc, java.nio.charset.StandardCharsets.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.appender.SyslogAppender build() {
        // Байткод инструкций: 137
        // Строковые константы: "RFC5424", "No name provided for SyslogApp..."
        // Вызовы методов: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.getProtocol, org.apache.logging.log4j.core.appender.SyslogAppender$Builder.getSslConfiguration, org.apache.logging.log4j.core.appender.SyslogAppender$Builder.getConfiguration, org.apache.logging.log4j.core.appender.SyslogAppender$Builder.getLayout, java.lang.String.equalsIgnoreCase и другие...
        // Доступ к полям: org.apache.logging.log4j.core.net.Protocol.SSL, org.apache.logging.log4j.core.appender.SyslogAppender$Builder.format, org.apache.logging.log4j.core.appender.SyslogAppender$Builder.facility, org.apache.logging.log4j.core.appender.SyslogAppender$Builder.id, org.apache.logging.log4j.core.appender.SyslogAppender$Builder.enterpriseNumber
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.net.Facility getFacility() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.facility
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getId() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getEnterpriseNumber() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.enterpriseNumber
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isIncludeMdc() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.includeMdc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String getMdcId() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.mdcId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getMdcPrefix() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.mdcPrefix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getEventPrefix() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.eventPrefix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isNewLine() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.newLine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String getEscapeNL() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.escapeNL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getAppName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.appName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getMsgId() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.msgId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getExcludes() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.excludes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getIncludes() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.includes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getRequired() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.required
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getFormat() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.charset.Charset getCharsetName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.charsetName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getExceptionPattern() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.exceptionPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.layout.LoggerFields[] getLoggerFields() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.loggerFields
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.SyslogAppender$Builder setFacility(org.apache.logging.log4j.core.net.Facility arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.facility
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.SyslogAppender$Builder setId(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.SyslogAppender$Builder setEnterpriseNumber(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.enterpriseNumber
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.SyslogAppender$Builder setIncludeMdc(boolean arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.includeMdc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.SyslogAppender$Builder setMdcId(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.mdcId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.SyslogAppender$Builder setMdcPrefix(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.mdcPrefix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.SyslogAppender$Builder setEventPrefix(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.eventPrefix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.SyslogAppender$Builder setNewLine(boolean arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.newLine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.SyslogAppender$Builder setEscapeNL(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.escapeNL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.SyslogAppender$Builder setAppName(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.appName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.SyslogAppender$Builder setMsgId(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.msgId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.SyslogAppender$Builder setExcludes(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.excludes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.SyslogAppender$Builder setIncludes(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.includes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.SyslogAppender$Builder setRequired(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.required
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.SyslogAppender$Builder setFormat(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.SyslogAppender$Builder setCharsetName(java.nio.charset.Charset arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.charsetName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.SyslogAppender$Builder setExceptionPattern(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.exceptionPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.SyslogAppender$Builder setLoggerFields(org.apache.logging.log4j.core.layout.LoggerFields[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.loggerFields
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object build() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.appender.SyslogAppender$Builder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
