package io.netty.handler.codec.http.multipart;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/multipart/FileUpload.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface FileUpload implements io.netty.handler.codec.http.multipart.HttpData {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.String getFilename();

    public abstract void setFilename(java.lang.String arg0);

    public abstract void setContentType(java.lang.String arg0);

    public abstract java.lang.String getContentType();

    public abstract void setContentTransferEncoding(java.lang.String arg0);

    public abstract java.lang.String getContentTransferEncoding();

    public abstract io.netty.handler.codec.http.multipart.FileUpload copy();

    public abstract io.netty.handler.codec.http.multipart.FileUpload duplicate();

    public abstract io.netty.handler.codec.http.multipart.FileUpload retainedDuplicate();

    public abstract io.netty.handler.codec.http.multipart.FileUpload replace(io.netty.buffer.ByteBuf arg0);

    public abstract io.netty.handler.codec.http.multipart.FileUpload retain();

    public abstract io.netty.handler.codec.http.multipart.FileUpload retain(int arg0);

    public abstract io.netty.handler.codec.http.multipart.FileUpload touch();

    public abstract io.netty.handler.codec.http.multipart.FileUpload touch(java.lang.Object arg0);

}
