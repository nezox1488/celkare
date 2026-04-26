package io.netty.handler.codec.socks;

// Декомпилировано с демаппингом из: io/netty/handler/codec/socks/SocksCmdResponse.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class SocksCmdResponse extends io.netty.handler.codec.socks.SocksResponse {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.socks.SocksCmdStatus cmdStatus;
    private final io.netty.handler.codec.socks.SocksAddressType addressType;
    private final java.lang.String host;
    private final int port;
    private static final byte[] DOMAIN_ZEROED;
    private static final byte[] IPv4_HOSTNAME_ZEROED;
    private static final byte[] IPv6_HOSTNAME_ZEROED;

    // ========== МЕТОДЫ ==========

    public SocksCmdResponse(io.netty.handler.codec.socks.SocksCmdStatus arg0, io.netty.handler.codec.socks.SocksAddressType arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.socks.SocksCmdResponse.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SocksCmdResponse(io.netty.handler.codec.socks.SocksCmdStatus arg0, io.netty.handler.codec.socks.SocksAddressType arg1, java.lang.String arg2, int arg3) {
        // Байткод инструкций: 119
        // Строковые константы: "cmdStatus", "addressType", " is not a valid IPv4 address" и еще 4
        // Числовые константы: 65535
        // Вызовы методов: io.netty.handler.codec.socks.SocksResponse.<init>, java.lang.NullPointerException.<init>, io.netty.handler.codec.socks.SocksAddressType.ordinal, io.netty.util.NetUtil.isValidIpV4Address, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.socks.SocksResponseType.CMD, io.netty.handler.codec.socks.SocksCmdResponse$1.$SwitchMap$io$netty$handler$codec$socks$SocksAddressType, io.netty.handler.codec.socks.SocksCmdResponse.cmdStatus, io.netty.handler.codec.socks.SocksCmdResponse.addressType, io.netty.handler.codec.socks.SocksCmdResponse.host
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.socks.SocksCmdStatus cmdStatus() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.socks.SocksCmdResponse.cmdStatus
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.socks.SocksAddressType addressType() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.socks.SocksCmdResponse.addressType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String host() {
        // Байткод инструкций: 16
        // Вызовы методов: java.net.IDN.toUnicode
        // Доступ к полям: io.netty.handler.codec.socks.SocksCmdResponse.host, io.netty.handler.codec.socks.SocksCmdResponse.addressType, io.netty.handler.codec.socks.SocksAddressType.DOMAIN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int port() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.socks.SocksCmdResponse.port
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void encodeAsByteBuf(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 108
        // Вызовы методов: io.netty.handler.codec.socks.SocksCmdResponse.protocolVersion, io.netty.handler.codec.socks.SocksProtocolVersion.byteValue, io.netty.buffer.ByteBuf.writeByte, io.netty.handler.codec.socks.SocksCmdStatus.byteValue, io.netty.handler.codec.socks.SocksAddressType.byteValue и другие...
        // Доступ к полям: io.netty.handler.codec.socks.SocksCmdResponse.cmdStatus, io.netty.handler.codec.socks.SocksCmdResponse.addressType, io.netty.handler.codec.socks.SocksCmdResponse$1.$SwitchMap$io$netty$handler$codec$socks$SocksAddressType, io.netty.handler.codec.socks.SocksCmdResponse.host, io.netty.handler.codec.socks.SocksCmdResponse.IPv4_HOSTNAME_ZEROED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
