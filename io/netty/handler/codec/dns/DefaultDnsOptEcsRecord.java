package io.netty.handler.codec.dns;

// Декомпилировано с демаппингом из: io/netty/handler/codec/dns/DefaultDnsOptEcsRecord.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class DefaultDnsOptEcsRecord extends io.netty.handler.codec.dns.AbstractDnsOptPseudoRrRecord implements io.netty.handler.codec.dns.DnsOptEcsRecord {

    // ========== ПОЛЯ ==========
    private final int srcPrefixLength;
    private final byte[] address;

    // ========== МЕТОДЫ ==========

    public DefaultDnsOptEcsRecord(int arg0, int arg1, int arg2, int arg3, byte[] arg4) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsOptPseudoRrRecord.<init>, io.netty.handler.codec.dns.DefaultDnsOptEcsRecord.verifyAddress, [B.clone
        // Доступ к полям: io.netty.handler.codec.dns.DefaultDnsOptEcsRecord.srcPrefixLength, io.netty.handler.codec.dns.DefaultDnsOptEcsRecord.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultDnsOptEcsRecord(int arg0, int arg1, byte[] arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsOptEcsRecord.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultDnsOptEcsRecord(int arg0, io.netty.channel.socket.InternetProtocolFamily arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.channel.socket.InternetProtocolFamily.localhost, java.net.InetAddress.getAddress, io.netty.handler.codec.dns.DefaultDnsOptEcsRecord.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static byte[] verifyAddress(byte[] arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "bytes.length must either 4 or ..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int sourcePrefixLength() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.dns.DefaultDnsOptEcsRecord.srcPrefixLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int scopePrefixLength() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte[] address() {
        // Байткод инструкций: 5
        // Вызовы методов: [B.clone
        // Доступ к полям: io.netty.handler.codec.dns.DefaultDnsOptEcsRecord.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 30
        // Строковые константы: " address:", " sourcePrefixLength:", " scopePrefixLength:"
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsOptEcsRecord.toStringBuilder, java.lang.StringBuilder.length, java.lang.StringBuilder.setLength, java.lang.StringBuilder.append, java.util.Arrays.toString
        // Доступ к полям: io.netty.handler.codec.dns.DefaultDnsOptEcsRecord.address
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
