package org.apache.http.message;

// Декомпилировано с демаппингом из: org/apache/http/message/BasicLineFormatter.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class BasicLineFormatter implements org.apache.http.message.LineFormatter {

    // ========== ПОЛЯ ==========
    public static final org.apache.http.message.BasicLineFormatter DEFAULT;
    public static final org.apache.http.message.BasicLineFormatter INSTANCE;

    // ========== МЕТОДЫ ==========

    public BasicLineFormatter() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected org.apache.http.util.CharArrayBuffer initBuffer(org.apache.http.util.CharArrayBuffer arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.http.util.CharArrayBuffer.clear, org.apache.http.util.CharArrayBuffer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String formatProtocolVersion(org.apache.http.ProtocolVersion arg0, org.apache.http.message.LineFormatter arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.message.LineFormatter.appendProtocolVersion, org.apache.http.util.CharArrayBuffer.toString
        // Доступ к полям: org.apache.http.message.BasicLineFormatter.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.util.CharArrayBuffer appendProtocolVersion(org.apache.http.util.CharArrayBuffer arg0, org.apache.http.ProtocolVersion arg1) {
        // Байткод инструкций: 45
        // Строковые константы: "Protocol version"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.message.BasicLineFormatter.estimateProtocolVersionLen, org.apache.http.util.CharArrayBuffer.<init>, org.apache.http.util.CharArrayBuffer.ensureCapacity, org.apache.http.ProtocolVersion.getProtocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected int estimateProtocolVersionLen(org.apache.http.ProtocolVersion arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.ProtocolVersion.getProtocol, java.lang.String.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.String formatRequestLine(org.apache.http.RequestLine arg0, org.apache.http.message.LineFormatter arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.message.LineFormatter.formatRequestLine, org.apache.http.util.CharArrayBuffer.toString
        // Доступ к полям: org.apache.http.message.BasicLineFormatter.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.util.CharArrayBuffer formatRequestLine(org.apache.http.util.CharArrayBuffer arg0, org.apache.http.RequestLine arg1) {
        // Байткод инструкций: 14
        // Строковые константы: "Request line"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.message.BasicLineFormatter.initBuffer, org.apache.http.message.BasicLineFormatter.doFormatRequestLine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void doFormatRequestLine(org.apache.http.util.CharArrayBuffer arg0, org.apache.http.RequestLine arg1) {
        // Байткод инструкций: 43
        // Вызовы методов: org.apache.http.RequestLine.getMethod, org.apache.http.RequestLine.getUri, java.lang.String.length, org.apache.http.RequestLine.getProtocolVersion, org.apache.http.message.BasicLineFormatter.estimateProtocolVersionLen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String formatStatusLine(org.apache.http.StatusLine arg0, org.apache.http.message.LineFormatter arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.message.LineFormatter.formatStatusLine, org.apache.http.util.CharArrayBuffer.toString
        // Доступ к полям: org.apache.http.message.BasicLineFormatter.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.util.CharArrayBuffer formatStatusLine(org.apache.http.util.CharArrayBuffer arg0, org.apache.http.StatusLine arg1) {
        // Байткод инструкций: 14
        // Строковые константы: "Status line"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.message.BasicLineFormatter.initBuffer, org.apache.http.message.BasicLineFormatter.doFormatStatusLine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void doFormatStatusLine(org.apache.http.util.CharArrayBuffer arg0, org.apache.http.StatusLine arg1) {
        // Байткод инструкций: 49
        // Вызовы методов: org.apache.http.StatusLine.getProtocolVersion, org.apache.http.message.BasicLineFormatter.estimateProtocolVersionLen, org.apache.http.StatusLine.getReasonPhrase, java.lang.String.length, org.apache.http.util.CharArrayBuffer.ensureCapacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String formatHeader(org.apache.http.Header arg0, org.apache.http.message.LineFormatter arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.message.LineFormatter.formatHeader, org.apache.http.util.CharArrayBuffer.toString
        // Доступ к полям: org.apache.http.message.BasicLineFormatter.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.util.CharArrayBuffer formatHeader(org.apache.http.util.CharArrayBuffer arg0, org.apache.http.Header arg1) {
        // Байткод инструкций: 24
        // Строковые константы: "Header"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.FormattedHeader.getBuffer, org.apache.http.message.BasicLineFormatter.initBuffer, org.apache.http.message.BasicLineFormatter.doFormatHeader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void doFormatHeader(org.apache.http.util.CharArrayBuffer arg0, org.apache.http.Header arg1) {
        // Байткод инструкций: 35
        // Строковые константы: ": "
        // Вызовы методов: org.apache.http.Header.getName, org.apache.http.Header.getValue, java.lang.String.length, org.apache.http.util.CharArrayBuffer.ensureCapacity, org.apache.http.util.CharArrayBuffer.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
