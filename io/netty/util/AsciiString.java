package io.netty.util;

// Декомпилировано с демаппингом из: io/netty/util/AsciiString.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class AsciiString implements java.lang.CharSequence, java.lang.Comparable {

    // ========== ПОЛЯ ==========
    public static final io.netty.util.AsciiString EMPTY_STRING;
    private static final char MAX_CHAR_VALUE = 255;
    public static final int INDEX_NOT_FOUND = -1;
    private final byte[] value;
    private final int offset;
    private final int length;
    private int hash;
    private java.lang.String string;
    public static final io.netty.util.HashingStrategy CASE_INSENSITIVE_HASHER;
    public static final io.netty.util.HashingStrategy CASE_SENSITIVE_HASHER;

    // ========== МЕТОДЫ ==========

    public AsciiString(byte[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.AsciiString.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public AsciiString(byte[] arg0, boolean arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.util.AsciiString.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public AsciiString(byte[] arg0, int arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 58
        // Строковые константы: "expected: 0 <= start(", ") <= start + length(", ") <= value.length("
        // Вызовы методов: java.lang.Object.<init>, java.util.Arrays.copyOfRange, io.netty.util.internal.MathUtil.isOutOfBounds, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: io.netty.util.AsciiString.value, io.netty.util.AsciiString.offset, io.netty.util.AsciiString.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public AsciiString(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.AsciiString.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public AsciiString(java.nio.ByteBuffer arg0, boolean arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.ByteBuffer.position, java.nio.ByteBuffer.remaining, io.netty.util.AsciiString.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public AsciiString(java.nio.ByteBuffer arg0, int arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 91
        // Строковые константы: "expected: 0 <= start(", ") <= start + length(", ") <= value.capacity("
        // Вызовы методов: java.lang.Object.<init>, java.nio.ByteBuffer.capacity, io.netty.util.internal.MathUtil.isOutOfBounds, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: io.netty.util.AsciiString.value, io.netty.util.AsciiString.offset, io.netty.util.AsciiString.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public AsciiString(char[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.AsciiString.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public AsciiString(char[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 63
        // Строковые константы: "expected: 0 <= start(", ") <= start + length(", ") <= value.length("
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.MathUtil.isOutOfBounds, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.util.AsciiString.value, io.netty.util.AsciiString.offset, io.netty.util.AsciiString.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public AsciiString(char[] arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.util.AsciiString.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public AsciiString(char[] arg0, java.nio.charset.Charset arg1, int arg2, int arg3) {
        // Байткод инструкций: 46
        // Вызовы методов: java.lang.Object.<init>, java.nio.CharBuffer.wrap, io.netty.util.CharsetUtil.encoder, java.nio.charset.CharsetEncoder.maxBytesPerChar, java.nio.ByteBuffer.allocate
        // Доступ к полям: io.netty.util.AsciiString.value, io.netty.util.AsciiString.offset, io.netty.util.AsciiString.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public AsciiString(java.lang.CharSequence arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.CharSequence.length, io.netty.util.AsciiString.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public AsciiString(java.lang.CharSequence arg0, int arg1, int arg2) {
        // Байткод инструкций: 63
        // Строковые константы: "expected: 0 <= start(", ") <= start + length(", ") <= value.length("
        // Вызовы методов: java.lang.Object.<init>, java.lang.CharSequence.length, io.netty.util.internal.MathUtil.isOutOfBounds, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: io.netty.util.AsciiString.value, io.netty.util.AsciiString.offset, io.netty.util.AsciiString.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public AsciiString(java.lang.CharSequence arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.CharSequence.length, io.netty.util.AsciiString.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public AsciiString(java.lang.CharSequence arg0, java.nio.charset.Charset arg1, int arg2, int arg3) {
        // Байткод инструкций: 48
        // Вызовы методов: java.lang.Object.<init>, java.nio.CharBuffer.wrap, io.netty.util.CharsetUtil.encoder, java.nio.charset.CharsetEncoder.maxBytesPerChar, java.nio.ByteBuffer.allocate
        // Доступ к полям: io.netty.util.AsciiString.value, io.netty.util.AsciiString.offset, io.netty.util.AsciiString.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int forEachByte(io.netty.util.ByteProcessor arg0) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.AsciiString.length, io.netty.util.AsciiString.forEachByte0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int forEachByte(int arg0, int arg1, io.netty.util.ByteProcessor arg2) throws java.lang.Exception {
        // Байткод инструкций: 36
        // Строковые константы: "expected: 0 <= index(", ") <= start + length(", ") <= length("
        // Вызовы методов: io.netty.util.AsciiString.length, io.netty.util.internal.MathUtil.isOutOfBounds, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int forEachByte0(int arg0, int arg1, io.netty.util.ByteProcessor arg2) throws java.lang.Exception {
        // Байткод инструкций: 34
        // Вызовы методов: io.netty.util.ByteProcessor.process
        // Доступ к полям: io.netty.util.AsciiString.offset, io.netty.util.AsciiString.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int forEachByteDesc(io.netty.util.ByteProcessor arg0) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.AsciiString.length, io.netty.util.AsciiString.forEachByteDesc0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int forEachByteDesc(int arg0, int arg1, io.netty.util.ByteProcessor arg2) throws java.lang.Exception {
        // Байткод инструкций: 36
        // Строковые константы: "expected: 0 <= index(", ") <= start + length(", ") <= length("
        // Вызовы методов: io.netty.util.AsciiString.length, io.netty.util.internal.MathUtil.isOutOfBounds, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int forEachByteDesc0(int arg0, int arg1, io.netty.util.ByteProcessor arg2) throws java.lang.Exception {
        // Байткод инструкций: 36
        // Вызовы методов: io.netty.util.ByteProcessor.process
        // Доступ к полям: io.netty.util.AsciiString.offset, io.netty.util.AsciiString.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte byteAt(int arg0) {
        // Байткод инструкций: 46
        // Строковые константы: "index: ", " must be in the range [0,", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, io.netty.util.internal.PlatformDependent.hasUnsafe
        // Доступ к полям: io.netty.util.AsciiString.length, io.netty.util.AsciiString.value, io.netty.util.AsciiString.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: io.netty.util.AsciiString.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int length() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.AsciiString.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void arrayChanged() {
        // Байткод инструкций: 7
        // Доступ к полям: io.netty.util.AsciiString.string, io.netty.util.AsciiString.hash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte[] array() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.AsciiString.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int arrayOffset() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.AsciiString.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEntireArrayUsed() {
        // Байткод инструкций: 15
        // Доступ к полям: io.netty.util.AsciiString.offset, io.netty.util.AsciiString.length, io.netty.util.AsciiString.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte[] toByteArray() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.AsciiString.length, io.netty.util.AsciiString.toByteArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] toByteArray(int arg0, int arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.Arrays.copyOfRange
        // Доступ к полям: io.netty.util.AsciiString.value, io.netty.util.AsciiString.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void copy(int arg0, byte[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 43
        // Строковые константы: "expected: 0 <= srcIdx(", ") <= srcIdx + length(", ") <= srcLen(" и еще 1
        // Вызовы методов: io.netty.util.AsciiString.length, io.netty.util.internal.MathUtil.isOutOfBounds, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.util.AsciiString.value, io.netty.util.AsciiString.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char charAt(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.AsciiString.byteAt, io.netty.util.AsciiString.b2c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public boolean contains(java.lang.CharSequence arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.util.AsciiString.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int compareTo(java.lang.CharSequence arg0) {
        // Байткод инструкций: 48
        // Вызовы методов: io.netty.util.AsciiString.length, java.lang.CharSequence.length, java.lang.Math.min, io.netty.util.AsciiString.arrayOffset, io.netty.util.AsciiString.b2c
        // Доступ к полям: io.netty.util.AsciiString.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.util.AsciiString concat(java.lang.CharSequence arg0) {
        // Байткод инструкций: 100
        // Вызовы методов: io.netty.util.AsciiString.length, java.lang.CharSequence.length, java.lang.Object.getClass, io.netty.util.AsciiString.isEmpty, io.netty.util.AsciiString.arrayOffset и другие...
        // Доступ к полям: io.netty.util.AsciiString.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean endsWith(java.lang.CharSequence arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.CharSequence.length, io.netty.util.AsciiString.length, io.netty.util.AsciiString.regionMatches
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contentEqualsIgnoreCase(java.lang.CharSequence arg0) {
        // Байткод инструкций: 78
        // Вызовы методов: java.lang.CharSequence.length, io.netty.util.AsciiString.length, java.lang.Object.getClass, io.netty.util.AsciiString.arrayOffset, io.netty.util.AsciiString.equalsIgnoreCase и другие...
        // Доступ к полям: io.netty.util.AsciiString.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public char[] toCharArray() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.AsciiString.length, io.netty.util.AsciiString.toCharArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public char[] toCharArray(int arg0, int arg1) {
        // Байткод инструкций: 67
        // Строковые константы: "expected: 0 <= start(", ") <= srcIdx + length(", ") <= srcLen("
        // Вызовы методов: io.netty.util.AsciiString.length, io.netty.util.internal.MathUtil.isOutOfBounds, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.util.internal.EmptyArrays.EMPTY_CHARS, io.netty.util.AsciiString.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void copy(int arg0, char[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 66
        // Строковые константы: "dst", "expected: 0 <= srcIdx(", ") <= srcIdx + length(" и еще 1
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.util.AsciiString.length, io.netty.util.internal.MathUtil.isOutOfBounds, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: io.netty.util.AsciiString.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.util.AsciiString subSequence(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.AsciiString.length, io.netty.util.AsciiString.subSequence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.AsciiString subSequence(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.AsciiString.subSequence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.AsciiString subSequence(int arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 61
        // Строковые константы: "expected: 0 <= start(", ") <= end (", ") <= length("
        // Вызовы методов: io.netty.util.AsciiString.length, io.netty.util.internal.MathUtil.isOutOfBounds, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.util.AsciiString.EMPTY_STRING, io.netty.util.AsciiString.value, io.netty.util.AsciiString.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int indexOf(java.lang.CharSequence arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.AsciiString.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int indexOf(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 102
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt, io.netty.util.AsciiString.c2b0, io.netty.util.AsciiString.b2c и другие...
        // Доступ к полям: io.netty.util.AsciiString.length, io.netty.util.AsciiString.offset, io.netty.util.AsciiString.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int indexOf(char arg0, int arg1) {
        // Байткод инструкций: 48
        // Вызовы методов: io.netty.util.AsciiString.c2b0
        // Доступ к полям: io.netty.util.AsciiString.offset, io.netty.util.AsciiString.length, io.netty.util.AsciiString.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int lastIndexOf(java.lang.CharSequence arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.AsciiString.length, io.netty.util.AsciiString.lastIndexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int lastIndexOf(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 102
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt, io.netty.util.AsciiString.c2b0, io.netty.util.AsciiString.b2c и другие...
        // Доступ к полям: io.netty.util.AsciiString.length, io.netty.util.AsciiString.offset, io.netty.util.AsciiString.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean regionMatches(int arg0, java.lang.CharSequence arg1, int arg2, int arg3) {
        // Байткод инструкций: 72
        // Строковые константы: "string"
        // Вызовы методов: java.lang.NullPointerException.<init>, java.lang.CharSequence.length, io.netty.util.AsciiString.length, io.netty.util.AsciiString.arrayOffset, io.netty.util.AsciiString.b2c и другие...
        // Доступ к полям: io.netty.util.AsciiString.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean regionMatches(boolean arg0, int arg1, java.lang.CharSequence arg2, int arg3, int arg4) {
        // Байткод инструкций: 74
        // Строковые константы: "string"
        // Вызовы методов: io.netty.util.AsciiString.regionMatches, java.lang.NullPointerException.<init>, io.netty.util.AsciiString.length, java.lang.CharSequence.length, io.netty.util.AsciiString.arrayOffset и другие...
        // Доступ к полям: io.netty.util.AsciiString.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.util.AsciiString replace(char arg0, char arg1) {
        // Байткод инструкций: 92
        // Вызовы методов: io.netty.util.AsciiString.c2b0, io.netty.util.AsciiString.c2b, io.netty.util.AsciiString.length, java.lang.System.arraycopy, io.netty.util.AsciiString.<init> и другие...
        // Доступ к полям: io.netty.util.AsciiString.offset, io.netty.util.AsciiString.length, io.netty.util.AsciiString.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean startsWith(java.lang.CharSequence arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.AsciiString.startsWith
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean startsWith(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.CharSequence.length, io.netty.util.AsciiString.regionMatches
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.util.AsciiString toLowerCase() {
        // Байткод инструкций: 70
        // Вызовы методов: io.netty.util.AsciiString.length, io.netty.util.AsciiString.arrayOffset, io.netty.util.AsciiString.toLowerCase, io.netty.util.AsciiString.<init> и другие...
        // Доступ к полям: io.netty.util.AsciiString.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.AsciiString toUpperCase() {
        // Байткод инструкций: 70
        // Вызовы методов: io.netty.util.AsciiString.length, io.netty.util.AsciiString.arrayOffset, io.netty.util.AsciiString.toUpperCase, io.netty.util.AsciiString.<init> и другие...
        // Доступ к полям: io.netty.util.AsciiString.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.CharSequence trim(java.lang.CharSequence arg0) {
        // Байткод инструкций: 62
        // Вызовы методов: java.lang.Object.getClass, io.netty.util.AsciiString.trim, java.lang.String.trim, java.lang.CharSequence.length, java.lang.CharSequence.charAt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.AsciiString trim() {
        // Байткод инструкций: 59
        // Вызовы методов: io.netty.util.AsciiString.arrayOffset, io.netty.util.AsciiString.length, io.netty.util.AsciiString.<init> и другие...
        // Доступ к полям: io.netty.util.AsciiString.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean contentEquals(java.lang.CharSequence arg0) {
        // Байткод инструкций: 48
        // Вызовы методов: java.lang.CharSequence.length, io.netty.util.AsciiString.length, java.lang.Object.getClass, io.netty.util.AsciiString.equals, io.netty.util.AsciiString.arrayOffset
        // Доступ к полям: io.netty.util.AsciiString.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean matches(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.regex.Pattern.matches
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.util.AsciiString[] split(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.regex.Pattern.compile, java.util.regex.Pattern.split, io.netty.util.AsciiString.toAsciiStringArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.AsciiString[] split(char arg0) {
        // Байткод инструкций: 110
        // Вызовы методов: io.netty.util.internal.InternalThreadLocalMap.get, io.netty.util.internal.InternalThreadLocalMap.arrayList, io.netty.util.AsciiString.length, io.netty.util.AsciiString.charAt, java.util.List.add и другие...
        // Доступ к полям: io.netty.util.AsciiString.EMPTY_STRING, io.netty.util.AsciiString.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.util.internal.PlatformDependent.hashCodeAscii
        // Доступ к полям: io.netty.util.AsciiString.hash, io.netty.util.AsciiString.value, io.netty.util.AsciiString.offset, io.netty.util.AsciiString.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 47
        // Вызовы методов: java.lang.Object.getClass, io.netty.util.AsciiString.length, io.netty.util.AsciiString.hashCode, io.netty.util.AsciiString.array, io.netty.util.AsciiString.arrayOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.util.AsciiString.toString
        // Доступ к полям: io.netty.util.AsciiString.string
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.AsciiString.length, io.netty.util.AsciiString.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString(int arg0, int arg1) {
        // Байткод инструкций: 53
        // Строковые константы: "", "expected: 0 <= start(", ") <= srcIdx + length(" и еще 1
        // Вызовы методов: io.netty.util.AsciiString.length, io.netty.util.internal.MathUtil.isOutOfBounds, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.util.AsciiString.value, io.netty.util.AsciiString.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean parseBoolean() {
        // Байткод инструкций: 16
        // Доступ к полям: io.netty.util.AsciiString.length, io.netty.util.AsciiString.value, io.netty.util.AsciiString.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public char parseChar() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.AsciiString.parseChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char parseChar(int arg0) {
        // Байткод инструкций: 43
        // Строковые константы: "2 bytes required to convert to...", " would go out of bounds."
        // Вызовы методов: io.netty.util.AsciiString.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>
        // Доступ к полям: io.netty.util.AsciiString.offset, io.netty.util.AsciiString.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public short parseShort() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.AsciiString.length, io.netty.util.AsciiString.parseShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short parseShort(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.AsciiString.length, io.netty.util.AsciiString.parseShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short parseShort(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.AsciiString.parseShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public short parseShort(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.util.AsciiString.parseInt, io.netty.util.AsciiString.subSequence, io.netty.util.AsciiString.toString, java.lang.NumberFormatException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int parseInt() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.AsciiString.length, io.netty.util.AsciiString.parseInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int parseInt(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.AsciiString.length, io.netty.util.AsciiString.parseInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int parseInt(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.AsciiString.parseInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int parseInt(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 57
        // Вызовы методов: java.lang.NumberFormatException.<init>, io.netty.util.AsciiString.byteAt, io.netty.util.AsciiString.subSequence, io.netty.util.AsciiString.toString, io.netty.util.AsciiString.parseInt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int parseInt(int arg0, int arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 98
        // Числовые константы: -2147483648
        // Вызовы методов: java.lang.Character.digit, io.netty.util.AsciiString.subSequence, io.netty.util.AsciiString.toString, java.lang.NumberFormatException.<init> и другие...
        // Доступ к полям: io.netty.util.AsciiString.value, io.netty.util.AsciiString.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long parseLong() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.AsciiString.length, io.netty.util.AsciiString.parseLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long parseLong(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.AsciiString.length, io.netty.util.AsciiString.parseLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long parseLong(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.AsciiString.parseLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long parseLong(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 57
        // Вызовы методов: java.lang.NumberFormatException.<init>, io.netty.util.AsciiString.byteAt, io.netty.util.AsciiString.subSequence, io.netty.util.AsciiString.toString, io.netty.util.AsciiString.parseLong и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private long parseLong(int arg0, int arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 105
        // Числовые константы: -9223372036854775808
        // Вызовы методов: java.lang.Character.digit, io.netty.util.AsciiString.subSequence, io.netty.util.AsciiString.toString, java.lang.NumberFormatException.<init> и другие...
        // Доступ к полям: io.netty.util.AsciiString.value, io.netty.util.AsciiString.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public float parseFloat() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.AsciiString.length, io.netty.util.AsciiString.parseFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float parseFloat(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.AsciiString.toString, java.lang.Float.parseFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public double parseDouble() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.AsciiString.length, io.netty.util.AsciiString.parseDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double parseDouble(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.AsciiString.toString, java.lang.Double.parseDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static io.netty.util.AsciiString method7(java.lang.CharSequence arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Object.getClass, io.netty.util.AsciiString.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.util.AsciiString cached(java.lang.String arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.util.AsciiString.<init>
        // Доступ к полям: io.netty.util.AsciiString.string
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int hashCode(java.lang.CharSequence arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.getClass, java.lang.Object.hashCode, io.netty.util.internal.PlatformDependent.hashCodeAscii
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean contains(java.lang.CharSequence arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.AsciiString.contains
        // Доступ к полям: io.netty.util.AsciiString$DefaultCharEqualityComparator.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean containsIgnoreCase(java.lang.CharSequence arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.AsciiString.contains
        // Доступ к полям: io.netty.util.AsciiString$AsciiCaseInsensitiveCharEqualityComparator.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean contentEqualsIgnoreCase(java.lang.CharSequence arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 69
        // Вызовы методов: java.lang.Object.getClass, io.netty.util.AsciiString.contentEqualsIgnoreCase, java.lang.CharSequence.length, java.lang.CharSequence.charAt, io.netty.util.AsciiString.equalsIgnoreCase и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean containsContentEqualsIgnoreCase(java.util.Collection arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, io.netty.util.AsciiString.contentEqualsIgnoreCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean containsAllContentEqualsIgnoreCase(java.util.Collection arg0, java.util.Collection arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, io.netty.util.AsciiString.containsContentEqualsIgnoreCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean contentEquals(java.lang.CharSequence arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 65
        // Вызовы методов: java.lang.Object.getClass, io.netty.util.AsciiString.contentEquals, java.lang.CharSequence.length, java.lang.CharSequence.charAt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static io.netty.util.AsciiString[] toAsciiStringArray(java.lang.String[] arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.util.AsciiString.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean contains(java.lang.CharSequence arg0, java.lang.CharSequence arg1, io.netty.util.AsciiString$CharEqualityComparator arg2) {
        // Байткод инструкций: 63
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt, io.netty.util.AsciiString$CharEqualityComparator.equals и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean regionMatchesCharSequences(java.lang.CharSequence arg0, int arg1, java.lang.CharSequence arg2, int arg3, int arg4, io.netty.util.AsciiString$CharEqualityComparator arg5) {
        // Байткод инструкций: 58
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt, io.netty.util.AsciiString$CharEqualityComparator.equals и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean regionMatches(java.lang.CharSequence arg0, boolean arg1, int arg2, java.lang.CharSequence arg3, int arg4, int arg5) {
        // Байткод инструкций: 52
        // Вызовы методов: java.lang.String.regionMatches, io.netty.util.AsciiString.regionMatches, io.netty.util.AsciiString.regionMatchesCharSequences и другие...
        // Доступ к полям: io.netty.util.AsciiString$GeneralCaseInsensitiveCharEqualityComparator.INSTANCE, io.netty.util.AsciiString$DefaultCharEqualityComparator.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean regionMatchesAscii(java.lang.CharSequence arg0, boolean arg1, int arg2, java.lang.CharSequence arg3, int arg4, int arg5) {
        // Байткод инструкций: 54
        // Вызовы методов: java.lang.String.regionMatches, io.netty.util.AsciiString.regionMatches, io.netty.util.AsciiString.regionMatchesCharSequences и другие...
        // Доступ к полям: io.netty.util.AsciiString$AsciiCaseInsensitiveCharEqualityComparator.INSTANCE, io.netty.util.AsciiString$DefaultCharEqualityComparator.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int indexOfIgnoreCase(java.lang.CharSequence arg0, java.lang.CharSequence arg1, int arg2) {
        // Байткод инструкций: 56
        // Вызовы методов: java.lang.CharSequence.length, io.netty.util.AsciiString.regionMatches и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int indexOfIgnoreCaseAscii(java.lang.CharSequence arg0, java.lang.CharSequence arg1, int arg2) {
        // Байткод инструкций: 56
        // Вызовы методов: java.lang.CharSequence.length, io.netty.util.AsciiString.regionMatchesAscii и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int indexOf(java.lang.CharSequence arg0, char arg1, int arg2) {
        // Байткод инструкций: 53
        // Вызовы методов: java.lang.String.indexOf, io.netty.util.AsciiString.indexOf, java.lang.CharSequence.length, java.lang.CharSequence.charAt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static boolean equalsIgnoreCase(byte arg0, byte arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.util.AsciiString.toLowerCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean equalsIgnoreCase(char arg0, char arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.util.AsciiString.toLowerCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static byte toLowerCase(byte arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.util.AsciiString.isUpperCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static char toLowerCase(char arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.util.AsciiString.isUpperCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    private static byte toUpperCase(byte arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.util.AsciiString.isLowerCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static boolean isLowerCase(byte arg0) {
        // Байткод инструкций: 12
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isUpperCase(byte arg0) {
        // Байткод инструкций: 12
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isUpperCase(char arg0) {
        // Байткод инструкций: 12
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static byte c2b(char arg0) {
        // Байткод инструкций: 10
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static byte c2b0(char arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static char b2c(byte arg0) {
        // Байткод инструкций: 5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public java.lang.CharSequence subSequence(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.AsciiString.subSequence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.AsciiString.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static boolean access$000(char arg0, char arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.AsciiString.equalsIgnoreCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
