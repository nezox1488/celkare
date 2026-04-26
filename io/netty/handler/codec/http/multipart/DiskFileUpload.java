package io.netty.handler.codec.http.multipart;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/multipart/DiskFileUpload.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DiskFileUpload extends io.netty.handler.codec.http.multipart.AbstractDiskHttpData implements io.netty.handler.codec.http.multipart.FileUpload {

    // ========== ПОЛЯ ==========
    public static java.lang.String baseDirectory;
    public static boolean deleteOnExitTemporaryFile;
    public static final java.lang.String prefix = "FUp_";
    public static final java.lang.String postfix = ".tmp";
    private java.lang.String filename;
    private java.lang.String contentType;
    private java.lang.String contentTransferEncoding;

    // ========== МЕТОДЫ ==========

    public DiskFileUpload(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, java.nio.charset.Charset arg4, long arg5) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.http.multipart.AbstractDiskHttpData.<init>, io.netty.handler.codec.http.multipart.DiskFileUpload.setFilename, io.netty.handler.codec.http.multipart.DiskFileUpload.setContentType, io.netty.handler.codec.http.multipart.DiskFileUpload.setContentTransferEncoding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http.multipart.InterfaceHttpData$HttpDataType getHttpDataType() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.codec.http.multipart.InterfaceHttpData$HttpDataType.FileUpload
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getFilename() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.multipart.DiskFileUpload.filename
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setFilename(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "filename"
        // Вызовы методов: java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.handler.codec.http.multipart.DiskFileUpload.filename
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int hashCode() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.FileUploadUtil.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.handler.codec.http.multipart.FileUploadUtil.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int compareTo(io.netty.handler.codec.http.multipart.InterfaceHttpData arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "Cannot compare ", " with "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, io.netty.handler.codec.http.multipart.DiskFileUpload.getHttpDataType, io.netty.handler.codec.http.multipart.InterfaceHttpData.getHttpDataType, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int compareTo(io.netty.handler.codec.http.multipart.FileUpload arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.FileUploadUtil.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setContentType(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "contentType"
        // Вызовы методов: java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.handler.codec.http.multipart.DiskFileUpload.contentType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getContentType() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.multipart.DiskFileUpload.contentType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getContentTransferEncoding() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.multipart.DiskFileUpload.contentTransferEncoding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setContentTransferEncoding(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.handler.codec.http.multipart.DiskFileUpload.contentTransferEncoding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 105
        // Строковые константы: ": ", "; ", "="" и еще 13
        // Вызовы методов: io.netty.handler.codec.http.multipart.DiskFileUpload.getFile, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, io.netty.handler.codec.http.multipart.DiskFileUpload.getName, io.netty.handler.codec.http.multipart.DiskFileUpload.getCharset и другие...
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderNames.CONTENT_DISPOSITION, io.netty.handler.codec.http.HttpHeaderValues.FORM_DATA, io.netty.handler.codec.http.HttpHeaderValues.NAME, io.netty.handler.codec.http.HttpHeaderValues.FILENAME, io.netty.handler.codec.http.multipart.DiskFileUpload.filename
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean deleteOnExit() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.codec.http.multipart.DiskFileUpload.deleteOnExitTemporaryFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.lang.String getBaseDirectory() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.codec.http.multipart.DiskFileUpload.baseDirectory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String getDiskFilename() {
        // Байткод инструкций: 2
        // Строковые константы: "upload"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String getPostfix() {
        // Байткод инструкций: 2
        // Строковые константы: ".tmp"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String getPrefix() {
        // Байткод инструкций: 2
        // Строковые константы: "FUp_"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.FileUpload copy() {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.handler.codec.http.multipart.DiskFileUpload.content, io.netty.buffer.ByteBuf.copy, io.netty.handler.codec.http.multipart.DiskFileUpload.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.FileUpload duplicate() {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.handler.codec.http.multipart.DiskFileUpload.content, io.netty.buffer.ByteBuf.duplicate, io.netty.handler.codec.http.multipart.DiskFileUpload.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.FileUpload retainedDuplicate() {
        // Байткод инструкций: 44
        // Вызовы методов: io.netty.handler.codec.http.multipart.DiskFileUpload.content, io.netty.buffer.ByteBuf.retainedDuplicate, io.netty.handler.codec.http.multipart.DiskFileUpload.replace, io.netty.buffer.ByteBuf.release
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.FileUpload replace(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: io.netty.handler.codec.http.multipart.DiskFileUpload.getName, io.netty.handler.codec.http.multipart.DiskFileUpload.getFilename, io.netty.handler.codec.http.multipart.DiskFileUpload.getContentType, io.netty.handler.codec.http.multipart.DiskFileUpload.getContentTransferEncoding, io.netty.handler.codec.http.multipart.DiskFileUpload.getCharset
        // Доступ к полям: io.netty.handler.codec.http.multipart.DiskFileUpload.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.FileUpload retain(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.multipart.AbstractDiskHttpData.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.FileUpload retain() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.multipart.AbstractDiskHttpData.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.FileUpload touch() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.multipart.AbstractDiskHttpData.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.FileUpload touch(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.multipart.AbstractDiskHttpData.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.HttpData touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.DiskFileUpload.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.HttpData touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.DiskFileUpload.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.HttpData retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.DiskFileUpload.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.HttpData retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.DiskFileUpload.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.HttpData replace(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.DiskFileUpload.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.HttpData retainedDuplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.DiskFileUpload.retainedDuplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.HttpData duplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.DiskFileUpload.duplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.HttpData copy() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.DiskFileUpload.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.InterfaceHttpData touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.DiskFileUpload.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.InterfaceHttpData touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.DiskFileUpload.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.InterfaceHttpData retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.DiskFileUpload.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.multipart.InterfaceHttpData retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.DiskFileUpload.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.multipart.DiskFileUpload.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.util.ReferenceCounted touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.DiskFileUpload.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.DiskFileUpload.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.DiskFileUpload.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.DiskFileUpload.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.DiskFileUpload.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.DiskFileUpload.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.DiskFileUpload.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.DiskFileUpload.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder replace(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.multipart.DiskFileUpload.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder retainedDuplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.DiskFileUpload.retainedDuplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder duplicate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.DiskFileUpload.duplicate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufHolder copy() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.multipart.DiskFileUpload.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
