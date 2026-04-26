package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/HpackEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class HpackEncoder {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.http2.HpackEncoder$HeaderEntry[] headerFields;
    private final io.netty.handler.codec.http2.HpackEncoder$HeaderEntry head;
    private final io.netty.handler.codec.http2.HpackHuffmanEncoder hpackHuffmanEncoder;
    private final byte hashMask;
    private final boolean ignoreMaxHeaderListSize;
    private long size;
    private long maxHeaderTableSize;
    private long maxHeaderListSize;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    HpackEncoder() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.HpackEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HpackEncoder(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.HpackEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HpackEncoder(boolean arg0, int arg1) {
        // Байткод инструкций: 53
        // Числовые константы: 2147483647, 4096, 4294967295
        // Вызовы методов: java.lang.Object.<init>, io.netty.handler.codec.http2.HpackEncoder$HeaderEntry.<init>, io.netty.handler.codec.http2.HpackHuffmanEncoder.<init>, java.lang.Math.min, java.lang.Math.max и другие...
        // Доступ к полям: io.netty.util.AsciiString.EMPTY_STRING, io.netty.handler.codec.http2.HpackEncoder.head, io.netty.handler.codec.http2.HpackEncoder.hpackHuffmanEncoder, io.netty.handler.codec.http2.HpackEncoder.ignoreMaxHeaderListSize, io.netty.handler.codec.http2.HpackEncoder.maxHeaderTableSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void encodeHeaders(int arg0, io.netty.buffer.ByteBuf arg1, io.netty.handler.codec.http2.Http2Headers arg2, io.netty.handler.codec.http2.Http2HeadersEncoder$SensitivityDetector arg3) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.handler.codec.http2.HpackEncoder.encodeHeadersIgnoreMaxHeaderListSize, io.netty.handler.codec.http2.HpackEncoder.encodeHeadersEnforceMaxHeaderListSize
        // Доступ к полям: io.netty.handler.codec.http2.HpackEncoder.ignoreMaxHeaderListSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void encodeHeadersEnforceMaxHeaderListSize(int arg0, io.netty.buffer.ByteBuf arg1, io.netty.handler.codec.http2.Http2Headers arg2, io.netty.handler.codec.http2.Http2HeadersEncoder$SensitivityDetector arg3) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 46
        // Вызовы методов: io.netty.handler.codec.http2.Http2Headers.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getKey, java.util.Map$Entry.getValue
        // Доступ к полям: io.netty.handler.codec.http2.HpackEncoder.maxHeaderListSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void encodeHeadersIgnoreMaxHeaderListSize(io.netty.buffer.ByteBuf arg0, io.netty.handler.codec.http2.Http2Headers arg1, io.netty.handler.codec.http2.Http2HeadersEncoder$SensitivityDetector arg2) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 34
        // Вызовы методов: io.netty.handler.codec.http2.Http2Headers.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getKey, java.util.Map$Entry.getValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void encodeHeader(io.netty.buffer.ByteBuf arg0, java.lang.CharSequence arg1, java.lang.CharSequence arg2, boolean arg3, long arg4) {
        // Байткод инструкций: 119
        // Вызовы методов: io.netty.handler.codec.http2.HpackEncoder.getNameIndex, io.netty.handler.codec.http2.HpackEncoder.encodeLiteral, io.netty.handler.codec.http2.HpackStaticTable.getIndex, io.netty.handler.codec.http2.HpackEncoder.encodeInteger, io.netty.handler.codec.http2.HpackEncoder.getEntry и другие...
        // Доступ к полям: io.netty.handler.codec.http2.HpackUtil$IndexType.NEVER, io.netty.handler.codec.http2.HpackEncoder.maxHeaderTableSize, io.netty.handler.codec.http2.HpackUtil$IndexType.NONE, io.netty.handler.codec.http2.HpackEncoder$HeaderEntry.index, io.netty.handler.codec.http2.HpackStaticTable.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setMaxHeaderTableSize(io.netty.buffer.ByteBuf arg0, long arg1) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 50
        // Строковые константы: "Header Table Size must be >= %..."
        // Числовые константы: 4294967295, 4294967295
        // Вызовы методов: java.lang.Long.valueOf, io.netty.handler.codec.http2.Http2Exception.connectionError, io.netty.handler.codec.http2.HpackEncoder.ensureCapacity, io.netty.handler.codec.http2.HpackEncoder.encodeInteger
        // Доступ к полям: io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR, io.netty.handler.codec.http2.HpackEncoder.maxHeaderTableSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getMaxHeaderTableSize() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.HpackEncoder.maxHeaderTableSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void setMaxHeaderListSize(long arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 35
        // Строковые константы: "Header List Size must be >= %d..."
        // Числовые константы: 4294967295, 4294967295
        // Вызовы методов: java.lang.Long.valueOf, io.netty.handler.codec.http2.Http2Exception.connectionError
        // Доступ к полям: io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR, io.netty.handler.codec.http2.HpackEncoder.maxHeaderListSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getMaxHeaderListSize() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.HpackEncoder.maxHeaderListSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static void encodeInteger(io.netty.buffer.ByteBuf arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http2.HpackEncoder.encodeInteger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void encodeInteger(io.netty.buffer.ByteBuf arg0, int arg1, int arg2, long arg3) {
        // Байткод инструкций: 82
        // Строковые константы: "N: "
        // Числовые константы: -128, 127, 128
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.AssertionError.<init>, io.netty.buffer.ByteBuf.writeByte и другие...
        // Доступ к полям: io.netty.handler.codec.http2.HpackEncoder.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void encodeStringLiteral(io.netty.buffer.ByteBuf arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 51
        // Вызовы методов: io.netty.handler.codec.http2.HpackHuffmanEncoder.getEncodedLength, java.lang.CharSequence.length, io.netty.handler.codec.http2.HpackEncoder.encodeInteger, io.netty.handler.codec.http2.HpackHuffmanEncoder.encode, io.netty.util.AsciiString.array и другие...
        // Доступ к полям: io.netty.handler.codec.http2.HpackEncoder.hpackHuffmanEncoder, io.netty.util.CharsetUtil.ISO_8859_1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void encodeLiteral(io.netty.buffer.ByteBuf arg0, java.lang.CharSequence arg1, java.lang.CharSequence arg2, io.netty.handler.codec.http2.HpackUtil$IndexType arg3, int arg4) {
        // Байткод инструкций: 72
        // Строковые константы: "should not reach here"
        // Вызовы методов: io.netty.handler.codec.http2.HpackUtil$IndexType.ordinal, io.netty.handler.codec.http2.HpackEncoder.encodeInteger, java.lang.Error.<init>, io.netty.handler.codec.http2.HpackEncoder.encodeStringLiteral и другие...
        // Доступ к полям: io.netty.handler.codec.http2.HpackEncoder$1.$SwitchMap$io$netty$handler$codec$http2$HpackUtil$IndexType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int getNameIndex(java.lang.CharSequence arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.handler.codec.http2.HpackStaticTable.getIndex, io.netty.handler.codec.http2.HpackEncoder.getIndex
        // Доступ к полям: io.netty.handler.codec.http2.HpackStaticTable.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(long arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.handler.codec.http2.HpackEncoder.length, io.netty.handler.codec.http2.HpackEncoder.remove
        // Доступ к полям: io.netty.handler.codec.http2.HpackEncoder.maxHeaderTableSize, io.netty.handler.codec.http2.HpackEncoder.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int length() {
        // Байткод инструкций: 21
        // Доступ к полям: io.netty.handler.codec.http2.HpackEncoder.size, io.netty.handler.codec.http2.HpackEncoder.head, io.netty.handler.codec.http2.HpackEncoder$HeaderEntry.after, io.netty.handler.codec.http2.HpackEncoder$HeaderEntry.index, io.netty.handler.codec.http2.HpackEncoder$HeaderEntry.before
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    long size() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.HpackEncoder.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    io.netty.handler.codec.http2.HpackHeaderField getHeaderField(int arg0) {
        // Байткод инструкций: 14
        // Доступ к полям: io.netty.handler.codec.http2.HpackEncoder.head, io.netty.handler.codec.http2.HpackEncoder$HeaderEntry.before
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.handler.codec.http2.HpackEncoder$HeaderEntry getEntry(java.lang.CharSequence arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 50
        // Вызовы методов: io.netty.handler.codec.http2.HpackEncoder.length, io.netty.util.AsciiString.hashCode, io.netty.handler.codec.http2.HpackEncoder.index, io.netty.handler.codec.http2.HpackUtil.equalsConstantTime
        // Доступ к полям: io.netty.handler.codec.http2.HpackEncoder.headerFields, io.netty.handler.codec.http2.HpackEncoder$HeaderEntry.hash, io.netty.handler.codec.http2.HpackEncoder$HeaderEntry.name, io.netty.handler.codec.http2.HpackEncoder$HeaderEntry.value, io.netty.handler.codec.http2.HpackEncoder$HeaderEntry.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int getIndex(java.lang.CharSequence arg0) {
        // Байткод инструкций: 46
        // Вызовы методов: io.netty.handler.codec.http2.HpackEncoder.length, io.netty.util.AsciiString.hashCode, io.netty.handler.codec.http2.HpackEncoder.index, io.netty.handler.codec.http2.HpackUtil.equalsConstantTime, io.netty.handler.codec.http2.HpackEncoder.getIndex
        // Доступ к полям: io.netty.handler.codec.http2.HpackEncoder.headerFields, io.netty.handler.codec.http2.HpackEncoder$HeaderEntry.hash, io.netty.handler.codec.http2.HpackEncoder$HeaderEntry.name, io.netty.handler.codec.http2.HpackEncoder$HeaderEntry.index, io.netty.handler.codec.http2.HpackEncoder$HeaderEntry.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getIndex(int arg0) {
        // Байткод инструкций: 16
        // Доступ к полям: io.netty.handler.codec.http2.HpackEncoder.head, io.netty.handler.codec.http2.HpackEncoder$HeaderEntry.before, io.netty.handler.codec.http2.HpackEncoder$HeaderEntry.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void add(java.lang.CharSequence arg0, java.lang.CharSequence arg1, long arg2) {
        // Байткод инструкций: 64
        // Вызовы методов: io.netty.handler.codec.http2.HpackEncoder.clear, io.netty.handler.codec.http2.HpackEncoder.remove, io.netty.util.AsciiString.hashCode, io.netty.handler.codec.http2.HpackEncoder.index, io.netty.handler.codec.http2.HpackEncoder$HeaderEntry.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.http2.HpackEncoder.maxHeaderTableSize, io.netty.handler.codec.http2.HpackEncoder.size, io.netty.handler.codec.http2.HpackEncoder.headerFields, io.netty.handler.codec.http2.HpackEncoder.head, io.netty.handler.codec.http2.HpackEncoder$HeaderEntry.before
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private io.netty.handler.codec.http2.HpackHeaderField remove() {
        // Байткод инструкций: 70
        // Вызовы методов: io.netty.handler.codec.http2.HpackEncoder.index, io.netty.handler.codec.http2.HpackEncoder$HeaderEntry.access$100, io.netty.handler.codec.http2.HpackEncoder$HeaderEntry.size и другие...
        // Доступ к полям: io.netty.handler.codec.http2.HpackEncoder.size, io.netty.handler.codec.http2.HpackEncoder.head, io.netty.handler.codec.http2.HpackEncoder$HeaderEntry.after, io.netty.handler.codec.http2.HpackEncoder$HeaderEntry.hash, io.netty.handler.codec.http2.HpackEncoder.headerFields
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void clear() {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: io.netty.handler.codec.http2.HpackEncoder.headerFields, io.netty.handler.codec.http2.HpackEncoder.head, io.netty.handler.codec.http2.HpackEncoder$HeaderEntry.after, io.netty.handler.codec.http2.HpackEncoder$HeaderEntry.before, io.netty.handler.codec.http2.HpackEncoder.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int index(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.http2.HpackEncoder.hashMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
