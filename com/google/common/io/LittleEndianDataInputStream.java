package com.google.common.io;

// Декомпилировано с демаппингом из: com/google/common/io/LittleEndianDataInputStream.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class LittleEndianDataInputStream extends java.io.FilterInputStream implements java.io.DataInput {

    // ========== МЕТОДЫ ==========

    public LittleEndianDataInputStream(java.io.InputStream arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.io.FilterInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String readLine() {
        // Байткод инструкций: 5
        // Строковые константы: "readLine is not supported"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void readFully(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.io.ByteStreams.readFully
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void readFully(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.io.ByteStreams.readFully
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skipBytes(int arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.io.InputStream.skip
        // Доступ к полям: com.google.common.io.LittleEndianDataInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readUnsignedByte() throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: java.io.InputStream.read, java.io.EOFException.<init>
        // Доступ к полям: com.google.common.io.LittleEndianDataInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readUnsignedShort() throws java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.common.io.LittleEndianDataInputStream.readAndCheckByte, com.google.common.primitives.Ints.fromBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readInt() throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.io.LittleEndianDataInputStream.readAndCheckByte, com.google.common.primitives.Ints.fromBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long readLong() throws java.io.IOException {
        // Байткод инструкций: 34
        // Вызовы методов: com.google.common.io.LittleEndianDataInputStream.readAndCheckByte, com.google.common.primitives.Longs.fromBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public float readFloat() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.io.LittleEndianDataInputStream.readInt, java.lang.Float.intBitsToFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public double readDouble() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.io.LittleEndianDataInputStream.readLong, java.lang.Double.longBitsToDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public java.lang.String readUTF() throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.io.DataInputStream.<init>, java.io.DataInputStream.readUTF
        // Доступ к полям: com.google.common.io.LittleEndianDataInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public short readShort() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.io.LittleEndianDataInputStream.readUnsignedShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public char readChar() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.io.LittleEndianDataInputStream.readUnsignedShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public byte readByte() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.io.LittleEndianDataInputStream.readUnsignedByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean readBoolean() throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.io.LittleEndianDataInputStream.readUnsignedByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private byte readAndCheckByte() throws java.io.IOException, java.io.EOFException {
        // Байткод инструкций: 15
        // Вызовы методов: java.io.InputStream.read, java.io.EOFException.<init>
        // Доступ к полям: com.google.common.io.LittleEndianDataInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
