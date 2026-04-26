package org.apache.commons.io.input;

// Декомпилировано с демаппингом из: org/apache/commons/io/input/SwappedDataInputStream.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class SwappedDataInputStream extends org.apache.commons.io.input.ProxyInputStream implements java.io.DataInput {

    // ========== МЕТОДЫ ==========

    public SwappedDataInputStream(java.io.InputStream arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.io.input.ProxyInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean readBoolean() throws java.io.IOException, java.io.EOFException {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.io.input.SwappedDataInputStream.readByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte readByte() throws java.io.IOException, java.io.EOFException {
        // Байткод инструкций: 5
        // Вызовы методов: java.io.InputStream.read
        // Доступ к полям: org.apache.commons.io.input.SwappedDataInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public char readChar() throws java.io.IOException, java.io.EOFException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.io.input.SwappedDataInputStream.readShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public double readDouble() throws java.io.IOException, java.io.EOFException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.io.EndianUtils.readSwappedDouble
        // Доступ к полям: org.apache.commons.io.input.SwappedDataInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public float readFloat() throws java.io.IOException, java.io.EOFException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.io.EndianUtils.readSwappedFloat
        // Доступ к полям: org.apache.commons.io.input.SwappedDataInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void readFully(byte[] arg0) throws java.io.IOException, java.io.EOFException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.io.input.SwappedDataInputStream.readFully
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void readFully(byte[] arg0, int arg1, int arg2) throws java.io.IOException, java.io.EOFException {
        // Байткод инструкций: 32
        // Вызовы методов: org.apache.commons.io.input.SwappedDataInputStream.read, java.io.EOFException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int readInt() throws java.io.IOException, java.io.EOFException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.io.EndianUtils.readSwappedInteger
        // Доступ к полям: org.apache.commons.io.input.SwappedDataInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String readLine() throws java.io.IOException, java.io.EOFException {
        // Байткод инструкций: 5
        // Строковые константы: "Operation not supported: readL..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long readLong() throws java.io.IOException, java.io.EOFException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.io.EndianUtils.readSwappedLong
        // Доступ к полям: org.apache.commons.io.input.SwappedDataInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public short readShort() throws java.io.IOException, java.io.EOFException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.io.EndianUtils.readSwappedShort
        // Доступ к полям: org.apache.commons.io.input.SwappedDataInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readUnsignedByte() throws java.io.IOException, java.io.EOFException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.InputStream.read
        // Доступ к полям: org.apache.commons.io.input.SwappedDataInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readUnsignedShort() throws java.io.IOException, java.io.EOFException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.io.EndianUtils.readSwappedUnsignedShort
        // Доступ к полям: org.apache.commons.io.input.SwappedDataInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String readUTF() throws java.io.IOException, java.io.EOFException {
        // Байткод инструкций: 5
        // Строковые константы: "Operation not supported: readU..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int skipBytes(int arg0) throws java.io.IOException, java.io.EOFException {
        // Байткод инструкций: 7
        // Вызовы методов: java.io.InputStream.skip
        // Доступ к полям: org.apache.commons.io.input.SwappedDataInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
