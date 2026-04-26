package com.sun.jna;

// Декомпилировано с демаппингом из: com/sun/jna/Memory.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Memory extends com.sun.jna.Pointer {

    // ========== ПОЛЯ ==========
    private static final java.util.Map allocatedMemory;
    private static final com.sun.jna.WeakMemoryHolder buffers;
    protected long size;

    // ========== МЕТОДЫ ==========

    public static void purge() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.WeakMemoryHolder.clean
        // Доступ к полям: com.sun.jna.Memory.buffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void disposeAll() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Map.keySet, java.util.LinkedList.<init>, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: com.sun.jna.Memory.allocatedMemory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Memory(long arg0) {
        // Байткод инструкций: 48
        // Строковые константы: "Allocation size must be greate...", "Cannot allocate ", " bytes"
        // Вызовы методов: com.sun.jna.Pointer.<init>, java.lang.IllegalArgumentException.<init>, com.sun.jna.Memory.malloc, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // Доступ к полям: com.sun.jna.Memory.size, com.sun.jna.Memory.peer, com.sun.jna.Memory.allocatedMemory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected Memory() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.Pointer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.jna.Pointer share(long arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.jna.Memory.size, com.sun.jna.Memory.share
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.jna.Pointer share(long arg0, long arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.jna.Memory.boundsCheck, com.sun.jna.Memory$SharedMemory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.jna.Memory align(int arg0) {
        // Байткод инструкций: 90
        // Строковые константы: "Byte boundary must be positive...", "Insufficient memory to align t...", "Byte boundary must be a power ..."
        // Числовые константы: -1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, com.sun.jna.Memory.share и другие...
        // Доступ к полям: com.sun.jna.Memory.peer, com.sun.jna.Memory.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void finalize() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.Memory.dispose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected synchronized void dispose() {
        // Байткод инструкций: 26
        // Вызовы методов: com.sun.jna.Memory.free, java.util.Map.remove
        // Доступ к полям: com.sun.jna.Memory.peer, com.sun.jna.Memory.allocatedMemory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.jna.Memory.clear
        // Доступ к полям: com.sun.jna.Memory.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean valid() {
        // Байткод инструкций: 11
        // Доступ к полям: com.sun.jna.Memory.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long size() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.jna.Memory.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected void boundsCheck(long arg0, long arg1) {
        // Байткод инструкций: 47
        // Строковые константы: "Invalid offset: ", "Bounds exceeds available space...", ", offset="
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>
        // Доступ к полям: com.sun.jna.Memory.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void read(long arg0, byte[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.jna.Memory.boundsCheck, com.sun.jna.Pointer.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void read(long arg0, short[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 14
        // Числовые константы: 2
        // Вызовы методов: com.sun.jna.Memory.boundsCheck, com.sun.jna.Pointer.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void read(long arg0, char[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 14
        // Числовые константы: 2
        // Вызовы методов: com.sun.jna.Memory.boundsCheck, com.sun.jna.Pointer.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void read(long arg0, int[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 14
        // Числовые константы: 4
        // Вызовы методов: com.sun.jna.Memory.boundsCheck, com.sun.jna.Pointer.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void read(long arg0, long[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 14
        // Числовые константы: 8
        // Вызовы методов: com.sun.jna.Memory.boundsCheck, com.sun.jna.Pointer.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void read(long arg0, float[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 14
        // Числовые константы: 4
        // Вызовы методов: com.sun.jna.Memory.boundsCheck, com.sun.jna.Pointer.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void read(long arg0, double[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 14
        // Числовые константы: 8
        // Вызовы методов: com.sun.jna.Memory.boundsCheck, com.sun.jna.Pointer.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(long arg0, byte[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.jna.Memory.boundsCheck, com.sun.jna.Pointer.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(long arg0, short[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 14
        // Числовые константы: 2
        // Вызовы методов: com.sun.jna.Memory.boundsCheck, com.sun.jna.Pointer.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(long arg0, char[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 14
        // Числовые константы: 2
        // Вызовы методов: com.sun.jna.Memory.boundsCheck, com.sun.jna.Pointer.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(long arg0, int[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 14
        // Числовые константы: 4
        // Вызовы методов: com.sun.jna.Memory.boundsCheck, com.sun.jna.Pointer.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(long arg0, long[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 14
        // Числовые константы: 8
        // Вызовы методов: com.sun.jna.Memory.boundsCheck, com.sun.jna.Pointer.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(long arg0, float[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 14
        // Числовые константы: 4
        // Вызовы методов: com.sun.jna.Memory.boundsCheck, com.sun.jna.Pointer.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(long arg0, double[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 14
        // Числовые константы: 8
        // Вызовы методов: com.sun.jna.Memory.boundsCheck, com.sun.jna.Pointer.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte getByte(long arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.jna.Memory.boundsCheck, com.sun.jna.Pointer.getByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public char getChar(long arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.jna.Memory.boundsCheck, com.sun.jna.Pointer.getChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public short getShort(long arg0) {
        // Байткод инструкций: 8
        // Числовые константы: 2
        // Вызовы методов: com.sun.jna.Memory.boundsCheck, com.sun.jna.Pointer.getShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getInt(long arg0) {
        // Байткод инструкций: 8
        // Числовые константы: 4
        // Вызовы методов: com.sun.jna.Memory.boundsCheck, com.sun.jna.Pointer.getInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long getLong(long arg0) {
        // Байткод инструкций: 8
        // Числовые константы: 8
        // Вызовы методов: com.sun.jna.Memory.boundsCheck, com.sun.jna.Pointer.getLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public float getFloat(long arg0) {
        // Байткод инструкций: 8
        // Числовые константы: 4
        // Вызовы методов: com.sun.jna.Memory.boundsCheck, com.sun.jna.Pointer.getFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public double getDouble(long arg0) {
        // Байткод инструкций: 8
        // Числовые константы: 8
        // Вызовы методов: com.sun.jna.Memory.boundsCheck, com.sun.jna.Pointer.getDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public com.sun.jna.Pointer getPointer(long arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.jna.Memory.boundsCheck, com.sun.jna.Pointer.getPointer
        // Доступ к полям: com.sun.jna.Pointer.SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.ByteBuffer getByteBuffer(long arg0, long arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.jna.Memory.boundsCheck, com.sun.jna.Pointer.getByteBuffer, com.sun.jna.WeakMemoryHolder.put
        // Доступ к полям: com.sun.jna.Memory.buffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getString(long arg0, java.lang.String arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.jna.Memory.boundsCheck, com.sun.jna.Pointer.getString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getWideString(long arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.jna.Memory.boundsCheck, com.sun.jna.Pointer.getWideString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setByte(long arg0, byte arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.jna.Memory.boundsCheck, com.sun.jna.Pointer.setByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setChar(long arg0, char arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.jna.Memory.boundsCheck, com.sun.jna.Pointer.setChar
        // Доступ к полям: com.sun.jna.Native.WCHAR_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setShort(long arg0, short arg1) {
        // Байткод инструкций: 9
        // Числовые константы: 2
        // Вызовы методов: com.sun.jna.Memory.boundsCheck, com.sun.jna.Pointer.setShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setInt(long arg0, int arg1) {
        // Байткод инструкций: 9
        // Числовые константы: 4
        // Вызовы методов: com.sun.jna.Memory.boundsCheck, com.sun.jna.Pointer.setInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setLong(long arg0, long arg1) {
        // Байткод инструкций: 9
        // Числовые константы: 8
        // Вызовы методов: com.sun.jna.Memory.boundsCheck, com.sun.jna.Pointer.setLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setFloat(long arg0, float arg1) {
        // Байткод инструкций: 9
        // Числовые константы: 4
        // Вызовы методов: com.sun.jna.Memory.boundsCheck, com.sun.jna.Pointer.setFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setDouble(long arg0, double arg1) {
        // Байткод инструкций: 9
        // Числовые константы: 8
        // Вызовы методов: com.sun.jna.Memory.boundsCheck, com.sun.jna.Pointer.setDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setPointer(long arg0, com.sun.jna.Pointer arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.jna.Memory.boundsCheck, com.sun.jna.Pointer.setPointer
        // Доступ к полям: com.sun.jna.Pointer.SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setString(long arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.jna.Native.getBytes, com.sun.jna.Memory.boundsCheck, com.sun.jna.Pointer.setString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setWideString(long arg0, java.lang.String arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.String.length, com.sun.jna.Memory.boundsCheck, com.sun.jna.Pointer.setWideString
        // Доступ к полям: com.sun.jna.Native.WCHAR_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 18
        // Строковые константы: "allocated@0x", " (", " bytes)"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Long.toHexString, java.lang.StringBuilder.toString
        // Доступ к полям: com.sun.jna.Memory.peer, com.sun.jna.Memory.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static void free(long arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.jna.Native.free
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected static long malloc(long arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.Native.malloc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.String dump() {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.jna.Memory.size, com.sun.jna.Memory.dump
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
