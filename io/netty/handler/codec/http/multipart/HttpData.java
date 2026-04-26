package io.netty.handler.codec.http.multipart;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/multipart/HttpData.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface HttpData implements io.netty.handler.codec.http.multipart.InterfaceHttpData, io.netty.buffer.ByteBufHolder {

    // ========== МЕТОДЫ ==========

    public abstract long getMaxSize();

    public abstract void setMaxSize(long arg0);

    public abstract void checkSize(long arg0) throws java.io.IOException;

    public abstract void setContent(io.netty.buffer.ByteBuf arg0) throws java.io.IOException;

    public abstract void addContent(io.netty.buffer.ByteBuf arg0, boolean arg1) throws java.io.IOException;

    public abstract void setContent(java.io.File arg0) throws java.io.IOException;

    public abstract void setContent(java.io.InputStream arg0) throws java.io.IOException;

    public abstract boolean isCompleted();

    public abstract long length();

    public abstract long definedLength();

    public abstract void delete();

    public abstract byte[] get() throws java.io.IOException;

    public abstract io.netty.buffer.ByteBuf getByteBuf() throws java.io.IOException;

    public abstract io.netty.buffer.ByteBuf getChunk(int arg0) throws java.io.IOException;

    public abstract java.lang.String getString() throws java.io.IOException;

    public abstract java.lang.String getString(java.nio.charset.Charset arg0) throws java.io.IOException;

    public abstract void setCharset(java.nio.charset.Charset arg0);

    public abstract java.nio.charset.Charset getCharset();

    public abstract boolean renameTo(java.io.File arg0) throws java.io.IOException;

    public abstract boolean isInMemory();

    public abstract java.io.File getFile() throws java.io.IOException;

    public abstract io.netty.handler.codec.http.multipart.HttpData copy();

    public abstract io.netty.handler.codec.http.multipart.HttpData duplicate();

    public abstract io.netty.handler.codec.http.multipart.HttpData retainedDuplicate();

    public abstract io.netty.handler.codec.http.multipart.HttpData replace(io.netty.buffer.ByteBuf arg0);

    public abstract io.netty.handler.codec.http.multipart.HttpData retain();

    public abstract io.netty.handler.codec.http.multipart.HttpData retain(int arg0);

    public abstract io.netty.handler.codec.http.multipart.HttpData touch();

    public abstract io.netty.handler.codec.http.multipart.HttpData touch(java.lang.Object arg0);

}
