package io.netty.handler.codec.serialization;

// Декомпилировано с демаппингом из: io/netty/handler/codec/serialization/ObjectEncoderOutputStream.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ObjectEncoderOutputStream extends java.io.OutputStream implements java.io.ObjectOutput {

    // ========== ПОЛЯ ==========
    private final java.io.DataOutputStream out;
    private final int estimatedLength;

    // ========== МЕТОДЫ ==========

    public ObjectEncoderOutputStream(java.io.OutputStream arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.serialization.ObjectEncoderOutputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ObjectEncoderOutputStream(java.io.OutputStream arg0, int arg1) {
        // Байткод инструкций: 45
        // Строковые константы: "out", "estimatedLength: "
        // Вызовы методов: java.io.OutputStream.<init>, java.lang.NullPointerException.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.handler.codec.serialization.ObjectEncoderOutputStream.out, io.netty.handler.codec.serialization.ObjectEncoderOutputStream.estimatedLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeObject(java.lang.Object arg0) throws java.io.IOException {
        // Байткод инструкций: 58
        // Вызовы методов: io.netty.buffer.Unpooled.buffer, io.netty.buffer.ByteBufOutputStream.<init>, io.netty.handler.codec.serialization.CompactObjectOutputStream.<init>, java.io.ObjectOutputStream.writeObject, java.io.ObjectOutputStream.flush и другие...
        // Доступ к полям: io.netty.handler.codec.serialization.ObjectEncoderOutputStream.estimatedLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(int arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: java.io.DataOutputStream.write
        // Доступ к полям: io.netty.handler.codec.serialization.ObjectEncoderOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.DataOutputStream.close
        // Доступ к полям: io.netty.handler.codec.serialization.ObjectEncoderOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void flush() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.DataOutputStream.flush
        // Доступ к полям: io.netty.handler.codec.serialization.ObjectEncoderOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int size() {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.DataOutputStream.size
        // Доступ к полям: io.netty.handler.codec.serialization.ObjectEncoderOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void write(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.io.DataOutputStream.write
        // Доступ к полям: io.netty.handler.codec.serialization.ObjectEncoderOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: java.io.DataOutputStream.write
        // Доступ к полям: io.netty.handler.codec.serialization.ObjectEncoderOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void writeBoolean(boolean arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: java.io.DataOutputStream.writeBoolean
        // Доступ к полям: io.netty.handler.codec.serialization.ObjectEncoderOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void writeByte(int arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: java.io.DataOutputStream.writeByte
        // Доступ к полям: io.netty.handler.codec.serialization.ObjectEncoderOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void writeBytes(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: java.io.DataOutputStream.writeBytes
        // Доступ к полям: io.netty.handler.codec.serialization.ObjectEncoderOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void writeChar(int arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: java.io.DataOutputStream.writeChar
        // Доступ к полям: io.netty.handler.codec.serialization.ObjectEncoderOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void writeChars(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: java.io.DataOutputStream.writeChars
        // Доступ к полям: io.netty.handler.codec.serialization.ObjectEncoderOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void writeDouble(double arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: java.io.DataOutputStream.writeDouble
        // Доступ к полям: io.netty.handler.codec.serialization.ObjectEncoderOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void writeFloat(float arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: java.io.DataOutputStream.writeFloat
        // Доступ к полям: io.netty.handler.codec.serialization.ObjectEncoderOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void writeInt(int arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: java.io.DataOutputStream.writeInt
        // Доступ к полям: io.netty.handler.codec.serialization.ObjectEncoderOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void writeLong(long arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: java.io.DataOutputStream.writeLong
        // Доступ к полям: io.netty.handler.codec.serialization.ObjectEncoderOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void writeShort(int arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: java.io.DataOutputStream.writeShort
        // Доступ к полям: io.netty.handler.codec.serialization.ObjectEncoderOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void writeUTF(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: java.io.DataOutputStream.writeUTF
        // Доступ к полям: io.netty.handler.codec.serialization.ObjectEncoderOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
