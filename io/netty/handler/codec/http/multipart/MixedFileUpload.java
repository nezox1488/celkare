package io.netty.handler.codec.http.multipart;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/multipart/MixedFileUpload.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class MixedFileUpload implements io.netty.handler.codec.http.multipart.FileUpload {

    // ========== ПОЛЯ ==========
    private io.netty.handler.codec.http.multipart.FileUpload fileUpload;
    private final long limitSize;
    private final long definedSize;
    private long maxSize;

    // ========== МЕТОДЫ ==========

    public MixedFileUpload(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, java.nio.charset.Charset arg4, long arg5, long arg6) {
        // Байткод инструкций: 42
        // Числовые константы: -1
        // Вызовы методов: java.lang.Object.<init>, io.netty.handler.codec.http.multipart.DiskFileUpload.<init>, io.netty.handler.codec.http.multipart.MemoryFileUpload.<init>
        // Доступ к полям: io.netty.handler.codec.http.multipart.MixedFileUpload.maxSize, io.netty.handler.codec.http.multipart.MixedFileUpload.limitSize, io.netty.handler.codec.http.multipart.MixedFileUpload.fileUpload, io.netty.handler.codec.http.multipart.MixedFileUpload.definedSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getMaxSize() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.multipart.MixedFileUpload.maxSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void setMaxSize(long arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http.multipart.FileUpload.setMaxSize
        // Доступ к полям: io.netty.handler.codec.http.multipart.MixedFileUpload.maxSize, io.netty.handler.codec.http.multipart.MixedFileUpload.fileUpload
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void checkSize(long arg0) throws java.io.IOException {
        // Байткод инструкций: 17
        // Строковые константы: "Size exceed allowed maximum ca..."
        // Вызовы методов: java.io.IOException.<init>
        // Доступ к полям: io.netty.handler.codec.http.multipart.MixedFileUpload.maxSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addContent(io.netty.buffer.ByteBuf arg0, boolean arg1) throws java.io.IOException {
        // Байткод инструкций: 78
        // Вызовы методов: io.netty.handler.codec.http.multipart.FileUpload.length, io.netty.buffer.ByteBuf.readableBytes, io.netty.handler.codec.http.multipart.MixedFileUpload.checkSize, io.netty.handler.codec.http.multipart.FileUpload.getName, io.netty.handler.codec.http.multipart.FileUpload.getFilename и другие...
        // Доступ к полям: io.netty.handler.codec.http.multipart.MixedFileUpload.fileUpload, io.netty.handler.codec.http.multipart.MixedFileUpload.limitSize, io.netty.handler.codec.http.multipart.MixedFileUpload.definedSize, io.netty.handler.codec.http.multipart.MixedFileUpload.maxSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void delete() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.FileUpload.delete
        // Доступ к полям: io.netty.handler.codec.http.multipart.MixedFileUpload.fileUpload
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte[] get() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.FileUpload.get
        // Доступ к полям: io.netty.handler.codec.http.multipart.MixedFileUpload.fileUpload
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getByteBuf() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.FileUpload.getByteBuf
        // Доступ к полям: io.netty.handler.codec.http.multipart.MixedFileUpload.fileUpload
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.charset.Charset getCharset() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.FileUpload.getCharset
        // Доступ к полям: io.netty.handler.codec.http.multipart.MixedFileUpload.fileUpload
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getContentType() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.FileUpload.getContentType
        // Доступ к полям: io.netty.handler.codec.http.multipart.MixedFileUpload.fileUpload
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getContentTransferEncoding() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.FileUpload.getContentTransferEncoding
        // Доступ к полям: io.netty.handler.codec.http.multipart.MixedFileUpload.fileUpload
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getFilename() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.FileUpload.getFilename
        // Доступ к полям: io.netty.handler.codec.http.multipart.MixedFileUpload.fileUpload
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getString() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.FileUpload.getString
        // Доступ к полям: io.netty.handler.codec.http.multipart.MixedFileUpload.fileUpload
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getString(java.nio.charset.Charset arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.multipart.FileUpload.getString
        // Доступ к полям: io.netty.handler.codec.http.multipart.MixedFileUpload.fileUpload
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isCompleted() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.FileUpload.isCompleted
        // Доступ к полям: io.netty.handler.codec.http.multipart.MixedFileUpload.fileUpload
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isInMemory() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.FileUpload.isInMemory
        // Доступ к полям: io.netty.handler.codec.http.multipart.MixedFileUpload.fileUpload
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long length() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.FileUpload.length
        // Доступ к полям: io.netty.handler.codec.http.multipart.MixedFileUpload.fileUpload
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long definedLength() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.FileUpload.definedLength
        // Доступ к полям: io.netty.handler.codec.http.multipart.MixedFileUpload.fileUpload
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean renameTo(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.multipart.FileUpload.renameTo
        // Доступ к полям: io.netty.handler.codec.http.multipart.MixedFileUpload.fileUpload
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setCharset(java.nio.charset.Charset arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.multipart.FileUpload.setCharset
        // Доступ к полям: io.netty.handler.codec.http.multipart.MixedFileUpload.fileUpload
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setContent(io.netty.buffer.ByteBuf arg0) throws java.io.IOException {
        // Байткод инструкций: 50
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.handler.codec.http.multipart.MixedFileUpload.checkSize, io.netty.handler.codec.http.multipart.FileUpload.getName, io.netty.handler.codec.http.multipart.FileUpload.getFilename, io.netty.handler.codec.http.multipart.FileUpload.getContentType
        // Доступ к полям: io.netty.handler.codec.http.multipart.MixedFileUpload.limitSize, io.netty.handler.codec.http.multipart.MixedFileUpload.fileUpload, io.netty.handler.codec.http.multipart.MixedFileUpload.definedSize, io.netty.handler.codec.http.multipart.MixedFileUpload.maxSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setContent(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 48
        // Вызовы методов: java.io.File.length, io.netty.handler.codec.http.multipart.MixedFileUpload.checkSize, io.netty.handler.codec.http.multipart.FileUpload.getName, io.netty.handler.codec.http.multipart.FileUpload.getFilename, io.netty.handler.codec.http.multipart.FileUpload.getContentType
        // Доступ к полям: io.netty.handler.codec.http.multipart.MixedFileUpload.limitSize, io.netty.handler.codec.http.multipart.MixedFileUpload.fileUpload, io.netty.handler.codec.http.multipart.MixedFileUpload.definedSize, io.netty.handler.codec.http.multipart.MixedFileUpload.maxSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setContent(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 43
        // Вызовы методов: io.netty.handler.codec.http.multipart.FileUpload.getName, io.netty.handler.codec.http.multipart.FileUpload.getFilename, io.netty.handler.codec.http.multipart.FileUpload.getContentType, io.netty.handler.codec.http.multipart.FileUpload.getContentTransferEncoding, io.netty.handler.codec.http.multipart.FileUpload.getCharset
        // Доступ к полям: io.netty.handler.codec.http.multipart.MixedFileUpload.fileUpload, io.netty.handler.codec.http.multipart.MixedFileUpload.definedSize, io.netty.handler.codec.http.multipart.MixedFileUpload.maxSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setContentType(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.multipart.FileUpload.setContentType
        // Доступ к полям: io.netty.handler.codec.http.multipart.MixedFileUpload.fileUpload
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setContentTransferEncoding(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.multipart.FileUpload.setContentTransferEncoding
        // Доступ к полям: io.netty.handler.codec.http.multipart.MixedFileUpload.fileUpload
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setFilename(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.multipart.FileUpload.setFilename
        // Доступ к полям: io.netty.handler.codec.http.multipart.MixedFileUpload.fileUpload
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http.multipart.InterfaceHttpData$HttpDataType getHttpDataType() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.FileUpload.getHttpDataType
        // Доступ к полям: io.netty.handler.codec.http.multipart.MixedFileUpload.fileUpload
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.FileUpload.getName
        // Доступ к полям: io.netty.handler.codec.http.multipart.MixedFileUpload.fileUpload
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Object.hashCode
        // Доступ к полям: io.netty.handler.codec.http.multipart.MixedFileUpload.fileUpload
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Object.equals
        // Доступ к полям: io.netty.handler.codec.http.multipart.MixedFileUpload.fileUpload
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int compareTo(io.netty.handler.codec.http.multipart.InterfaceHttpData arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.multipart.FileUpload.compareTo
        // Доступ к полям: io.netty.handler.codec.http.multipart.MixedFileUpload.fileUpload
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 10
        // Строковые константы: "Mixed: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.handler.codec.http.multipart.MixedFileUpload.fileUpload
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf getChunk(int arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.multipart.FileUpload.getChunk
        // Доступ к полям: io.netty.handler.codec.http.multipart.MixedFileUpload.fileUpload
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.io.File getFile() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.FileUpload.getFile
        // Доступ к полям: io.netty.handler.codec.http.multipart.MixedFileUpload.fileUpload
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.FileUpload copy() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.FileUpload.copy
        // Доступ к полям: io.netty.handler.codec.http.multipart.MixedFileUpload.fileUpload
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.FileUpload duplicate() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.FileUpload.duplicate
        // Доступ к полям: io.netty.handler.codec.http.multipart.MixedFileUpload.fileUpload
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.FileUpload retainedDuplicate() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.FileUpload.retainedDuplicate
        // Доступ к полям: io.netty.handler.codec.http.multipart.MixedFileUpload.fileUpload
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.FileUpload replace(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.multipart.FileUpload.replace
        // Доступ к полям: io.netty.handler.codec.http.multipart.MixedFileUpload.fileUpload
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBuf content() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.FileUpload.content
        // Доступ к полям: io.netty.handler.codec.http.multipart.MixedFileUpload.fileUpload
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int refCnt() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.FileUpload.refCnt
        // Доступ к полям: io.netty.handler.codec.http.multipart.MixedFileUpload.fileUpload
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.handler.codec.http.multipart.FileUpload retain() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.multipart.FileUpload.retain
        // Доступ к полям: io.netty.handler.codec.http.multipart.MixedFileUpload.fileUpload
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.FileUpload retain(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http.multipart.FileUpload.retain
        // Доступ к полям: io.netty.handler.codec.http.multipart.MixedFileUpload.fileUpload
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.FileUpload touch() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.multipart.FileUpload.touch
        // Доступ к полям: io.netty.handler.codec.http.multipart.MixedFileUpload.fileUpload
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.FileUpload touch(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http.multipart.FileUpload.touch
        // Доступ к полям: io.netty.handler.codec.http.multipart.MixedFileUpload.fileUpload
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean release() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.FileUpload.release
        // Доступ к полям: io.netty.handler.codec.http.multipart.MixedFileUpload.fileUpload
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean release(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.multipart.FileUpload.release
        // Доступ к полям: io.netty.handler.codec.http.multipart.MixedFileUpload.fileUpload
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.handler.codec.http.multipart.HttpData touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.MixedFileUpload.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.HttpData touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.MixedFileUpload.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.HttpData retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.MixedFileUpload.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.HttpData retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.MixedFileUpload.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.HttpData replace(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.MixedFileUpload.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.HttpData retainedDuplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.MixedFileUpload.retainedDuplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.HttpData duplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.MixedFileUpload.duplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.HttpData copy() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.MixedFileUpload.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.InterfaceHttpData touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.MixedFileUpload.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.InterfaceHttpData touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.MixedFileUpload.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.InterfaceHttpData retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.MixedFileUpload.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.InterfaceHttpData retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.MixedFileUpload.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.multipart.MixedFileUpload.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.util.ReferenceCounted touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.MixedFileUpload.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.MixedFileUpload.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.MixedFileUpload.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.MixedFileUpload.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.MixedFileUpload.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.MixedFileUpload.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.MixedFileUpload.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.MixedFileUpload.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder replace(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.MixedFileUpload.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder retainedDuplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.MixedFileUpload.retainedDuplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder duplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.MixedFileUpload.duplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder copy() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.MixedFileUpload.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
