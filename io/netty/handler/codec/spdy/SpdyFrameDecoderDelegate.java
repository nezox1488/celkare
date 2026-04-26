package io.netty.handler.codec.spdy;

// Декомпилировано с демаппингом из: io/netty/handler/codec/spdy/SpdyFrameDecoderDelegate.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface SpdyFrameDecoderDelegate {

    // ========== МЕТОДЫ ==========

    public abstract void readDataFrame(int arg0, boolean arg1, io.netty.buffer.ByteBuf arg2);

    public abstract void readSynStreamFrame(int arg0, int arg1, byte arg2, boolean arg3, boolean arg4);

    public abstract void readSynReplyFrame(int arg0, boolean arg1);

    public abstract void readRstStreamFrame(int arg0, int arg1);

    public abstract void readSettingsFrame(boolean arg0);

    public abstract void readSetting(int arg0, int arg1, boolean arg2, boolean arg3);

    public abstract void readSettingsEnd();

    public abstract void readPingFrame(int arg0);

    public abstract void readGoAwayFrame(int arg0, int arg1);

    public abstract void readHeadersFrame(int arg0, boolean arg1);

    public abstract void readWindowUpdateFrame(int arg0, int arg1);

    public abstract void readHeaderBlock(io.netty.buffer.ByteBuf arg0);

    public abstract void readHeaderBlockEnd();

    public abstract void readFrameError(java.lang.String arg0);

}
