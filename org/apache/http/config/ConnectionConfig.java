package org.apache.http.config;

// Декомпилировано с демаппингом из: org/apache/http/config/ConnectionConfig.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class ConnectionConfig implements java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    public static final org.apache.http.config.ConnectionConfig DEFAULT;
    private final int bufferSize;
    private final int fragmentSizeHint;
    private final java.nio.charset.Charset charset;
    private final java.nio.charset.CodingErrorAction malformedInputAction;
    private final java.nio.charset.CodingErrorAction unmappableInputAction;
    private final org.apache.http.config.MessageConstraints messageConstraints;

    // ========== МЕТОДЫ ==========

    ConnectionConfig(int arg0, int arg1, java.nio.charset.Charset arg2, java.nio.charset.CodingErrorAction arg3, java.nio.charset.CodingErrorAction arg4, org.apache.http.config.MessageConstraints arg5) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.config.ConnectionConfig.bufferSize, org.apache.http.config.ConnectionConfig.fragmentSizeHint, org.apache.http.config.ConnectionConfig.charset, org.apache.http.config.ConnectionConfig.malformedInputAction, org.apache.http.config.ConnectionConfig.unmappableInputAction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getBufferSize() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.config.ConnectionConfig.bufferSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getFragmentSizeHint() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.config.ConnectionConfig.fragmentSizeHint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.nio.charset.Charset getCharset() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.config.ConnectionConfig.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.charset.CodingErrorAction getMalformedInputAction() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.config.ConnectionConfig.malformedInputAction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.charset.CodingErrorAction getUnmappableInputAction() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.config.ConnectionConfig.unmappableInputAction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.config.MessageConstraints getMessageConstraints() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.config.ConnectionConfig.messageConstraints
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.config.ConnectionConfig clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Object.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 41
        // Строковые константы: "[bufferSize=", ", fragmentSizeHint=", ", charset=" и еще 4
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.http.config.ConnectionConfig.bufferSize, org.apache.http.config.ConnectionConfig.fragmentSizeHint, org.apache.http.config.ConnectionConfig.charset, org.apache.http.config.ConnectionConfig.malformedInputAction, org.apache.http.config.ConnectionConfig.unmappableInputAction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.http.config.ConnectionConfig$Builder custom() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.config.ConnectionConfig$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.http.config.ConnectionConfig$Builder copy(org.apache.http.config.ConnectionConfig arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "Connection config"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.config.ConnectionConfig$Builder.<init>, org.apache.http.config.ConnectionConfig.getCharset, org.apache.http.config.ConnectionConfig$Builder.setCharset, org.apache.http.config.ConnectionConfig.getMalformedInputAction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.http.config.ConnectionConfig.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
