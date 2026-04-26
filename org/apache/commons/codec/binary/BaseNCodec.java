package org.apache.commons.codec.binary;

// Декомпилировано с демаппингом из: org/apache/commons/codec/binary/BaseNCodec.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class BaseNCodec implements org.apache.commons.codec.BinaryEncoder, org.apache.commons.codec.BinaryDecoder {

    // ========== ПОЛЯ ==========
    static final int EOF = -1;
    public static final int MIME_CHUNK_SIZE = 76;
    public static final int PEM_CHUNK_SIZE = 64;
    private static final int DEFAULT_BUFFER_RESIZE_FACTOR = 2;
    private static final int DEFAULT_BUFFER_SIZE = 8192;
    protected static final int MASK_8BITS = 255;
    protected static final byte PAD_DEFAULT = 61;
    protected final byte PAD = 61;
    protected final byte pad;
    private final int unencodedBlockSize;
    private final int encodedBlockSize;
    protected final int lineLength;
    private final int chunkSeparatorLength;

    // ========== МЕТОДЫ ==========

    protected BaseNCodec(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.codec.binary.BaseNCodec.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected BaseNCodec(int arg0, int arg1, int arg2, int arg3, byte arg4) {
        // Байткод инструкций: 41
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.commons.codec.binary.BaseNCodec.PAD, org.apache.commons.codec.binary.BaseNCodec.unencodedBlockSize, org.apache.commons.codec.binary.BaseNCodec.encodedBlockSize, org.apache.commons.codec.binary.BaseNCodec.lineLength, org.apache.commons.codec.binary.BaseNCodec.chunkSeparatorLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean hasData(org.apache.commons.codec.binary.BaseNCodec$Context arg0) {
        // Байткод инструкций: 9
        // Доступ к полям: org.apache.commons.codec.binary.BaseNCodec$Context.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    int available(org.apache.commons.codec.binary.BaseNCodec$Context arg0) {
        // Байткод инструкций: 13
        // Доступ к полям: org.apache.commons.codec.binary.BaseNCodec$Context.buffer, org.apache.commons.codec.binary.BaseNCodec$Context.pos, org.apache.commons.codec.binary.BaseNCodec$Context.readPos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int getDefaultBufferSize() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private byte[] resizeBuffer(org.apache.commons.codec.binary.BaseNCodec$Context arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: org.apache.commons.codec.binary.BaseNCodec.getDefaultBufferSize, java.lang.System.arraycopy
        // Доступ к полям: org.apache.commons.codec.binary.BaseNCodec$Context.buffer, org.apache.commons.codec.binary.BaseNCodec$Context.pos, org.apache.commons.codec.binary.BaseNCodec$Context.readPos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected byte[] ensureBufferSize(int arg0, org.apache.commons.codec.binary.BaseNCodec$Context arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.commons.codec.binary.BaseNCodec.resizeBuffer
        // Доступ к полям: org.apache.commons.codec.binary.BaseNCodec$Context.buffer, org.apache.commons.codec.binary.BaseNCodec$Context.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int readResults(byte[] arg0, int arg1, int arg2, org.apache.commons.codec.binary.BaseNCodec$Context arg3) {
        // Байткод инструкций: 44
        // Вызовы методов: org.apache.commons.codec.binary.BaseNCodec.available, java.lang.Math.min, java.lang.System.arraycopy
        // Доступ к полям: org.apache.commons.codec.binary.BaseNCodec$Context.buffer, org.apache.commons.codec.binary.BaseNCodec$Context.readPos, org.apache.commons.codec.binary.BaseNCodec$Context.pos, org.apache.commons.codec.binary.BaseNCodec$Context.eof
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected static boolean isWhiteSpace(byte arg0) {
        // Байткод инструкций: 8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object encode(java.lang.Object arg0) throws org.apache.commons.codec.EncoderException {
        // Байткод инструкций: 15
        // Строковые константы: "Parameter supplied to Base-N e..."
        // Вызовы методов: org.apache.commons.codec.EncoderException.<init>, org.apache.commons.codec.binary.BaseNCodec.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String encodeToString(byte[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.codec.binary.BaseNCodec.encode, org.apache.commons.codec.binary.StringUtils.newStringUtf8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String encodeAsString(byte[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.codec.binary.BaseNCodec.encode, org.apache.commons.codec.binary.StringUtils.newStringUtf8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object decode(java.lang.Object arg0) throws org.apache.commons.codec.DecoderException {
        // Байткод инструкций: 24
        // Строковые константы: "Parameter supplied to Base-N d..."
        // Вызовы методов: org.apache.commons.codec.binary.BaseNCodec.decode, org.apache.commons.codec.DecoderException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] decode(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.codec.binary.StringUtils.getBytesUtf8, org.apache.commons.codec.binary.BaseNCodec.decode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] decode(byte[] arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: org.apache.commons.codec.binary.BaseNCodec$Context.<init>, org.apache.commons.codec.binary.BaseNCodec.decode, org.apache.commons.codec.binary.BaseNCodec.readResults
        // Доступ к полям: org.apache.commons.codec.binary.BaseNCodec$Context.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] encode(byte[] arg0) {
        // Байткод инструкций: 43
        // Вызовы методов: org.apache.commons.codec.binary.BaseNCodec$Context.<init>, org.apache.commons.codec.binary.BaseNCodec.encode, org.apache.commons.codec.binary.BaseNCodec.readResults
        // Доступ к полям: org.apache.commons.codec.binary.BaseNCodec$Context.pos, org.apache.commons.codec.binary.BaseNCodec$Context.readPos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract void encode(byte[] arg0, int arg1, int arg2, org.apache.commons.codec.binary.BaseNCodec$Context arg3);

    abstract void decode(byte[] arg0, int arg1, int arg2, org.apache.commons.codec.binary.BaseNCodec$Context arg3);

    protected abstract boolean isInAlphabet(byte arg0);

    public boolean isInAlphabet(byte[] arg0, boolean arg1) {
        // Байткод инструкций: 35
        // Вызовы методов: org.apache.commons.codec.binary.BaseNCodec.isInAlphabet, org.apache.commons.codec.binary.BaseNCodec.isWhiteSpace
        // Доступ к полям: org.apache.commons.codec.binary.BaseNCodec.pad
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isInAlphabet(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.codec.binary.StringUtils.getBytesUtf8, org.apache.commons.codec.binary.BaseNCodec.isInAlphabet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean containsAlphabetOrPad(byte[] arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: org.apache.commons.codec.binary.BaseNCodec.isInAlphabet
        // Доступ к полям: org.apache.commons.codec.binary.BaseNCodec.pad
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long getEncodedLength(byte[] arg0) {
        // Байткод инструкций: 40
        // Доступ к полям: org.apache.commons.codec.binary.BaseNCodec.unencodedBlockSize, org.apache.commons.codec.binary.BaseNCodec.encodedBlockSize, org.apache.commons.codec.binary.BaseNCodec.lineLength, org.apache.commons.codec.binary.BaseNCodec.chunkSeparatorLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
