package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/ByteBufInputStream.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ByteBufInputStream extends java.io.InputStream implements java.io.DataInput {

    // ========== ПОЛЯ ==========
    private final io.netty.buffer.ByteBuf buffer;
    private final int startIndex;
    private final int endIndex;
    private boolean closed;
    private final boolean releaseOnClose;
    private final java.lang.StringBuilder lineBuf;

    // ========== МЕТОДЫ ==========

    public ByteBufInputStream(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBufInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteBufInputStream(io.netty.buffer.ByteBuf arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBufInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteBufInputStream(io.netty.buffer.ByteBuf arg0, boolean arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBufInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ByteBufInputStream(io.netty.buffer.ByteBuf arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 84
        // Строковые константы: "buffer", "length: ", "Too many bytes to be read - Ne..." и еще 1
        // Вызовы методов: java.io.InputStream.<init>, java.lang.StringBuilder.<init>, java.lang.NullPointerException.<init>, io.netty.buffer.ByteBuf.release, java.lang.StringBuilder.append и другие...
        // Доступ к полям: io.netty.buffer.ByteBufInputStream.lineBuf, io.netty.buffer.ByteBufInputStream.releaseOnClose, io.netty.buffer.ByteBufInputStream.buffer, io.netty.buffer.ByteBufInputStream.startIndex, io.netty.buffer.ByteBufInputStream.endIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int readBytes() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.ByteBuf.readerIndex
        // Доступ к полям: io.netty.buffer.ByteBufInputStream.buffer, io.netty.buffer.ByteBufInputStream.startIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 38
        // Вызовы методов: java.io.InputStream.close, io.netty.buffer.ByteBuf.release
        // Доступ к полям: io.netty.buffer.ByteBufInputStream.releaseOnClose, io.netty.buffer.ByteBufInputStream.closed, io.netty.buffer.ByteBufInputStream.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int available() throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.ByteBuf.readerIndex
        // Доступ к полям: io.netty.buffer.ByteBufInputStream.endIndex, io.netty.buffer.ByteBufInputStream.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void mark(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.ByteBuf.markReaderIndex
        // Доступ к полям: io.netty.buffer.ByteBufInputStream.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean markSupported() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.buffer.ByteBuf.isReadable, io.netty.buffer.ByteBuf.readByte
        // Доступ к полям: io.netty.buffer.ByteBufInputStream.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.buffer.ByteBufInputStream.available, java.lang.Math.min, io.netty.buffer.ByteBuf.readBytes
        // Доступ к полям: io.netty.buffer.ByteBufInputStream.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void reset() throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.ByteBuf.resetReaderIndex
        // Доступ к полям: io.netty.buffer.ByteBufInputStream.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long skip(long arg0) throws java.io.IOException {
        // Байткод инструкций: 16
        // Числовые константы: 2147483647, 2147483647
        // Вызовы методов: io.netty.buffer.ByteBufInputStream.skipBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean readBoolean() throws java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.buffer.ByteBufInputStream.checkAvailable, io.netty.buffer.ByteBufInputStream.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte readByte() throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.buffer.ByteBuf.isReadable, java.io.EOFException.<init>, io.netty.buffer.ByteBuf.readByte
        // Доступ к полям: io.netty.buffer.ByteBufInputStream.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public char readChar() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.ByteBufInputStream.readShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public double readDouble() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.ByteBufInputStream.readLong, java.lang.Double.longBitsToDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public float readFloat() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.ByteBufInputStream.readInt, java.lang.Float.intBitsToFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void readFully(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.ByteBufInputStream.readFully
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void readFully(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.buffer.ByteBufInputStream.checkAvailable, io.netty.buffer.ByteBuf.readBytes
        // Доступ к полям: io.netty.buffer.ByteBufInputStream.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int readInt() throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.ByteBufInputStream.checkAvailable, io.netty.buffer.ByteBuf.readInt
        // Доступ к полям: io.netty.buffer.ByteBufInputStream.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String readLine() throws java.io.IOException {
        // Байткод инструкций: 63
        // Вызовы методов: java.lang.StringBuilder.setLength, io.netty.buffer.ByteBuf.isReadable, java.lang.StringBuilder.length, java.lang.StringBuilder.toString, io.netty.buffer.ByteBuf.readUnsignedByte и другие...
        // Доступ к полям: io.netty.buffer.ByteBufInputStream.lineBuf, io.netty.buffer.ByteBufInputStream.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long readLong() throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.ByteBufInputStream.checkAvailable, io.netty.buffer.ByteBuf.readLong
        // Доступ к полям: io.netty.buffer.ByteBufInputStream.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public short readShort() throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.ByteBufInputStream.checkAvailable, io.netty.buffer.ByteBuf.readShort
        // Доступ к полям: io.netty.buffer.ByteBufInputStream.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String readUTF() throws java.io.IOException {
        // Байткод инструкций: 3
        // Вызовы методов: java.io.DataInputStream.readUTF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int readUnsignedByte() throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.ByteBufInputStream.readByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readUnsignedShort() throws java.io.IOException {
        // Байткод инструкций: 5
        // Числовые константы: 65535
        // Вызовы методов: io.netty.buffer.ByteBufInputStream.readShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int skipBytes(int arg0) throws java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.buffer.ByteBufInputStream.available, java.lang.Math.min, io.netty.buffer.ByteBuf.skipBytes
        // Доступ к полям: io.netty.buffer.ByteBufInputStream.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void checkAvailable(int arg0) throws java.io.IOException {
        // Байткод инструкций: 31
        // Строковые константы: "fieldSize cannot be a negative...", "fieldSize is too long! Length ...", ", but maximum is "
        // Вызовы методов: java.lang.IndexOutOfBoundsException.<init>, io.netty.buffer.ByteBufInputStream.available, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
