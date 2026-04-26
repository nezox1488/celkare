package org.lwjgl;

// Декомпилировано с демаппингом из: org/lwjgl/PointerBuffer.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class PointerBuffer extends org.lwjgl.system.CustomBuffer implements java.lang.Comparable {

    // ========== МЕТОДЫ ==========

    protected PointerBuffer(long arg0, java.nio.ByteBuffer arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 9
        // Вызовы методов: org.lwjgl.system.CustomBuffer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.lwjgl.PointerBuffer allocateDirect(int arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.BufferUtils.getAllocationSize, org.lwjgl.BufferUtils.createByteBuffer, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.PointerBuffer.wrap
        // Доступ к полям: org.lwjgl.PointerBuffer.POINTER_SHIFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.PointerBuffer create(long arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.PointerBuffer.wrap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.lwjgl.PointerBuffer create(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.nio.ByteBuffer.remaining, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.PointerBuffer.wrap
        // Доступ к полям: org.lwjgl.PointerBuffer.POINTER_SHIFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.lwjgl.PointerBuffer self() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int sizeof() {
        // Байткод инструкций: 2
        // Доступ к полям: org.lwjgl.PointerBuffer.POINTER_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long get() {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.PointerBuffer.nextGetIndex, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memGetAddress
        // Доступ к полям: org.lwjgl.PointerBuffer.address, org.lwjgl.PointerBuffer.POINTER_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long get(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: java.nio.ByteBuffer.remaining, java.nio.BufferUnderflowException.<init>, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.MemoryUtil.memGetAddress, java.nio.ByteBuffer.position
        // Доступ к полям: org.lwjgl.PointerBuffer.POINTER_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public org.lwjgl.PointerBuffer put(long arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: org.lwjgl.PointerBuffer.nextPutIndex, java.lang.Integer.toUnsignedLong, org.lwjgl.system.MemoryUtil.memPutAddress
        // Доступ к полям: org.lwjgl.PointerBuffer.address, org.lwjgl.PointerBuffer.POINTER_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void put(java.nio.ByteBuffer arg0, long arg1) {
        // Байткод инструкций: 35
        // Вызовы методов: java.nio.ByteBuffer.remaining, java.nio.BufferOverflowException.<init>, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.system.MemoryUtil.memPutAddress, java.nio.ByteBuffer.position
        // Доступ к полям: org.lwjgl.PointerBuffer.POINTER_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long get(int arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memGetAddress
        // Доступ к полям: org.lwjgl.PointerBuffer.address, org.lwjgl.PointerBuffer.limit, org.lwjgl.PointerBuffer.POINTER_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long get(java.nio.ByteBuffer arg0, int arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.nio.ByteBuffer.limit, org.lwjgl.system.CheckIntrinsics.checkFromIndexSize, org.lwjgl.system.MemoryUtil.memAddress0, org.lwjgl.system.MemoryUtil.memGetAddress
        // Доступ к полям: org.lwjgl.PointerBuffer.POINTER_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public org.lwjgl.PointerBuffer put(int arg0, long arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.system.MemoryUtil.memPutAddress
        // Доступ к полям: org.lwjgl.PointerBuffer.address, org.lwjgl.PointerBuffer.limit, org.lwjgl.PointerBuffer.POINTER_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void put(java.nio.ByteBuffer arg0, int arg1, long arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: java.nio.ByteBuffer.limit, org.lwjgl.system.CheckIntrinsics.checkFromIndexSize, org.lwjgl.system.MemoryUtil.memAddress0, org.lwjgl.system.MemoryUtil.memPutAddress
        // Доступ к полям: org.lwjgl.PointerBuffer.POINTER_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.lwjgl.PointerBuffer put(org.lwjgl.system.Pointer arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.system.Pointer.address, org.lwjgl.PointerBuffer.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.lwjgl.PointerBuffer put(int arg0, org.lwjgl.system.Pointer arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.Pointer.address, org.lwjgl.PointerBuffer.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.lwjgl.PointerBuffer put(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.PointerBuffer.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.lwjgl.PointerBuffer put(java.nio.ShortBuffer arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.PointerBuffer.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.lwjgl.PointerBuffer put(java.nio.IntBuffer arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.PointerBuffer.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.lwjgl.PointerBuffer put(java.nio.LongBuffer arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.PointerBuffer.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.lwjgl.PointerBuffer put(java.nio.FloatBuffer arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.PointerBuffer.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.lwjgl.PointerBuffer put(java.nio.DoubleBuffer arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.PointerBuffer.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.lwjgl.PointerBuffer putAddressOf(org.lwjgl.system.CustomBuffer arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.PointerBuffer.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.lwjgl.PointerBuffer put(int arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.PointerBuffer.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.lwjgl.PointerBuffer put(int arg0, java.nio.ShortBuffer arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.PointerBuffer.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.lwjgl.PointerBuffer put(int arg0, java.nio.IntBuffer arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.PointerBuffer.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.lwjgl.PointerBuffer put(int arg0, java.nio.LongBuffer arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.PointerBuffer.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.lwjgl.PointerBuffer put(int arg0, java.nio.FloatBuffer arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.PointerBuffer.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.lwjgl.PointerBuffer put(int arg0, java.nio.DoubleBuffer arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.PointerBuffer.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.lwjgl.PointerBuffer putAddressOf(int arg0, org.lwjgl.system.CustomBuffer arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.PointerBuffer.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.ByteBuffer getByteBuffer(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.PointerBuffer.get, org.lwjgl.system.MemoryUtil.memByteBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.ShortBuffer getShortBuffer(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.PointerBuffer.get, org.lwjgl.system.MemoryUtil.memShortBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.IntBuffer getIntBuffer(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.PointerBuffer.get, org.lwjgl.system.MemoryUtil.memIntBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.LongBuffer getLongBuffer(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.PointerBuffer.get, org.lwjgl.system.MemoryUtil.memLongBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.FloatBuffer getFloatBuffer(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.PointerBuffer.get, org.lwjgl.system.MemoryUtil.memFloatBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.DoubleBuffer getDoubleBuffer(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.PointerBuffer.get, org.lwjgl.system.MemoryUtil.memDoubleBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.lwjgl.PointerBuffer getPointerBuffer(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.PointerBuffer.get, org.lwjgl.system.MemoryUtil.memPointerBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getStringASCII() {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.PointerBuffer.get, org.lwjgl.system.MemoryUtil.memASCII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getStringUTF8() {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.PointerBuffer.get, org.lwjgl.system.MemoryUtil.memUTF8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getStringUTF16() {
        // Байткод инструкций: 4
        // Вызовы методов: org.lwjgl.PointerBuffer.get, org.lwjgl.system.MemoryUtil.memUTF16
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.ByteBuffer getByteBuffer(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.PointerBuffer.get, org.lwjgl.system.MemoryUtil.memByteBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.ShortBuffer getShortBuffer(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.PointerBuffer.get, org.lwjgl.system.MemoryUtil.memShortBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.IntBuffer getIntBuffer(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.PointerBuffer.get, org.lwjgl.system.MemoryUtil.memIntBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.LongBuffer getLongBuffer(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.PointerBuffer.get, org.lwjgl.system.MemoryUtil.memLongBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.FloatBuffer getFloatBuffer(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.PointerBuffer.get, org.lwjgl.system.MemoryUtil.memFloatBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.DoubleBuffer getDoubleBuffer(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.PointerBuffer.get, org.lwjgl.system.MemoryUtil.memDoubleBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.lwjgl.PointerBuffer getPointerBuffer(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.PointerBuffer.get, org.lwjgl.system.MemoryUtil.memPointerBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getStringASCII(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.PointerBuffer.get, org.lwjgl.system.MemoryUtil.memASCII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getStringUTF8(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.PointerBuffer.get, org.lwjgl.system.MemoryUtil.memUTF8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getStringUTF16(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.PointerBuffer.get, org.lwjgl.system.MemoryUtil.memUTF16
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.lwjgl.PointerBuffer get(long[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.PointerBuffer.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.lwjgl.PointerBuffer get(long[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 29
        // Вызовы методов: org.lwjgl.PointerBuffer.address, org.lwjgl.PointerBuffer.remaining, org.lwjgl.system.MemoryUtil.memLongBuffer, java.nio.LongBuffer.get, org.lwjgl.PointerBuffer.position
        // Доступ к полям: org.lwjgl.PointerBuffer.BITS64
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void get32(long[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.CheckIntrinsics.checkFromIndexSize, org.lwjgl.PointerBuffer.remaining, java.nio.BufferUnderflowException.<init>, org.lwjgl.PointerBuffer.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.lwjgl.PointerBuffer put(long[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.PointerBuffer.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.lwjgl.PointerBuffer put(long[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 29
        // Вызовы методов: org.lwjgl.PointerBuffer.address, org.lwjgl.PointerBuffer.remaining, org.lwjgl.system.MemoryUtil.memLongBuffer, java.nio.LongBuffer.put, org.lwjgl.PointerBuffer.position
        // Доступ к полям: org.lwjgl.PointerBuffer.BITS64
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void put32(long[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 35
        // Вызовы методов: org.lwjgl.system.CheckIntrinsics.checkFromIndexSize, org.lwjgl.PointerBuffer.remaining, java.nio.BufferOverflowException.<init>, org.lwjgl.PointerBuffer.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int hashCode() {
        // Байткод инструкций: 28
        // Вызовы методов: org.lwjgl.PointerBuffer.position, org.lwjgl.PointerBuffer.limit, org.lwjgl.PointerBuffer.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 55
        // Вызовы методов: org.lwjgl.PointerBuffer.remaining, org.lwjgl.PointerBuffer.position, org.lwjgl.PointerBuffer.limit, org.lwjgl.PointerBuffer.get и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int compareTo(org.lwjgl.PointerBuffer arg0) {
        // Байткод инструкций: 53
        // Вызовы методов: org.lwjgl.PointerBuffer.position, org.lwjgl.PointerBuffer.remaining, java.lang.Math.min, org.lwjgl.PointerBuffer.get и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected org.lwjgl.system.CustomBuffer self() {
        // Байткод инструкций: 3
        // Вызовы методов: org.lwjgl.PointerBuffer.self
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.lwjgl.PointerBuffer.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
