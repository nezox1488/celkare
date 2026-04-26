package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/CombinedHttpHeaders$CombinedHttpHeadersImpl.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class CombinedHttpHeaders$CombinedHttpHeadersImpl extends io.netty.handler.codec.DefaultHeaders {

    // ========== ПОЛЯ ==========
    private static final int VALUE_LENGTH_ESTIMATE = 10;
    private io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl$CsvValueEscaper objectEscaper;
    private io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl$CsvValueEscaper charSequenceEscaper;

    // ========== МЕТОДЫ ==========

    private io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl$CsvValueEscaper objectEscaper() {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl$1.<init>
        // Доступ к полям: io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.objectEscaper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl$CsvValueEscaper charSequenceEscaper() {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl$2.<init>
        // Доступ к полям: io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.charSequenceEscaper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public CombinedHttpHeaders$CombinedHttpHeadersImpl(io.netty.util.HashingStrategy arg0, io.netty.handler.codec.ValueConverter arg1, io.netty.handler.codec.DefaultHeaders$NameValidator arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.DefaultHeaders.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Iterator valueIterator(java.lang.CharSequence arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "CombinedHttpHeaders should onl..."
        // Вызовы методов: io.netty.handler.codec.DefaultHeaders.valueIterator, java.util.Iterator.hasNext, java.util.Iterator.next, io.netty.util.internal.StringUtil.unescapeCsvFields, java.util.List.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getAll(java.lang.CharSequence arg0) {
        // Байткод инструкций: 26
        // Строковые константы: "CombinedHttpHeaders should onl..."
        // Вызовы методов: io.netty.handler.codec.DefaultHeaders.getAll, java.util.List.isEmpty, java.util.List.size, java.lang.IllegalStateException.<init>, java.util.List.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl add(io.netty.handler.codec.Headers arg0) {
        // Байткод инструкций: 68
        // Строковые константы: "can't add to itself."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.isEmpty, io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.addImpl, io.netty.handler.codec.Headers.iterator, java.util.Iterator.hasNext и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl set(io.netty.handler.codec.Headers arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.clear, io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl setAll(io.netty.handler.codec.Headers arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: io.netty.handler.codec.Headers.names, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl add(java.lang.CharSequence arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.charSequenceEscaper, io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl$CsvValueEscaper.escape, io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.addEscapedValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl add(java.lang.CharSequence arg0, java.lang.CharSequence[] arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.charSequenceEscaper, io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.commaSeparate, io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.addEscapedValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl add(java.lang.CharSequence arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.charSequenceEscaper, io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.commaSeparate, io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.addEscapedValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl addObject(java.lang.CharSequence arg0, java.lang.Object arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.objectEscaper, io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.commaSeparate, io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.addEscapedValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl addObject(java.lang.CharSequence arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.objectEscaper, io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.commaSeparate, io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.addEscapedValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl addObject(java.lang.CharSequence arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.objectEscaper, io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.commaSeparate, io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.addEscapedValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl set(java.lang.CharSequence arg0, java.lang.CharSequence[] arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.charSequenceEscaper, io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.commaSeparate, io.netty.handler.codec.DefaultHeaders.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl set(java.lang.CharSequence arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.charSequenceEscaper, io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.commaSeparate, io.netty.handler.codec.DefaultHeaders.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl setObject(java.lang.CharSequence arg0, java.lang.Object arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.objectEscaper, io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.commaSeparate, io.netty.handler.codec.DefaultHeaders.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl setObject(java.lang.CharSequence arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.objectEscaper, io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.commaSeparate, io.netty.handler.codec.DefaultHeaders.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl setObject(java.lang.CharSequence arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.objectEscaper, io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.commaSeparate, io.netty.handler.codec.DefaultHeaders.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl addEscapedValue(java.lang.CharSequence arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: io.netty.handler.codec.DefaultHeaders.get, io.netty.handler.codec.DefaultHeaders.add, io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.commaSeparateEscapedValues, io.netty.handler.codec.DefaultHeaders.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.CharSequence commaSeparate(io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl$CsvValueEscaper arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 46
        // Вызовы методов: java.lang.StringBuilder.<init>, io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl$CsvValueEscaper.escape, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.CharSequence commaSeparate(io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl$CsvValueEscaper arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 53
        // Вызовы методов: java.util.Collection.size, java.lang.StringBuilder.<init>, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.CharSequence commaSeparateEscapedValues(java.lang.CharSequence arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.CharSequence.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.Headers setAll(io.netty.handler.codec.Headers arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.setAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.Headers set(io.netty.handler.codec.Headers arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.Headers setObject(java.lang.Object arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.setObject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.Headers setObject(java.lang.Object arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.setObject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.Headers setObject(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.setObject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.Headers set(java.lang.Object arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.Headers set(java.lang.Object arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.Headers add(io.netty.handler.codec.Headers arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.Headers addObject(java.lang.Object arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.addObject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.Headers addObject(java.lang.Object arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.addObject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.Headers addObject(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.addObject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.Headers add(java.lang.Object arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.Headers add(java.lang.Object arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.Headers add(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator valueIterator(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.valueIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getAll(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.getAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.codec.ValueConverter access$000(io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.CombinedHttpHeaders$CombinedHttpHeadersImpl.valueConverter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
