package org.apache.http.params;

// Декомпилировано с демаппингом из: org/apache/http/params/HttpParamConfig.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public final class HttpParamConfig {

    // ========== МЕТОДЫ ==========

    private HttpParamConfig() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.http.config.SocketConfig getSocketConfig(org.apache.http.params.HttpParams arg0) {
        // Байткод инструкций: 28
        // Строковые константы: "http.socket.timeout", "http.socket.reuseaddr", "http.socket.keepalive" и еще 2
        // Вызовы методов: org.apache.http.config.SocketConfig.custom, org.apache.http.params.HttpParams.getIntParameter, org.apache.http.config.SocketConfig$Builder.setSoTimeout, org.apache.http.params.HttpParams.getBooleanParameter, org.apache.http.config.SocketConfig$Builder.setSoReuseAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.http.config.MessageConstraints getMessageConstraints(org.apache.http.params.HttpParams arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "http.connection.max-header-cou...", "http.connection.max-line-lengt..."
        // Вызовы методов: org.apache.http.config.MessageConstraints.custom, org.apache.http.params.HttpParams.getIntParameter, org.apache.http.config.MessageConstraints$Builder.setMaxHeaderCount, org.apache.http.config.MessageConstraints$Builder.setMaxLineLength, org.apache.http.config.MessageConstraints$Builder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.http.config.ConnectionConfig getConnectionConfig(org.apache.http.params.HttpParams arg0) {
        // Байткод инструкций: 32
        // Строковые константы: "http.protocol.element-charset", "http.malformed.input.action", "http.unmappable.input.action"
        // Вызовы методов: org.apache.http.params.HttpParamConfig.getMessageConstraints, org.apache.http.params.HttpParams.getParameter, org.apache.http.config.ConnectionConfig.custom, java.nio.charset.Charset.forName, org.apache.http.config.ConnectionConfig$Builder.setCharset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
