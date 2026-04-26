package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/ICUBinary.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class ICUBinary {

    // ========== ПОЛЯ ==========
    private static final java.util.List icuDataFiles;
    private static final byte MAGIC1 = -38;
    private static final byte MAGIC2 = 39;
    private static final byte CHAR_SET_ = 0;
    private static final byte CHAR_SIZE_ = 2;
    private static final java.lang.String MAGIC_NUMBER_AUTHENTICATION_FAILED_ = "ICU data file error: Not an ICU data file";
    private static final java.lang.String HEADER_AUTHENTICATION_FAILED_ = "ICU data file error: Header authentication failed, please check if you have a valid ICU data file";
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public ICUBinary() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void addDataFilesFromPath(java.lang.String arg0, java.util.List arg1) {
        // Байткод инструкций: 65
        // Вызовы методов: java.lang.String.length, java.lang.String.indexOf, java.lang.String.substring, java.lang.String.trim, java.lang.String.endsWith и другие...
        // Доступ к полям: java.io.File.pathSeparatorChar, java.io.File.separator, com.ibm.icu.impl.ICUBinary.icuDataFiles
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void addDataFilesFromFolder(java.io.File arg0, java.lang.StringBuilder arg1, java.util.List arg2) {
        // Байткод инструкций: 101
        // Строковые константы: ".txt", ".dat"
        // Вызовы методов: java.io.File.listFiles, java.lang.StringBuilder.length, java.lang.StringBuilder.append, java.io.File.getName, java.lang.String.endsWith и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static int compareKeys(java.lang.CharSequence arg0, java.nio.ByteBuffer arg1, int arg2) {
        // Байткод инструкций: 40
        // Вызовы методов: java.nio.ByteBuffer.get, java.lang.CharSequence.length, java.lang.CharSequence.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int compareKeys(java.lang.CharSequence arg0, byte[] arg1, int arg2) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.CharSequence.length, java.lang.CharSequence.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.nio.ByteBuffer getData(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.ICUBinary.getData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ByteBuffer getData(java.lang.ClassLoader arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.ICUBinary.getData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ByteBuffer getRequiredData(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.ICUBinary.getData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.nio.ByteBuffer getData(java.lang.ClassLoader arg0, java.lang.String arg1, java.lang.String arg2, boolean arg3) {
        // Байткод инструкций: 55
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b..."
        // Вызовы методов: com.ibm.icu.impl.ICUBinary.getDataFromFile, com.ibm.icu.impl.ClassLoaderUtil.getClassLoader, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.nio.ByteBuffer getDataFromFile(java.lang.String arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.ibm.icu.impl.ICUBinary$DataFile.getData
        // Доступ к полям: com.ibm.icu.impl.ICUBinary.icuDataFiles
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.nio.ByteBuffer mapFile(java.io.File arg0) {
        // Байткод инструкций: 48
        // Вызовы методов: java.io.FileInputStream.<init>, java.io.FileInputStream.getChannel, java.nio.channels.FileChannel.size, java.nio.channels.FileChannel.map, java.io.FileInputStream.close
        // Доступ к полям: java.nio.channels.FileChannel$MapMode.READ_ONLY, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void addBaseNamesInFileFolder(java.lang.String arg0, java.lang.String arg1, java.util.Set arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.ibm.icu.impl.ICUBinary$DataFile.addBaseNamesInFolder
        // Доступ к полям: com.ibm.icu.impl.ICUBinary.icuDataFiles
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.ibm.icu.util.VersionInfo readHeaderAndDataVersion(java.nio.ByteBuffer arg0, int arg1, com.ibm.icu.impl.ICUBinary$Authenticate arg2) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.ICUBinary.readHeader, com.ibm.icu.impl.ICUBinary.getVersionInfoFromCompactInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int readHeader(java.nio.ByteBuffer arg0, int arg1, com.ibm.icu.impl.ICUBinary$Authenticate arg2) throws java.io.IOException {
        // Байткод инструкций: 272
        // Строковые константы: "ICU data file error: Not an IC...", "ICU data file error: Header au...", "Internal Error: Header size er..." и еще 2
        // Вызовы методов: java.nio.ByteBuffer.position, java.lang.AssertionError.<init>, java.nio.ByteBuffer.get, java.io.IOException.<init>, java.nio.ByteBuffer.order и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUBinary.$assertionsDisabled, java.nio.ByteOrder.BIG_ENDIAN, java.nio.ByteOrder.LITTLE_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int writeHeader(int arg0, int arg1, int arg2, java.io.DataOutputStream arg3) throws java.io.IOException {
        // Байткод инструкций: 52
        // Вызовы методов: java.io.DataOutputStream.writeChar, java.io.DataOutputStream.writeByte, java.io.DataOutputStream.writeInt, java.io.DataOutputStream.writeLong, java.io.DataOutputStream.size и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUBinary.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void skipBytes(java.nio.ByteBuffer arg0, int arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.ByteBuffer.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static byte[] getBytes(java.nio.ByteBuffer arg0, int arg1, int arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: java.nio.ByteBuffer.get, com.ibm.icu.impl.ICUBinary.skipBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getString(java.nio.ByteBuffer arg0, int arg1, int arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: java.nio.ByteBuffer.asCharBuffer, java.lang.CharSequence.subSequence, java.lang.CharSequence.toString, com.ibm.icu.impl.ICUBinary.skipBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static char[] getChars(java.nio.ByteBuffer arg0, int arg1, int arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: java.nio.ByteBuffer.asCharBuffer, java.nio.CharBuffer.get, com.ibm.icu.impl.ICUBinary.skipBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static short[] getShorts(java.nio.ByteBuffer arg0, int arg1, int arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: java.nio.ByteBuffer.asShortBuffer, java.nio.ShortBuffer.get, com.ibm.icu.impl.ICUBinary.skipBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int[] getInts(java.nio.ByteBuffer arg0, int arg1, int arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: java.nio.ByteBuffer.asIntBuffer, java.nio.IntBuffer.get, com.ibm.icu.impl.ICUBinary.skipBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long[] getLongs(java.nio.ByteBuffer arg0, int arg1, int arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: java.nio.ByteBuffer.asLongBuffer, java.nio.LongBuffer.get, com.ibm.icu.impl.ICUBinary.skipBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ByteBuffer sliceWithOrder(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.ByteBuffer.slice, java.nio.ByteBuffer.order
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ByteBuffer getByteBufferFromInputStreamAndCloseStream(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 98
        // Вызовы методов: java.io.InputStream.available, java.io.InputStream.read, java.util.Arrays.copyOf, java.nio.ByteBuffer.wrap, java.io.InputStream.close и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.util.VersionInfo getVersionInfoFromCompactInt(int arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.ibm.icu.util.VersionInfo.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] getVersionByteArrayFromCompactInt(int arg0) {
        // Байткод инструкций: 29
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.nio.ByteBuffer access$100(java.io.File arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.ICUBinary.mapFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
