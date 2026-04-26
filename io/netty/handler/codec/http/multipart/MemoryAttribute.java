package io.netty.handler.codec.http.multipart;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/multipart/MemoryAttribute.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class MemoryAttribute extends io.netty.handler.codec.http.multipart.AbstractMemoryHttpData implements io.netty.handler.codec.http.multipart.Attribute {

    // ========== МЕТОДЫ ==========

    public MemoryAttribute(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.multipart.MemoryAttribute.<init>
        // Доступ к полям: io.netty.handler.codec.http.HttpConstants.DEFAULT_CHARSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public MemoryAttribute(java.lang.String arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.multipart.MemoryAttribute.<init>
        // Доступ к полям: io.netty.handler.codec.http.HttpConstants.DEFAULT_CHARSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public MemoryAttribute(java.lang.String arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.multipart.AbstractMemoryHttpData.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public MemoryAttribute(java.lang.String arg0, long arg1, java.nio.charset.Charset arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.multipart.AbstractMemoryHttpData.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public MemoryAttribute(java.lang.String arg0, java.lang.String arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.multipart.MemoryAttribute.<init>
        // Доступ к полям: io.netty.handler.codec.http.HttpConstants.DEFAULT_CHARSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public MemoryAttribute(java.lang.String arg0, java.lang.String arg1, java.nio.charset.Charset arg2) throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.http.multipart.AbstractMemoryHttpData.<init>, io.netty.handler.codec.http.multipart.MemoryAttribute.setValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http.multipart.InterfaceHttpData$HttpDataType getHttpDataType() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.codec.http.multipart.InterfaceHttpData$HttpDataType.Attribute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getValue() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.multipart.MemoryAttribute.getByteBuf, io.netty.handler.codec.http.multipart.MemoryAttribute.getCharset, io.netty.buffer.ByteBuf.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setValue(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 36
        // Строковые константы: "value"
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.handler.codec.http.multipart.MemoryAttribute.getCharset, java.lang.String.getBytes, io.netty.handler.codec.http.multipart.MemoryAttribute.checkSize, io.netty.buffer.Unpooled.wrappedBuffer
        // Доступ к полям: io.netty.handler.codec.http.multipart.MemoryAttribute.definedSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addContent(io.netty.buffer.ByteBuf arg0, boolean arg1) throws java.io.IOException {
        // Байткод инструкций: 37
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.handler.codec.http.multipart.MemoryAttribute.checkSize, io.netty.handler.codec.http.multipart.AbstractMemoryHttpData.addContent
        // Доступ к полям: io.netty.handler.codec.http.multipart.MemoryAttribute.size, io.netty.handler.codec.http.multipart.MemoryAttribute.definedSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.MemoryAttribute.getName, java.lang.String.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.http.multipart.MemoryAttribute.getName, io.netty.handler.codec.http.multipart.Attribute.getName, java.lang.String.equalsIgnoreCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int compareTo(io.netty.handler.codec.http.multipart.InterfaceHttpData arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "Cannot compare ", " with "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, io.netty.handler.codec.http.multipart.MemoryAttribute.getHttpDataType, io.netty.handler.codec.http.multipart.InterfaceHttpData.getHttpDataType, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int compareTo(io.netty.handler.codec.http.multipart.Attribute arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.multipart.MemoryAttribute.getName, io.netty.handler.codec.http.multipart.Attribute.getName, java.lang.String.compareToIgnoreCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.StringBuilder.<init>, io.netty.handler.codec.http.multipart.MemoryAttribute.getName, java.lang.StringBuilder.append, io.netty.handler.codec.http.multipart.MemoryAttribute.getValue, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.Attribute copy() {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.handler.codec.http.multipart.MemoryAttribute.content, io.netty.buffer.ByteBuf.copy, io.netty.handler.codec.http.multipart.MemoryAttribute.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.Attribute duplicate() {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.handler.codec.http.multipart.MemoryAttribute.content, io.netty.buffer.ByteBuf.duplicate, io.netty.handler.codec.http.multipart.MemoryAttribute.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.Attribute retainedDuplicate() {
        // Байткод инструкций: 44
        // Вызовы методов: io.netty.handler.codec.http.multipart.MemoryAttribute.content, io.netty.buffer.ByteBuf.retainedDuplicate, io.netty.handler.codec.http.multipart.MemoryAttribute.replace, io.netty.buffer.ByteBuf.release
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.Attribute replace(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: io.netty.handler.codec.http.multipart.MemoryAttribute.getName, io.netty.handler.codec.http.multipart.MemoryAttribute.<init>, io.netty.handler.codec.http.multipart.MemoryAttribute.getCharset, io.netty.handler.codec.http.multipart.MemoryAttribute.setCharset, io.netty.handler.codec.http.multipart.MemoryAttribute.setContent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.Attribute retain() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.multipart.AbstractMemoryHttpData.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.Attribute retain(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.multipart.AbstractMemoryHttpData.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.Attribute touch() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.multipart.AbstractMemoryHttpData.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.Attribute touch(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.multipart.AbstractMemoryHttpData.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.HttpData touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.MemoryAttribute.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.HttpData touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.MemoryAttribute.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.HttpData retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.MemoryAttribute.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.HttpData retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.MemoryAttribute.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.HttpData replace(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.MemoryAttribute.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.HttpData retainedDuplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.MemoryAttribute.retainedDuplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.HttpData duplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.MemoryAttribute.duplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.HttpData copy() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.MemoryAttribute.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.InterfaceHttpData touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.MemoryAttribute.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.InterfaceHttpData touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.MemoryAttribute.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.InterfaceHttpData retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.MemoryAttribute.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.InterfaceHttpData retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.MemoryAttribute.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.multipart.MemoryAttribute.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.util.ReferenceCounted touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.MemoryAttribute.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.MemoryAttribute.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.MemoryAttribute.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.MemoryAttribute.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.MemoryAttribute.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.MemoryAttribute.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.MemoryAttribute.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.MemoryAttribute.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder replace(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.MemoryAttribute.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder retainedDuplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.MemoryAttribute.retainedDuplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder duplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.MemoryAttribute.duplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder copy() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.MemoryAttribute.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
