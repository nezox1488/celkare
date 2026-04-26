package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2Settings.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class Http2Settings extends io.netty.util.collection.CharObjectHashMap {

    // ========== ПОЛЯ ==========
    private static final int DEFAULT_CAPACITY = 13;
    private static final java.lang.Long FALSE;
    private static final java.lang.Long TRUE;

    // ========== МЕТОДЫ ==========

    public Http2Settings() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2Settings.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Http2Settings(int arg0, float arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.collection.CharObjectHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Http2Settings(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.collection.CharObjectHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Long put(char arg0, java.lang.Long arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.http2.Http2Settings.verifyStandardSetting, io.netty.util.collection.CharObjectHashMap.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Long headerTableSize() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.Http2Settings.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Settings headerTableSize(long arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Long.valueOf, io.netty.handler.codec.http2.Http2Settings.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Boolean pushEnabled() {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.http2.Http2Settings.get, java.lang.Long.equals, java.lang.Boolean.valueOf
        // Доступ к полям: io.netty.handler.codec.http2.Http2Settings.TRUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Settings pushEnabled(boolean arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http2.Http2Settings.put
        // Доступ к полям: io.netty.handler.codec.http2.Http2Settings.TRUE, io.netty.handler.codec.http2.Http2Settings.FALSE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Long maxConcurrentStreams() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.Http2Settings.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Settings maxConcurrentStreams(long arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Long.valueOf, io.netty.handler.codec.http2.Http2Settings.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Integer initialWindowSize() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2Settings.getIntValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Settings initialWindowSize(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Long.valueOf, io.netty.handler.codec.http2.Http2Settings.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Integer maxFrameSize() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2Settings.getIntValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Settings maxFrameSize(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Long.valueOf, io.netty.handler.codec.http2.Http2Settings.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Long maxHeaderListSize() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.Http2Settings.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Settings maxHeaderListSize(long arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Long.valueOf, io.netty.handler.codec.http2.Http2Settings.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2Settings copyFrom(io.netty.handler.codec.http2.Http2Settings arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http2.Http2Settings.clear, io.netty.handler.codec.http2.Http2Settings.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Integer getIntValue(char arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.handler.codec.http2.Http2Settings.get, java.lang.Long.intValue, java.lang.Integer.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void verifyStandardSetting(int arg0, java.lang.Long arg1) {
        // Байткод инструкций: 144
        // Строковые константы: "value", "Setting HEADER_TABLE_SIZE is i...", "Setting ENABLE_PUSH is invalid..." и еще 4
        // Числовые константы: 4294967295, 4294967295, 2147483647, 4294967295
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, java.lang.Long.longValue, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.String keyToString(char arg0) {
        // Байткод инструкций: 25
        // Строковые константы: "HEADER_TABLE_SIZE", "ENABLE_PUSH", "MAX_CONCURRENT_STREAMS" и еще 3
        // Вызовы методов: io.netty.util.collection.CharObjectHashMap.keyToString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.http2.Http2Settings defaultSettings() {
        // Байткод инструкций: 6
        // Числовые константы: 8192
        // Вызовы методов: io.netty.handler.codec.http2.Http2Settings.<init>, io.netty.handler.codec.http2.Http2Settings.maxHeaderListSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object put(char arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.Http2Settings.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
