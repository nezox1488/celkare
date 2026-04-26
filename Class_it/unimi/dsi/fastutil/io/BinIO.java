package it.unimi.dsi.fastutil.io;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/io/BinIO.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class BinIO {

    // ========== ПОЛЯ ==========
    private static final int MAX_IO_LENGTH = 1048576;

    // ========== МЕТОДЫ ==========

    private BinIO() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeObject(java.lang.Object arg0, java.io.File arg1) throws java.io.IOException {
        // Байткод инструкций: 17
        // Вызовы методов: java.io.FileOutputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.<init>, java.io.ObjectOutputStream.<init>, java.io.ObjectOutputStream.writeObject, java.io.ObjectOutputStream.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeObject(java.lang.Object arg0, java.lang.CharSequence arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.storeObject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.Object loadObject(java.io.File arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 18
        // Вызовы методов: java.io.FileInputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedInputStream.<init>, java.io.ObjectInputStream.<init>, java.io.ObjectInputStream.readObject, java.io.ObjectInputStream.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object loadObject(java.lang.CharSequence arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.loadObject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void storeObject(java.lang.Object arg0, java.io.OutputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: it.unimi.dsi.fastutil.io.FastBufferedOutputStream.<init>, java.io.ObjectOutputStream.<init>, java.io.ObjectOutputStream.writeObject, java.io.ObjectOutputStream.flush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.Object loadObject(java.io.InputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.io.FastBufferedInputStream.<init>, java.io.ObjectInputStream.<init>, java.io.ObjectInputStream.readObject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int read(java.io.InputStream arg0, byte[] arg1, int arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 34
        // Числовые константы: 1048576
        // Вызовы методов: java.lang.Math.min, java.io.InputStream.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void write(java.io.OutputStream arg0, byte[] arg1, int arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 28
        // Числовые константы: 1048576, 1048576
        // Вызовы методов: java.lang.Math.min, java.io.OutputStream.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void write(java.io.DataOutput arg0, byte[] arg1, int arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 28
        // Числовые константы: 1048576, 1048576
        // Вызовы методов: java.lang.Math.min, java.io.DataOutput.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int loadBytes(java.io.InputStream arg0, byte[] arg1, int arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.io.BinIO.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int loadBytes(java.io.InputStream arg0, byte[] arg1) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.io.BinIO.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void storeBytes(byte[] arg0, int arg1, int arg2, java.io.OutputStream arg3) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.io.BinIO.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeBytes(byte[] arg0, java.io.OutputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.io.BinIO.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static long read(java.io.InputStream arg0, byte[][] arg1, long arg2, long arg3) throws java.io.IOException {
        // Байткод инструкций: 67
        // Числовые константы: 1048576
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement, java.lang.Math.min, java.io.InputStream.read и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static void write(java.io.OutputStream arg0, byte[][] arg1, long arg2, long arg3) throws java.io.IOException {
        // Байткод инструкций: 61
        // Числовые константы: 1048576
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement, java.lang.Math.min, java.io.OutputStream.write и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void write(java.io.DataOutput arg0, byte[][] arg1, long arg2, long arg3) throws java.io.IOException {
        // Байткод инструкций: 61
        // Числовые константы: 1048576
        // Вызовы методов: it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.displacement, java.lang.Math.min, java.io.DataOutput.write и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long loadBytes(java.io.InputStream arg0, byte[][] arg1, long arg2, long arg3) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.io.BinIO.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long loadBytes(java.io.InputStream arg0, byte[][] arg1) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteBigArrays.length, it.unimi.dsi.fastutil.io.BinIO.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static void storeBytes(byte[][] arg0, long arg1, long arg2, java.io.OutputStream arg3) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.io.BinIO.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeBytes(byte[][] arg0, java.io.OutputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteBigArrays.length, it.unimi.dsi.fastutil.io.BinIO.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int loadBytes(java.io.DataInput arg0, byte[] arg1, int arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 29
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteArrays.ensureOffsetLength, java.io.DataInput.readByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int loadBytes(java.io.DataInput arg0, byte[] arg1) throws java.io.IOException {
        // Байткод инструкций: 26
        // Вызовы методов: java.io.DataInput.readByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int loadBytes(java.io.File arg0, byte[] arg1, int arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteArrays.ensureOffsetLength, java.io.FileInputStream.<init>, it.unimi.dsi.fastutil.io.BinIO.read, java.io.FileInputStream.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int loadBytes(java.lang.CharSequence arg0, byte[] arg1, int arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.loadBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int loadBytes(java.io.File arg0, byte[] arg1) throws java.io.IOException {
        // Байткод инструкций: 16
        // Вызовы методов: java.io.FileInputStream.<init>, it.unimi.dsi.fastutil.io.BinIO.read, java.io.FileInputStream.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int loadBytes(java.lang.CharSequence arg0, byte[] arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.loadBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static byte[] loadBytes(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 61
        // Строковые константы: "File too long: ", " bytes (", " elements)"
        // Числовые константы: 2147483647
        // Вызовы методов: java.io.FileInputStream.<init>, java.io.FileInputStream.getChannel, java.nio.channels.FileChannel.size, java.io.FileInputStream.close, java.lang.StringBuilder.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] loadBytes(java.lang.CharSequence arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.loadBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void storeBytes(byte[] arg0, int arg1, int arg2, java.io.DataOutput arg3) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteArrays.ensureOffsetLength, it.unimi.dsi.fastutil.io.BinIO.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeBytes(byte[] arg0, java.io.DataOutput arg1) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.io.BinIO.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeBytes(byte[] arg0, int arg1, int arg2, java.io.File arg3) throws java.io.IOException {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteArrays.ensureOffsetLength, java.io.FileOutputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.<init>, it.unimi.dsi.fastutil.io.BinIO.write, java.io.OutputStream.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeBytes(byte[] arg0, int arg1, int arg2, java.lang.CharSequence arg3) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.storeBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeBytes(byte[] arg0, java.io.File arg1) throws java.io.IOException {
        // Байткод инструкций: 17
        // Вызовы методов: java.io.FileOutputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.<init>, it.unimi.dsi.fastutil.io.BinIO.write, java.io.OutputStream.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeBytes(byte[] arg0, java.lang.CharSequence arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.storeBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long loadBytes(java.io.DataInput arg0, byte[][] arg1, long arg2, long arg3) throws java.io.IOException {
        // Байткод инструкций: 68
        // Числовые константы: 134217727
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteBigArrays.ensureOffsetLength, it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.start, java.lang.Math.min, java.lang.Math.max и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long loadBytes(java.io.DataInput arg0, byte[][] arg1) throws java.io.IOException {
        // Байткод инструкций: 44
        // Вызовы методов: java.io.DataInput.readByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long loadBytes(java.io.File arg0, byte[][] arg1, long arg2, long arg3) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteBigArrays.ensureOffsetLength, java.io.FileInputStream.<init>, it.unimi.dsi.fastutil.io.BinIO.read, java.io.FileInputStream.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long loadBytes(java.lang.CharSequence arg0, byte[][] arg1, long arg2, long arg3) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.loadBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long loadBytes(java.io.File arg0, byte[][] arg1) throws java.io.IOException {
        // Байткод инструкций: 16
        // Вызовы методов: java.io.FileInputStream.<init>, it.unimi.dsi.fastutil.bytes.ByteBigArrays.length, it.unimi.dsi.fastutil.io.BinIO.read, java.io.FileInputStream.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long loadBytes(java.lang.CharSequence arg0, byte[][] arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.loadBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static byte[][] loadBytesBig(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 31
        // Вызовы методов: java.io.FileInputStream.<init>, java.io.FileInputStream.getChannel, java.nio.channels.FileChannel.size, it.unimi.dsi.fastutil.bytes.ByteBigArrays.newBigArray, it.unimi.dsi.fastutil.io.BinIO.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[][] loadBytesBig(java.lang.CharSequence arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.loadBytesBig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void storeBytes(byte[][] arg0, long arg1, long arg2, java.io.DataOutput arg3) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteBigArrays.ensureOffsetLength, it.unimi.dsi.fastutil.io.BinIO.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeBytes(byte[][] arg0, java.io.DataOutput arg1) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteBigArrays.length, it.unimi.dsi.fastutil.io.BinIO.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeBytes(byte[][] arg0, long arg1, long arg2, java.io.File arg3) throws java.io.IOException {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteBigArrays.ensureOffsetLength, java.io.FileOutputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.<init>, it.unimi.dsi.fastutil.io.BinIO.write, java.io.OutputStream.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeBytes(byte[][] arg0, long arg1, long arg2, java.lang.CharSequence arg3) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.storeBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeBytes(byte[][] arg0, java.io.File arg1) throws java.io.IOException {
        // Байткод инструкций: 17
        // Вызовы методов: java.io.FileOutputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.<init>, it.unimi.dsi.fastutil.bytes.ByteBigArrays.length, it.unimi.dsi.fastutil.io.BinIO.write, java.io.OutputStream.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeBytes(byte[][] arg0, java.lang.CharSequence arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.storeBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeBytes(it.unimi.dsi.fastutil.bytes.ByteIterator arg0, java.io.DataOutput arg1) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteIterator.hasNext, it.unimi.dsi.fastutil.bytes.ByteIterator.nextByte, java.io.DataOutput.writeByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeBytes(it.unimi.dsi.fastutil.bytes.ByteIterator arg0, java.io.File arg1) throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: java.io.FileOutputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.<init>, java.io.DataOutputStream.<init>, it.unimi.dsi.fastutil.bytes.ByteIterator.hasNext, it.unimi.dsi.fastutil.bytes.ByteIterator.nextByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeBytes(it.unimi.dsi.fastutil.bytes.ByteIterator arg0, java.lang.CharSequence arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.storeBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static it.unimi.dsi.fastutil.bytes.ByteIterator asByteIterator(java.io.DataInput arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.io.BinIO$ByteDataInputWrapper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.bytes.ByteIterator asByteIterator(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: java.io.FileInputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedInputStream.<init>, java.io.DataInputStream.<init>, it.unimi.dsi.fastutil.io.BinIO$ByteDataInputWrapper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.bytes.ByteIterator asByteIterator(java.lang.CharSequence arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.asByteIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.bytes.ByteIterable asByteIterable(java.io.File arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.bytes.ByteIterable asByteIterable(java.lang.CharSequence arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int loadInts(java.io.DataInput arg0, int[] arg1, int arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 29
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntArrays.ensureOffsetLength, java.io.DataInput.readInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int loadInts(java.io.DataInput arg0, int[] arg1) throws java.io.IOException {
        // Байткод инструкций: 26
        // Вызовы методов: java.io.DataInput.readInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int loadInts(java.io.File arg0, int[] arg1, int arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntArrays.ensureOffsetLength, java.io.FileInputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedInputStream.<init>, java.io.DataInputStream.<init>, java.io.DataInputStream.readInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int loadInts(java.lang.CharSequence arg0, int[] arg1, int arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.loadInts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int loadInts(java.io.File arg0, int[] arg1) throws java.io.IOException {
        // Байткод инструкций: 41
        // Вызовы методов: java.io.FileInputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedInputStream.<init>, java.io.DataInputStream.<init>, java.io.DataInputStream.readInt, java.io.DataInputStream.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int loadInts(java.lang.CharSequence arg0, int[] arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.loadInts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int[] loadInts(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 70
        // Строковые константы: "File too long: ", " bytes (", " elements)"
        // Числовые константы: 4, 2147483647
        // Вызовы методов: java.io.FileInputStream.<init>, java.io.FileInputStream.getChannel, java.nio.channels.FileChannel.size, java.io.FileInputStream.close, java.lang.StringBuilder.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int[] loadInts(java.lang.CharSequence arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.loadInts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void storeInts(int[] arg0, int arg1, int arg2, java.io.DataOutput arg3) throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntArrays.ensureOffsetLength, java.io.DataOutput.writeInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeInts(int[] arg0, java.io.DataOutput arg1) throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: java.io.DataOutput.writeInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeInts(int[] arg0, int arg1, int arg2, java.io.File arg3) throws java.io.IOException {
        // Байткод инструкций: 34
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntArrays.ensureOffsetLength, java.io.FileOutputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.<init>, java.io.DataOutputStream.<init>, java.io.DataOutputStream.writeInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeInts(int[] arg0, int arg1, int arg2, java.lang.CharSequence arg3) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.storeInts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeInts(int[] arg0, java.io.File arg1) throws java.io.IOException {
        // Байткод инструкций: 31
        // Вызовы методов: java.io.FileOutputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.<init>, java.io.DataOutputStream.<init>, java.io.DataOutputStream.writeInt, java.io.DataOutputStream.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeInts(int[] arg0, java.lang.CharSequence arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.storeInts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long loadInts(java.io.DataInput arg0, int[][] arg1, long arg2, long arg3) throws java.io.IOException {
        // Байткод инструкций: 68
        // Числовые константы: 134217727
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntBigArrays.ensureOffsetLength, it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.start, java.lang.Math.min, java.lang.Math.max и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long loadInts(java.io.DataInput arg0, int[][] arg1) throws java.io.IOException {
        // Байткод инструкций: 44
        // Вызовы методов: java.io.DataInput.readInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long loadInts(java.io.File arg0, int[][] arg1, long arg2, long arg3) throws java.io.IOException {
        // Байткод инструкций: 83
        // Числовые константы: 134217727
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntBigArrays.ensureOffsetLength, java.io.FileInputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedInputStream.<init>, java.io.DataInputStream.<init>, it.unimi.dsi.fastutil.BigArrays.segment и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long loadInts(java.lang.CharSequence arg0, int[][] arg1, long arg2, long arg3) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.loadInts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long loadInts(java.io.File arg0, int[][] arg1) throws java.io.IOException {
        // Байткод инструкций: 59
        // Вызовы методов: java.io.FileInputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedInputStream.<init>, java.io.DataInputStream.<init>, java.io.DataInputStream.readInt, java.io.DataInputStream.close и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long loadInts(java.lang.CharSequence arg0, int[][] arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.loadInts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static int[][] loadIntsBig(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 57
        // Числовые константы: 4
        // Вызовы методов: java.io.FileInputStream.<init>, java.io.FileInputStream.getChannel, java.nio.channels.FileChannel.size, it.unimi.dsi.fastutil.ints.IntBigArrays.newBigArray, it.unimi.dsi.fastutil.io.FastBufferedInputStream.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int[][] loadIntsBig(java.lang.CharSequence arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.loadIntsBig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void storeInts(int[][] arg0, long arg1, long arg2, java.io.DataOutput arg3) throws java.io.IOException {
        // Байткод инструкций: 56
        // Числовые константы: 134217727
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntBigArrays.ensureOffsetLength, it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.start, java.lang.Math.min, java.lang.Math.max и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeInts(int[][] arg0, java.io.DataOutput arg1) throws java.io.IOException {
        // Байткод инструкций: 32
        // Вызовы методов: java.io.DataOutput.writeInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeInts(int[][] arg0, long arg1, long arg2, java.io.File arg3) throws java.io.IOException {
        // Байткод инструкций: 69
        // Числовые константы: 134217727
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntBigArrays.ensureOffsetLength, java.io.FileOutputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.<init>, java.io.DataOutputStream.<init>, it.unimi.dsi.fastutil.BigArrays.segment и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeInts(int[][] arg0, long arg1, long arg2, java.lang.CharSequence arg3) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.storeInts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeInts(int[][] arg0, java.io.File arg1) throws java.io.IOException {
        // Байткод инструкций: 45
        // Вызовы методов: java.io.FileOutputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.<init>, java.io.DataOutputStream.<init>, java.io.DataOutputStream.writeInt, java.io.DataOutputStream.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeInts(int[][] arg0, java.lang.CharSequence arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.storeInts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeInts(it.unimi.dsi.fastutil.ints.IntIterator arg0, java.io.DataOutput arg1) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntIterator.hasNext, it.unimi.dsi.fastutil.ints.IntIterator.nextInt, java.io.DataOutput.writeInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeInts(it.unimi.dsi.fastutil.ints.IntIterator arg0, java.io.File arg1) throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: java.io.FileOutputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.<init>, java.io.DataOutputStream.<init>, it.unimi.dsi.fastutil.ints.IntIterator.hasNext, it.unimi.dsi.fastutil.ints.IntIterator.nextInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeInts(it.unimi.dsi.fastutil.ints.IntIterator arg0, java.lang.CharSequence arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.storeInts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static it.unimi.dsi.fastutil.ints.IntIterator asIntIterator(java.io.DataInput arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.io.BinIO$IntDataInputWrapper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.ints.IntIterator asIntIterator(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: java.io.FileInputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedInputStream.<init>, java.io.DataInputStream.<init>, it.unimi.dsi.fastutil.io.BinIO$IntDataInputWrapper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.ints.IntIterator asIntIterator(java.lang.CharSequence arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.asIntIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.ints.IntIterable asIntIterable(java.io.File arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.ints.IntIterable asIntIterable(java.lang.CharSequence arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int loadLongs(java.io.DataInput arg0, long[] arg1, int arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 29
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.ensureOffsetLength, java.io.DataInput.readLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int loadLongs(java.io.DataInput arg0, long[] arg1) throws java.io.IOException {
        // Байткод инструкций: 26
        // Вызовы методов: java.io.DataInput.readLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int loadLongs(java.io.File arg0, long[] arg1, int arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.ensureOffsetLength, java.io.FileInputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedInputStream.<init>, java.io.DataInputStream.<init>, java.io.DataInputStream.readLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int loadLongs(java.lang.CharSequence arg0, long[] arg1, int arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.loadLongs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int loadLongs(java.io.File arg0, long[] arg1) throws java.io.IOException {
        // Байткод инструкций: 41
        // Вызовы методов: java.io.FileInputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedInputStream.<init>, java.io.DataInputStream.<init>, java.io.DataInputStream.readLong, java.io.DataInputStream.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int loadLongs(java.lang.CharSequence arg0, long[] arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.loadLongs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long[] loadLongs(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 70
        // Строковые константы: "File too long: ", " bytes (", " elements)"
        // Числовые константы: 8, 2147483647
        // Вызовы методов: java.io.FileInputStream.<init>, java.io.FileInputStream.getChannel, java.nio.channels.FileChannel.size, java.io.FileInputStream.close, java.lang.StringBuilder.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long[] loadLongs(java.lang.CharSequence arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.loadLongs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void storeLongs(long[] arg0, int arg1, int arg2, java.io.DataOutput arg3) throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.ensureOffsetLength, java.io.DataOutput.writeLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeLongs(long[] arg0, java.io.DataOutput arg1) throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: java.io.DataOutput.writeLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeLongs(long[] arg0, int arg1, int arg2, java.io.File arg3) throws java.io.IOException {
        // Байткод инструкций: 34
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongArrays.ensureOffsetLength, java.io.FileOutputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.<init>, java.io.DataOutputStream.<init>, java.io.DataOutputStream.writeLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeLongs(long[] arg0, int arg1, int arg2, java.lang.CharSequence arg3) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.storeLongs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeLongs(long[] arg0, java.io.File arg1) throws java.io.IOException {
        // Байткод инструкций: 31
        // Вызовы методов: java.io.FileOutputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.<init>, java.io.DataOutputStream.<init>, java.io.DataOutputStream.writeLong, java.io.DataOutputStream.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeLongs(long[] arg0, java.lang.CharSequence arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.storeLongs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long loadLongs(java.io.DataInput arg0, long[][] arg1, long arg2, long arg3) throws java.io.IOException {
        // Байткод инструкций: 68
        // Числовые константы: 134217727
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.ensureOffsetLength, it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.start, java.lang.Math.min, java.lang.Math.max и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long loadLongs(java.io.DataInput arg0, long[][] arg1) throws java.io.IOException {
        // Байткод инструкций: 44
        // Вызовы методов: java.io.DataInput.readLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long loadLongs(java.io.File arg0, long[][] arg1, long arg2, long arg3) throws java.io.IOException {
        // Байткод инструкций: 83
        // Числовые константы: 134217727
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.ensureOffsetLength, java.io.FileInputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedInputStream.<init>, java.io.DataInputStream.<init>, it.unimi.dsi.fastutil.BigArrays.segment и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long loadLongs(java.lang.CharSequence arg0, long[][] arg1, long arg2, long arg3) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.loadLongs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long loadLongs(java.io.File arg0, long[][] arg1) throws java.io.IOException {
        // Байткод инструкций: 59
        // Вызовы методов: java.io.FileInputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedInputStream.<init>, java.io.DataInputStream.<init>, java.io.DataInputStream.readLong, java.io.DataInputStream.close и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long loadLongs(java.lang.CharSequence arg0, long[][] arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.loadLongs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long[][] loadLongsBig(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 57
        // Числовые константы: 8
        // Вызовы методов: java.io.FileInputStream.<init>, java.io.FileInputStream.getChannel, java.nio.channels.FileChannel.size, it.unimi.dsi.fastutil.longs.LongBigArrays.newBigArray, it.unimi.dsi.fastutil.io.FastBufferedInputStream.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long[][] loadLongsBig(java.lang.CharSequence arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.loadLongsBig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void storeLongs(long[][] arg0, long arg1, long arg2, java.io.DataOutput arg3) throws java.io.IOException {
        // Байткод инструкций: 56
        // Числовые константы: 134217727
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.ensureOffsetLength, it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.start, java.lang.Math.min, java.lang.Math.max и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeLongs(long[][] arg0, java.io.DataOutput arg1) throws java.io.IOException {
        // Байткод инструкций: 32
        // Вызовы методов: java.io.DataOutput.writeLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeLongs(long[][] arg0, long arg1, long arg2, java.io.File arg3) throws java.io.IOException {
        // Байткод инструкций: 69
        // Числовые константы: 134217727
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongBigArrays.ensureOffsetLength, java.io.FileOutputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.<init>, java.io.DataOutputStream.<init>, it.unimi.dsi.fastutil.BigArrays.segment и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeLongs(long[][] arg0, long arg1, long arg2, java.lang.CharSequence arg3) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.storeLongs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeLongs(long[][] arg0, java.io.File arg1) throws java.io.IOException {
        // Байткод инструкций: 45
        // Вызовы методов: java.io.FileOutputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.<init>, java.io.DataOutputStream.<init>, java.io.DataOutputStream.writeLong, java.io.DataOutputStream.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeLongs(long[][] arg0, java.lang.CharSequence arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.storeLongs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeLongs(it.unimi.dsi.fastutil.longs.LongIterator arg0, java.io.DataOutput arg1) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.longs.LongIterator.hasNext, it.unimi.dsi.fastutil.longs.LongIterator.nextLong, java.io.DataOutput.writeLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeLongs(it.unimi.dsi.fastutil.longs.LongIterator arg0, java.io.File arg1) throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: java.io.FileOutputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.<init>, java.io.DataOutputStream.<init>, it.unimi.dsi.fastutil.longs.LongIterator.hasNext, it.unimi.dsi.fastutil.longs.LongIterator.nextLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeLongs(it.unimi.dsi.fastutil.longs.LongIterator arg0, java.lang.CharSequence arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.storeLongs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static it.unimi.dsi.fastutil.longs.LongIterator asLongIterator(java.io.DataInput arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.io.BinIO$LongDataInputWrapper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.longs.LongIterator asLongIterator(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: java.io.FileInputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedInputStream.<init>, java.io.DataInputStream.<init>, it.unimi.dsi.fastutil.io.BinIO$LongDataInputWrapper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.longs.LongIterator asLongIterator(java.lang.CharSequence arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.asLongIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.longs.LongIterable asLongIterable(java.io.File arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.longs.LongIterable asLongIterable(java.lang.CharSequence arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int loadDoubles(java.io.DataInput arg0, double[] arg1, int arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 29
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.ensureOffsetLength, java.io.DataInput.readDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int loadDoubles(java.io.DataInput arg0, double[] arg1) throws java.io.IOException {
        // Байткод инструкций: 26
        // Вызовы методов: java.io.DataInput.readDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int loadDoubles(java.io.File arg0, double[] arg1, int arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.ensureOffsetLength, java.io.FileInputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedInputStream.<init>, java.io.DataInputStream.<init>, java.io.DataInputStream.readDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int loadDoubles(java.lang.CharSequence arg0, double[] arg1, int arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.loadDoubles
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int loadDoubles(java.io.File arg0, double[] arg1) throws java.io.IOException {
        // Байткод инструкций: 41
        // Вызовы методов: java.io.FileInputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedInputStream.<init>, java.io.DataInputStream.<init>, java.io.DataInputStream.readDouble, java.io.DataInputStream.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int loadDoubles(java.lang.CharSequence arg0, double[] arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.loadDoubles
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static double[] loadDoubles(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 70
        // Строковые константы: "File too long: ", " bytes (", " elements)"
        // Числовые константы: 8, 2147483647
        // Вызовы методов: java.io.FileInputStream.<init>, java.io.FileInputStream.getChannel, java.nio.channels.FileChannel.size, java.io.FileInputStream.close, java.lang.StringBuilder.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static double[] loadDoubles(java.lang.CharSequence arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.loadDoubles
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void storeDoubles(double[] arg0, int arg1, int arg2, java.io.DataOutput arg3) throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.ensureOffsetLength, java.io.DataOutput.writeDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeDoubles(double[] arg0, java.io.DataOutput arg1) throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: java.io.DataOutput.writeDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeDoubles(double[] arg0, int arg1, int arg2, java.io.File arg3) throws java.io.IOException {
        // Байткод инструкций: 34
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleArrays.ensureOffsetLength, java.io.FileOutputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.<init>, java.io.DataOutputStream.<init>, java.io.DataOutputStream.writeDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeDoubles(double[] arg0, int arg1, int arg2, java.lang.CharSequence arg3) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.storeDoubles
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeDoubles(double[] arg0, java.io.File arg1) throws java.io.IOException {
        // Байткод инструкций: 31
        // Вызовы методов: java.io.FileOutputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.<init>, java.io.DataOutputStream.<init>, java.io.DataOutputStream.writeDouble, java.io.DataOutputStream.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeDoubles(double[] arg0, java.lang.CharSequence arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.storeDoubles
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long loadDoubles(java.io.DataInput arg0, double[][] arg1, long arg2, long arg3) throws java.io.IOException {
        // Байткод инструкций: 68
        // Числовые константы: 134217727
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.ensureOffsetLength, it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.start, java.lang.Math.min, java.lang.Math.max и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long loadDoubles(java.io.DataInput arg0, double[][] arg1) throws java.io.IOException {
        // Байткод инструкций: 44
        // Вызовы методов: java.io.DataInput.readDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long loadDoubles(java.io.File arg0, double[][] arg1, long arg2, long arg3) throws java.io.IOException {
        // Байткод инструкций: 83
        // Числовые константы: 134217727
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.ensureOffsetLength, java.io.FileInputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedInputStream.<init>, java.io.DataInputStream.<init>, it.unimi.dsi.fastutil.BigArrays.segment и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long loadDoubles(java.lang.CharSequence arg0, double[][] arg1, long arg2, long arg3) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.loadDoubles
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long loadDoubles(java.io.File arg0, double[][] arg1) throws java.io.IOException {
        // Байткод инструкций: 59
        // Вызовы методов: java.io.FileInputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedInputStream.<init>, java.io.DataInputStream.<init>, java.io.DataInputStream.readDouble, java.io.DataInputStream.close и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long loadDoubles(java.lang.CharSequence arg0, double[][] arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.loadDoubles
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static double[][] loadDoublesBig(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 57
        // Числовые константы: 8
        // Вызовы методов: java.io.FileInputStream.<init>, java.io.FileInputStream.getChannel, java.nio.channels.FileChannel.size, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.newBigArray, it.unimi.dsi.fastutil.io.FastBufferedInputStream.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static double[][] loadDoublesBig(java.lang.CharSequence arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.loadDoublesBig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void storeDoubles(double[][] arg0, long arg1, long arg2, java.io.DataOutput arg3) throws java.io.IOException {
        // Байткод инструкций: 56
        // Числовые константы: 134217727
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.ensureOffsetLength, it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.start, java.lang.Math.min, java.lang.Math.max и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeDoubles(double[][] arg0, java.io.DataOutput arg1) throws java.io.IOException {
        // Байткод инструкций: 32
        // Вызовы методов: java.io.DataOutput.writeDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeDoubles(double[][] arg0, long arg1, long arg2, java.io.File arg3) throws java.io.IOException {
        // Байткод инструкций: 69
        // Числовые константы: 134217727
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrays.ensureOffsetLength, java.io.FileOutputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.<init>, java.io.DataOutputStream.<init>, it.unimi.dsi.fastutil.BigArrays.segment и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeDoubles(double[][] arg0, long arg1, long arg2, java.lang.CharSequence arg3) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.storeDoubles
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeDoubles(double[][] arg0, java.io.File arg1) throws java.io.IOException {
        // Байткод инструкций: 45
        // Вызовы методов: java.io.FileOutputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.<init>, java.io.DataOutputStream.<init>, java.io.DataOutputStream.writeDouble, java.io.DataOutputStream.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeDoubles(double[][] arg0, java.lang.CharSequence arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.storeDoubles
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeDoubles(it.unimi.dsi.fastutil.doubles.DoubleIterator arg0, java.io.DataOutput arg1) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleIterator.hasNext, it.unimi.dsi.fastutil.doubles.DoubleIterator.nextDouble, java.io.DataOutput.writeDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeDoubles(it.unimi.dsi.fastutil.doubles.DoubleIterator arg0, java.io.File arg1) throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: java.io.FileOutputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.<init>, java.io.DataOutputStream.<init>, it.unimi.dsi.fastutil.doubles.DoubleIterator.hasNext, it.unimi.dsi.fastutil.doubles.DoubleIterator.nextDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeDoubles(it.unimi.dsi.fastutil.doubles.DoubleIterator arg0, java.lang.CharSequence arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.storeDoubles
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static it.unimi.dsi.fastutil.doubles.DoubleIterator asDoubleIterator(java.io.DataInput arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.io.BinIO$DoubleDataInputWrapper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.doubles.DoubleIterator asDoubleIterator(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: java.io.FileInputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedInputStream.<init>, java.io.DataInputStream.<init>, it.unimi.dsi.fastutil.io.BinIO$DoubleDataInputWrapper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.doubles.DoubleIterator asDoubleIterator(java.lang.CharSequence arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.asDoubleIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.doubles.DoubleIterable asDoubleIterable(java.io.File arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.doubles.DoubleIterable asDoubleIterable(java.lang.CharSequence arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int loadBooleans(java.io.DataInput arg0, boolean[] arg1, int arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 29
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanArrays.ensureOffsetLength, java.io.DataInput.readBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int loadBooleans(java.io.DataInput arg0, boolean[] arg1) throws java.io.IOException {
        // Байткод инструкций: 26
        // Вызовы методов: java.io.DataInput.readBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int loadBooleans(java.io.File arg0, boolean[] arg1, int arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanArrays.ensureOffsetLength, java.io.FileInputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedInputStream.<init>, java.io.DataInputStream.<init>, java.io.DataInputStream.readBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int loadBooleans(java.lang.CharSequence arg0, boolean[] arg1, int arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.loadBooleans
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int loadBooleans(java.io.File arg0, boolean[] arg1) throws java.io.IOException {
        // Байткод инструкций: 41
        // Вызовы методов: java.io.FileInputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedInputStream.<init>, java.io.DataInputStream.<init>, java.io.DataInputStream.readBoolean, java.io.DataInputStream.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int loadBooleans(java.lang.CharSequence arg0, boolean[] arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.loadBooleans
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean[] loadBooleans(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 68
        // Строковые константы: "File too long: ", " bytes (", " elements)"
        // Числовые константы: 2147483647
        // Вызовы методов: java.io.FileInputStream.<init>, java.io.FileInputStream.getChannel, java.nio.channels.FileChannel.size, java.io.FileInputStream.close, java.lang.StringBuilder.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean[] loadBooleans(java.lang.CharSequence arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.loadBooleans
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void storeBooleans(boolean[] arg0, int arg1, int arg2, java.io.DataOutput arg3) throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanArrays.ensureOffsetLength, java.io.DataOutput.writeBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeBooleans(boolean[] arg0, java.io.DataOutput arg1) throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: java.io.DataOutput.writeBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeBooleans(boolean[] arg0, int arg1, int arg2, java.io.File arg3) throws java.io.IOException {
        // Байткод инструкций: 34
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanArrays.ensureOffsetLength, java.io.FileOutputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.<init>, java.io.DataOutputStream.<init>, java.io.DataOutputStream.writeBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeBooleans(boolean[] arg0, int arg1, int arg2, java.lang.CharSequence arg3) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.storeBooleans
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeBooleans(boolean[] arg0, java.io.File arg1) throws java.io.IOException {
        // Байткод инструкций: 31
        // Вызовы методов: java.io.FileOutputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.<init>, java.io.DataOutputStream.<init>, java.io.DataOutputStream.writeBoolean, java.io.DataOutputStream.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeBooleans(boolean[] arg0, java.lang.CharSequence arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.storeBooleans
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long loadBooleans(java.io.DataInput arg0, boolean[][] arg1, long arg2, long arg3) throws java.io.IOException {
        // Байткод инструкций: 68
        // Числовые константы: 134217727
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanBigArrays.ensureOffsetLength, it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.start, java.lang.Math.min, java.lang.Math.max и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long loadBooleans(java.io.DataInput arg0, boolean[][] arg1) throws java.io.IOException {
        // Байткод инструкций: 44
        // Вызовы методов: java.io.DataInput.readBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long loadBooleans(java.io.File arg0, boolean[][] arg1, long arg2, long arg3) throws java.io.IOException {
        // Байткод инструкций: 83
        // Числовые константы: 134217727
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanBigArrays.ensureOffsetLength, java.io.FileInputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedInputStream.<init>, java.io.DataInputStream.<init>, it.unimi.dsi.fastutil.BigArrays.segment и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long loadBooleans(java.lang.CharSequence arg0, boolean[][] arg1, long arg2, long arg3) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.loadBooleans
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long loadBooleans(java.io.File arg0, boolean[][] arg1) throws java.io.IOException {
        // Байткод инструкций: 59
        // Вызовы методов: java.io.FileInputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedInputStream.<init>, java.io.DataInputStream.<init>, java.io.DataInputStream.readBoolean, java.io.DataInputStream.close и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long loadBooleans(java.lang.CharSequence arg0, boolean[][] arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.loadBooleans
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static boolean[][] loadBooleansBig(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 55
        // Вызовы методов: java.io.FileInputStream.<init>, java.io.FileInputStream.getChannel, java.nio.channels.FileChannel.size, it.unimi.dsi.fastutil.booleans.BooleanBigArrays.newBigArray, it.unimi.dsi.fastutil.io.FastBufferedInputStream.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean[][] loadBooleansBig(java.lang.CharSequence arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.loadBooleansBig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void storeBooleans(boolean[][] arg0, long arg1, long arg2, java.io.DataOutput arg3) throws java.io.IOException {
        // Байткод инструкций: 56
        // Числовые константы: 134217727
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanBigArrays.ensureOffsetLength, it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.start, java.lang.Math.min, java.lang.Math.max и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeBooleans(boolean[][] arg0, java.io.DataOutput arg1) throws java.io.IOException {
        // Байткод инструкций: 32
        // Вызовы методов: java.io.DataOutput.writeBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeBooleans(boolean[][] arg0, long arg1, long arg2, java.io.File arg3) throws java.io.IOException {
        // Байткод инструкций: 69
        // Числовые константы: 134217727
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanBigArrays.ensureOffsetLength, java.io.FileOutputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.<init>, java.io.DataOutputStream.<init>, it.unimi.dsi.fastutil.BigArrays.segment и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeBooleans(boolean[][] arg0, long arg1, long arg2, java.lang.CharSequence arg3) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.storeBooleans
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeBooleans(boolean[][] arg0, java.io.File arg1) throws java.io.IOException {
        // Байткод инструкций: 45
        // Вызовы методов: java.io.FileOutputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.<init>, java.io.DataOutputStream.<init>, java.io.DataOutputStream.writeBoolean, java.io.DataOutputStream.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeBooleans(boolean[][] arg0, java.lang.CharSequence arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.storeBooleans
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeBooleans(it.unimi.dsi.fastutil.booleans.BooleanIterator arg0, java.io.DataOutput arg1) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.BooleanIterator.hasNext, it.unimi.dsi.fastutil.booleans.BooleanIterator.nextBoolean, java.io.DataOutput.writeBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeBooleans(it.unimi.dsi.fastutil.booleans.BooleanIterator arg0, java.io.File arg1) throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: java.io.FileOutputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.<init>, java.io.DataOutputStream.<init>, it.unimi.dsi.fastutil.booleans.BooleanIterator.hasNext, it.unimi.dsi.fastutil.booleans.BooleanIterator.nextBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeBooleans(it.unimi.dsi.fastutil.booleans.BooleanIterator arg0, java.lang.CharSequence arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.storeBooleans
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static it.unimi.dsi.fastutil.booleans.BooleanIterator asBooleanIterator(java.io.DataInput arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.io.BinIO$BooleanDataInputWrapper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.booleans.BooleanIterator asBooleanIterator(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: java.io.FileInputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedInputStream.<init>, java.io.DataInputStream.<init>, it.unimi.dsi.fastutil.io.BinIO$BooleanDataInputWrapper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.booleans.BooleanIterator asBooleanIterator(java.lang.CharSequence arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.asBooleanIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.booleans.BooleanIterable asBooleanIterable(java.io.File arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.booleans.BooleanIterable asBooleanIterable(java.lang.CharSequence arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int loadShorts(java.io.DataInput arg0, short[] arg1, int arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 29
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrays.ensureOffsetLength, java.io.DataInput.readShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int loadShorts(java.io.DataInput arg0, short[] arg1) throws java.io.IOException {
        // Байткод инструкций: 26
        // Вызовы методов: java.io.DataInput.readShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int loadShorts(java.io.File arg0, short[] arg1, int arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrays.ensureOffsetLength, java.io.FileInputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedInputStream.<init>, java.io.DataInputStream.<init>, java.io.DataInputStream.readShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int loadShorts(java.lang.CharSequence arg0, short[] arg1, int arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.loadShorts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int loadShorts(java.io.File arg0, short[] arg1) throws java.io.IOException {
        // Байткод инструкций: 41
        // Вызовы методов: java.io.FileInputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedInputStream.<init>, java.io.DataInputStream.<init>, java.io.DataInputStream.readShort, java.io.DataInputStream.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int loadShorts(java.lang.CharSequence arg0, short[] arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.loadShorts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static short[] loadShorts(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 70
        // Строковые константы: "File too long: ", " bytes (", " elements)"
        // Числовые константы: 2, 2147483647
        // Вызовы методов: java.io.FileInputStream.<init>, java.io.FileInputStream.getChannel, java.nio.channels.FileChannel.size, java.io.FileInputStream.close, java.lang.StringBuilder.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static short[] loadShorts(java.lang.CharSequence arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.loadShorts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void storeShorts(short[] arg0, int arg1, int arg2, java.io.DataOutput arg3) throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrays.ensureOffsetLength, java.io.DataOutput.writeShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeShorts(short[] arg0, java.io.DataOutput arg1) throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: java.io.DataOutput.writeShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeShorts(short[] arg0, int arg1, int arg2, java.io.File arg3) throws java.io.IOException {
        // Байткод инструкций: 34
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortArrays.ensureOffsetLength, java.io.FileOutputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.<init>, java.io.DataOutputStream.<init>, java.io.DataOutputStream.writeShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeShorts(short[] arg0, int arg1, int arg2, java.lang.CharSequence arg3) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.storeShorts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeShorts(short[] arg0, java.io.File arg1) throws java.io.IOException {
        // Байткод инструкций: 31
        // Вызовы методов: java.io.FileOutputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.<init>, java.io.DataOutputStream.<init>, java.io.DataOutputStream.writeShort, java.io.DataOutputStream.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeShorts(short[] arg0, java.lang.CharSequence arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.storeShorts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long loadShorts(java.io.DataInput arg0, short[][] arg1, long arg2, long arg3) throws java.io.IOException {
        // Байткод инструкций: 68
        // Числовые константы: 134217727
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortBigArrays.ensureOffsetLength, it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.start, java.lang.Math.min, java.lang.Math.max и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long loadShorts(java.io.DataInput arg0, short[][] arg1) throws java.io.IOException {
        // Байткод инструкций: 44
        // Вызовы методов: java.io.DataInput.readShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long loadShorts(java.io.File arg0, short[][] arg1, long arg2, long arg3) throws java.io.IOException {
        // Байткод инструкций: 83
        // Числовые константы: 134217727
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortBigArrays.ensureOffsetLength, java.io.FileInputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedInputStream.<init>, java.io.DataInputStream.<init>, it.unimi.dsi.fastutil.BigArrays.segment и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long loadShorts(java.lang.CharSequence arg0, short[][] arg1, long arg2, long arg3) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.loadShorts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long loadShorts(java.io.File arg0, short[][] arg1) throws java.io.IOException {
        // Байткод инструкций: 59
        // Вызовы методов: java.io.FileInputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedInputStream.<init>, java.io.DataInputStream.<init>, java.io.DataInputStream.readShort, java.io.DataInputStream.close и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long loadShorts(java.lang.CharSequence arg0, short[][] arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.loadShorts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static short[][] loadShortsBig(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 57
        // Числовые константы: 2
        // Вызовы методов: java.io.FileInputStream.<init>, java.io.FileInputStream.getChannel, java.nio.channels.FileChannel.size, it.unimi.dsi.fastutil.shorts.ShortBigArrays.newBigArray, it.unimi.dsi.fastutil.io.FastBufferedInputStream.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static short[][] loadShortsBig(java.lang.CharSequence arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.loadShortsBig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void storeShorts(short[][] arg0, long arg1, long arg2, java.io.DataOutput arg3) throws java.io.IOException {
        // Байткод инструкций: 56
        // Числовые константы: 134217727
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortBigArrays.ensureOffsetLength, it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.start, java.lang.Math.min, java.lang.Math.max и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeShorts(short[][] arg0, java.io.DataOutput arg1) throws java.io.IOException {
        // Байткод инструкций: 32
        // Вызовы методов: java.io.DataOutput.writeShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeShorts(short[][] arg0, long arg1, long arg2, java.io.File arg3) throws java.io.IOException {
        // Байткод инструкций: 69
        // Числовые константы: 134217727
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortBigArrays.ensureOffsetLength, java.io.FileOutputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.<init>, java.io.DataOutputStream.<init>, it.unimi.dsi.fastutil.BigArrays.segment и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeShorts(short[][] arg0, long arg1, long arg2, java.lang.CharSequence arg3) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.storeShorts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeShorts(short[][] arg0, java.io.File arg1) throws java.io.IOException {
        // Байткод инструкций: 45
        // Вызовы методов: java.io.FileOutputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.<init>, java.io.DataOutputStream.<init>, java.io.DataOutputStream.writeShort, java.io.DataOutputStream.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeShorts(short[][] arg0, java.lang.CharSequence arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.storeShorts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeShorts(it.unimi.dsi.fastutil.shorts.ShortIterator arg0, java.io.DataOutput arg1) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.shorts.ShortIterator.hasNext, it.unimi.dsi.fastutil.shorts.ShortIterator.nextShort, java.io.DataOutput.writeShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeShorts(it.unimi.dsi.fastutil.shorts.ShortIterator arg0, java.io.File arg1) throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: java.io.FileOutputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.<init>, java.io.DataOutputStream.<init>, it.unimi.dsi.fastutil.shorts.ShortIterator.hasNext, it.unimi.dsi.fastutil.shorts.ShortIterator.nextShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeShorts(it.unimi.dsi.fastutil.shorts.ShortIterator arg0, java.lang.CharSequence arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.storeShorts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static it.unimi.dsi.fastutil.shorts.ShortIterator asShortIterator(java.io.DataInput arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.io.BinIO$ShortDataInputWrapper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.shorts.ShortIterator asShortIterator(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: java.io.FileInputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedInputStream.<init>, java.io.DataInputStream.<init>, it.unimi.dsi.fastutil.io.BinIO$ShortDataInputWrapper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.shorts.ShortIterator asShortIterator(java.lang.CharSequence arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.asShortIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.shorts.ShortIterable asShortIterable(java.io.File arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.shorts.ShortIterable asShortIterable(java.lang.CharSequence arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int loadChars(java.io.DataInput arg0, char[] arg1, int arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 29
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.ensureOffsetLength, java.io.DataInput.readChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int loadChars(java.io.DataInput arg0, char[] arg1) throws java.io.IOException {
        // Байткод инструкций: 26
        // Вызовы методов: java.io.DataInput.readChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int loadChars(java.io.File arg0, char[] arg1, int arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.ensureOffsetLength, java.io.FileInputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedInputStream.<init>, java.io.DataInputStream.<init>, java.io.DataInputStream.readChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int loadChars(java.lang.CharSequence arg0, char[] arg1, int arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.loadChars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int loadChars(java.io.File arg0, char[] arg1) throws java.io.IOException {
        // Байткод инструкций: 41
        // Вызовы методов: java.io.FileInputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedInputStream.<init>, java.io.DataInputStream.<init>, java.io.DataInputStream.readChar, java.io.DataInputStream.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int loadChars(java.lang.CharSequence arg0, char[] arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.loadChars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static char[] loadChars(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 70
        // Строковые константы: "File too long: ", " bytes (", " elements)"
        // Числовые константы: 2, 2147483647
        // Вызовы методов: java.io.FileInputStream.<init>, java.io.FileInputStream.getChannel, java.nio.channels.FileChannel.size, java.io.FileInputStream.close, java.lang.StringBuilder.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char[] loadChars(java.lang.CharSequence arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.loadChars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void storeChars(char[] arg0, int arg1, int arg2, java.io.DataOutput arg3) throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.ensureOffsetLength, java.io.DataOutput.writeChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeChars(char[] arg0, java.io.DataOutput arg1) throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: java.io.DataOutput.writeChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeChars(char[] arg0, int arg1, int arg2, java.io.File arg3) throws java.io.IOException {
        // Байткод инструкций: 34
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharArrays.ensureOffsetLength, java.io.FileOutputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.<init>, java.io.DataOutputStream.<init>, java.io.DataOutputStream.writeChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeChars(char[] arg0, int arg1, int arg2, java.lang.CharSequence arg3) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.storeChars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeChars(char[] arg0, java.io.File arg1) throws java.io.IOException {
        // Байткод инструкций: 31
        // Вызовы методов: java.io.FileOutputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.<init>, java.io.DataOutputStream.<init>, java.io.DataOutputStream.writeChar, java.io.DataOutputStream.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeChars(char[] arg0, java.lang.CharSequence arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.storeChars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long loadChars(java.io.DataInput arg0, char[][] arg1, long arg2, long arg3) throws java.io.IOException {
        // Байткод инструкций: 68
        // Числовые константы: 134217727
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrays.ensureOffsetLength, it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.start, java.lang.Math.min, java.lang.Math.max и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long loadChars(java.io.DataInput arg0, char[][] arg1) throws java.io.IOException {
        // Байткод инструкций: 44
        // Вызовы методов: java.io.DataInput.readChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long loadChars(java.io.File arg0, char[][] arg1, long arg2, long arg3) throws java.io.IOException {
        // Байткод инструкций: 83
        // Числовые константы: 134217727
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrays.ensureOffsetLength, java.io.FileInputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedInputStream.<init>, java.io.DataInputStream.<init>, it.unimi.dsi.fastutil.BigArrays.segment и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long loadChars(java.lang.CharSequence arg0, char[][] arg1, long arg2, long arg3) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.loadChars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long loadChars(java.io.File arg0, char[][] arg1) throws java.io.IOException {
        // Байткод инструкций: 59
        // Вызовы методов: java.io.FileInputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedInputStream.<init>, java.io.DataInputStream.<init>, java.io.DataInputStream.readChar, java.io.DataInputStream.close и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long loadChars(java.lang.CharSequence arg0, char[][] arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.loadChars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static char[][] loadCharsBig(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 57
        // Числовые константы: 2
        // Вызовы методов: java.io.FileInputStream.<init>, java.io.FileInputStream.getChannel, java.nio.channels.FileChannel.size, it.unimi.dsi.fastutil.chars.CharBigArrays.newBigArray, it.unimi.dsi.fastutil.io.FastBufferedInputStream.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char[][] loadCharsBig(java.lang.CharSequence arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.loadCharsBig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void storeChars(char[][] arg0, long arg1, long arg2, java.io.DataOutput arg3) throws java.io.IOException {
        // Байткод инструкций: 56
        // Числовые константы: 134217727
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrays.ensureOffsetLength, it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.start, java.lang.Math.min, java.lang.Math.max и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeChars(char[][] arg0, java.io.DataOutput arg1) throws java.io.IOException {
        // Байткод инструкций: 32
        // Вызовы методов: java.io.DataOutput.writeChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeChars(char[][] arg0, long arg1, long arg2, java.io.File arg3) throws java.io.IOException {
        // Байткод инструкций: 69
        // Числовые константы: 134217727
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharBigArrays.ensureOffsetLength, java.io.FileOutputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.<init>, java.io.DataOutputStream.<init>, it.unimi.dsi.fastutil.BigArrays.segment и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeChars(char[][] arg0, long arg1, long arg2, java.lang.CharSequence arg3) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.storeChars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeChars(char[][] arg0, java.io.File arg1) throws java.io.IOException {
        // Байткод инструкций: 45
        // Вызовы методов: java.io.FileOutputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.<init>, java.io.DataOutputStream.<init>, java.io.DataOutputStream.writeChar, java.io.DataOutputStream.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeChars(char[][] arg0, java.lang.CharSequence arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.storeChars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeChars(it.unimi.dsi.fastutil.chars.CharIterator arg0, java.io.DataOutput arg1) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.chars.CharIterator.hasNext, it.unimi.dsi.fastutil.chars.CharIterator.nextChar, java.io.DataOutput.writeChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeChars(it.unimi.dsi.fastutil.chars.CharIterator arg0, java.io.File arg1) throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: java.io.FileOutputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.<init>, java.io.DataOutputStream.<init>, it.unimi.dsi.fastutil.chars.CharIterator.hasNext, it.unimi.dsi.fastutil.chars.CharIterator.nextChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeChars(it.unimi.dsi.fastutil.chars.CharIterator arg0, java.lang.CharSequence arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.storeChars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static it.unimi.dsi.fastutil.chars.CharIterator asCharIterator(java.io.DataInput arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.io.BinIO$CharDataInputWrapper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.chars.CharIterator asCharIterator(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: java.io.FileInputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedInputStream.<init>, java.io.DataInputStream.<init>, it.unimi.dsi.fastutil.io.BinIO$CharDataInputWrapper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.chars.CharIterator asCharIterator(java.lang.CharSequence arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.asCharIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.chars.CharIterable asCharIterable(java.io.File arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.chars.CharIterable asCharIterable(java.lang.CharSequence arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int loadFloats(java.io.DataInput arg0, float[] arg1, int arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 29
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatArrays.ensureOffsetLength, java.io.DataInput.readFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int loadFloats(java.io.DataInput arg0, float[] arg1) throws java.io.IOException {
        // Байткод инструкций: 26
        // Вызовы методов: java.io.DataInput.readFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int loadFloats(java.io.File arg0, float[] arg1, int arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 44
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatArrays.ensureOffsetLength, java.io.FileInputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedInputStream.<init>, java.io.DataInputStream.<init>, java.io.DataInputStream.readFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int loadFloats(java.lang.CharSequence arg0, float[] arg1, int arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.loadFloats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int loadFloats(java.io.File arg0, float[] arg1) throws java.io.IOException {
        // Байткод инструкций: 41
        // Вызовы методов: java.io.FileInputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedInputStream.<init>, java.io.DataInputStream.<init>, java.io.DataInputStream.readFloat, java.io.DataInputStream.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int loadFloats(java.lang.CharSequence arg0, float[] arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.loadFloats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static float[] loadFloats(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 70
        // Строковые константы: "File too long: ", " bytes (", " elements)"
        // Числовые константы: 4, 2147483647
        // Вызовы методов: java.io.FileInputStream.<init>, java.io.FileInputStream.getChannel, java.nio.channels.FileChannel.size, java.io.FileInputStream.close, java.lang.StringBuilder.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static float[] loadFloats(java.lang.CharSequence arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.loadFloats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void storeFloats(float[] arg0, int arg1, int arg2, java.io.DataOutput arg3) throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatArrays.ensureOffsetLength, java.io.DataOutput.writeFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeFloats(float[] arg0, java.io.DataOutput arg1) throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: java.io.DataOutput.writeFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeFloats(float[] arg0, int arg1, int arg2, java.io.File arg3) throws java.io.IOException {
        // Байткод инструкций: 34
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatArrays.ensureOffsetLength, java.io.FileOutputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.<init>, java.io.DataOutputStream.<init>, java.io.DataOutputStream.writeFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeFloats(float[] arg0, int arg1, int arg2, java.lang.CharSequence arg3) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.storeFloats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeFloats(float[] arg0, java.io.File arg1) throws java.io.IOException {
        // Байткод инструкций: 31
        // Вызовы методов: java.io.FileOutputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.<init>, java.io.DataOutputStream.<init>, java.io.DataOutputStream.writeFloat, java.io.DataOutputStream.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeFloats(float[] arg0, java.lang.CharSequence arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.storeFloats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long loadFloats(java.io.DataInput arg0, float[][] arg1, long arg2, long arg3) throws java.io.IOException {
        // Байткод инструкций: 68
        // Числовые константы: 134217727
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrays.ensureOffsetLength, it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.start, java.lang.Math.min, java.lang.Math.max и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long loadFloats(java.io.DataInput arg0, float[][] arg1) throws java.io.IOException {
        // Байткод инструкций: 44
        // Вызовы методов: java.io.DataInput.readFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long loadFloats(java.io.File arg0, float[][] arg1, long arg2, long arg3) throws java.io.IOException {
        // Байткод инструкций: 83
        // Числовые константы: 134217727
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrays.ensureOffsetLength, java.io.FileInputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedInputStream.<init>, java.io.DataInputStream.<init>, it.unimi.dsi.fastutil.BigArrays.segment и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long loadFloats(java.lang.CharSequence arg0, float[][] arg1, long arg2, long arg3) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.loadFloats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long loadFloats(java.io.File arg0, float[][] arg1) throws java.io.IOException {
        // Байткод инструкций: 59
        // Вызовы методов: java.io.FileInputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedInputStream.<init>, java.io.DataInputStream.<init>, java.io.DataInputStream.readFloat, java.io.DataInputStream.close и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long loadFloats(java.lang.CharSequence arg0, float[][] arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.loadFloats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static float[][] loadFloatsBig(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 57
        // Числовые константы: 4
        // Вызовы методов: java.io.FileInputStream.<init>, java.io.FileInputStream.getChannel, java.nio.channels.FileChannel.size, it.unimi.dsi.fastutil.floats.FloatBigArrays.newBigArray, it.unimi.dsi.fastutil.io.FastBufferedInputStream.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static float[][] loadFloatsBig(java.lang.CharSequence arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.loadFloatsBig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void storeFloats(float[][] arg0, long arg1, long arg2, java.io.DataOutput arg3) throws java.io.IOException {
        // Байткод инструкций: 56
        // Числовые константы: 134217727
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrays.ensureOffsetLength, it.unimi.dsi.fastutil.BigArrays.segment, it.unimi.dsi.fastutil.BigArrays.start, java.lang.Math.min, java.lang.Math.max и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeFloats(float[][] arg0, java.io.DataOutput arg1) throws java.io.IOException {
        // Байткод инструкций: 32
        // Вызовы методов: java.io.DataOutput.writeFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeFloats(float[][] arg0, long arg1, long arg2, java.io.File arg3) throws java.io.IOException {
        // Байткод инструкций: 69
        // Числовые константы: 134217727
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatBigArrays.ensureOffsetLength, java.io.FileOutputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.<init>, java.io.DataOutputStream.<init>, it.unimi.dsi.fastutil.BigArrays.segment и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeFloats(float[][] arg0, long arg1, long arg2, java.lang.CharSequence arg3) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.storeFloats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeFloats(float[][] arg0, java.io.File arg1) throws java.io.IOException {
        // Байткод инструкций: 45
        // Вызовы методов: java.io.FileOutputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.<init>, java.io.DataOutputStream.<init>, java.io.DataOutputStream.writeFloat, java.io.DataOutputStream.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeFloats(float[][] arg0, java.lang.CharSequence arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.storeFloats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeFloats(it.unimi.dsi.fastutil.floats.FloatIterator arg0, java.io.DataOutput arg1) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.floats.FloatIterator.hasNext, it.unimi.dsi.fastutil.floats.FloatIterator.nextFloat, java.io.DataOutput.writeFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeFloats(it.unimi.dsi.fastutil.floats.FloatIterator arg0, java.io.File arg1) throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: java.io.FileOutputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedOutputStream.<init>, java.io.DataOutputStream.<init>, it.unimi.dsi.fastutil.floats.FloatIterator.hasNext, it.unimi.dsi.fastutil.floats.FloatIterator.nextFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void storeFloats(it.unimi.dsi.fastutil.floats.FloatIterator arg0, java.lang.CharSequence arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.storeFloats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static it.unimi.dsi.fastutil.floats.FloatIterator asFloatIterator(java.io.DataInput arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.io.BinIO$FloatDataInputWrapper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.floats.FloatIterator asFloatIterator(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: java.io.FileInputStream.<init>, it.unimi.dsi.fastutil.io.FastBufferedInputStream.<init>, java.io.DataInputStream.<init>, it.unimi.dsi.fastutil.io.BinIO$FloatDataInputWrapper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.floats.FloatIterator asFloatIterator(java.lang.CharSequence arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.CharSequence.toString, java.io.File.<init>, it.unimi.dsi.fastutil.io.BinIO.asFloatIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.floats.FloatIterable asFloatIterable(java.io.File arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static it.unimi.dsi.fastutil.floats.FloatIterable asFloatIterable(java.lang.CharSequence arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static it.unimi.dsi.fastutil.floats.FloatIterator lambda$asFloatIterable$15(java.lang.CharSequence arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.io.BinIO.asFloatIterator, java.lang.RuntimeException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static it.unimi.dsi.fastutil.floats.FloatIterator lambda$asFloatIterable$14(java.io.File arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.io.BinIO.asFloatIterator, java.lang.RuntimeException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static it.unimi.dsi.fastutil.chars.CharIterator lambda$asCharIterable$13(java.lang.CharSequence arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.io.BinIO.asCharIterator, java.lang.RuntimeException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static it.unimi.dsi.fastutil.chars.CharIterator lambda$asCharIterable$12(java.io.File arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.io.BinIO.asCharIterator, java.lang.RuntimeException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static it.unimi.dsi.fastutil.shorts.ShortIterator lambda$asShortIterable$11(java.lang.CharSequence arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.io.BinIO.asShortIterator, java.lang.RuntimeException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static it.unimi.dsi.fastutil.shorts.ShortIterator lambda$asShortIterable$10(java.io.File arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.io.BinIO.asShortIterator, java.lang.RuntimeException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static it.unimi.dsi.fastutil.booleans.BooleanIterator lambda$asBooleanIterable$9(java.lang.CharSequence arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.io.BinIO.asBooleanIterator, java.lang.RuntimeException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static it.unimi.dsi.fastutil.booleans.BooleanIterator lambda$asBooleanIterable$8(java.io.File arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.io.BinIO.asBooleanIterator, java.lang.RuntimeException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static it.unimi.dsi.fastutil.doubles.DoubleIterator lambda$asDoubleIterable$7(java.lang.CharSequence arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.io.BinIO.asDoubleIterator, java.lang.RuntimeException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static it.unimi.dsi.fastutil.doubles.DoubleIterator lambda$asDoubleIterable$6(java.io.File arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.io.BinIO.asDoubleIterator, java.lang.RuntimeException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static it.unimi.dsi.fastutil.longs.LongIterator lambda$asLongIterable$5(java.lang.CharSequence arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.io.BinIO.asLongIterator, java.lang.RuntimeException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static it.unimi.dsi.fastutil.longs.LongIterator lambda$asLongIterable$4(java.io.File arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.io.BinIO.asLongIterator, java.lang.RuntimeException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static it.unimi.dsi.fastutil.ints.IntIterator lambda$asIntIterable$3(java.lang.CharSequence arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.io.BinIO.asIntIterator, java.lang.RuntimeException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static it.unimi.dsi.fastutil.ints.IntIterator lambda$asIntIterable$2(java.io.File arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.io.BinIO.asIntIterator, java.lang.RuntimeException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static it.unimi.dsi.fastutil.bytes.ByteIterator lambda$asByteIterable$1(java.lang.CharSequence arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.io.BinIO.asByteIterator, java.lang.RuntimeException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static it.unimi.dsi.fastutil.bytes.ByteIterator lambda$asByteIterable$0(java.io.File arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.io.BinIO.asByteIterator, java.lang.RuntimeException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
