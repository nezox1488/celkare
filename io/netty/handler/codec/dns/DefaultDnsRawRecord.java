package io.netty.handler.codec.dns;

// Декомпилировано с демаппингом из: io/netty/handler/codec/dns/DefaultDnsRawRecord.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultDnsRawRecord extends io.netty.handler.codec.dns.AbstractDnsRecord implements io.netty.handler.codec.dns.DnsRawRecord {

    // ========== ПОЛЯ ==========
    private final io.netty.buffer.ByteBuf content;

    // ========== МЕТОДЫ ==========

    public DefaultDnsRawRecord(java.lang.String arg0, io.netty.handler.codec.dns.DnsRecordType arg1, long arg2, io.netty.buffer.ByteBuf arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsRawRecord.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultDnsRawRecord(java.lang.String arg0, io.netty.handler.codec.dns.DnsRecordType arg1, int arg2, long arg3, io.netty.buffer.ByteBuf arg4) {
        // Байткод инструкций: 13
        // Строковые константы: "content"
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsRecord.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.codec.dns.DefaultDnsRawRecord.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf content() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.dns.DefaultDnsRawRecord.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsRawRecord copy() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsRawRecord.content, io.netty.buffer.ByteBuf.copy, io.netty.handler.codec.dns.DefaultDnsRawRecord.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsRawRecord duplicate() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsRawRecord.content, io.netty.buffer.ByteBuf.duplicate, io.netty.handler.codec.dns.DefaultDnsRawRecord.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsRawRecord retainedDuplicate() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsRawRecord.content, io.netty.buffer.ByteBuf.retainedDuplicate, io.netty.handler.codec.dns.DefaultDnsRawRecord.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsRawRecord replace(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsRawRecord.name, io.netty.handler.codec.dns.DefaultDnsRawRecord.type, io.netty.handler.codec.dns.DefaultDnsRawRecord.dnsClass, io.netty.handler.codec.dns.DefaultDnsRawRecord.timeToLive, io.netty.handler.codec.dns.DefaultDnsRawRecord.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int refCnt() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsRawRecord.content, io.netty.buffer.ByteBuf.refCnt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.handler.codec.dns.DnsRawRecord retain() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsRawRecord.content, io.netty.buffer.ByteBuf.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsRawRecord retain(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsRawRecord.content, io.netty.buffer.ByteBuf.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean release() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsRawRecord.content, io.netty.buffer.ByteBuf.release
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean release(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsRawRecord.content, io.netty.buffer.ByteBuf.release
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.handler.codec.dns.DnsRawRecord touch() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsRawRecord.content, io.netty.buffer.ByteBuf.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsRawRecord touch(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsRawRecord.content, io.netty.buffer.ByteBuf.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 74
        // Строковые константы: "<root>", "OPT flags:", " udp:" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.append, io.netty.handler.codec.dns.DefaultDnsRawRecord.type, io.netty.handler.codec.dns.DefaultDnsRawRecord.name и другие...
        // Доступ к полям: io.netty.handler.codec.dns.DnsRecordType.OPT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsRawRecord.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsRawRecord.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsRawRecord.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsRawRecord.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder replace(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsRawRecord.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder retainedDuplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsRawRecord.retainedDuplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder duplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsRawRecord.duplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder copy() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsRawRecord.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsRawRecord.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsRawRecord.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsRawRecord.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsRawRecord.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
