package org.apache.logging.log4j.core.layout;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/layout/HtmlLayout.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class HtmlLayout extends org.apache.logging.log4j.core.layout.AbstractStringLayout {

    // ========== ПОЛЯ ==========
    public static final java.lang.String DEFAULT_FONT_FAMILY = "arial,sans-serif";
    private static final java.lang.String TRACE_PREFIX = "<br />&nbsp;&nbsp;&nbsp;&nbsp;";
    private static final java.lang.String REGEXP;
    private static final java.lang.String DEFAULT_TITLE = "Log4j Log Messages";
    private static final java.lang.String DEFAULT_CONTENT_TYPE = "text/html";
    private final long jvmStartTime;
    private final boolean locationInfo;
    private final java.lang.String title;
    private final java.lang.String contentType;
    private final java.lang.String font;
    private final java.lang.String fontSize;
    private final java.lang.String headerSize;

    // ========== МЕТОДЫ ==========

    private HtmlLayout(boolean arg0, java.lang.String arg1, java.lang.String arg2, java.nio.charset.Charset arg3, java.lang.String arg4, java.lang.String arg5, java.lang.String arg6) {
        // Байткод инструкций: 28
        // Вызовы методов: org.apache.logging.log4j.core.layout.AbstractStringLayout.<init>, java.lang.management.ManagementFactory.getRuntimeMXBean, java.lang.management.RuntimeMXBean.getStartTime, org.apache.logging.log4j.core.layout.HtmlLayout.addCharsetToContentType
        // Доступ к полям: org.apache.logging.log4j.core.layout.HtmlLayout.jvmStartTime, org.apache.logging.log4j.core.layout.HtmlLayout.locationInfo, org.apache.logging.log4j.core.layout.HtmlLayout.title, org.apache.logging.log4j.core.layout.HtmlLayout.contentType, org.apache.logging.log4j.core.layout.HtmlLayout.font
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getTitle() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.layout.HtmlLayout.title
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isLocationInfo() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.layout.HtmlLayout.locationInfo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.lang.String addCharsetToContentType(java.lang.String arg0) {
        // Байткод инструкций: 33
        // Строковые константы: "text/html; charset=", "charset", "; charset="
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.core.layout.HtmlLayout.getCharset, java.lang.StringBuilder.toString, java.lang.String.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toSerializable(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 305
        // Строковые константы: "<tr>", "<td>", "</td>" и еще 32
        // Вызовы методов: org.apache.logging.log4j.core.layout.HtmlLayout.getStringBuilder, java.lang.StringBuilder.append, org.apache.logging.log4j.core.LogEvent.getTimeMillis, org.apache.logging.log4j.core.LogEvent.getThreadName, org.apache.logging.log4j.core.util.Transform.escapeHtmlTags и другие...
        // Доступ к полям: org.apache.logging.log4j.util.Strings.LINE_SEPARATOR, org.apache.logging.log4j.core.layout.HtmlLayout.jvmStartTime, org.apache.logging.log4j.Level.DEBUG, org.apache.logging.log4j.Level.WARN, org.apache.logging.log4j.core.layout.HtmlLayout.locationInfo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getContentType() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.layout.HtmlLayout.contentType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void appendThrowableAsHtml(java.lang.Throwable arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 100
        // Строковые константы: "<br />&nbsp;&nbsp;&nbsp;&nbsp;"
        // Вызовы методов: java.io.StringWriter.<init>, java.io.PrintWriter.<init>, java.lang.Throwable.printStackTrace, java.io.PrintWriter.flush, java.io.StringWriter.toString и другие...
        // Доступ к полям: org.apache.logging.log4j.util.Strings.LINE_SEPARATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.StringBuilder appendLs(java.lang.StringBuilder arg0, java.lang.String arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.StringBuilder.append
        // Доступ к полям: org.apache.logging.log4j.util.Strings.LINE_SEPARATOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.StringBuilder append(java.lang.StringBuilder arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getHeader() {
        // Байткод инструкций: 188
        // Строковые константы: "<!DOCTYPE HTML PUBLIC "-//W3C/...", ""http://www.w3.org/TR/html4/lo...", "<html>" и еще 28
        // Вызовы методов: java.lang.StringBuilder.<init>, org.apache.logging.log4j.core.layout.HtmlLayout.append, org.apache.logging.log4j.core.layout.HtmlLayout.appendLs, org.apache.logging.log4j.core.layout.HtmlLayout.getCharset, java.nio.charset.Charset.toString и другие...
        // Доступ к полям: org.apache.logging.log4j.core.layout.HtmlLayout.title, org.apache.logging.log4j.core.layout.HtmlLayout.font, org.apache.logging.log4j.core.layout.HtmlLayout.headerSize, org.apache.logging.log4j.core.layout.HtmlLayout.locationInfo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getFooter() {
        // Байткод инструкций: 24
        // Строковые константы: "</table>", "<br>", "</body></html>"
        // Вызовы методов: java.lang.StringBuilder.<init>, org.apache.logging.log4j.core.layout.HtmlLayout.appendLs, java.lang.StringBuilder.toString, org.apache.logging.log4j.core.layout.HtmlLayout.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.layout.HtmlLayout createLayout(boolean arg0, java.lang.String arg1, java.lang.String arg2, java.nio.charset.Charset arg3, java.lang.String arg4, java.lang.String arg5) {
        // Байткод инструкций: 33
        // Строковые константы: "text/html; charset="
        // Вызовы методов: org.apache.logging.log4j.core.layout.HtmlLayout$FontSize.getFontSize, org.apache.logging.log4j.core.layout.HtmlLayout$FontSize.larger, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.layout.HtmlLayout createDefaultLayout() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.layout.HtmlLayout.newBuilder, org.apache.logging.log4j.core.layout.HtmlLayout$Builder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.layout.HtmlLayout$Builder newBuilder() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.layout.HtmlLayout$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.io.Serializable toSerializable(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.layout.HtmlLayout.toSerializable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    HtmlLayout(boolean arg0, java.lang.String arg1, java.lang.String arg2, java.nio.charset.Charset arg3, java.lang.String arg4, java.lang.String arg5, java.lang.String arg6, org.apache.logging.log4j.core.layout.HtmlLayout$1 arg7) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.core.layout.HtmlLayout.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
