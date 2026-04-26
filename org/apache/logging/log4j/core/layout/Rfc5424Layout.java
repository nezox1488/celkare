package org.apache.logging.log4j.core.layout;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/layout/Rfc5424Layout.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class Rfc5424Layout extends org.apache.logging.log4j.core.layout.AbstractStringLayout {

    // ========== ПОЛЯ ==========
    public static final int DEFAULT_ENTERPRISE_NUMBER = 18060;
    public static final java.lang.String DEFAULT_ID = "Audit";
    public static final java.util.regex.Pattern NEWLINE_PATTERN;
    public static final java.util.regex.Pattern PARAM_VALUE_ESCAPE_PATTERN;
    public static final java.lang.String DEFAULT_MDCID = "mdc";
    private static final java.lang.String LF = "
";
    private static final int TWO_DIGITS = 10;
    private static final int THREE_DIGITS = 100;
    private static final int MILLIS_PER_MINUTE = 60000;
    private static final int MINUTES_PER_HOUR = 60;
    private static final java.lang.String COMPONENT_KEY = "RFC5424-Converter";
    private final org.apache.logging.log4j.core.net.Facility facility;
    private final java.lang.String defaultId;
    private final int enterpriseNumber;
    private final boolean includeMdc;
    private final java.lang.String mdcId;
    private final org.apache.logging.log4j.message.StructuredDataId mdcSdId;
    private final java.lang.String localHostName;
    private final java.lang.String appName;
    private final java.lang.String messageId;
    private final java.lang.String configName;
    private final java.lang.String mdcPrefix;
    private final java.lang.String eventPrefix;
    private final java.util.List mdcExcludes;
    private final java.util.List mdcIncludes;
    private final java.util.List mdcRequired;
    private final org.apache.logging.log4j.core.layout.Rfc5424Layout$ListChecker listChecker;
    private final org.apache.logging.log4j.core.layout.Rfc5424Layout$ListChecker noopChecker;
    private final boolean includeNewLine;
    private final java.lang.String escapeNewLine;
    private final boolean useTlsMessageFormat;
    private long lastTimestamp;
    private java.lang.String timestamppStr;
    private final java.util.List exceptionFormatters;
    private final java.util.Map fieldFormatters;
    private final java.lang.String procId;

    // ========== МЕТОДЫ ==========

    private Rfc5424Layout(org.apache.logging.log4j.core.config.Configuration arg0, org.apache.logging.log4j.core.net.Facility arg1, java.lang.String arg2, int arg3, boolean arg4, boolean arg5, java.lang.String arg6, java.lang.String arg7, java.lang.String arg8, java.lang.String arg9, java.lang.String arg10, java.lang.String arg11, java.lang.String arg12, java.lang.String arg13, java.lang.String arg14, java.nio.charset.Charset arg15, java.lang.String arg16, boolean arg17, org.apache.logging.log4j.core.layout.LoggerFields[] arg18) {
        // Байткод инструкций: 299
        // Строковые константы: "Audit", "-"
        // Числовые константы: -1
        // Вызовы методов: org.apache.logging.log4j.core.layout.AbstractStringLayout.<init>, org.apache.logging.log4j.core.layout.Rfc5424Layout$NoopChecker.<init>, org.apache.logging.log4j.core.layout.Rfc5424Layout.createPatternParser, org.apache.logging.log4j.core.pattern.PatternParser.parse, java.util.regex.Matcher.quoteReplacement и другие...
        // Доступ к полям: org.apache.logging.log4j.core.layout.Rfc5424Layout.noopChecker, org.apache.logging.log4j.core.layout.Rfc5424Layout.lastTimestamp, org.apache.logging.log4j.core.layout.Rfc5424Layout.exceptionFormatters, org.apache.logging.log4j.core.layout.Rfc5424Layout.facility, org.apache.logging.log4j.core.layout.Rfc5424Layout.defaultId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.util.Map createFieldFormatters(org.apache.logging.log4j.core.layout.LoggerFields[] arg0, org.apache.logging.log4j.core.config.Configuration arg1) {
        // Байткод инструкций: 107
        // Вызовы методов: java.util.HashMap.<init>, org.apache.logging.log4j.core.layout.LoggerFields.getSdId, org.apache.logging.log4j.core.layout.LoggerFields.getMap, java.util.Map.isEmpty, org.apache.logging.log4j.core.layout.Rfc5424Layout.createPatternParser и другие...
        // Доступ к полям: org.apache.logging.log4j.core.layout.Rfc5424Layout.mdcSdId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.apache.logging.log4j.core.pattern.PatternParser createPatternParser(org.apache.logging.log4j.core.config.Configuration arg0, java.lang.Class arg1) {
        // Байткод инструкций: 37
        // Строковые константы: "Converter", "RFC5424-Converter", "Converter" и еще 2
        // Вызовы методов: org.apache.logging.log4j.core.pattern.PatternParser.<init>, org.apache.logging.log4j.core.config.Configuration.getComponent, org.apache.logging.log4j.core.config.Configuration.addComponent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map getContentFormat() {
        // Байткод инструкций: 16
        // Строковые константы: "structured", "true", "formatType" и еще 1
        // Вызовы методов: java.util.HashMap.<init>, java.util.Map.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toSerializable(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 63
        // Вызовы методов: org.apache.logging.log4j.core.layout.Rfc5424Layout.getStringBuilder, org.apache.logging.log4j.core.LogEvent.getLevel, org.apache.logging.log4j.core.layout.Rfc5424Layout.appendPriority, org.apache.logging.log4j.core.LogEvent.getTimeMillis, org.apache.logging.log4j.core.layout.Rfc5424Layout.appendTimestamp и другие...
        // Доступ к полям: org.apache.logging.log4j.core.layout.Rfc5424Layout.useTlsMessageFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void appendPriority(java.lang.StringBuilder arg0, org.apache.logging.log4j.Level arg1) {
        // Байткод инструкций: 16
        // Строковые константы: ">1 "
        // Вызовы методов: java.lang.StringBuilder.append, org.apache.logging.log4j.core.net.Priority.getPriority
        // Доступ к полям: org.apache.logging.log4j.core.layout.Rfc5424Layout.facility
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void appendTimestamp(java.lang.StringBuilder arg0, long arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.layout.Rfc5424Layout.computeTimeStampString, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void appendSpace(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void appendHostName(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.StringBuilder.append
        // Доступ к полям: org.apache.logging.log4j.core.layout.Rfc5424Layout.localHostName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void appendAppName(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.StringBuilder.append
        // Доступ к полям: org.apache.logging.log4j.core.layout.Rfc5424Layout.appName, org.apache.logging.log4j.core.layout.Rfc5424Layout.configName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void appendProcessId(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.layout.Rfc5424Layout.getProcId, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void appendMessageId(java.lang.StringBuilder arg0, org.apache.logging.log4j.message.Message arg1) {
        // Байткод инструкций: 37
        // Вызовы методов: org.apache.logging.log4j.message.StructuredDataMessage.getType, java.lang.StringBuilder.append
        // Доступ к полям: org.apache.logging.log4j.core.layout.Rfc5424Layout.messageId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void appendMessage(java.lang.StringBuilder arg0, org.apache.logging.log4j.core.LogEvent arg1) {
        // Байткод инструкций: 78
        // Строковые константы: "\n", "\n"
        // Вызовы методов: org.apache.logging.log4j.core.LogEvent.getMessage, org.apache.logging.log4j.message.Message.getFormat, org.apache.logging.log4j.message.Message.getFormattedMessage, java.lang.String.length, java.lang.StringBuilder.append и другие...
        // Доступ к полям: org.apache.logging.log4j.core.layout.Rfc5424Layout.escapeNewLine, org.apache.logging.log4j.core.layout.Rfc5424Layout.exceptionFormatters, org.apache.logging.log4j.core.layout.Rfc5424Layout.includeNewLine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void appendStructuredElements(java.lang.StringBuilder arg0, org.apache.logging.log4j.core.LogEvent arg1) {
        // Байткод инструкций: 197
        // Вызовы методов: org.apache.logging.log4j.core.LogEvent.getMessage, java.util.Map.isEmpty, java.lang.StringBuilder.append, java.util.HashMap.<init>, org.apache.logging.log4j.core.LogEvent.getContextData и другие...
        // Доступ к полям: org.apache.logging.log4j.core.layout.Rfc5424Layout.fieldFormatters, org.apache.logging.log4j.core.layout.Rfc5424Layout.includeMdc, org.apache.logging.log4j.core.layout.Rfc5424Layout.mdcRequired, org.apache.logging.log4j.core.layout.Rfc5424Layout.mdcSdId, org.apache.logging.log4j.core.layout.Rfc5424Layout.mdcPrefix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.String escapeNewlines(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.regex.Pattern.matcher, java.util.regex.Matcher.replaceAll
        // Доступ к полям: org.apache.logging.log4j.core.layout.Rfc5424Layout.NEWLINE_PATTERN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String getProcId() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.layout.Rfc5424Layout.procId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.List getMdcExcludes() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.layout.Rfc5424Layout.mdcExcludes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.List getMdcIncludes() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.layout.Rfc5424Layout.mdcIncludes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String computeTimeStampString(long arg0) {
        // Байткод инструкций: 210
        // Числовые константы: 60000
        // Вызовы методов: java.lang.StringBuilder.<init>, java.util.GregorianCalendar.<init>, java.util.Calendar.setTimeInMillis, java.util.Calendar.get, java.lang.Integer.toString и другие...
        // Доступ к полям: org.apache.logging.log4j.core.layout.Rfc5424Layout.lastTimestamp, org.apache.logging.log4j.core.layout.Rfc5424Layout.timestamppStr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void pad(int arg0, int arg1, java.lang.StringBuilder arg2) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.StringBuilder.append, java.lang.Integer.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void formatStructuredElement(java.lang.String arg0, java.lang.String arg1, org.apache.logging.log4j.core.layout.Rfc5424Layout$StructuredDataElement arg2, java.lang.StringBuilder arg3, org.apache.logging.log4j.core.layout.Rfc5424Layout$ListChecker arg4) {
        // Байткод инструкций: 49
        // Вызовы методов: org.apache.logging.log4j.core.layout.Rfc5424Layout$StructuredDataElement.discard, java.lang.StringBuilder.append, org.apache.logging.log4j.message.StructuredDataId.toString, java.lang.String.equals, org.apache.logging.log4j.core.layout.Rfc5424Layout$StructuredDataElement.getFields
        // Доступ к полям: org.apache.logging.log4j.core.layout.Rfc5424Layout.defaultId, org.apache.logging.log4j.core.layout.Rfc5424Layout.mdcSdId, org.apache.logging.log4j.core.layout.Rfc5424Layout.noopChecker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.String getId(org.apache.logging.log4j.message.StructuredDataId arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: java.lang.StringBuilder.<init>, org.apache.logging.log4j.message.StructuredDataId.getName, java.lang.StringBuilder.append, org.apache.logging.log4j.message.StructuredDataId.getEnterpriseNumber, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.logging.log4j.core.layout.Rfc5424Layout.defaultId, org.apache.logging.log4j.core.layout.Rfc5424Layout.enterpriseNumber
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void checkRequired(java.util.Map arg0) {
        // Байткод инструкций: 40
        // Строковые константы: "Required key ", " is missing from the "
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map.get, java.lang.StringBuilder.<init>
        // Доступ к полям: org.apache.logging.log4j.core.layout.Rfc5424Layout.mdcRequired, org.apache.logging.log4j.core.layout.Rfc5424Layout.mdcId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void appendMap(java.lang.String arg0, java.util.Map arg1, java.lang.StringBuilder arg2, org.apache.logging.log4j.core.layout.Rfc5424Layout$ListChecker arg3) {
        // Байткод инструкций: 66
        // Вызовы методов: java.util.TreeMap.<init>, java.util.SortedMap.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: org.apache.logging.log4j.core.layout.Rfc5424Layout.escapeNewLine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.String escapeSDParams(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "\\$0"
        // Вызовы методов: java.util.regex.Pattern.matcher, java.util.regex.Matcher.replaceAll
        // Доступ к полям: org.apache.logging.log4j.core.layout.Rfc5424Layout.PARAM_VALUE_ESCAPE_PATTERN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 57
        // Строковые константы: "facility=", " appName=", " defaultId=" и еще 4
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.core.net.Facility.name, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.logging.log4j.core.layout.Rfc5424Layout.facility, org.apache.logging.log4j.core.layout.Rfc5424Layout.appName, org.apache.logging.log4j.core.layout.Rfc5424Layout.defaultId, org.apache.logging.log4j.core.layout.Rfc5424Layout.enterpriseNumber, org.apache.logging.log4j.core.layout.Rfc5424Layout.includeNewLine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.layout.Rfc5424Layout createLayout(org.apache.logging.log4j.core.net.Facility arg0, java.lang.String arg1, int arg2, boolean arg3, java.lang.String arg4, java.lang.String arg5, java.lang.String arg6, boolean arg7, java.lang.String arg8, java.lang.String arg9, java.lang.String arg10, java.lang.String arg11, java.lang.String arg12, java.lang.String arg13, java.lang.String arg14, boolean arg15, org.apache.logging.log4j.core.layout.LoggerFields[] arg16, org.apache.logging.log4j.core.config.Configuration arg17) {
        // Байткод инструкций: 33
        // Строковые константы: "mdcIncludes and mdcExcludes ar..."
        // Вызовы методов: org.apache.logging.log4j.Logger.error, org.apache.logging.log4j.core.layout.Rfc5424Layout.<init>
        // Доступ к полям: org.apache.logging.log4j.core.layout.Rfc5424Layout.LOGGER, java.nio.charset.StandardCharsets.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.net.Facility getFacility() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.layout.Rfc5424Layout.facility
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.io.Serializable toSerializable(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.layout.Rfc5424Layout.toSerializable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.List access$300(org.apache.logging.log4j.core.layout.Rfc5424Layout arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.layout.Rfc5424Layout.mdcIncludes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.List access$400(org.apache.logging.log4j.core.layout.Rfc5424Layout arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.layout.Rfc5424Layout.mdcExcludes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
