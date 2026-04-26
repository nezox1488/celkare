package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/DefaultHttp2LocalFlowController$FlowState.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract interface DefaultHttp2LocalFlowController$FlowState {

    // ========== МЕТОДЫ ==========

    public abstract int windowSize();

    public abstract int initialWindowSize();

    public abstract void window(int arg0);

    public abstract void incrementInitialStreamWindow(int arg0);

    public abstract boolean writeWindowUpdateIfNeeded() throws io.netty.handler.codec.http2.Http2Exception;

    public abstract boolean consumeBytes(int arg0) throws io.netty.handler.codec.http2.Http2Exception;

    public abstract int unconsumedBytes();

    public abstract float windowUpdateRatio();

    public abstract void windowUpdateRatio(float arg0);

    public abstract void receiveFlowControlledFrame(int arg0) throws io.netty.handler.codec.http2.Http2Exception;

    public abstract void incrementFlowControlWindows(int arg0) throws io.netty.handler.codec.http2.Http2Exception;

    public abstract void endOfStream(boolean arg0);

}
