package io.netty.handler.codec.dns;

// Декомпилировано с демаппингом из: io/netty/handler/codec/dns/DefaultDnsResponse.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultDnsResponse extends io.netty.handler.codec.dns.AbstractDnsMessage implements io.netty.handler.codec.dns.DnsResponse {

    // ========== ПОЛЯ ==========
    private boolean authoritativeAnswer;
    private boolean truncated;
    private boolean recursionAvailable;
    private io.netty.handler.codec.dns.DnsResponseCode code;

    // ========== МЕТОДЫ ==========

    public DefaultDnsResponse(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsResponse.<init>
        // Доступ к полям: io.netty.handler.codec.dns.DnsOpCode.QUERY, io.netty.handler.codec.dns.DnsResponseCode.NOERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultDnsResponse(int arg0, io.netty.handler.codec.dns.DnsOpCode arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsResponse.<init>
        // Доступ к полям: io.netty.handler.codec.dns.DnsResponseCode.NOERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultDnsResponse(int arg0, io.netty.handler.codec.dns.DnsOpCode arg1, io.netty.handler.codec.dns.DnsResponseCode arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsMessage.<init>, io.netty.handler.codec.dns.DefaultDnsResponse.setCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isAuthoritativeAnswer() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.dns.DefaultDnsResponse.authoritativeAnswer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.handler.codec.dns.DnsResponse setAuthoritativeAnswer(boolean arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.dns.DefaultDnsResponse.authoritativeAnswer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isTruncated() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.dns.DefaultDnsResponse.truncated
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.handler.codec.dns.DnsResponse setTruncated(boolean arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.dns.DefaultDnsResponse.truncated
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isRecursionAvailable() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.dns.DefaultDnsResponse.recursionAvailable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.handler.codec.dns.DnsResponse setRecursionAvailable(boolean arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.dns.DefaultDnsResponse.recursionAvailable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsResponseCode code() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.dns.DefaultDnsResponse.code
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsResponse setCode(io.netty.handler.codec.dns.DnsResponseCode arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "code"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.codec.dns.DefaultDnsResponse.code
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsResponse setId(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsMessage.setId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsResponse setOpCode(io.netty.handler.codec.dns.DnsOpCode arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsMessage.setOpCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsResponse setRecursionDesired(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsMessage.setRecursionDesired
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsResponse setZ(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsMessage.setZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsResponse setRecord(io.netty.handler.codec.dns.DnsSection arg0, io.netty.handler.codec.dns.DnsRecord arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsMessage.setRecord
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsResponse addRecord(io.netty.handler.codec.dns.DnsSection arg0, io.netty.handler.codec.dns.DnsRecord arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsMessage.addRecord
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsResponse addRecord(io.netty.handler.codec.dns.DnsSection arg0, int arg1, io.netty.handler.codec.dns.DnsRecord arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsMessage.addRecord
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsResponse clear(io.netty.handler.codec.dns.DnsSection arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsMessage.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsResponse clear() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsMessage.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsResponse touch() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsMessage.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsResponse touch(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsMessage.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsResponse retain() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsMessage.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsResponse retain(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsMessage.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.StringBuilder.<init>, io.netty.handler.codec.dns.DnsMessageUtil.appendResponse, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsMessage retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsResponse.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsMessage retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsResponse.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsMessage touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsResponse.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsMessage touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsResponse.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsMessage clear() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsResponse.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsMessage clear(io.netty.handler.codec.dns.DnsSection arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsResponse.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsMessage addRecord(io.netty.handler.codec.dns.DnsSection arg0, int arg1, io.netty.handler.codec.dns.DnsRecord arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsResponse.addRecord
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsMessage addRecord(io.netty.handler.codec.dns.DnsSection arg0, io.netty.handler.codec.dns.DnsRecord arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsResponse.addRecord
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsMessage setRecord(io.netty.handler.codec.dns.DnsSection arg0, io.netty.handler.codec.dns.DnsRecord arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsResponse.setRecord
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsMessage setZ(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsResponse.setZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsMessage setRecursionDesired(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsResponse.setRecursionDesired
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsMessage setOpCode(io.netty.handler.codec.dns.DnsOpCode arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsResponse.setOpCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsMessage setId(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsResponse.setId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsResponse.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsResponse.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsResponse.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.dns.DefaultDnsResponse.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
