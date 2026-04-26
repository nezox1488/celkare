package io.netty.handler.codec.http.multipart;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/multipart/AbstractDiskHttpData.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class AbstractDiskHttpData extends io.netty.handler.codec.http.multipart.AbstractHttpData {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private java.io.File file;
    private boolean isRenamed;
    private java.nio.channels.FileChannel fileChannel;

    // ========== МЕТОДЫ ==========

    protected AbstractDiskHttpData(java.lang.String arg0, java.nio.charset.Charset arg1, long arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.multipart.AbstractHttpData.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract java.lang.String getDiskFilename();

    protected abstract java.lang.String getPrefix();

    protected abstract java.lang.String getBaseDirectory();

    protected abstract java.lang.String getPostfix();

    protected abstract boolean deleteOnExit();

    private java.io.File tempFile() throws java.io.IOException {
        // Байткод инструкций: 49
        // Вызовы методов: io.netty.handler.codec.http.multipart.AbstractDiskHttpData.getDiskFilename, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, io.netty.handler.codec.http.multipart.AbstractDiskHttpData.getPostfix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setContent(io.netty.buffer.ByteBuf arg0) throws java.io.IOException {
        // Байткод инструкций: 171
        // Строковые константы: "buffer", "Out of size: ", " > " и еще 1
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.buffer.ByteBuf.readableBytes, io.netty.handler.codec.http.multipart.AbstractDiskHttpData.checkSize, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: io.netty.handler.codec.http.multipart.AbstractDiskHttpData.size, io.netty.handler.codec.http.multipart.AbstractDiskHttpData.definedSize, io.netty.handler.codec.http.multipart.AbstractDiskHttpData.file
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addContent(io.netty.buffer.ByteBuf arg0, boolean arg1) throws java.io.IOException {
        // Байткод инструкций: 173
        // Строковые константы: "Out of size: ", " > ", "buffer"
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.handler.codec.http.multipart.AbstractDiskHttpData.checkSize, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.handler.codec.http.multipart.AbstractDiskHttpData.size, io.netty.handler.codec.http.multipart.AbstractDiskHttpData.definedSize, io.netty.handler.codec.http.multipart.AbstractDiskHttpData.file, io.netty.handler.codec.http.multipart.AbstractDiskHttpData.fileChannel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setContent(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.handler.codec.http.multipart.AbstractDiskHttpData.delete, java.io.File.length, io.netty.handler.codec.http.multipart.AbstractDiskHttpData.checkSize, io.netty.handler.codec.http.multipart.AbstractDiskHttpData.setCompleted
        // Доступ к полям: io.netty.handler.codec.http.multipart.AbstractDiskHttpData.file, io.netty.handler.codec.http.multipart.AbstractDiskHttpData.size, io.netty.handler.codec.http.multipart.AbstractDiskHttpData.isRenamed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setContent(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 132
        // Строковые константы: "inputStream", "Failed to delete: {}", "Out of size: " и еще 1
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.handler.codec.http.multipart.AbstractDiskHttpData.delete, io.netty.handler.codec.http.multipart.AbstractDiskHttpData.tempFile, java.io.FileOutputStream.<init>, java.io.FileOutputStream.getChannel и другие...
        // Доступ к полям: io.netty.handler.codec.http.multipart.AbstractDiskHttpData.file, io.netty.handler.codec.http.multipart.AbstractDiskHttpData.size, io.netty.handler.codec.http.multipart.AbstractDiskHttpData.definedSize, io.netty.handler.codec.http.multipart.AbstractDiskHttpData.logger, io.netty.handler.codec.http.multipart.AbstractDiskHttpData.isRenamed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void delete() {
        // Байткод инструкций: 49
        // Строковые константы: "Failed to close a file.", "Failed to delete: {}"
        // Вызовы методов: java.nio.channels.FileChannel.force, java.nio.channels.FileChannel.close, io.netty.util.internal.logging.InternalLogger.warn, java.io.File.exists, java.io.File.delete
        // Доступ к полям: io.netty.handler.codec.http.multipart.AbstractDiskHttpData.fileChannel, io.netty.handler.codec.http.multipart.AbstractDiskHttpData.logger, io.netty.handler.codec.http.multipart.AbstractDiskHttpData.isRenamed, io.netty.handler.codec.http.multipart.AbstractDiskHttpData.file
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte[] get() throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.http.multipart.AbstractDiskHttpData.readFrom
        // Доступ к полям: io.netty.handler.codec.http.multipart.AbstractDiskHttpData.file, io.netty.util.internal.EmptyArrays.EMPTY_BYTES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getByteBuf() throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http.multipart.AbstractDiskHttpData.readFrom, io.netty.buffer.Unpooled.wrappedBuffer
        // Доступ к полям: io.netty.handler.codec.http.multipart.AbstractDiskHttpData.file, io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getChunk(int arg0) throws java.io.IOException {
        // Байткод инструкций: 75
        // Вызовы методов: java.io.FileInputStream.<init>, java.io.FileInputStream.getChannel, java.nio.ByteBuffer.allocate, java.nio.channels.FileChannel.read, java.nio.channels.FileChannel.close и другие...
        // Доступ к полям: io.netty.handler.codec.http.multipart.AbstractDiskHttpData.file, io.netty.buffer.Unpooled.EMPTY_BUFFER, io.netty.handler.codec.http.multipart.AbstractDiskHttpData.fileChannel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getString() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.AbstractDiskHttpData.getString
        // Доступ к полям: io.netty.handler.codec.http.HttpConstants.DEFAULT_CHARSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getString(java.nio.charset.Charset arg0) throws java.io.IOException {
        // Байткод инструкций: 31
        // Строковые константы: ""
        // Вызовы методов: io.netty.handler.codec.http.multipart.AbstractDiskHttpData.readFrom, java.nio.charset.Charset.name, java.lang.String.<init>
        // Доступ к полям: io.netty.handler.codec.http.multipart.AbstractDiskHttpData.file, io.netty.handler.codec.http.HttpConstants.DEFAULT_CHARSET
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
        // Байткод инструкций: 260
        // Строковые константы: "dest", "No file defined so cannot be r...", "Multiple exceptions detected, ..." и еще 7
        // Числовые константы: 8196
        // Вызовы методов: java.lang.NullPointerException.<init>, java.io.IOException.<init>, java.io.File.renameTo, java.io.FileInputStream.<init>, java.io.FileOutputStream.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.http.multipart.AbstractDiskHttpData.file, io.netty.handler.codec.http.multipart.AbstractDiskHttpData.size, io.netty.handler.codec.http.multipart.AbstractDiskHttpData.logger, io.netty.handler.codec.http.multipart.AbstractDiskHttpData.isRenamed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static byte[] readFrom(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 58
        // Строковые константы: "File too big to be loaded in m..."
        // Числовые константы: 2147483647
        // Вызовы методов: java.io.File.length, java.lang.IllegalArgumentException.<init>, java.io.FileInputStream.<init>, java.io.FileInputStream.getChannel, java.nio.ByteBuffer.wrap и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.io.File getFile() throws java.io.IOException {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.multipart.AbstractDiskHttpData.file
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.HttpData touch() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.HttpData touch(java.lang.Object arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.InterfaceHttpData touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.AbstractDiskHttpData.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.InterfaceHttpData touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.AbstractDiskHttpData.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.AbstractDiskHttpData.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.AbstractDiskHttpData.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.AbstractDiskHttpData.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.AbstractDiskHttpData.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
