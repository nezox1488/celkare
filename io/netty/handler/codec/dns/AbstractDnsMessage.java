package io.netty.handler.codec.dns;

// Декомпилировано с демаппингом из: io/netty/handler/codec/dns/AbstractDnsMessage.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class AbstractDnsMessage extends io.netty.util.AbstractReferenceCounted implements io.netty.handler.codec.dns.DnsMessage {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.ResourceLeakDetector leakDetector;
    private static final int SECTION_QUESTION;
    private static final int SECTION_COUNT = 4;
    private final io.netty.util.ResourceLeakTracker leak;
    private short field4;
    private io.netty.handler.codec.dns.DnsOpCode opCode;
    private boolean recursionDesired;
    private byte z;
    private java.lang.Object questions;
    private java.lang.Object answers;
    private java.lang.Object authorities;
    private java.lang.Object additionals;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    protected AbstractDnsMessage(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsMessage.<init>
        // Доступ к полям: io.netty.handler.codec.dns.DnsOpCode.QUERY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected AbstractDnsMessage(int arg0, io.netty.handler.codec.dns.DnsOpCode arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.util.AbstractReferenceCounted.<init>, io.netty.util.ResourceLeakDetector.track, io.netty.handler.codec.dns.AbstractDnsMessage.setId, io.netty.handler.codec.dns.AbstractDnsMessage.setOpCode
        // Доступ к полям: io.netty.handler.codec.dns.AbstractDnsMessage.leakDetector, io.netty.handler.codec.dns.AbstractDnsMessage.leak
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int method10() {
        // Байткод инструкций: 5
        // Числовые константы: 65535
        // Доступ к полям: io.netty.handler.codec.dns.AbstractDnsMessage.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.handler.codec.dns.DnsMessage setId(int arg0) {
        // Байткод инструкций: 6
        // Доступ к полям: io.netty.handler.codec.dns.AbstractDnsMessage.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsOpCode opCode() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.dns.AbstractDnsMessage.opCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsMessage setOpCode(io.netty.handler.codec.dns.DnsOpCode arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "opCode"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.codec.dns.AbstractDnsMessage.opCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isRecursionDesired() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.dns.AbstractDnsMessage.recursionDesired
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.handler.codec.dns.DnsMessage setRecursionDesired(boolean arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.dns.AbstractDnsMessage.recursionDesired
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int z() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.dns.AbstractDnsMessage.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.handler.codec.dns.DnsMessage setZ(int arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: io.netty.handler.codec.dns.AbstractDnsMessage.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int count(io.netty.handler.codec.dns.DnsSection arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsMessage.sectionOrdinal, io.netty.handler.codec.dns.AbstractDnsMessage.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int count(int arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsMessage.sectionAt, java.util.List.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int count() {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsMessage.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.handler.codec.dns.DnsRecord recordAt(io.netty.handler.codec.dns.DnsSection arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsMessage.sectionOrdinal, io.netty.handler.codec.dns.AbstractDnsMessage.recordAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.handler.codec.dns.DnsRecord recordAt(int arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsMessage.sectionAt, io.netty.handler.codec.dns.AbstractDnsMessage.castRecord, java.util.List.isEmpty, java.util.List.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsRecord recordAt(io.netty.handler.codec.dns.DnsSection arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsMessage.sectionOrdinal, io.netty.handler.codec.dns.AbstractDnsMessage.recordAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.handler.codec.dns.DnsRecord recordAt(int arg0, int arg1) {
        // Байткод инструкций: 53
        // Строковые константы: "index: ", " (expected: none)", "index: " и еще 1
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsMessage.sectionAt, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsMessage setRecord(io.netty.handler.codec.dns.DnsSection arg0, io.netty.handler.codec.dns.DnsRecord arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsMessage.sectionOrdinal, io.netty.handler.codec.dns.AbstractDnsMessage.setRecord
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void setRecord(int arg0, io.netty.handler.codec.dns.DnsRecord arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsMessage.clear, io.netty.handler.codec.dns.AbstractDnsMessage.checkQuestion, io.netty.handler.codec.dns.AbstractDnsMessage.setSection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.dns.DnsRecord setRecord(io.netty.handler.codec.dns.DnsSection arg0, int arg1, io.netty.handler.codec.dns.DnsRecord arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsMessage.sectionOrdinal, io.netty.handler.codec.dns.AbstractDnsMessage.setRecord
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.handler.codec.dns.DnsRecord setRecord(int arg0, int arg1, io.netty.handler.codec.dns.DnsRecord arg2) {
        // Байткод инструкций: 62
        // Строковые константы: "index: ", " (expected: none)", "index: " и еще 1
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsMessage.checkQuestion, io.netty.handler.codec.dns.AbstractDnsMessage.sectionAt, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsMessage addRecord(io.netty.handler.codec.dns.DnsSection arg0, io.netty.handler.codec.dns.DnsRecord arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsMessage.sectionOrdinal, io.netty.handler.codec.dns.AbstractDnsMessage.addRecord
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void addRecord(int arg0, io.netty.handler.codec.dns.DnsRecord arg1) {
        // Байткод инструкций: 44
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsMessage.checkQuestion, io.netty.handler.codec.dns.AbstractDnsMessage.sectionAt, io.netty.handler.codec.dns.AbstractDnsMessage.setSection, io.netty.handler.codec.dns.AbstractDnsMessage.newRecordList, io.netty.handler.codec.dns.AbstractDnsMessage.castRecord
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.dns.DnsMessage addRecord(io.netty.handler.codec.dns.DnsSection arg0, int arg1, io.netty.handler.codec.dns.DnsRecord arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsMessage.sectionOrdinal, io.netty.handler.codec.dns.AbstractDnsMessage.addRecord
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void addRecord(int arg0, int arg1, io.netty.handler.codec.dns.DnsRecord arg2) {
        // Байткод инструкций: 96
        // Строковые константы: "index: ", " (expected: 0)", "index: " и еще 1
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsMessage.checkQuestion, io.netty.handler.codec.dns.AbstractDnsMessage.sectionAt, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.dns.DnsRecord removeRecord(io.netty.handler.codec.dns.DnsSection arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsMessage.sectionOrdinal, io.netty.handler.codec.dns.AbstractDnsMessage.removeRecord
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.handler.codec.dns.DnsRecord removeRecord(int arg0, int arg1) {
        // Байткод инструкций: 59
        // Строковые константы: "index: ", " (expected: none)", "index: " и еще 1
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsMessage.sectionAt, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsMessage clear(io.netty.handler.codec.dns.DnsSection arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsMessage.sectionOrdinal, io.netty.handler.codec.dns.AbstractDnsMessage.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsMessage clear() {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsMessage.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void clear(int arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsMessage.sectionAt, io.netty.handler.codec.dns.AbstractDnsMessage.setSection, io.netty.util.ReferenceCounted.release, java.util.List.isEmpty, java.util.List.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.dns.DnsMessage touch() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.AbstractReferenceCounted.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsMessage touch(java.lang.Object arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.util.ResourceLeakTracker.record
        // Доступ к полям: io.netty.handler.codec.dns.AbstractDnsMessage.leak
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsMessage retain() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.AbstractReferenceCounted.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.dns.DnsMessage retain(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.AbstractReferenceCounted.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void deallocate() {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsMessage.clear, io.netty.util.ResourceLeakTracker.close, java.lang.AssertionError.<init>
        // Доступ к полям: io.netty.handler.codec.dns.AbstractDnsMessage.leak, io.netty.handler.codec.dns.AbstractDnsMessage.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsMessage.id, io.netty.handler.codec.dns.DnsMessage.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsMessage.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private java.lang.Object sectionAt(int arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.Error.<init>
        // Доступ к полям: io.netty.handler.codec.dns.AbstractDnsMessage.questions, io.netty.handler.codec.dns.AbstractDnsMessage.answers, io.netty.handler.codec.dns.AbstractDnsMessage.authorities, io.netty.handler.codec.dns.AbstractDnsMessage.additionals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void setSection(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Error.<init>
        // Доступ к полям: io.netty.handler.codec.dns.AbstractDnsMessage.questions, io.netty.handler.codec.dns.AbstractDnsMessage.answers, io.netty.handler.codec.dns.AbstractDnsMessage.authorities, io.netty.handler.codec.dns.AbstractDnsMessage.additionals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int sectionOrdinal(io.netty.handler.codec.dns.DnsSection arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "section"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.codec.dns.DnsSection.ordinal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static io.netty.handler.codec.dns.DnsRecord checkQuestion(int arg0, io.netty.handler.codec.dns.DnsRecord arg1) {
        // Байткод инструкций: 30
        // Строковые константы: "record", "record: ", " (expected: "
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.handler.codec.dns.AbstractDnsMessage.SECTION_QUESTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static io.netty.handler.codec.dns.DnsRecord castRecord(java.lang.Object arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.ArrayList newRecordList() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.ArrayList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsMessage.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsMessage.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsMessage.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.dns.AbstractDnsMessage.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
