package com.viaversion.viaversion.libs.kyori.adventure.nbt;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/nbt/TrackingDataInput.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class TrackingDataInput implements java.io.DataInput, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagScope {

    // ========== ПОЛЯ ==========
    private static final int MAX_DEPTH = 512;
    private final java.io.DataInput input;
    private final long maxLength;
    private long counter;
    private int depth;

    // ========== МЕТОДЫ ==========

    TrackingDataInput(java.io.DataInput arg0, long arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.TrackingDataInput.input, com.viaversion.viaversion.libs.kyori.adventure.nbt.TrackingDataInput.maxLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagScope enter(java.io.DataInput arg0) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.TrackingDataInput.enter
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagScope$NoOp.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagScope enter(java.io.DataInput arg0, long arg1) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.TrackingDataInput.enter
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagScope$NoOp.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.io.DataInput input() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.TrackingDataInput.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.nbt.TrackingDataInput enter(long arg0) throws java.io.IOException {
        // Байткод инструкций: 20
        // Строковые константы: "NBT read exceeded maximum dept..."
        // Вызовы методов: java.io.IOException.<init>, com.viaversion.viaversion.libs.kyori.adventure.nbt.TrackingDataInput.ensureMaxLength
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.TrackingDataInput.depth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.nbt.TrackingDataInput enter() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.TrackingDataInput.enter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void exit() throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.TrackingDataInput.ensureMaxLength
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.TrackingDataInput.depth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void ensureMaxLength(long arg0) throws java.io.IOException {
        // Байткод инструкций: 30
        // Строковые константы: "The read NBT was longer than t...", " bytes!"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.io.IOException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.TrackingDataInput.maxLength, com.viaversion.viaversion.libs.kyori.adventure.nbt.TrackingDataInput.counter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void readFully(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: java.io.DataInput.readFully
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.TrackingDataInput.counter, com.viaversion.viaversion.libs.kyori.adventure.nbt.TrackingDataInput.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void readFully(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: java.io.DataInput.readFully
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.TrackingDataInput.counter, com.viaversion.viaversion.libs.kyori.adventure.nbt.TrackingDataInput.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skipBytes(int arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: java.io.DataInput.skipBytes
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.TrackingDataInput.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean readBoolean() throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: java.io.DataInput.readBoolean
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.TrackingDataInput.counter, com.viaversion.viaversion.libs.kyori.adventure.nbt.TrackingDataInput.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte readByte() throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: java.io.DataInput.readByte
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.TrackingDataInput.counter, com.viaversion.viaversion.libs.kyori.adventure.nbt.TrackingDataInput.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readUnsignedByte() throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: java.io.DataInput.readUnsignedByte
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.TrackingDataInput.counter, com.viaversion.viaversion.libs.kyori.adventure.nbt.TrackingDataInput.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short readShort() throws java.io.IOException {
        // Байткод инструкций: 10
        // Числовые константы: 2
        // Вызовы методов: java.io.DataInput.readShort
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.TrackingDataInput.counter, com.viaversion.viaversion.libs.kyori.adventure.nbt.TrackingDataInput.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readUnsignedShort() throws java.io.IOException {
        // Байткод инструкций: 10
        // Числовые константы: 2
        // Вызовы методов: java.io.DataInput.readUnsignedShort
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.TrackingDataInput.counter, com.viaversion.viaversion.libs.kyori.adventure.nbt.TrackingDataInput.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public char readChar() throws java.io.IOException {
        // Байткод инструкций: 10
        // Числовые константы: 2
        // Вызовы методов: java.io.DataInput.readChar
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.TrackingDataInput.counter, com.viaversion.viaversion.libs.kyori.adventure.nbt.TrackingDataInput.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public int readInt() throws java.io.IOException {
        // Байткод инструкций: 10
        // Числовые константы: 4
        // Вызовы методов: java.io.DataInput.readInt
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.TrackingDataInput.counter, com.viaversion.viaversion.libs.kyori.adventure.nbt.TrackingDataInput.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long readLong() throws java.io.IOException {
        // Байткод инструкций: 10
        // Числовые константы: 8
        // Вызовы методов: java.io.DataInput.readLong
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.TrackingDataInput.counter, com.viaversion.viaversion.libs.kyori.adventure.nbt.TrackingDataInput.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public float readFloat() throws java.io.IOException {
        // Байткод инструкций: 10
        // Числовые константы: 4
        // Вызовы методов: java.io.DataInput.readFloat
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.TrackingDataInput.counter, com.viaversion.viaversion.libs.kyori.adventure.nbt.TrackingDataInput.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public double readDouble() throws java.io.IOException {
        // Байткод инструкций: 10
        // Числовые константы: 8
        // Вызовы методов: java.io.DataInput.readDouble
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.TrackingDataInput.counter, com.viaversion.viaversion.libs.kyori.adventure.nbt.TrackingDataInput.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public java.lang.String readLine() throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: java.io.DataInput.readLine, java.lang.String.length
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.TrackingDataInput.input, com.viaversion.viaversion.libs.kyori.adventure.nbt.TrackingDataInput.counter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String readUTF() throws java.io.IOException {
        // Байткод инструкций: 18
        // Числовые константы: 2, 2
        // Вызовы методов: java.io.DataInput.readUTF, java.lang.String.length
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.TrackingDataInput.input, com.viaversion.viaversion.libs.kyori.adventure.nbt.TrackingDataInput.counter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.TrackingDataInput.exit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
