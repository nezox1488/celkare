package io.netty.handler.proxy;

// Декомпилировано с демаппингом из: io/netty/handler/proxy/Socks5ProxyHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class Socks5ProxyHandler extends io.netty.handler.proxy.ProxyHandler {

    // ========== ПОЛЯ ==========
    private static final java.lang.String PROTOCOL = "socks5";
    private static final java.lang.String AUTH_PASSWORD = "password";
    private static final io.netty.handler.codec.socksx.v5.Socks5InitialRequest INIT_REQUEST_NO_AUTH;
    private static final io.netty.handler.codec.socksx.v5.Socks5InitialRequest INIT_REQUEST_PASSWORD;
    private final java.lang.String username;
    private final java.lang.String password;
    private java.lang.String decoderName;
    private java.lang.String encoderName;

    // ========== МЕТОДЫ ==========

    public Socks5ProxyHandler(java.net.SocketAddress arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.proxy.Socks5ProxyHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Socks5ProxyHandler(java.net.SocketAddress arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.handler.proxy.ProxyHandler.<init>, java.lang.String.isEmpty
        // Доступ к полям: io.netty.handler.proxy.Socks5ProxyHandler.username, io.netty.handler.proxy.Socks5ProxyHandler.password
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String protocol() {
        // Байткод инструкций: 2
        // Строковые константы: "socks5"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String authScheme() {
        // Байткод инструкций: 10
        // Строковые константы: "password", "none"
        // Вызовы методов: io.netty.handler.proxy.Socks5ProxyHandler.socksAuthMethod
        // Доступ к полям: io.netty.handler.codec.socksx.v5.Socks5AuthMethod.PASSWORD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String username() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.proxy.Socks5ProxyHandler.username
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String password() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.proxy.Socks5ProxyHandler.password
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void addCodec(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 41
        // Строковые константы: ".encoder"
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.pipeline, io.netty.channel.ChannelHandlerContext.name, io.netty.handler.codec.socksx.v5.Socks5InitialResponseDecoder.<init>, io.netty.channel.ChannelPipeline.addBefore, io.netty.channel.ChannelPipeline.context
        // Доступ к полям: io.netty.handler.proxy.Socks5ProxyHandler.decoderName, io.netty.handler.proxy.Socks5ProxyHandler.encoderName, io.netty.handler.codec.socksx.v5.Socks5ClientEncoder.DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void removeEncoder(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.pipeline, io.netty.channel.ChannelPipeline.remove
        // Доступ к полям: io.netty.handler.proxy.Socks5ProxyHandler.encoderName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void removeDecoder(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.pipeline, io.netty.channel.ChannelPipeline.context, io.netty.channel.ChannelPipeline.remove
        // Доступ к полям: io.netty.handler.proxy.Socks5ProxyHandler.decoderName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.Object newInitialMessage(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.proxy.Socks5ProxyHandler.socksAuthMethod
        // Доступ к полям: io.netty.handler.codec.socksx.v5.Socks5AuthMethod.PASSWORD, io.netty.handler.proxy.Socks5ProxyHandler.INIT_REQUEST_PASSWORD, io.netty.handler.proxy.Socks5ProxyHandler.INIT_REQUEST_NO_AUTH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean handleResponse(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 145
        // Строковые константы: "unexpected authMethod: ", "", "" и еще 2
        // Вызовы методов: io.netty.handler.proxy.Socks5ProxyHandler.socksAuthMethod, io.netty.handler.codec.socksx.v5.Socks5InitialResponse.authMethod, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.handler.codec.socksx.v5.Socks5AuthMethod.NO_AUTH, io.netty.handler.codec.socksx.v5.Socks5AuthMethod.PASSWORD, io.netty.handler.proxy.Socks5ProxyHandler.decoderName, io.netty.handler.proxy.Socks5ProxyHandler.username, io.netty.handler.proxy.Socks5ProxyHandler.password
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private io.netty.handler.codec.socksx.v5.Socks5AuthMethod socksAuthMethod() {
        // Байткод инструкций: 15
        // Доступ к полям: io.netty.handler.proxy.Socks5ProxyHandler.username, io.netty.handler.proxy.Socks5ProxyHandler.password, io.netty.handler.codec.socksx.v5.Socks5AuthMethod.NO_AUTH, io.netty.handler.codec.socksx.v5.Socks5AuthMethod.PASSWORD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void sendConnectCommand(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 70
        // Строковые константы: "unknown address type: "
        // Вызовы методов: io.netty.handler.proxy.Socks5ProxyHandler.destinationAddress, java.net.InetSocketAddress.isUnresolved, java.net.InetSocketAddress.getHostString, java.net.InetSocketAddress.getAddress, java.net.InetAddress.getHostAddress и другие...
        // Доступ к полям: io.netty.handler.codec.socksx.v5.Socks5AddressType.DOMAIN, io.netty.handler.codec.socksx.v5.Socks5AddressType.IPv4, io.netty.handler.codec.socksx.v5.Socks5AddressType.IPv6, io.netty.handler.proxy.Socks5ProxyHandler.decoderName, io.netty.handler.codec.socksx.v5.Socks5CommandType.CONNECT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
