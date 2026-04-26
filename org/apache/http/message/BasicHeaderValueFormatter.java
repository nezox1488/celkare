package org.apache.http.message;

// Декомпилировано с демаппингом из: org/apache/http/message/BasicHeaderValueFormatter.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class BasicHeaderValueFormatter implements org.apache.http.message.HeaderValueFormatter {

    // ========== ПОЛЯ ==========
    public static final org.apache.http.message.BasicHeaderValueFormatter DEFAULT;
    public static final org.apache.http.message.BasicHeaderValueFormatter INSTANCE;
    public static final java.lang.String SEPARATORS = " ;,:@()<>\"/[]?={}	";
    public static final java.lang.String UNSAFE_CHARS = ""\";

    // ========== МЕТОДЫ ==========

    public BasicHeaderValueFormatter() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String formatElements(org.apache.http.HeaderElement[] arg0, boolean arg1, org.apache.http.message.HeaderValueFormatter arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.http.message.HeaderValueFormatter.formatElements, org.apache.http.util.CharArrayBuffer.toString
        // Доступ к полям: org.apache.http.message.BasicHeaderValueFormatter.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.util.CharArrayBuffer formatElements(org.apache.http.util.CharArrayBuffer arg0, org.apache.http.HeaderElement[] arg1, boolean arg2) {
        // Байткод инструкций: 49
        // Строковые константы: "Header element array", ", "
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.message.BasicHeaderValueFormatter.estimateElementsLen, org.apache.http.util.CharArrayBuffer.<init>, org.apache.http.util.CharArrayBuffer.ensureCapacity, org.apache.http.util.CharArrayBuffer.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected int estimateElementsLen(org.apache.http.HeaderElement[] arg0) {
        // Байткод инструкций: 43
        // Вызовы методов: org.apache.http.message.BasicHeaderValueFormatter.estimateHeaderElementLen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.String formatHeaderElement(org.apache.http.HeaderElement arg0, boolean arg1, org.apache.http.message.HeaderValueFormatter arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.http.message.HeaderValueFormatter.formatHeaderElement, org.apache.http.util.CharArrayBuffer.toString
        // Доступ к полям: org.apache.http.message.BasicHeaderValueFormatter.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.util.CharArrayBuffer formatHeaderElement(org.apache.http.util.CharArrayBuffer arg0, org.apache.http.HeaderElement arg1, boolean arg2) {
        // Байткод инструкций: 68
        // Строковые константы: "Header element", "; "
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.message.BasicHeaderValueFormatter.estimateHeaderElementLen, org.apache.http.util.CharArrayBuffer.<init>, org.apache.http.util.CharArrayBuffer.ensureCapacity, org.apache.http.HeaderElement.getName и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected int estimateHeaderElementLen(org.apache.http.HeaderElement arg0) {
        // Байткод инструкций: 48
        // Вызовы методов: org.apache.http.HeaderElement.getName, java.lang.String.length, org.apache.http.HeaderElement.getValue, org.apache.http.HeaderElement.getParameterCount, org.apache.http.HeaderElement.getParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.String formatParameters(org.apache.http.NameValuePair[] arg0, boolean arg1, org.apache.http.message.HeaderValueFormatter arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.http.message.HeaderValueFormatter.formatParameters, org.apache.http.util.CharArrayBuffer.toString
        // Доступ к полям: org.apache.http.message.BasicHeaderValueFormatter.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.util.CharArrayBuffer formatParameters(org.apache.http.util.CharArrayBuffer arg0, org.apache.http.NameValuePair[] arg1, boolean arg2) {
        // Байткод инструкций: 49
        // Строковые константы: "Header parameter array", "; "
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.message.BasicHeaderValueFormatter.estimateParametersLen, org.apache.http.util.CharArrayBuffer.<init>, org.apache.http.util.CharArrayBuffer.ensureCapacity, org.apache.http.util.CharArrayBuffer.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected int estimateParametersLen(org.apache.http.NameValuePair[] arg0) {
        // Байткод инструкций: 43
        // Вызовы методов: org.apache.http.message.BasicHeaderValueFormatter.estimateNameValuePairLen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.String formatNameValuePair(org.apache.http.NameValuePair arg0, boolean arg1, org.apache.http.message.HeaderValueFormatter arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.http.message.HeaderValueFormatter.formatNameValuePair, org.apache.http.util.CharArrayBuffer.toString
        // Доступ к полям: org.apache.http.message.BasicHeaderValueFormatter.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.util.CharArrayBuffer formatNameValuePair(org.apache.http.util.CharArrayBuffer arg0, org.apache.http.NameValuePair arg1, boolean arg2) {
        // Байткод инструкций: 43
        // Строковые константы: "Name / value pair"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.message.BasicHeaderValueFormatter.estimateNameValuePairLen, org.apache.http.util.CharArrayBuffer.<init>, org.apache.http.util.CharArrayBuffer.ensureCapacity, org.apache.http.NameValuePair.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected int estimateNameValuePairLen(org.apache.http.NameValuePair arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: org.apache.http.NameValuePair.getName, java.lang.String.length, org.apache.http.NameValuePair.getValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void doFormatValue(org.apache.http.util.CharArrayBuffer arg0, java.lang.String arg1, boolean arg2) {
        // Байткод инструкций: 60
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, org.apache.http.message.BasicHeaderValueFormatter.isSeparator, org.apache.http.util.CharArrayBuffer.append, org.apache.http.message.BasicHeaderValueFormatter.isUnsafe и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean isSeparator(char arg0) {
        // Байткод инструкций: 10
        // Строковые константы: " ;,:@()<>\"/[]?={}	"
        // Вызовы методов: java.lang.String.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean isUnsafe(char arg0) {
        // Байткод инструкций: 10
        // Строковые константы: ""\"
        // Вызовы методов: java.lang.String.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
