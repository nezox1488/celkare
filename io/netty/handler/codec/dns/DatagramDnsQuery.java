package io.netty.handler.codec.dns;

// Декомпилировано с демаппингом из: io/netty/handler/codec/dns/DatagramDnsQuery.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DatagramDnsQuery extends io.netty.handler.codec.dns.DefaultDnsQuery implements io.netty.channel.AddressedEnvelope {

    // ========== ПОЛЯ ==========
    private final java.net.InetSocketAddress sender;
    private final java.net.InetSocketAddress recipient;

    // ========== МЕТОДЫ ==========

    public DatagramDnsQuery(java.net.InetSocketAddress arg0, java.net.InetSocketAddress arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.dns.DatagramDnsQuery.<init>
        // Доступ к полям: io.netty.handler.codec.dns.DnsOpCode.QUERY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DatagramDnsQuery(java.net.InetSocketAddress arg0, java.net.InetSocketAddress arg1, int arg2, io.netty.handler.codec.dns.DnsOpCode arg3) {
        // Байткод инструкций: 21
        // Строковые константы: "recipient and sender"
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsQuery.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.handler.codec.dns.DatagramDnsQuery.sender, io.netty.handler.codec.dns.DatagramDnsQuery.recipient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.dns.DatagramDnsQuery content() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.InetSocketAddress sender() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.dns.DatagramDnsQuery.sender
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.InetSocketAddress recipient() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.dns.DatagramDnsQuery.recipient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DatagramDnsQuery setId(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsQuery.setId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DatagramDnsQuery setOpCode(io.netty.handler.codec.dns.DnsOpCode arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsQuery.setOpCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DatagramDnsQuery setRecursionDesired(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsQuery.setRecursionDesired
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DatagramDnsQuery setZ(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsQuery.setZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DatagramDnsQuery setRecord(io.netty.handler.codec.dns.DnsSection arg0, io.netty.handler.codec.dns.DnsRecord arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsQuery.setRecord
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DatagramDnsQuery addRecord(io.netty.handler.codec.dns.DnsSection arg0, io.netty.handler.codec.dns.DnsRecord arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsQuery.addRecord
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DatagramDnsQuery addRecord(io.netty.handler.codec.dns.DnsSection arg0, int arg1, io.netty.handler.codec.dns.DnsRecord arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsQuery.addRecord
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DatagramDnsQuery clear(io.netty.handler.codec.dns.DnsSection arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsQuery.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DatagramDnsQuery clear() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsQuery.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DatagramDnsQuery touch() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsQuery.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DatagramDnsQuery touch(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsQuery.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DatagramDnsQuery retain() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsQuery.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DatagramDnsQuery retain(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsQuery.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 60
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsQuery.equals, io.netty.handler.codec.dns.DatagramDnsQuery.sender, io.netty.channel.AddressedEnvelope.sender, java.net.InetSocketAddress.equals, io.netty.handler.codec.dns.DatagramDnsQuery.recipient и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 29
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsQuery.hashCode, io.netty.handler.codec.dns.DatagramDnsQuery.sender, java.net.InetSocketAddress.hashCode, io.netty.handler.codec.dns.DatagramDnsQuery.recipient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.handler.codec.dns.DnsQuery retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.dns.DatagramDnsQuery.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsQuery retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.dns.DatagramDnsQuery.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsQuery touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.dns.DatagramDnsQuery.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsQuery touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.dns.DatagramDnsQuery.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsQuery clear() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.dns.DatagramDnsQuery.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsQuery clear(io.netty.handler.codec.dns.DnsSection arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.dns.DatagramDnsQuery.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsQuery addRecord(io.netty.handler.codec.dns.DnsSection arg0, int arg1, io.netty.handler.codec.dns.DnsRecord arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.dns.DatagramDnsQuery.addRecord
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsQuery addRecord(io.netty.handler.codec.dns.DnsSection arg0, io.netty.handler.codec.dns.DnsRecord arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.dns.DatagramDnsQuery.addRecord
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsQuery setRecord(io.netty.handler.codec.dns.DnsSection arg0, io.netty.handler.codec.dns.DnsRecord arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.dns.DatagramDnsQuery.setRecord
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsQuery setZ(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.dns.DatagramDnsQuery.setZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsQuery setRecursionDesired(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.dns.DatagramDnsQuery.setRecursionDesired
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsQuery setOpCode(io.netty.handler.codec.dns.DnsOpCode arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.dns.DatagramDnsQuery.setOpCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsQuery setId(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.dns.DatagramDnsQuery.setId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsMessage retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.dns.DatagramDnsQuery.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsMessage retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.dns.DatagramDnsQuery.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsMessage touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.dns.DatagramDnsQuery.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsMessage touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.dns.DatagramDnsQuery.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsMessage clear() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.dns.DatagramDnsQuery.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsMessage clear(io.netty.handler.codec.dns.DnsSection arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.dns.DatagramDnsQuery.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsMessage addRecord(io.netty.handler.codec.dns.DnsSection arg0, int arg1, io.netty.handler.codec.dns.DnsRecord arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.dns.DatagramDnsQuery.addRecord
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsMessage addRecord(io.netty.handler.codec.dns.DnsSection arg0, io.netty.handler.codec.dns.DnsRecord arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.dns.DatagramDnsQuery.addRecord
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsMessage setRecord(io.netty.handler.codec.dns.DnsSection arg0, io.netty.handler.codec.dns.DnsRecord arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.dns.DatagramDnsQuery.setRecord
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsMessage setZ(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.dns.DatagramDnsQuery.setZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsMessage setRecursionDesired(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.dns.DatagramDnsQuery.setRecursionDesired
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsMessage setOpCode(io.netty.handler.codec.dns.DnsOpCode arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.dns.DatagramDnsQuery.setOpCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsMessage setId(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.dns.DatagramDnsQuery.setId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.dns.DatagramDnsQuery.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.dns.DatagramDnsQuery.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.dns.DatagramDnsQuery.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.dns.DatagramDnsQuery.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.AddressedEnvelope touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.dns.DatagramDnsQuery.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.AddressedEnvelope touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.dns.DatagramDnsQuery.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.AddressedEnvelope retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.dns.DatagramDnsQuery.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.AddressedEnvelope retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.dns.DatagramDnsQuery.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress recipient() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.dns.DatagramDnsQuery.recipient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress sender() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.dns.DatagramDnsQuery.sender
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object content() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.dns.DatagramDnsQuery.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
