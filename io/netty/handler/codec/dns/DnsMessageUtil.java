package io.netty.handler.codec.dns;

// Декомпилировано с демаппингом из: io/netty/handler/codec/dns/DnsMessageUtil.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class DnsMessageUtil {

    // ========== МЕТОДЫ ==========

    static java.lang.StringBuilder appendQuery(java.lang.StringBuilder arg0, io.netty.handler.codec.dns.DnsQuery arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.dns.DnsMessageUtil.appendQueryHeader, io.netty.handler.codec.dns.DnsMessageUtil.appendAllRecords
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.StringBuilder appendResponse(java.lang.StringBuilder arg0, io.netty.handler.codec.dns.DnsResponse arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.dns.DnsMessageUtil.appendResponseHeader, io.netty.handler.codec.dns.DnsMessageUtil.appendAllRecords
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.StringBuilder appendRecordClass(java.lang.StringBuilder arg0, int arg1) {
        // Байткод инструкций: 53
        // Строковые константы: "IN", "CSNET", "CHAOS" и еще 4
        // Числовые константы: 65535
        // Вызовы методов: java.lang.StringBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void appendQueryHeader(java.lang.StringBuilder arg0, io.netty.handler.codec.dns.DnsQuery arg1) {
        // Байткод инструкций: 43
        // Строковые константы: ", ", ", RD", ", Z: "
        // Вызовы методов: io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.append, io.netty.handler.codec.dns.DnsMessageUtil.appendAddresses, io.netty.handler.codec.dns.DnsQuery.id, io.netty.handler.codec.dns.DnsQuery.opCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void appendResponseHeader(java.lang.StringBuilder arg0, io.netty.handler.codec.dns.DnsResponse arg1) {
        // Байткод инструкций: 103
        // Строковые константы: ", ", ", ", " RD" и еще 4
        // Вызовы методов: io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.append, io.netty.handler.codec.dns.DnsMessageUtil.appendAddresses, io.netty.handler.codec.dns.DnsResponse.id, io.netty.handler.codec.dns.DnsResponse.opCode и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.StringBuilder appendAddresses(java.lang.StringBuilder arg0, io.netty.handler.codec.dns.DnsMessage arg1) {
        // Байткод инструкций: 39
        // Строковые константы: "from: ", ", ", "to: " и еще 1
        // Вызовы методов: io.netty.channel.AddressedEnvelope.sender, java.lang.StringBuilder.append, io.netty.channel.AddressedEnvelope.recipient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void appendAllRecords(java.lang.StringBuilder arg0, io.netty.handler.codec.dns.DnsMessage arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.handler.codec.dns.DnsMessageUtil.appendRecords
        // Доступ к полям: io.netty.handler.codec.dns.DnsSection.QUESTION, io.netty.handler.codec.dns.DnsSection.ANSWER, io.netty.handler.codec.dns.DnsSection.AUTHORITY, io.netty.handler.codec.dns.DnsSection.ADDITIONAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void appendRecords(java.lang.StringBuilder arg0, io.netty.handler.codec.dns.DnsMessage arg1, io.netty.handler.codec.dns.DnsSection arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.handler.codec.dns.DnsMessage.count, java.lang.StringBuilder.append, io.netty.handler.codec.dns.DnsMessage.recordAt
        // Доступ к полям: io.netty.util.internal.StringUtil.NEWLINE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private DnsMessageUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
