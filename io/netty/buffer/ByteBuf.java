package io.netty.buffer;

// Декомпилировано с демаппингом из: io/netty/buffer/ByteBuf.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class ByteBuf implements io.netty.util.ReferenceCounted, java.lang.Comparable {

    // ========== МЕТОДЫ ==========

    public ByteBuf() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract int capacity();

    public abstract io.netty.buffer.ByteBuf capacity(int arg0);

    public abstract int maxCapacity();

    public abstract io.netty.buffer.ByteBufAllocator alloc();

    public abstract java.nio.ByteOrder order();

    public abstract io.netty.buffer.ByteBuf order(java.nio.ByteOrder arg0);

    public abstract io.netty.buffer.ByteBuf unwrap();

    public abstract boolean isDirect();

    public abstract boolean isReadOnly();

    public abstract io.netty.buffer.ByteBuf asReadOnly();

    public abstract int readerIndex();

    public abstract io.netty.buffer.ByteBuf readerIndex(int arg0);

    public abstract int writerIndex();

    public abstract io.netty.buffer.ByteBuf writerIndex(int arg0);

    public abstract io.netty.buffer.ByteBuf setIndex(int arg0, int arg1);

    public abstract int readableBytes();

    public abstract int writableBytes();

    public abstract int maxWritableBytes();

    public abstract boolean isReadable();

    public abstract boolean isReadable(int arg0);

    public abstract boolean isWritable();

    public abstract boolean isWritable(int arg0);

    public abstract io.netty.buffer.ByteBuf clear();

    public abstract io.netty.buffer.ByteBuf markReaderIndex();

    public abstract io.netty.buffer.ByteBuf resetReaderIndex();

    public abstract io.netty.buffer.ByteBuf markWriterIndex();

    public abstract io.netty.buffer.ByteBuf resetWriterIndex();

    public abstract io.netty.buffer.ByteBuf discardReadBytes();

    public abstract io.netty.buffer.ByteBuf discardSomeReadBytes();

    public abstract io.netty.buffer.ByteBuf ensureWritable(int arg0);

    public abstract int ensureWritable(int arg0, boolean arg1);

    public abstract boolean getBoolean(int arg0);

    public abstract byte getByte(int arg0);

    public abstract short getUnsignedByte(int arg0);

    public abstract short getShort(int arg0);

    public abstract short getShortLE(int arg0);

    public abstract int getUnsignedShort(int arg0);

    public abstract int getUnsignedShortLE(int arg0);

    public abstract int getMedium(int arg0);

    public abstract int getMediumLE(int arg0);

    public abstract int getUnsignedMedium(int arg0);

    public abstract int getUnsignedMediumLE(int arg0);

    public abstract int getInt(int arg0);

    public abstract int getIntLE(int arg0);

    public abstract long getUnsignedInt(int arg0);

    public abstract long getUnsignedIntLE(int arg0);

    public abstract long getLong(int arg0);

    public abstract long getLongLE(int arg0);

    public abstract char getChar(int arg0);

    public abstract float getFloat(int arg0);

    public float getFloatLE(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.ByteBuf.getIntLE, java.lang.Float.intBitsToFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public abstract double getDouble(int arg0);

    public double getDoubleLE(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.ByteBuf.getLongLE, java.lang.Double.longBitsToDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public abstract io.netty.buffer.ByteBuf getBytes(int arg0, io.netty.buffer.ByteBuf arg1);

    public abstract io.netty.buffer.ByteBuf getBytes(int arg0, io.netty.buffer.ByteBuf arg1, int arg2);

    public abstract io.netty.buffer.ByteBuf getBytes(int arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3);

    public abstract io.netty.buffer.ByteBuf getBytes(int arg0, byte[] arg1);

    public abstract io.netty.buffer.ByteBuf getBytes(int arg0, byte[] arg1, int arg2, int arg3);

    public abstract io.netty.buffer.ByteBuf getBytes(int arg0, java.nio.ByteBuffer arg1);

    public abstract io.netty.buffer.ByteBuf getBytes(int arg0, java.io.OutputStream arg1, int arg2) throws java.io.IOException;

    public abstract int getBytes(int arg0, java.nio.channels.GatheringByteChannel arg1, int arg2) throws java.io.IOException;

    public abstract int getBytes(int arg0, java.nio.channels.FileChannel arg1, long arg2, int arg3) throws java.io.IOException;

    public abstract java.lang.CharSequence getCharSequence(int arg0, int arg1, java.nio.charset.Charset arg2);

    public abstract io.netty.buffer.ByteBuf setBoolean(int arg0, boolean arg1);

    public abstract io.netty.buffer.ByteBuf setByte(int arg0, int arg1);

    public abstract io.netty.buffer.ByteBuf setShort(int arg0, int arg1);

    public abstract io.netty.buffer.ByteBuf setShortLE(int arg0, int arg1);

    public abstract io.netty.buffer.ByteBuf setMedium(int arg0, int arg1);

    public abstract io.netty.buffer.ByteBuf setMediumLE(int arg0, int arg1);

    public abstract io.netty.buffer.ByteBuf setInt(int arg0, int arg1);

    public abstract io.netty.buffer.ByteBuf setIntLE(int arg0, int arg1);

    public abstract io.netty.buffer.ByteBuf setLong(int arg0, long arg1);

    public abstract io.netty.buffer.ByteBuf setLongLE(int arg0, long arg1);

    public abstract io.netty.buffer.ByteBuf setChar(int arg0, int arg1);

    public abstract io.netty.buffer.ByteBuf setFloat(int arg0, float arg1);

    public io.netty.buffer.ByteBuf setFloatLE(int arg0, float arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Float.floatToRawIntBits, io.netty.buffer.ByteBuf.setIntLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract io.netty.buffer.ByteBuf setDouble(int arg0, double arg1);

    public io.netty.buffer.ByteBuf setDoubleLE(int arg0, double arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Double.doubleToRawLongBits, io.netty.buffer.ByteBuf.setLongLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract io.netty.buffer.ByteBuf setBytes(int arg0, io.netty.buffer.ByteBuf arg1);

    public abstract io.netty.buffer.ByteBuf setBytes(int arg0, io.netty.buffer.ByteBuf arg1, int arg2);

    public abstract io.netty.buffer.ByteBuf setBytes(int arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3);

    public abstract io.netty.buffer.ByteBuf setBytes(int arg0, byte[] arg1);

    public abstract io.netty.buffer.ByteBuf setBytes(int arg0, byte[] arg1, int arg2, int arg3);

    public abstract io.netty.buffer.ByteBuf setBytes(int arg0, java.nio.ByteBuffer arg1);

    public abstract int setBytes(int arg0, java.io.InputStream arg1, int arg2) throws java.io.IOException;

    public abstract int setBytes(int arg0, java.nio.channels.ScatteringByteChannel arg1, int arg2) throws java.io.IOException;

    public abstract int setBytes(int arg0, java.nio.channels.FileChannel arg1, long arg2, int arg3) throws java.io.IOException;

    public abstract io.netty.buffer.ByteBuf setZero(int arg0, int arg1);

    public abstract int setCharSequence(int arg0, java.lang.CharSequence arg1, java.nio.charset.Charset arg2);

    public abstract boolean readBoolean();

    public abstract byte readByte();

    public abstract short readUnsignedByte();

    public abstract short readShort();

    public abstract short readShortLE();

    public abstract int readUnsignedShort();

    public abstract int readUnsignedShortLE();

    public abstract int readMedium();

    public abstract int readMediumLE();

    public abstract int readUnsignedMedium();

    public abstract int readUnsignedMediumLE();

    public abstract int readInt();

    public abstract int readIntLE();

    public abstract long readUnsignedInt();

    public abstract long readUnsignedIntLE();

    public abstract long readLong();

    public abstract long readLongLE();

    public abstract char readChar();

    public abstract float readFloat();

    public float readFloatLE() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.ByteBuf.readIntLE, java.lang.Float.intBitsToFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public abstract double readDouble();

    public double readDoubleLE() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.ByteBuf.readLongLE, java.lang.Double.longBitsToDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public abstract io.netty.buffer.ByteBuf readBytes(int arg0);

    public abstract io.netty.buffer.ByteBuf readSlice(int arg0);

    public abstract io.netty.buffer.ByteBuf readRetainedSlice(int arg0);

    public abstract io.netty.buffer.ByteBuf readBytes(io.netty.buffer.ByteBuf arg0);

    public abstract io.netty.buffer.ByteBuf readBytes(io.netty.buffer.ByteBuf arg0, int arg1);

    public abstract io.netty.buffer.ByteBuf readBytes(io.netty.buffer.ByteBuf arg0, int arg1, int arg2);

    public abstract io.netty.buffer.ByteBuf readBytes(byte[] arg0);

    public abstract io.netty.buffer.ByteBuf readBytes(byte[] arg0, int arg1, int arg2);

    public abstract io.netty.buffer.ByteBuf readBytes(java.nio.ByteBuffer arg0);

    public abstract io.netty.buffer.ByteBuf readBytes(java.io.OutputStream arg0, int arg1) throws java.io.IOException;

    public abstract int readBytes(java.nio.channels.GatheringByteChannel arg0, int arg1) throws java.io.IOException;

    public abstract java.lang.CharSequence readCharSequence(int arg0, java.nio.charset.Charset arg1);

    public abstract int readBytes(java.nio.channels.FileChannel arg0, long arg1, int arg2) throws java.io.IOException;

    public abstract io.netty.buffer.ByteBuf skipBytes(int arg0);

    public abstract io.netty.buffer.ByteBuf writeBoolean(boolean arg0);

    public abstract io.netty.buffer.ByteBuf writeByte(int arg0);

    public abstract io.netty.buffer.ByteBuf writeShort(int arg0);

    public abstract io.netty.buffer.ByteBuf writeShortLE(int arg0);

    public abstract io.netty.buffer.ByteBuf writeMedium(int arg0);

    public abstract io.netty.buffer.ByteBuf writeMediumLE(int arg0);

    public abstract io.netty.buffer.ByteBuf writeInt(int arg0);

    public abstract io.netty.buffer.ByteBuf writeIntLE(int arg0);

    public abstract io.netty.buffer.ByteBuf writeLong(long arg0);

    public abstract io.netty.buffer.ByteBuf writeLongLE(long arg0);

    public abstract io.netty.buffer.ByteBuf writeChar(int arg0);

    public abstract io.netty.buffer.ByteBuf writeFloat(float arg0);

    public io.netty.buffer.ByteBuf writeFloatLE(float arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Float.floatToRawIntBits, io.netty.buffer.ByteBuf.writeIntLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract io.netty.buffer.ByteBuf writeDouble(double arg0);

    public io.netty.buffer.ByteBuf writeDoubleLE(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Double.doubleToRawLongBits, io.netty.buffer.ByteBuf.writeLongLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract io.netty.buffer.ByteBuf writeBytes(io.netty.buffer.ByteBuf arg0);

    public abstract io.netty.buffer.ByteBuf writeBytes(io.netty.buffer.ByteBuf arg0, int arg1);

    public abstract io.netty.buffer.ByteBuf writeBytes(io.netty.buffer.ByteBuf arg0, int arg1, int arg2);

    public abstract io.netty.buffer.ByteBuf writeBytes(byte[] arg0);

    public abstract io.netty.buffer.ByteBuf writeBytes(byte[] arg0, int arg1, int arg2);

    public abstract io.netty.buffer.ByteBuf writeBytes(java.nio.ByteBuffer arg0);

    public abstract int writeBytes(java.io.InputStream arg0, int arg1) throws java.io.IOException;

    public abstract int writeBytes(java.nio.channels.ScatteringByteChannel arg0, int arg1) throws java.io.IOException;

    public abstract int writeBytes(java.nio.channels.FileChannel arg0, long arg1, int arg2) throws java.io.IOException;

    public abstract io.netty.buffer.ByteBuf writeZero(int arg0);

    public abstract int writeCharSequence(java.lang.CharSequence arg0, java.nio.charset.Charset arg1);

    public abstract int indexOf(int arg0, int arg1, byte arg2);

    public abstract int bytesBefore(byte arg0);

    public abstract int bytesBefore(int arg0, byte arg1);

    public abstract int bytesBefore(int arg0, int arg1, byte arg2);

    public abstract int forEachByte(io.netty.util.ByteProcessor arg0);

    public abstract int forEachByte(int arg0, int arg1, io.netty.util.ByteProcessor arg2);

    public abstract int forEachByteDesc(io.netty.util.ByteProcessor arg0);

    public abstract int forEachByteDesc(int arg0, int arg1, io.netty.util.ByteProcessor arg2);

    public abstract io.netty.buffer.ByteBuf copy();

    public abstract io.netty.buffer.ByteBuf copy(int arg0, int arg1);

    public abstract io.netty.buffer.ByteBuf slice();

    public abstract io.netty.buffer.ByteBuf retainedSlice();

    public abstract io.netty.buffer.ByteBuf slice(int arg0, int arg1);

    public abstract io.netty.buffer.ByteBuf retainedSlice(int arg0, int arg1);

    public abstract io.netty.buffer.ByteBuf duplicate();

    public abstract io.netty.buffer.ByteBuf retainedDuplicate();

    public abstract int nioBufferCount();

    public abstract java.nio.ByteBuffer nioBuffer();

    public abstract java.nio.ByteBuffer nioBuffer(int arg0, int arg1);

    public abstract java.nio.ByteBuffer internalNioBuffer(int arg0, int arg1);

    public abstract java.nio.ByteBuffer[] nioBuffers();

    public abstract java.nio.ByteBuffer[] nioBuffers(int arg0, int arg1);

    public abstract boolean hasArray();

    public abstract byte[] array();

    public abstract int arrayOffset();

    public abstract boolean hasMemoryAddress();

    public abstract long memoryAddress();

    public abstract java.lang.String toString(java.nio.charset.Charset arg0);

    public abstract java.lang.String toString(int arg0, int arg1, java.nio.charset.Charset arg2);

    public abstract int hashCode();

    public abstract boolean equals(java.lang.Object arg0);

    public abstract int compareTo(io.netty.buffer.ByteBuf arg0);

    public abstract java.lang.String toString();

    public abstract io.netty.buffer.ByteBuf retain(int arg0);

    public abstract io.netty.buffer.ByteBuf retain();

    public abstract io.netty.buffer.ByteBuf touch();

    public abstract io.netty.buffer.ByteBuf touch(java.lang.Object arg0);

    public io.netty.util.ReferenceCounted touch(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.ByteBuf.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted touch() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.ByteBuf.touch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.buffer.ByteBuf.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.ReferenceCounted retain() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.buffer.ByteBuf.retain
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.ByteBuf.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
