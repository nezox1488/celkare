package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/ReadOnlyHttp2Headers$ReadOnlyValueIterator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class ReadOnlyHttp2Headers$ReadOnlyValueIterator implements java.util.Iterator {

    // ========== ПОЛЯ ==========
    private int i;
    private final int nameHash;
    private final java.lang.CharSequence name;
    private io.netty.util.AsciiString[] current;
    private io.netty.util.AsciiString next;
    final io.netty.handler.codec.http2.ReadOnlyHttp2Headers this$0;

    // ========== МЕТОДЫ ==========

    ReadOnlyHttp2Headers$ReadOnlyValueIterator(io.netty.handler.codec.http2.ReadOnlyHttp2Headers arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: java.lang.Object.<init>, io.netty.handler.codec.http2.ReadOnlyHttp2Headers.access$100, io.netty.handler.codec.http2.ReadOnlyHttp2Headers.access$200, io.netty.util.AsciiString.hashCode, io.netty.handler.codec.http2.ReadOnlyHttp2Headers$ReadOnlyValueIterator.calculateNext
        // Доступ к полям: io.netty.handler.codec.http2.ReadOnlyHttp2Headers$ReadOnlyValueIterator.this$0, io.netty.handler.codec.http2.ReadOnlyHttp2Headers$ReadOnlyValueIterator.current, io.netty.handler.codec.http2.ReadOnlyHttp2Headers$ReadOnlyValueIterator.nameHash, io.netty.handler.codec.http2.ReadOnlyHttp2Headers$ReadOnlyValueIterator.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: io.netty.handler.codec.http2.ReadOnlyHttp2Headers$ReadOnlyValueIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.CharSequence next() {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers$ReadOnlyValueIterator.hasNext, java.util.NoSuchElementException.<init>, io.netty.handler.codec.http2.ReadOnlyHttp2Headers$ReadOnlyValueIterator.calculateNext
        // Доступ к полям: io.netty.handler.codec.http2.ReadOnlyHttp2Headers$ReadOnlyValueIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void remove() {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void calculateNext() {
        // Байткод инструкций: 77
        // Вызовы методов: io.netty.util.AsciiString.hashCode, io.netty.util.AsciiString.contentEqualsIgnoreCase, io.netty.handler.codec.http2.ReadOnlyHttp2Headers.access$100, io.netty.handler.codec.http2.ReadOnlyHttp2Headers.access$200, io.netty.handler.codec.http2.ReadOnlyHttp2Headers$ReadOnlyValueIterator.calculateNext и другие...
        // Доступ к полям: io.netty.handler.codec.http2.ReadOnlyHttp2Headers$ReadOnlyValueIterator.i, io.netty.handler.codec.http2.ReadOnlyHttp2Headers$ReadOnlyValueIterator.current, io.netty.handler.codec.http2.ReadOnlyHttp2Headers$ReadOnlyValueIterator.nameHash, io.netty.handler.codec.http2.ReadOnlyHttp2Headers$ReadOnlyValueIterator.name, io.netty.handler.codec.http2.ReadOnlyHttp2Headers$ReadOnlyValueIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object next() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http2.ReadOnlyHttp2Headers$ReadOnlyValueIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
