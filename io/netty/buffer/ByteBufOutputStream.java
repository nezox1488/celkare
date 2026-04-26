package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/ByteBufOutputStream.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ByteBufOutputStream extends java.io.OutputStream implements java.io.DataOutput {

    // ========== ПОЛЯ ==========
    private final io.netty.buffer.ByteBuf buffer;
    private final int startIndex;
    private final java.io.DataOutputStream utf8out;

    // ========== МЕТОДЫ ==========

    public ByteBufOutputStream(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 24
        // Строковые константы: "buffer"
        // Вызовы методов: java.io.OutputStream.<init>, java.io.DataOutputStream.<init>, java.lang.NullPointerException.<init>, io.netty.buffer.ByteBuf.writerIndex
        // Доступ к полям: io.netty.buffer.ByteBufOutputStream.utf8out, io.netty.buffer.ByteBufOutputStream.buffer, io.netty.buffer.ByteBufOutputStream.startIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int writtenBytes() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.ByteBuf.writerIndex
        // Доступ к полям: io.netty.buffer.ByteBufOutputStream.buffer, io.netty.buffer.ByteBufOutputStream.startIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void write(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.buffer.ByteBuf.writeBytes
        // Доступ к полям: io.netty.buffer.ByteBufOutputStream.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBuf.writeBytes
        // Доступ к полям: io.netty.buffer.ByteBufOutputStream.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(int arg0) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBuf.writeByte
        // Доступ к полям: io.netty.buffer.ByteBufOutputStream.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeBoolean(boolean arg0) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBuf.writeBoolean
        // Доступ к полям: io.netty.buffer.ByteBufOutputStream.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeByte(int arg0) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBuf.writeByte
        // Доступ к полям: io.netty.buffer.ByteBufOutputStream.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeBytes(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.ByteBuf.writeCharSequence
        // Доступ к полям: io.netty.buffer.ByteBufOutputStream.buffer, io.netty.util.CharsetUtil.US_ASCII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeChar(int arg0) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBuf.writeChar
        // Доступ к полям: io.netty.buffer.ByteBufOutputStream.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeChars(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, io.netty.buffer.ByteBuf.writeChar
        // Доступ к полям: io.netty.buffer.ByteBufOutputStream.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeDouble(double arg0) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBuf.writeDouble
        // Доступ к полям: io.netty.buffer.ByteBufOutputStream.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeFloat(float arg0) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBuf.writeFloat
        // Доступ к полям: io.netty.buffer.ByteBufOutputStream.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeInt(int arg0) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBuf.writeInt
        // Доступ к полям: io.netty.buffer.ByteBufOutputStream.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeLong(long arg0) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.buffer.ByteBuf.writeLong
        // Доступ к полям: io.netty.buffer.ByteBufOutputStream.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeShort(int arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.buffer.ByteBuf.writeShort
        // Доступ к полям: io.netty.buffer.ByteBufOutputStream.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeUTF(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: java.io.DataOutputStream.writeUTF
        // Доступ к полям: io.netty.buffer.ByteBufOutputStream.utf8out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.buffer.ByteBuf buffer() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.buffer.ByteBufOutputStream.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
