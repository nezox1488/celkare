package com.google.common.io;

// Декомпилировано с демаппингом из: com/google/common/io/LittleEndianDataOutputStream.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class LittleEndianDataOutputStream extends java.io.FilterOutputStream implements java.io.DataOutput {

    // ========== МЕТОДЫ ==========

    public LittleEndianDataOutputStream(java.io.OutputStream arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.io.DataOutputStream.<init>, java.io.FilterOutputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.io.OutputStream.write
        // Доступ к полям: com.google.common.io.LittleEndianDataOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeBoolean(boolean arg0) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: java.io.DataOutputStream.writeBoolean
        // Доступ к полям: com.google.common.io.LittleEndianDataOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeByte(int arg0) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: java.io.DataOutputStream.writeByte
        // Доступ к полям: com.google.common.io.LittleEndianDataOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeBytes(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: java.io.DataOutputStream.writeBytes
        // Доступ к полям: com.google.common.io.LittleEndianDataOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeChar(int arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.io.LittleEndianDataOutputStream.writeShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeChars(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, com.google.common.io.LittleEndianDataOutputStream.writeChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeDouble(double arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Double.doubleToLongBits, com.google.common.io.LittleEndianDataOutputStream.writeLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeFloat(float arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Float.floatToIntBits, com.google.common.io.LittleEndianDataOutputStream.writeInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeInt(int arg0) throws java.io.IOException {
        // Байткод инструкций: 31
        // Вызовы методов: java.io.OutputStream.write
        // Доступ к полям: com.google.common.io.LittleEndianDataOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeLong(long arg0) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Long.reverseBytes, com.google.common.primitives.Longs.toByteArray, com.google.common.io.LittleEndianDataOutputStream.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeShort(int arg0) throws java.io.IOException {
        // Байткод инструкций: 15
        // Вызовы методов: java.io.OutputStream.write
        // Доступ к полям: com.google.common.io.LittleEndianDataOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeUTF(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: java.io.DataOutputStream.writeUTF
        // Доступ к полям: com.google.common.io.LittleEndianDataOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.OutputStream.close
        // Доступ к полям: com.google.common.io.LittleEndianDataOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
