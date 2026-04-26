package org.apache.logging.log4j.core.appender;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/SocketAppender.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class SocketAppender extends org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender {

    // ========== ПОЛЯ ==========
    private final java.lang.Object advertisement;
    private final org.apache.logging.log4j.core.net.Advertiser advertiser;

    // ========== МЕТОДЫ ==========

    public static org.apache.logging.log4j.core.appender.SocketAppender$Builder newBuilder() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.appender.SocketAppender$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected SocketAppender(java.lang.String arg0, org.apache.logging.log4j.core.Layout arg1, org.apache.logging.log4j.core.Filter arg2, org.apache.logging.log4j.core.net.AbstractSocketManager arg3, boolean arg4, boolean arg5, org.apache.logging.log4j.core.net.Advertiser arg6) {
        // Байткод инструкций: 46
        // Строковые константы: "contentType", "name"
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender.<init>, org.apache.logging.log4j.core.Layout.getContentFormat, java.util.HashMap.<init>, org.apache.logging.log4j.core.net.AbstractSocketManager.getContentFormat, java.util.Map.putAll
        // Доступ к полям: org.apache.logging.log4j.core.appender.SocketAppender.advertisement, org.apache.logging.log4j.core.appender.SocketAppender.advertiser
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean stop(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: org.apache.logging.log4j.core.appender.SocketAppender.setStopping, org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender.stop, org.apache.logging.log4j.core.net.Advertiser.unadvertise, org.apache.logging.log4j.core.appender.SocketAppender.setStopped
        // Доступ к полям: org.apache.logging.log4j.core.appender.SocketAppender.advertiser, org.apache.logging.log4j.core.appender.SocketAppender.advertisement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static org.apache.logging.log4j.core.appender.SocketAppender createAppender(java.lang.String arg0, int arg1, org.apache.logging.log4j.core.net.Protocol arg2, org.apache.logging.log4j.core.net.ssl.SslConfiguration arg3, int arg4, int arg5, boolean arg6, java.lang.String arg7, boolean arg8, boolean arg9, org.apache.logging.log4j.core.Layout arg10, org.apache.logging.log4j.core.Filter arg11, boolean arg12, org.apache.logging.log4j.core.config.Configuration arg13) {
        // Байткод инструкций: 42
        // Вызовы методов: org.apache.logging.log4j.core.appender.SocketAppender.newBuilder, org.apache.logging.log4j.core.appender.SocketAppender$Builder.withAdvertise, org.apache.logging.log4j.core.appender.SocketAppender$Builder.setConfiguration, org.apache.logging.log4j.core.appender.SocketAppender$Builder.withConnectTimeoutMillis, org.apache.logging.log4j.core.appender.SocketAppender$Builder.withFilter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.appender.SocketAppender createAppender(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, org.apache.logging.log4j.core.net.ssl.SslConfiguration arg3, int arg4, java.lang.String arg5, java.lang.String arg6, java.lang.String arg7, java.lang.String arg8, java.lang.String arg9, org.apache.logging.log4j.core.Layout arg10, org.apache.logging.log4j.core.Filter arg11, java.lang.String arg12, org.apache.logging.log4j.core.config.Configuration arg13) {
        // Байткод инструкций: 48
        // Вызовы методов: org.apache.logging.log4j.core.util.Booleans.parseBoolean, java.lang.Boolean.parseBoolean, org.apache.logging.log4j.core.appender.AbstractAppender.parseInt, org.apache.logging.log4j.core.net.Protocol.valueOf, org.apache.logging.log4j.core.appender.SocketAppender.createAppender
        // Доступ к полям: org.apache.logging.log4j.core.net.Protocol.UDP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static org.apache.logging.log4j.core.net.AbstractSocketManager createSocketManager(java.lang.String arg0, org.apache.logging.log4j.core.net.Protocol arg1, java.lang.String arg2, int arg3, int arg4, org.apache.logging.log4j.core.net.ssl.SslConfiguration arg5, int arg6, boolean arg7, org.apache.logging.log4j.core.Layout arg8, int arg9) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.logging.log4j.core.appender.SocketAppender.createSocketManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static org.apache.logging.log4j.core.net.AbstractSocketManager createSocketManager(java.lang.String arg0, org.apache.logging.log4j.core.net.Protocol arg1, java.lang.String arg2, int arg3, int arg4, org.apache.logging.log4j.core.net.ssl.SslConfiguration arg5, int arg6, boolean arg7, org.apache.logging.log4j.core.Layout arg8, int arg9, org.apache.logging.log4j.core.net.SocketOptions arg10) {
        // Байткод инструкций: 61
        // Строковые константы: "Appender {} ignoring SSL confi..."
        // Вызовы методов: org.apache.logging.log4j.Logger.info, org.apache.logging.log4j.core.net.Protocol.ordinal, org.apache.logging.log4j.core.net.TcpSocketManager.getSocketManager, org.apache.logging.log4j.core.net.DatagramSocketManager.getSocketManager, org.apache.logging.log4j.core.net.SslSocketManager.getSocketManager и другие...
        // Доступ к полям: org.apache.logging.log4j.core.net.Protocol.TCP, org.apache.logging.log4j.core.net.Protocol.SSL, org.apache.logging.log4j.core.appender.SocketAppender.LOGGER, org.apache.logging.log4j.core.appender.SocketAppender$1.$SwitchMap$org$apache$logging$log4j$core$net$Protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void directEncodeEvent(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.appender.SocketAppender.writeByteArrayToManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static org.apache.logging.log4j.Logger access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.appender.SocketAppender.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
