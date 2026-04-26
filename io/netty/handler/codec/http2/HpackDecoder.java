package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/HpackDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class HpackDecoder {

    // ========== ПОЛЯ ==========
    private static final io.netty.handler.codec.http2.Http2Exception DECODE_ULE_128_DECOMPRESSION_EXCEPTION;
    private static final io.netty.handler.codec.http2.Http2Exception DECODE_ULE_128_TO_LONG_DECOMPRESSION_EXCEPTION;
    private static final io.netty.handler.codec.http2.Http2Exception DECODE_ULE_128_TO_INT_DECOMPRESSION_EXCEPTION;
    private static final io.netty.handler.codec.http2.Http2Exception DECODE_ILLEGAL_INDEX_VALUE;
    private static final io.netty.handler.codec.http2.Http2Exception INDEX_HEADER_ILLEGAL_INDEX_VALUE;
    private static final io.netty.handler.codec.http2.Http2Exception READ_NAME_ILLEGAL_INDEX_VALUE;
    private static final io.netty.handler.codec.http2.Http2Exception INVALID_MAX_DYNAMIC_TABLE_SIZE;
    private static final io.netty.handler.codec.http2.Http2Exception MAX_DYNAMIC_TABLE_SIZE_CHANGE_REQUIRED;
    private static final byte READ_HEADER_REPRESENTATION = 0;
    private static final byte READ_MAX_DYNAMIC_TABLE_SIZE = 1;
    private static final byte READ_INDEXED_HEADER = 2;
    private static final byte READ_INDEXED_HEADER_NAME = 3;
    private static final byte READ_LITERAL_HEADER_NAME_LENGTH_PREFIX = 4;
    private static final byte READ_LITERAL_HEADER_NAME_LENGTH = 5;
    private static final byte READ_LITERAL_HEADER_NAME = 6;
    private static final byte READ_LITERAL_HEADER_VALUE_LENGTH_PREFIX = 7;
    private static final byte READ_LITERAL_HEADER_VALUE_LENGTH = 8;
    private static final byte READ_LITERAL_HEADER_VALUE = 9;
    private final io.netty.handler.codec.http2.HpackDynamicTable hpackDynamicTable;
    private final io.netty.handler.codec.http2.HpackHuffmanDecoder hpackHuffmanDecoder;
    private long maxHeaderListSizeGoAway;
    private long maxHeaderListSize;
    private long maxDynamicTableSize;
    private long encoderMaxDynamicTableSize;
    private boolean maxDynamicTableSizeChangeRequired;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    HpackDecoder(long arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.HpackDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    HpackDecoder(long arg0, int arg1, int arg2) {
        // Байткод инструкций: 35
        // Строковые константы: "maxHeaderListSize"
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.ObjectUtil.checkPositive, io.netty.handler.codec.http2.Http2CodecUtil.calculateMaxHeaderListSizeGoAway, io.netty.handler.codec.http2.HpackDynamicTable.<init>, io.netty.handler.codec.http2.HpackHuffmanDecoder.<init>
        // Доступ к полям: io.netty.handler.codec.http2.HpackDecoder.maxHeaderListSize, io.netty.handler.codec.http2.HpackDecoder.maxHeaderListSizeGoAway, io.netty.handler.codec.http2.HpackDecoder.encoderMaxDynamicTableSize, io.netty.handler.codec.http2.HpackDecoder.maxDynamicTableSize, io.netty.handler.codec.http2.HpackDecoder.maxDynamicTableSizeChangeRequired
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void decode(int arg0, io.netty.buffer.ByteBuf arg1, io.netty.handler.codec.http2.Http2Headers arg2, boolean arg3) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 479
        // Строковые константы: "should not reach here state: ", "Incomplete header block fragme..."
        // Вызовы методов: io.netty.buffer.ByteBuf.isReadable, io.netty.buffer.ByteBuf.readByte, io.netty.handler.codec.http2.HpackDecoder.getIndexedHeader, io.netty.handler.codec.http2.HpackDecoder.validate, io.netty.handler.codec.http2.HpackDecoder.addHeader и другие...
        // Доступ к полям: io.netty.handler.codec.http2.HpackUtil$IndexType.NONE, io.netty.handler.codec.http2.HpackDecoder.maxDynamicTableSizeChangeRequired, io.netty.handler.codec.http2.HpackDecoder.MAX_DYNAMIC_TABLE_SIZE_CHANGE_REQUIRED, io.netty.handler.codec.http2.HpackDecoder.DECODE_ILLEGAL_INDEX_VALUE, io.netty.handler.codec.http2.HpackHeaderField.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setMaxHeaderTableSize(long arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 50
        // Строковые константы: "Header Table Size must be >= %..."
        // Числовые константы: 4294967295, 4294967295
        // Вызовы методов: java.lang.Long.valueOf, io.netty.handler.codec.http2.Http2Exception.connectionError, io.netty.handler.codec.http2.HpackDynamicTable.setCapacity
        // Доступ к полям: io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR, io.netty.handler.codec.http2.HpackDecoder.maxDynamicTableSize, io.netty.handler.codec.http2.HpackDecoder.encoderMaxDynamicTableSize, io.netty.handler.codec.http2.HpackDecoder.maxDynamicTableSizeChangeRequired, io.netty.handler.codec.http2.HpackDecoder.hpackDynamicTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setMaxHeaderListSize(long arg0, long arg1) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 64
        // Строковые константы: "Header List Size GO_AWAY %d mu...", "Header List Size must be >= %d..."
        // Числовые константы: 4294967295, 4294967295
        // Вызовы методов: java.lang.Long.valueOf, io.netty.handler.codec.http2.Http2Exception.connectionError и другие...
        // Доступ к полям: io.netty.handler.codec.http2.Http2Error.INTERNAL_ERROR, io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR, io.netty.handler.codec.http2.HpackDecoder.maxHeaderListSize, io.netty.handler.codec.http2.HpackDecoder.maxHeaderListSizeGoAway
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getMaxHeaderListSize() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.HpackDecoder.maxHeaderListSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getMaxHeaderListSizeGoAway() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.HpackDecoder.maxHeaderListSizeGoAway
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getMaxHeaderTableSize() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.HpackDynamicTable.capacity
        // Доступ к полям: io.netty.handler.codec.http2.HpackDecoder.hpackDynamicTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    int length() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.HpackDynamicTable.length
        // Доступ к полям: io.netty.handler.codec.http2.HpackDecoder.hpackDynamicTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    long size() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.HpackDynamicTable.size
        // Доступ к полям: io.netty.handler.codec.http2.HpackDecoder.hpackDynamicTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    io.netty.handler.codec.http2.HpackHeaderField getHeaderField(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http2.HpackDynamicTable.getEntry
        // Доступ к полям: io.netty.handler.codec.http2.HpackDecoder.hpackDynamicTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void setDynamicTableSize(long arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.handler.codec.http2.HpackDynamicTable.setCapacity
        // Доступ к полям: io.netty.handler.codec.http2.HpackDecoder.maxDynamicTableSize, io.netty.handler.codec.http2.HpackDecoder.INVALID_MAX_DYNAMIC_TABLE_SIZE, io.netty.handler.codec.http2.HpackDecoder.encoderMaxDynamicTableSize, io.netty.handler.codec.http2.HpackDecoder.maxDynamicTableSizeChangeRequired, io.netty.handler.codec.http2.HpackDecoder.hpackDynamicTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private io.netty.handler.codec.http2.HpackDecoder$HeaderType validate(java.lang.CharSequence arg0, io.netty.handler.codec.http2.HpackDecoder$HeaderType arg1, boolean arg2) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 64
        // Строковые константы: "Pseudo-header field '%s' found...", "Invalid HTTP/2 pseudo-header '...", "Mix of request and response ps..."
        // Вызовы методов: io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName.hasPseudoHeaderFormat, io.netty.handler.codec.http2.Http2Exception.connectionError, io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName.getPseudoHeader, io.netty.handler.codec.http2.Http2Headers$PseudoHeaderName.isRequestOnly и другие...
        // Доступ к полям: io.netty.handler.codec.http2.HpackDecoder$HeaderType.REGULAR_HEADER, io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR, io.netty.handler.codec.http2.HpackDecoder$HeaderType.REQUEST_PSEUDO_HEADER, io.netty.handler.codec.http2.HpackDecoder$HeaderType.RESPONSE_PSEUDO_HEADER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.CharSequence readName(int arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 30
        // Вызовы методов: io.netty.handler.codec.http2.HpackStaticTable.getEntry, io.netty.handler.codec.http2.HpackDynamicTable.length, io.netty.handler.codec.http2.HpackDynamicTable.getEntry
        // Доступ к полям: io.netty.handler.codec.http2.HpackStaticTable.length, io.netty.handler.codec.http2.HpackHeaderField.name, io.netty.handler.codec.http2.HpackDecoder.hpackDynamicTable, io.netty.handler.codec.http2.HpackDecoder.READ_NAME_ILLEGAL_INDEX_VALUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.handler.codec.http2.HpackHeaderField getIndexedHeader(int arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 24
        // Вызовы методов: io.netty.handler.codec.http2.HpackStaticTable.getEntry, io.netty.handler.codec.http2.HpackDynamicTable.length, io.netty.handler.codec.http2.HpackDynamicTable.getEntry
        // Доступ к полям: io.netty.handler.codec.http2.HpackStaticTable.length, io.netty.handler.codec.http2.HpackDecoder.hpackDynamicTable, io.netty.handler.codec.http2.HpackDecoder.INDEX_HEADER_ILLEGAL_INDEX_VALUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private long insertHeader(io.netty.handler.codec.http2.Http2Headers arg0, java.lang.CharSequence arg1, java.lang.CharSequence arg2, io.netty.handler.codec.http2.HpackUtil$IndexType arg3, long arg4) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 33
        // Строковые константы: "should not reach here"
        // Вызовы методов: io.netty.handler.codec.http2.HpackDecoder.addHeader, io.netty.handler.codec.http2.HpackUtil$IndexType.ordinal, io.netty.handler.codec.http2.HpackHeaderField.<init>, io.netty.handler.codec.http2.HpackDynamicTable.add, java.lang.Error.<init>
        // Доступ к полям: io.netty.handler.codec.http2.HpackDecoder$1.$SwitchMap$io$netty$handler$codec$http2$HpackUtil$IndexType, io.netty.handler.codec.http2.HpackDecoder.hpackDynamicTable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private long addHeader(io.netty.handler.codec.http2.Http2Headers arg0, java.lang.CharSequence arg1, java.lang.CharSequence arg2, long arg3) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.handler.codec.http2.HpackHeaderField.sizeOf, io.netty.handler.codec.http2.Http2CodecUtil.headerListSizeExceeded, io.netty.handler.codec.http2.Http2Headers.add
        // Доступ к полям: io.netty.handler.codec.http2.HpackDecoder.maxHeaderListSizeGoAway
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private java.lang.CharSequence readStringLiteral(io.netty.buffer.ByteBuf arg0, int arg1, boolean arg2) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.handler.codec.http2.HpackHuffmanDecoder.decode, io.netty.buffer.ByteBuf.readBytes, io.netty.util.AsciiString.<init>
        // Доступ к полям: io.netty.handler.codec.http2.HpackDecoder.hpackHuffmanDecoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.IllegalArgumentException notEnoughDataException(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "decode only works with an enti..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int decodeULE128(io.netty.buffer.ByteBuf arg0, int arg1) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 22
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.buffer.ByteBuf.readerIndex, io.netty.handler.codec.http2.HpackDecoder.decodeULE128
        // Доступ к полям: io.netty.handler.codec.http2.HpackDecoder.DECODE_ULE_128_TO_INT_DECOMPRESSION_EXCEPTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static long decodeULE128(io.netty.buffer.ByteBuf arg0, long arg1) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 93
        // Числовые константы: 127, 127, 127
        // Вызовы методов: java.lang.AssertionError.<init>, io.netty.buffer.ByteBuf.writerIndex, io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.getByte и другие...
        // Доступ к полям: io.netty.handler.codec.http2.HpackDecoder.$assertionsDisabled, io.netty.handler.codec.http2.HpackDecoder.DECODE_ULE_128_TO_LONG_DECOMPRESSION_EXCEPTION, io.netty.handler.codec.http2.HpackDecoder.DECODE_ULE_128_DECOMPRESSION_EXCEPTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
