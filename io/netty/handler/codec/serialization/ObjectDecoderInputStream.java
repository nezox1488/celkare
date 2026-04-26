package io.netty.handler.codec.serialization;

// Декомпилировано с демаппингом из: io/netty/handler/codec/serialization/ObjectDecoderInputStream.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ObjectDecoderInputStream extends java.io.InputStream implements java.io.ObjectInput {

    // ========== ПОЛЯ ==========
    private final java.io.DataInputStream field42;
    private final int maxObjectSize;
    private final io.netty.handler.codec.serialization.ClassResolver classResolver;

    // ========== МЕТОДЫ ==========

    public ObjectDecoderInputStream(java.io.InputStream arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.serialization.ObjectDecoderInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectDecoderInputStream(java.io.InputStream arg0, java.lang.ClassLoader arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 1048576
        // Вызовы методов: io.netty.handler.codec.serialization.ObjectDecoderInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectDecoderInputStream(java.io.InputStream arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.serialization.ObjectDecoderInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectDecoderInputStream(java.io.InputStream arg0, java.lang.ClassLoader arg1, int arg2) {
        // Байткод инструкций: 49
        // Строковые константы: "in", "maxObjectSize: "
        // Вызовы методов: java.io.InputStream.<init>, java.lang.NullPointerException.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.handler.codec.serialization.ObjectDecoderInputStream.in, io.netty.handler.codec.serialization.ObjectDecoderInputStream.classResolver, io.netty.handler.codec.serialization.ObjectDecoderInputStream.maxObjectSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object readObject() throws java.lang.ClassNotFoundException, java.io.IOException {
        // Байткод инструкций: 51
        // Строковые константы: "invalid data length: ", "data length too big: ", " (max: "
        // Вызовы методов: io.netty.handler.codec.serialization.ObjectDecoderInputStream.readInt, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.io.StreamCorruptedException.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.serialization.ObjectDecoderInputStream.maxObjectSize, io.netty.handler.codec.serialization.ObjectDecoderInputStream.in, io.netty.handler.codec.serialization.ObjectDecoderInputStream.classResolver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int available() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.DataInputStream.available
        // Доступ к полям: io.netty.handler.codec.serialization.ObjectDecoderInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.DataInputStream.close
        // Доступ к полям: io.netty.handler.codec.serialization.ObjectDecoderInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void mark(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.io.DataInputStream.mark
        // Доступ к полям: io.netty.handler.codec.serialization.ObjectDecoderInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean markSupported() {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.DataInputStream.markSupported
        // Доступ к полям: io.netty.handler.codec.serialization.ObjectDecoderInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.DataInputStream.read
        // Доступ к полям: io.netty.handler.codec.serialization.ObjectDecoderInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int read(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.io.DataInputStream.read
        // Доступ к полям: io.netty.handler.codec.serialization.ObjectDecoderInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int read(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: java.io.DataInputStream.read
        // Доступ к полям: io.netty.handler.codec.serialization.ObjectDecoderInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final boolean readBoolean() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.DataInputStream.readBoolean
        // Доступ к полям: io.netty.handler.codec.serialization.ObjectDecoderInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final byte readByte() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.DataInputStream.readByte
        // Доступ к полям: io.netty.handler.codec.serialization.ObjectDecoderInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final char readChar() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.DataInputStream.readChar
        // Доступ к полям: io.netty.handler.codec.serialization.ObjectDecoderInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public final double readDouble() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.DataInputStream.readDouble
        // Доступ к полям: io.netty.handler.codec.serialization.ObjectDecoderInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final float readFloat() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.DataInputStream.readFloat
        // Доступ к полям: io.netty.handler.codec.serialization.ObjectDecoderInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public final void readFully(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.io.DataInputStream.readFully
        // Доступ к полям: io.netty.handler.codec.serialization.ObjectDecoderInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void readFully(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: java.io.DataInputStream.readFully
        // Доступ к полям: io.netty.handler.codec.serialization.ObjectDecoderInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int readInt() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.DataInputStream.readInt
        // Доступ к полям: io.netty.handler.codec.serialization.ObjectDecoderInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final java.lang.String readLine() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.DataInputStream.readLine
        // Доступ к полям: io.netty.handler.codec.serialization.ObjectDecoderInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final long readLong() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.DataInputStream.readLong
        // Доступ к полям: io.netty.handler.codec.serialization.ObjectDecoderInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public final short readShort() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.DataInputStream.readShort
        // Доступ к полям: io.netty.handler.codec.serialization.ObjectDecoderInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int readUnsignedByte() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.DataInputStream.readUnsignedByte
        // Доступ к полям: io.netty.handler.codec.serialization.ObjectDecoderInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int readUnsignedShort() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.DataInputStream.readUnsignedShort
        // Доступ к полям: io.netty.handler.codec.serialization.ObjectDecoderInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final java.lang.String readUTF() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.DataInputStream.readUTF
        // Доступ к полям: io.netty.handler.codec.serialization.ObjectDecoderInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void reset() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.DataInputStream.reset
        // Доступ к полям: io.netty.handler.codec.serialization.ObjectDecoderInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long skip(long arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: java.io.DataInputStream.skip
        // Доступ к полям: io.netty.handler.codec.serialization.ObjectDecoderInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public final int skipBytes(int arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: java.io.DataInputStream.skipBytes
        // Доступ к полям: io.netty.handler.codec.serialization.ObjectDecoderInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
