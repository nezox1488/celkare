package io.netty.handler.codec.spdy;

// Декомпилировано с демаппингом из: io/netty/handler/codec/spdy/SpdySettingsFrame.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface SpdySettingsFrame implements io.netty.handler.codec.spdy.SpdyFrame {

    // ========== ПОЛЯ ==========
    public static final int SETTINGS_MINOR_VERSION = 0;
    public static final int SETTINGS_UPLOAD_BANDWIDTH = 1;
    public static final int SETTINGS_DOWNLOAD_BANDWIDTH = 2;
    public static final int SETTINGS_ROUND_TRIP_TIME = 3;
    public static final int SETTINGS_MAX_CONCURRENT_STREAMS = 4;
    public static final int SETTINGS_CURRENT_CWND = 5;
    public static final int SETTINGS_DOWNLOAD_RETRANS_RATE = 6;
    public static final int SETTINGS_INITIAL_WINDOW_SIZE = 7;
    public static final int SETTINGS_CLIENT_CERTIFICATE_VECTOR_SIZE = 8;

    // ========== МЕТОДЫ ==========

    public abstract java.util.Set ids();

    public abstract boolean isSet(int arg0);

    public abstract int getValue(int arg0);

    public abstract io.netty.handler.codec.spdy.SpdySettingsFrame setValue(int arg0, int arg1);

    public abstract io.netty.handler.codec.spdy.SpdySettingsFrame setValue(int arg0, int arg1, boolean arg2, boolean arg3);

    public abstract io.netty.handler.codec.spdy.SpdySettingsFrame removeValue(int arg0);

    public abstract boolean isPersistValue(int arg0);

    public abstract io.netty.handler.codec.spdy.SpdySettingsFrame setPersistValue(int arg0, boolean arg1);

    public abstract boolean isPersisted(int arg0);

    public abstract io.netty.handler.codec.spdy.SpdySettingsFrame setPersisted(int arg0, boolean arg1);

    public abstract boolean clearPreviouslyPersistedSettings();

    public abstract io.netty.handler.codec.spdy.SpdySettingsFrame setClearPreviouslyPersistedSettings(boolean arg0);

}
