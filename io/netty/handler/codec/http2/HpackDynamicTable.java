package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/HpackDynamicTable.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class HpackDynamicTable {

    // ========== ПОЛЯ ==========
    io.netty.handler.codec.http2.HpackHeaderField[] hpackHeaderFields;
    int head;
    int tail;
    private long size;
    private long capacity;

    // ========== МЕТОДЫ ==========

    HpackDynamicTable(long arg0) {
        // Байткод инструкций: 9
        // Числовые константы: -1
        // Вызовы методов: java.lang.Object.<init>, io.netty.handler.codec.http2.HpackDynamicTable.setCapacity
        // Доступ к полям: io.netty.handler.codec.http2.HpackDynamicTable.capacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int length() {
        // Байткод инструкций: 26
        // Доступ к полям: io.netty.handler.codec.http2.HpackDynamicTable.head, io.netty.handler.codec.http2.HpackDynamicTable.tail, io.netty.handler.codec.http2.HpackDynamicTable.hpackHeaderFields
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long size() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.HpackDynamicTable.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long capacity() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.HpackDynamicTable.capacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public io.netty.handler.codec.http2.HpackHeaderField getEntry(int arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: io.netty.handler.codec.http2.HpackDynamicTable.length, java.lang.IndexOutOfBoundsException.<init>
        // Доступ к полям: io.netty.handler.codec.http2.HpackDynamicTable.head, io.netty.handler.codec.http2.HpackDynamicTable.hpackHeaderFields
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void add(io.netty.handler.codec.http2.HpackHeaderField arg0) {
        // Байткод инструкций: 57
        // Вызовы методов: io.netty.handler.codec.http2.HpackHeaderField.size, io.netty.handler.codec.http2.HpackDynamicTable.clear, io.netty.handler.codec.http2.HpackDynamicTable.remove и другие...
        // Доступ к полям: io.netty.handler.codec.http2.HpackDynamicTable.capacity, io.netty.handler.codec.http2.HpackDynamicTable.size, io.netty.handler.codec.http2.HpackDynamicTable.hpackHeaderFields, io.netty.handler.codec.http2.HpackDynamicTable.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http2.HpackHeaderField remove() {
        // Байткод инструкций: 42
        // Вызовы методов: io.netty.handler.codec.http2.HpackHeaderField.size
        // Доступ к полям: io.netty.handler.codec.http2.HpackDynamicTable.hpackHeaderFields, io.netty.handler.codec.http2.HpackDynamicTable.tail, io.netty.handler.codec.http2.HpackDynamicTable.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 38
        // Доступ к полям: io.netty.handler.codec.http2.HpackDynamicTable.tail, io.netty.handler.codec.http2.HpackDynamicTable.head, io.netty.handler.codec.http2.HpackDynamicTable.hpackHeaderFields, io.netty.handler.codec.http2.HpackDynamicTable.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setCapacity(long arg0) {
        // Байткод инструкций: 122
        // Строковые константы: "capacity is invalid: "
        // Числовые константы: 4294967295, 32, 32
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, io.netty.handler.codec.http2.HpackDynamicTable.clear и другие...
        // Доступ к полям: io.netty.handler.codec.http2.HpackDynamicTable.capacity, io.netty.handler.codec.http2.HpackDynamicTable.size, io.netty.handler.codec.http2.HpackDynamicTable.hpackHeaderFields, io.netty.handler.codec.http2.HpackDynamicTable.tail, io.netty.handler.codec.http2.HpackDynamicTable.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
