package io.netty.handler.codec.haproxy;

// Декомпилировано с демаппингом из: io/netty/handler/codec/haproxy/HAProxyMessage.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class HAProxyMessage {

    // ========== ПОЛЯ ==========
    private static final io.netty.handler.codec.haproxy.HAProxyMessage V1_UNKNOWN_MSG;
    private static final io.netty.handler.codec.haproxy.HAProxyMessage V2_UNKNOWN_MSG;
    private static final io.netty.handler.codec.haproxy.HAProxyMessage V2_LOCAL_MSG;
    private final io.netty.handler.codec.haproxy.HAProxyProtocolVersion protocolVersion;
    private final io.netty.handler.codec.haproxy.HAProxyCommand command;
    private final io.netty.handler.codec.haproxy.HAProxyProxiedProtocol proxiedProtocol;
    private final java.lang.String sourceAddress;
    private final java.lang.String destinationAddress;
    private final int sourcePort;
    private final int destinationPort;
    private final java.util.List tlvs;

    // ========== МЕТОДЫ ==========

    private HAProxyMessage(io.netty.handler.codec.haproxy.HAProxyProtocolVersion arg0, io.netty.handler.codec.haproxy.HAProxyCommand arg1, io.netty.handler.codec.haproxy.HAProxyProxiedProtocol arg2, java.lang.String arg3, java.lang.String arg4, java.lang.String arg5, java.lang.String arg6) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.handler.codec.haproxy.HAProxyMessage.portStringToInt, io.netty.handler.codec.haproxy.HAProxyMessage.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private HAProxyMessage(io.netty.handler.codec.haproxy.HAProxyProtocolVersion arg0, io.netty.handler.codec.haproxy.HAProxyCommand arg1, io.netty.handler.codec.haproxy.HAProxyProxiedProtocol arg2, java.lang.String arg3, java.lang.String arg4, int arg5, int arg6) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Collections.emptyList, io.netty.handler.codec.haproxy.HAProxyMessage.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private HAProxyMessage(io.netty.handler.codec.haproxy.HAProxyProtocolVersion arg0, io.netty.handler.codec.haproxy.HAProxyCommand arg1, io.netty.handler.codec.haproxy.HAProxyProxiedProtocol arg2, java.lang.String arg3, java.lang.String arg4, int arg5, int arg6, java.util.List arg7) {
        // Байткод инструкций: 49
        // Строковые константы: "proxiedProtocol"
        // Вызовы методов: java.lang.Object.<init>, java.lang.NullPointerException.<init>, io.netty.handler.codec.haproxy.HAProxyProxiedProtocol.addressFamily, io.netty.handler.codec.haproxy.HAProxyMessage.checkAddress, io.netty.handler.codec.haproxy.HAProxyMessage.checkPort
        // Доступ к полям: io.netty.handler.codec.haproxy.HAProxyMessage.protocolVersion, io.netty.handler.codec.haproxy.HAProxyMessage.command, io.netty.handler.codec.haproxy.HAProxyMessage.proxiedProtocol, io.netty.handler.codec.haproxy.HAProxyMessage.sourceAddress, io.netty.handler.codec.haproxy.HAProxyMessage.destinationAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.handler.codec.haproxy.HAProxyMessage decodeHeader(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 315
        // Строковые константы: "header", "incomplete header: ", " bytes (expected: 16+ bytes)" и еще 8
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.buffer.ByteBuf.readableBytes, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.handler.codec.haproxy.HAProxyProtocolVersion.V2, io.netty.handler.codec.haproxy.HAProxyCommand.LOCAL, io.netty.handler.codec.haproxy.HAProxyMessage.V2_LOCAL_MSG, io.netty.handler.codec.haproxy.HAProxyProxiedProtocol.UNKNOWN, io.netty.handler.codec.haproxy.HAProxyMessage.V2_UNKNOWN_MSG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.List readTlvs(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: io.netty.handler.codec.haproxy.HAProxyMessage.readNextTLV, java.util.Collections.emptyList, java.util.ArrayList.<init>, java.util.List.add, io.netty.handler.codec.haproxy.HAProxySSLTLV.encapsulatedTLVs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static io.netty.handler.codec.haproxy.HAProxyTLV readNextTLV(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 94
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.readByte, io.netty.handler.codec.haproxy.HAProxyTLV$Type.typeForByteValue, io.netty.buffer.ByteBuf.readUnsignedShort, io.netty.handler.codec.haproxy.HAProxyTLV$Type.ordinal и другие...
        // Доступ к полям: io.netty.handler.codec.haproxy.HAProxyMessage$1.$SwitchMap$io$netty$handler$codec$haproxy$HAProxyTLV$Type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.codec.haproxy.HAProxyMessage decodeHeader(java.lang.String arg0) {
        // Байткод инструкций: 136
        // Строковые константы: "header", " ", "invalid header: " и еще 6
        // Вызовы методов: io.netty.handler.codec.haproxy.HAProxyProtocolException.<init>, java.lang.String.split, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.handler.codec.haproxy.HAProxyProxiedProtocol.TCP4, io.netty.handler.codec.haproxy.HAProxyProxiedProtocol.TCP6, io.netty.handler.codec.haproxy.HAProxyProxiedProtocol.UNKNOWN, io.netty.handler.codec.haproxy.HAProxyMessage.V1_UNKNOWN_MSG, io.netty.handler.codec.haproxy.HAProxyProtocolVersion.V1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String ipBytesToString(io.netty.buffer.ByteBuf arg0, int arg1) {
        // Байткод инструкций: 129
        // Вызовы методов: java.lang.StringBuilder.<init>, io.netty.buffer.ByteBuf.readByte, java.lang.StringBuilder.append, io.netty.buffer.ByteBuf.readUnsignedShort, java.lang.Integer.toHexString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int portStringToInt(java.lang.String arg0) {
        // Байткод инструкций: 45
        // Строковые константы: "invalid port: ", "invalid port: ", " (expected: 1 ~ 65535)"
        // Числовые константы: 65535
        // Вызовы методов: java.lang.Integer.parseInt, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, io.netty.handler.codec.haproxy.HAProxyProtocolException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void checkAddress(java.lang.String arg0, io.netty.handler.codec.haproxy.HAProxyProxiedProtocol$AddressFamily arg1) {
        // Байткод инструкций: 85
        // Строковые константы: "addrFamily", "unable to validate an AF_UNSPE...", "address" и еще 2
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.handler.codec.haproxy.HAProxyProxiedProtocol$AddressFamily.ordinal, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.handler.codec.haproxy.HAProxyMessage$1.$SwitchMap$io$netty$handler$codec$haproxy$HAProxyProxiedProtocol$AddressFamily
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void checkPort(int arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "invalid port: ", " (expected: 1 ~ 65535)"
        // Числовые константы: 65535
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, io.netty.handler.codec.haproxy.HAProxyProtocolException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.haproxy.HAProxyProtocolVersion protocolVersion() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.haproxy.HAProxyMessage.protocolVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.haproxy.HAProxyCommand command() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.haproxy.HAProxyMessage.command
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.haproxy.HAProxyProxiedProtocol proxiedProtocol() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.haproxy.HAProxyMessage.proxiedProtocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String sourceAddress() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.haproxy.HAProxyMessage.sourceAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String destinationAddress() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.haproxy.HAProxyMessage.destinationAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int sourcePort() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.haproxy.HAProxyMessage.sourcePort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int destinationPort() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.haproxy.HAProxyMessage.destinationPort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.List tlvs() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.haproxy.HAProxyMessage.tlvs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
