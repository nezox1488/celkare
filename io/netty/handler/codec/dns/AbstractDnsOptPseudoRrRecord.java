package io.netty.handler.codec.dns;

// Декомпилировано с демаппингом из: io/netty/handler/codec/dns/AbstractDnsOptPseudoRrRecord.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class AbstractDnsOptPseudoRrRecord extends io.netty.handler.codec.dns.AbstractDnsRecord implements io.netty.handler.codec.dns.DnsOptPseudoRecord {

    // ========== МЕТОДЫ ==========

    protected AbstractDnsOptPseudoRrRecord(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 9
        // Строковые константы: ""
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsOptPseudoRrRecord.packIntoLong, io.netty.handler.codec.dns.AbstractDnsRecord.<init>
        // Доступ к полям: io.netty.handler.codec.dns.DnsRecordType.OPT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected AbstractDnsOptPseudoRrRecord(int arg0) {
        // Байткод инструкций: 7
        // Строковые константы: ""
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsRecord.<init>
        // Доступ к полям: io.netty.handler.codec.dns.DnsRecordType.OPT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static long packIntoLong(int arg0, int arg1) {
        // Байткод инструкций: 19
        // Числовые константы: 4294967295
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int extendedRcode() {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsOptPseudoRrRecord.timeToLive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int version() {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsOptPseudoRrRecord.timeToLive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int flags() {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsOptPseudoRrRecord.timeToLive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsOptPseudoRrRecord.toStringBuilder, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final java.lang.StringBuilder toStringBuilder() {
        // Байткод инструкций: 32
        // Строковые константы: "OPT flags:", " version:", " extendedRecode:" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.append, io.netty.handler.codec.dns.AbstractDnsOptPseudoRrRecord.flags, io.netty.handler.codec.dns.AbstractDnsOptPseudoRrRecord.version
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
