package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/HttpServerUpgradeHandler$UpgradeCodec.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface HttpServerUpgradeHandler$UpgradeCodec {

    // ========== МЕТОДЫ ==========

    public abstract java.util.Collection requiredUpgradeHeaders();

    public abstract boolean prepareUpgradeResponse(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http.FullHttpRequest arg1, io.netty.handler.codec.http.HttpHeaders arg2);

    public abstract void upgradeTo(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http.FullHttpRequest arg1);

}
