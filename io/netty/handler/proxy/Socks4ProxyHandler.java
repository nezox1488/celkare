package io.netty.handler.proxy;

// Декомпилировано с демаппингом из: io/netty/handler/proxy/Socks4ProxyHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class Socks4ProxyHandler extends io.netty.handler.proxy.ProxyHandler {

    // ========== ПОЛЯ ==========
    private static final java.lang.String PROTOCOL = "socks4";
    private static final java.lang.String AUTH_USERNAME = "username";
    private final java.lang.String username;
    private java.lang.String decoderName;
    private java.lang.String encoderName;

    // ========== МЕТОДЫ ==========

    public Socks4ProxyHandler(java.net.SocketAddress arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.proxy.Socks4ProxyHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Socks4ProxyHandler(java.net.SocketAddress arg0, java.lang.String arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.proxy.ProxyHandler.<init>, java.lang.String.isEmpty
        // Доступ к полям: io.netty.handler.proxy.Socks4ProxyHandler.username
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String protocol() {
        // Байткод инструкций: 2
        // Строковые константы: "socks4"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String authScheme() {
        // Байткод инструкций: 9
        // Строковые константы: "username", "none"
        // Доступ к полям: io.netty.handler.proxy.Socks4ProxyHandler.username
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String username() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.proxy.Socks4ProxyHandler.username
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void addCodec(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 41
        // Строковые константы: ".encoder"
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.pipeline, io.netty.channel.ChannelHandlerContext.name, io.netty.handler.codec.socksx.v4.Socks4ClientDecoder.<init>, io.netty.channel.ChannelPipeline.addBefore, io.netty.channel.ChannelPipeline.context
        // Доступ к полям: io.netty.handler.proxy.Socks4ProxyHandler.decoderName, io.netty.handler.proxy.Socks4ProxyHandler.encoderName, io.netty.handler.codec.socksx.v4.Socks4ClientEncoder.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void removeEncoder(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.pipeline, io.netty.channel.ChannelPipeline.remove
        // Доступ к полям: io.netty.handler.proxy.Socks4ProxyHandler.encoderName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void removeDecoder(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.pipeline, io.netty.channel.ChannelPipeline.remove
        // Доступ к полям: io.netty.handler.proxy.Socks4ProxyHandler.decoderName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.Object newInitialMessage(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 34
        // Строковые константы: ""
        // Вызовы методов: io.netty.handler.proxy.Socks4ProxyHandler.destinationAddress, java.net.InetSocketAddress.isUnresolved, java.net.InetSocketAddress.getHostString, java.net.InetSocketAddress.getAddress, java.net.InetAddress.getHostAddress
        // Доступ к полям: io.netty.handler.codec.socksx.v4.Socks4CommandType.CONNECT, io.netty.handler.proxy.Socks4ProxyHandler.username
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean handleResponse(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 26
        // Строковые константы: "status: "
        // Вызовы методов: io.netty.handler.codec.socksx.v4.Socks4CommandResponse.status, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, io.netty.handler.proxy.Socks4ProxyHandler.exceptionMessage
        // Доступ к полям: io.netty.handler.codec.socksx.v4.Socks4CommandStatus.SUCCESS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
