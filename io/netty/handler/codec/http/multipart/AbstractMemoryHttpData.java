package io.netty.handler.codec.http.multipart;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/multipart/AbstractMemoryHttpData.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class AbstractMemoryHttpData extends io.netty.handler.codec.http.multipart.AbstractHttpData {

    // ========== ПОЛЯ ==========
    private io.netty.buffer.ByteBuf byteBuf;
    private int chunkPosition;

    // ========== МЕТОДЫ ==========

    protected AbstractMemoryHttpData(java.lang.String arg0, java.nio.charset.Charset arg1, long arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.multipart.AbstractHttpData.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setContent(io.netty.buffer.ByteBuf arg0) throws java.io.IOException {
        // Байткод инструкций: 60
        // Строковые константы: "buffer", "Out of size: ", " > "
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.buffer.ByteBuf.readableBytes, io.netty.handler.codec.http.multipart.AbstractMemoryHttpData.checkSize, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: io.netty.handler.codec.http.multipart.AbstractMemoryHttpData.definedSize, io.netty.handler.codec.http.multipart.AbstractMemoryHttpData.byteBuf, io.netty.handler.codec.http.multipart.AbstractMemoryHttpData.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setContent(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 90
        // Строковые константы: "inputStream", "Out of size: ", " > "
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.buffer.Unpooled.buffer, java.io.InputStream.read, io.netty.buffer.ByteBuf.writeBytes, io.netty.handler.codec.http.multipart.AbstractMemoryHttpData.checkSize и другие...
        // Доступ к полям: io.netty.handler.codec.http.multipart.AbstractMemoryHttpData.size, io.netty.handler.codec.http.multipart.AbstractMemoryHttpData.definedSize, io.netty.handler.codec.http.multipart.AbstractMemoryHttpData.byteBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addContent(io.netty.buffer.ByteBuf arg0, boolean arg1) throws java.io.IOException {
        // Байткод инструкций: 112
        // Строковые константы: "Out of size: ", " > ", "buffer"
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.handler.codec.http.multipart.AbstractMemoryHttpData.checkSize, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.handler.codec.http.multipart.AbstractMemoryHttpData.size, io.netty.handler.codec.http.multipart.AbstractMemoryHttpData.definedSize, io.netty.handler.codec.http.multipart.AbstractMemoryHttpData.byteBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setContent(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 86
        // Строковые константы: "file", "File too big to be loaded in m..."
        // Числовые константы: 2147483647, 2147483647
        // Вызовы методов: java.lang.NullPointerException.<init>, java.io.File.length, java.lang.IllegalArgumentException.<init>, io.netty.handler.codec.http.multipart.AbstractMemoryHttpData.checkSize, java.io.FileInputStream.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.http.multipart.AbstractMemoryHttpData.byteBuf, io.netty.handler.codec.http.multipart.AbstractMemoryHttpData.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void delete() {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.buffer.ByteBuf.release
        // Доступ к полям: io.netty.handler.codec.http.multipart.AbstractMemoryHttpData.byteBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte[] get() {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.buffer.ByteBuf.array, io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.getBytes
        // Доступ к полям: io.netty.handler.codec.http.multipart.AbstractMemoryHttpData.byteBuf, io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getString() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.AbstractMemoryHttpData.getString
        // Доступ к полям: io.netty.handler.codec.http.HttpConstants.DEFAULT_CHARSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getString(java.nio.charset.Charset arg0) {
        // Байткод инструкций: 16
        // Строковые константы: ""
        // Вызовы методов: io.netty.buffer.ByteBuf.toString
        // Доступ к полям: io.netty.handler.codec.http.multipart.AbstractMemoryHttpData.byteBuf, io.netty.handler.codec.http.HttpConstants.DEFAULT_CHARSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getByteBuf() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.multipart.AbstractMemoryHttpData.byteBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getChunk(int arg0) throws java.io.IOException {
        // Байткод инструкций: 54
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.retainedSlice и другие...
        // Доступ к полям: io.netty.handler.codec.http.multipart.AbstractMemoryHttpData.byteBuf, io.netty.handler.codec.http.multipart.AbstractMemoryHttpData.chunkPosition, io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isInMemory() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean renameTo(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 101
        // Строковые константы: "dest", "file exists already: "
        // Вызовы методов: java.lang.NullPointerException.<init>, java.io.File.createNewFile, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.handler.codec.http.multipart.AbstractMemoryHttpData.byteBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.io.File getFile() throws java.io.IOException {
        // Байткод инструкций: 5
        // Строковые константы: "Not represented by a file"
        // Вызовы методов: java.io.IOException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.HttpData touch() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.AbstractMemoryHttpData.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.HttpData touch(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.ByteBuf.touch
        // Доступ к полям: io.netty.handler.codec.http.multipart.AbstractMemoryHttpData.byteBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.InterfaceHttpData touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.AbstractMemoryHttpData.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.InterfaceHttpData touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.AbstractMemoryHttpData.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.AbstractMemoryHttpData.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.AbstractMemoryHttpData.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.AbstractMemoryHttpData.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.AbstractMemoryHttpData.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
