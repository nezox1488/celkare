package org.apache.logging.log4j.core.appender;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/SocketAppender$AbstractBuilder.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class SocketAppender$AbstractBuilder extends org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender$Builder {

    // ========== ПОЛЯ ==========
    private boolean advertise;
    private int connectTimeoutMillis;
    private java.lang.String host;
    private boolean immediateFail;
    private int port;
    private org.apache.logging.log4j.core.net.Protocol protocol;
    private int reconnectDelayMillis;
    private org.apache.logging.log4j.core.net.SocketOptions socketOptions;
    private org.apache.logging.log4j.core.net.ssl.SslConfiguration sslConfiguration;

    // ========== МЕТОДЫ ==========

    public SocketAppender$AbstractBuilder() {
        // Байткод инструкций: 12
        // Строковые константы: "localhost"
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender$Builder.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.SocketAppender$AbstractBuilder.host, org.apache.logging.log4j.core.appender.SocketAppender$AbstractBuilder.immediateFail, org.apache.logging.log4j.core.net.Protocol.TCP, org.apache.logging.log4j.core.appender.SocketAppender$AbstractBuilder.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getAdvertise() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.SocketAppender$AbstractBuilder.advertise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getConnectTimeoutMillis() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.SocketAppender$AbstractBuilder.connectTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getHost() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.SocketAppender$AbstractBuilder.host
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getPort() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.SocketAppender$AbstractBuilder.port
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public org.apache.logging.log4j.core.net.Protocol getProtocol() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.SocketAppender$AbstractBuilder.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.net.ssl.SslConfiguration getSslConfiguration() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.SocketAppender$AbstractBuilder.sslConfiguration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean getImmediateFail() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.SocketAppender$AbstractBuilder.immediateFail
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.logging.log4j.core.appender.SocketAppender$AbstractBuilder withAdvertise(boolean arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.SocketAppender$AbstractBuilder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.SocketAppender$AbstractBuilder.advertise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.SocketAppender$AbstractBuilder withConnectTimeoutMillis(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.SocketAppender$AbstractBuilder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.SocketAppender$AbstractBuilder.connectTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.SocketAppender$AbstractBuilder withHost(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.SocketAppender$AbstractBuilder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.SocketAppender$AbstractBuilder.host
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.SocketAppender$AbstractBuilder withImmediateFail(boolean arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.SocketAppender$AbstractBuilder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.SocketAppender$AbstractBuilder.immediateFail
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.SocketAppender$AbstractBuilder withPort(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.SocketAppender$AbstractBuilder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.SocketAppender$AbstractBuilder.port
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.SocketAppender$AbstractBuilder withProtocol(org.apache.logging.log4j.core.net.Protocol arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.SocketAppender$AbstractBuilder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.SocketAppender$AbstractBuilder.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.SocketAppender$AbstractBuilder withReconnectDelayMillis(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.SocketAppender$AbstractBuilder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.SocketAppender$AbstractBuilder.reconnectDelayMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.SocketAppender$AbstractBuilder withSocketOptions(org.apache.logging.log4j.core.net.SocketOptions arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.SocketAppender$AbstractBuilder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.SocketAppender$AbstractBuilder.socketOptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.SocketAppender$AbstractBuilder withSslConfiguration(org.apache.logging.log4j.core.net.ssl.SslConfiguration arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.SocketAppender$AbstractBuilder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.SocketAppender$AbstractBuilder.sslConfiguration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getReconnectDelayMillis() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.SocketAppender$AbstractBuilder.reconnectDelayMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public org.apache.logging.log4j.core.net.SocketOptions getSocketOptions() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.SocketAppender$AbstractBuilder.socketOptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
