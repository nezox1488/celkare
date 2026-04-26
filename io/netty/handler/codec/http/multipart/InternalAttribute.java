package io.netty.handler.codec.http.multipart;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/multipart/InternalAttribute.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class InternalAttribute extends io.netty.util.AbstractReferenceCounted implements io.netty.handler.codec.http.multipart.InterfaceHttpData {

    // ========== ПОЛЯ ==========
    private final java.util.List value;
    private final java.nio.charset.Charset charset;
    private int size;

    // ========== МЕТОДЫ ==========

    InternalAttribute(java.nio.charset.Charset arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.util.AbstractReferenceCounted.<init>, java.util.ArrayList.<init>
        // Доступ к полям: io.netty.handler.codec.http.multipart.InternalAttribute.value, io.netty.handler.codec.http.multipart.InternalAttribute.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http.multipart.InterfaceHttpData$HttpDataType getHttpDataType() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.codec.http.multipart.InterfaceHttpData$HttpDataType.InternalAttribute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void addValue(java.lang.String arg0) {
        // Байткод инструкций: 26
        // Строковые константы: "value"
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.buffer.Unpooled.copiedBuffer, java.util.List.add, io.netty.buffer.ByteBuf.readableBytes
        // Доступ к полям: io.netty.handler.codec.http.multipart.InternalAttribute.charset, io.netty.handler.codec.http.multipart.InternalAttribute.value, io.netty.handler.codec.http.multipart.InternalAttribute.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addValue(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 26
        // Строковые константы: "value"
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.buffer.Unpooled.copiedBuffer, java.util.List.add, io.netty.buffer.ByteBuf.readableBytes
        // Доступ к полям: io.netty.handler.codec.http.multipart.InternalAttribute.charset, io.netty.handler.codec.http.multipart.InternalAttribute.value, io.netty.handler.codec.http.multipart.InternalAttribute.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setValue(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 41
        // Строковые константы: "value"
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.buffer.Unpooled.copiedBuffer, java.util.List.set, io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.release
        // Доступ к полям: io.netty.handler.codec.http.multipart.InternalAttribute.charset, io.netty.handler.codec.http.multipart.InternalAttribute.value, io.netty.handler.codec.http.multipart.InternalAttribute.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.InternalAttribute.getName, java.lang.String.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.http.multipart.InternalAttribute.getName, java.lang.String.equalsIgnoreCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int compareTo(io.netty.handler.codec.http.multipart.InterfaceHttpData arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "Cannot compare ", " with "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, io.netty.handler.codec.http.multipart.InternalAttribute.getHttpDataType, io.netty.handler.codec.http.multipart.InterfaceHttpData.getHttpDataType, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int compareTo(io.netty.handler.codec.http.multipart.InternalAttribute arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.multipart.InternalAttribute.getName, java.lang.String.compareToIgnoreCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.StringBuilder.<init>, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, io.netty.buffer.ByteBuf.toString
        // Доступ к полям: io.netty.handler.codec.http.multipart.InternalAttribute.value, io.netty.handler.codec.http.multipart.InternalAttribute.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.multipart.InternalAttribute.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.buffer.ByteBuf toByteBuf() {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.Unpooled.compositeBuffer, io.netty.buffer.CompositeByteBuf.addComponents, io.netty.handler.codec.http.multipart.InternalAttribute.size, io.netty.buffer.CompositeByteBuf.writerIndex, io.netty.buffer.CompositeByteBuf.readerIndex
        // Доступ к полям: io.netty.handler.codec.http.multipart.InternalAttribute.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 2
        // Строковые константы: "InternalAttribute"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void deallocate() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http.multipart.InterfaceHttpData retain() {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, io.netty.buffer.ByteBuf.retain
        // Доступ к полям: io.netty.handler.codec.http.multipart.InternalAttribute.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.InterfaceHttpData retain(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, io.netty.buffer.ByteBuf.retain
        // Доступ к полям: io.netty.handler.codec.http.multipart.InternalAttribute.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.InterfaceHttpData touch() {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, io.netty.buffer.ByteBuf.touch
        // Доступ к полям: io.netty.handler.codec.http.multipart.InternalAttribute.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.InterfaceHttpData touch(java.lang.Object arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, io.netty.buffer.ByteBuf.touch
        // Доступ к полям: io.netty.handler.codec.http.multipart.InternalAttribute.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.InternalAttribute.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.InternalAttribute.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.InternalAttribute.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.InternalAttribute.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.multipart.InternalAttribute.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
