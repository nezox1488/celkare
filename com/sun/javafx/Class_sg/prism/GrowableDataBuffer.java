package com.sun.javafx.sg.prism;

// Декомпилировано с демаппингом из: com/sun/javafx/sg/prism/GrowableDataBuffer.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class GrowableDataBuffer {

    // ========== ПОЛЯ ==========
    static final int VAL_GROW_QUANTUM = 1024;
    static final int MAX_VAL_GROW = 1048576;
    static final int MIN_OBJ_GROW = 32;
    static com.sun.javafx.sg.prism.GrowableDataBuffer$WeakLink buflist;
    byte[] vals;
    int writevalpos;
    int readvalpos;
    int savevalpos;
    java.lang.Object[] objs;
    int writeobjpos;
    int readobjpos;
    int saveobjpos;

    // ========== МЕТОДЫ ==========

    public static com.sun.javafx.sg.prism.GrowableDataBuffer getBuffer(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.sg.prism.GrowableDataBuffer.getBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static synchronized com.sun.javafx.sg.prism.GrowableDataBuffer getBuffer(int arg0, int arg1) {
        // Байткод инструкций: 51
        // Вызовы методов: java.lang.ref.WeakReference.get, com.sun.javafx.sg.prism.GrowableDataBuffer.valueCapacity, com.sun.javafx.sg.prism.GrowableDataBuffer.objectCapacity, com.sun.javafx.sg.prism.GrowableDataBuffer.<init> и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.GrowableDataBuffer.buflist, com.sun.javafx.sg.prism.GrowableDataBuffer$WeakLink.next, com.sun.javafx.sg.prism.GrowableDataBuffer$WeakLink.bufref
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static synchronized void returnBuffer(com.sun.javafx.sg.prism.GrowableDataBuffer arg0) {
        // Байткод инструкций: 73
        // Вызовы методов: com.sun.javafx.sg.prism.GrowableDataBuffer.valueCapacity, com.sun.javafx.sg.prism.GrowableDataBuffer.objectCapacity, com.sun.javafx.sg.prism.GrowableDataBuffer.reset, java.lang.ref.WeakReference.get, com.sun.javafx.sg.prism.GrowableDataBuffer$WeakLink.<init> и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.GrowableDataBuffer.buflist, com.sun.javafx.sg.prism.GrowableDataBuffer$WeakLink.next, com.sun.javafx.sg.prism.GrowableDataBuffer$WeakLink.bufref
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private GrowableDataBuffer(int arg0, int arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.javafx.sg.prism.GrowableDataBuffer.vals, com.sun.javafx.sg.prism.GrowableDataBuffer.objs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int readValuePosition() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.GrowableDataBuffer.readvalpos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int writeValuePosition() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.GrowableDataBuffer.writevalpos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readObjectPosition() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.GrowableDataBuffer.readobjpos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int writeObjectPosition() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.sg.prism.GrowableDataBuffer.writeobjpos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int valueCapacity() {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.sg.prism.GrowableDataBuffer.vals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int objectCapacity() {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.sg.prism.GrowableDataBuffer.objs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void save() {
        // Байткод инструкций: 9
        // Доступ к полям: com.sun.javafx.sg.prism.GrowableDataBuffer.readvalpos, com.sun.javafx.sg.prism.GrowableDataBuffer.savevalpos, com.sun.javafx.sg.prism.GrowableDataBuffer.readobjpos, com.sun.javafx.sg.prism.GrowableDataBuffer.saveobjpos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void restore() {
        // Байткод инструкций: 9
        // Доступ к полям: com.sun.javafx.sg.prism.GrowableDataBuffer.savevalpos, com.sun.javafx.sg.prism.GrowableDataBuffer.readvalpos, com.sun.javafx.sg.prism.GrowableDataBuffer.saveobjpos, com.sun.javafx.sg.prism.GrowableDataBuffer.readobjpos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasValues() {
        // Байткод инструкций: 11
        // Доступ к полям: com.sun.javafx.sg.prism.GrowableDataBuffer.readvalpos, com.sun.javafx.sg.prism.GrowableDataBuffer.writevalpos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasObjects() {
        // Байткод инструкций: 11
        // Доступ к полям: com.sun.javafx.sg.prism.GrowableDataBuffer.readobjpos, com.sun.javafx.sg.prism.GrowableDataBuffer.writeobjpos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: com.sun.javafx.sg.prism.GrowableDataBuffer.writevalpos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void reset() {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: com.sun.javafx.sg.prism.GrowableDataBuffer.writevalpos, com.sun.javafx.sg.prism.GrowableDataBuffer.savevalpos, com.sun.javafx.sg.prism.GrowableDataBuffer.readvalpos, com.sun.javafx.sg.prism.GrowableDataBuffer.saveobjpos, com.sun.javafx.sg.prism.GrowableDataBuffer.readobjpos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void append(com.sun.javafx.sg.prism.GrowableDataBuffer arg0) {
        // Байткод инструкций: 59
        // Вызовы методов: com.sun.javafx.sg.prism.GrowableDataBuffer.ensureWriteCapacity, java.lang.System.arraycopy, java.util.Arrays.copyOf и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.GrowableDataBuffer.writevalpos, com.sun.javafx.sg.prism.GrowableDataBuffer.vals, com.sun.javafx.sg.prism.GrowableDataBuffer.writeobjpos, com.sun.javafx.sg.prism.GrowableDataBuffer.objs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void ensureWriteCapacity(int arg0) {
        // Байткод инструкций: 49
        // Числовые константы: 1048576
        // Вызовы методов: java.lang.Math.min, java.util.Arrays.copyOf
        // Доступ к полям: com.sun.javafx.sg.prism.GrowableDataBuffer.vals, com.sun.javafx.sg.prism.GrowableDataBuffer.writevalpos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void ensureReadCapacity(int arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.nio.BufferOverflowException.<init>
        // Доступ к полям: com.sun.javafx.sg.prism.GrowableDataBuffer.readvalpos, com.sun.javafx.sg.prism.GrowableDataBuffer.writevalpos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void putBoolean(boolean arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.javafx.sg.prism.GrowableDataBuffer.putByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void putByte(byte arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.javafx.sg.prism.GrowableDataBuffer.ensureWriteCapacity
        // Доступ к полям: com.sun.javafx.sg.prism.GrowableDataBuffer.vals, com.sun.javafx.sg.prism.GrowableDataBuffer.writevalpos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void putChar(char arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: com.sun.javafx.sg.prism.GrowableDataBuffer.ensureWriteCapacity
        // Доступ к полям: com.sun.javafx.sg.prism.GrowableDataBuffer.vals, com.sun.javafx.sg.prism.GrowableDataBuffer.writevalpos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void putShort(short arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: com.sun.javafx.sg.prism.GrowableDataBuffer.ensureWriteCapacity
        // Доступ к полям: com.sun.javafx.sg.prism.GrowableDataBuffer.vals, com.sun.javafx.sg.prism.GrowableDataBuffer.writevalpos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void putInt(int arg0) {
        // Байткод инструкций: 58
        // Вызовы методов: com.sun.javafx.sg.prism.GrowableDataBuffer.ensureWriteCapacity и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.GrowableDataBuffer.vals, com.sun.javafx.sg.prism.GrowableDataBuffer.writevalpos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void putLong(long arg0) {
        // Байткод инструкций: 122
        // Вызовы методов: com.sun.javafx.sg.prism.GrowableDataBuffer.ensureWriteCapacity и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.GrowableDataBuffer.vals, com.sun.javafx.sg.prism.GrowableDataBuffer.writevalpos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void putFloat(float arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Float.floatToIntBits, com.sun.javafx.sg.prism.GrowableDataBuffer.putInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void putDouble(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Double.doubleToLongBits, com.sun.javafx.sg.prism.GrowableDataBuffer.putLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void putObject(java.lang.Object arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: java.util.Arrays.copyOf
        // Доступ к полям: com.sun.javafx.sg.prism.GrowableDataBuffer.writeobjpos, com.sun.javafx.sg.prism.GrowableDataBuffer.objs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte peekByte(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.nio.BufferOverflowException.<init>
        // Доступ к полям: com.sun.javafx.sg.prism.GrowableDataBuffer.writevalpos, com.sun.javafx.sg.prism.GrowableDataBuffer.vals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object peekObject(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.nio.BufferOverflowException.<init>
        // Доступ к полям: com.sun.javafx.sg.prism.GrowableDataBuffer.writeobjpos, com.sun.javafx.sg.prism.GrowableDataBuffer.objs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean getBoolean() {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.javafx.sg.prism.GrowableDataBuffer.ensureReadCapacity
        // Доступ к полям: com.sun.javafx.sg.prism.GrowableDataBuffer.vals, com.sun.javafx.sg.prism.GrowableDataBuffer.readvalpos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte getByte() {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.javafx.sg.prism.GrowableDataBuffer.ensureReadCapacity
        // Доступ к полям: com.sun.javafx.sg.prism.GrowableDataBuffer.vals, com.sun.javafx.sg.prism.GrowableDataBuffer.readvalpos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getUByte() {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.javafx.sg.prism.GrowableDataBuffer.ensureReadCapacity
        // Доступ к полям: com.sun.javafx.sg.prism.GrowableDataBuffer.vals, com.sun.javafx.sg.prism.GrowableDataBuffer.readvalpos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public char getChar() {
        // Байткод инструкций: 34
        // Вызовы методов: com.sun.javafx.sg.prism.GrowableDataBuffer.ensureReadCapacity
        // Доступ к полям: com.sun.javafx.sg.prism.GrowableDataBuffer.vals, com.sun.javafx.sg.prism.GrowableDataBuffer.readvalpos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public short getShort() {
        // Байткод инструкций: 34
        // Вызовы методов: com.sun.javafx.sg.prism.GrowableDataBuffer.ensureReadCapacity
        // Доступ к полям: com.sun.javafx.sg.prism.GrowableDataBuffer.vals, com.sun.javafx.sg.prism.GrowableDataBuffer.readvalpos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getInt() {
        // Байткод инструкций: 67
        // Вызовы методов: com.sun.javafx.sg.prism.GrowableDataBuffer.ensureReadCapacity и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.GrowableDataBuffer.vals, com.sun.javafx.sg.prism.GrowableDataBuffer.readvalpos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long getLong() {
        // Байткод инструкций: 143
        // Вызовы методов: com.sun.javafx.sg.prism.GrowableDataBuffer.ensureReadCapacity и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.GrowableDataBuffer.vals, com.sun.javafx.sg.prism.GrowableDataBuffer.readvalpos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public float getFloat() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.sg.prism.GrowableDataBuffer.getInt, java.lang.Float.intBitsToFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public double getDouble() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.sg.prism.GrowableDataBuffer.getLong, java.lang.Double.longBitsToDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public java.lang.Object getObject() {
        // Байткод инструкций: 22
        // Вызовы методов: java.nio.BufferOverflowException.<init>
        // Доступ к полям: com.sun.javafx.sg.prism.GrowableDataBuffer.readobjpos, com.sun.javafx.sg.prism.GrowableDataBuffer.objs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
