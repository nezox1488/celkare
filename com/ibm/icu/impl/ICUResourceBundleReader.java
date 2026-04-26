package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/ICUResourceBundleReader.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class ICUResourceBundleReader {

    // ========== ПОЛЯ ==========
    private static final int DATA_FORMAT = 1382380354;
    private static final com.ibm.icu.impl.ICUResourceBundleReader$IsAcceptable IS_ACCEPTABLE;
    private static final int URES_INDEX_LENGTH = 0;
    private static final int URES_INDEX_KEYS_TOP = 1;
    private static final int URES_INDEX_BUNDLE_TOP = 3;
    private static final int URES_INDEX_MAX_TABLE_LENGTH = 4;
    private static final int URES_INDEX_ATTRIBUTES = 5;
    private static final int URES_INDEX_16BIT_TOP = 6;
    private static final int URES_INDEX_POOL_CHECKSUM = 7;
    private static final int URES_ATT_NO_FALLBACK = 1;
    private static final int URES_ATT_IS_POOL_BUNDLE = 2;
    private static final int URES_ATT_USES_POOL_BUNDLE = 4;
    private static final java.nio.CharBuffer EMPTY_16_BIT_UNITS;
    static final int LARGE_SIZE = 24;
    private static final boolean DEBUG = 0;
    private int dataVersion;
    private java.nio.ByteBuffer bytes;
    private byte[] keyBytes;
    private java.nio.CharBuffer b16BitUnits;
    private com.ibm.icu.impl.ICUResourceBundleReader poolBundleReader;
    private int rootRes;
    private int localKeyLimit;
    private int poolStringIndexLimit;
    private int poolStringIndex16Limit;
    private boolean noFallback;
    private boolean isPoolBundle;
    private boolean usesPoolBundle;
    private int poolCheckSum;
    private com.ibm.icu.impl.ICUResourceBundleReader$ResourceCache resourceCache;
    private static com.ibm.icu.impl.ICUResourceBundleReader$ReaderCache CACHE;
    private static final com.ibm.icu.impl.ICUResourceBundleReader NULL_READER;
    private static final byte[] emptyBytes;
    private static final java.nio.ByteBuffer emptyByteBuffer;
    private static final char[] emptyChars;
    private static final int[] emptyInts;
    private static final java.lang.String emptyString = "";
    private static final com.ibm.icu.impl.ICUResourceBundleReader$Array EMPTY_ARRAY;
    private static final com.ibm.icu.impl.ICUResourceBundleReader$Table EMPTY_TABLE;
    private static int[] PUBLIC_TYPES;
    private static final java.lang.String ICU_RESOURCE_SUFFIX = ".res";
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    private ICUResourceBundleReader() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private ICUResourceBundleReader(java.nio.ByteBuffer arg0, java.lang.String arg1, java.lang.String arg2, java.lang.ClassLoader arg3) throws java.io.IOException {
        // Байткод инструкций: 41
        // Строковые константы: "pool", "pool.res is not a pool bundle", "pool.res has a different check..."
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.impl.ICUResourceBundleReader.init, com.ibm.icu.impl.ICUResourceBundleReader.getReader, java.lang.IllegalStateException.<init>
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundleReader.usesPoolBundle, com.ibm.icu.impl.ICUResourceBundleReader.poolBundleReader, com.ibm.icu.impl.ICUResourceBundleReader.isPoolBundle, com.ibm.icu.impl.ICUResourceBundleReader.poolCheckSum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.ibm.icu.impl.ICUResourceBundleReader getReader(java.lang.String arg0, java.lang.String arg1, java.lang.ClassLoader arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundleReader$ReaderCacheKey.<init>, com.ibm.icu.impl.ICUResourceBundleReader$ReaderCache.getInstance
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundleReader.CACHE, com.ibm.icu.impl.ICUResourceBundleReader.NULL_READER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void init(java.nio.ByteBuffer arg0) throws java.io.IOException {
        // Байткод инструкций: 264
        // Строковые константы: "not enough indexes", "not enough bytes"
        // Числовые константы: 1382380354, 61440
        // Вызовы методов: com.ibm.icu.impl.ICUBinary.readHeader, java.nio.ByteBuffer.get, com.ibm.icu.impl.ICUBinary.sliceWithOrder, java.nio.ByteBuffer.remaining, java.nio.ByteBuffer.getInt и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundleReader.IS_ACCEPTABLE, com.ibm.icu.impl.ICUResourceBundleReader.dataVersion, com.ibm.icu.impl.ICUResourceBundleReader.bytes, com.ibm.icu.impl.ICUResourceBundleReader.rootRes, com.ibm.icu.impl.ICUResourceBundleReader.poolStringIndexLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int getIndexesInt(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.ByteBuffer.getInt
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundleReader.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    com.ibm.icu.util.VersionInfo getVersion() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.ICUBinary.getVersionInfoFromCompactInt
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundleReader.dataVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int getRootResource() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundleReader.rootRes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    boolean getNoFallback() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundleReader.noFallback
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean getUsesPoolBundle() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundleReader.usesPoolBundle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static int RES_GET_TYPE(int arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int RES_GET_OFFSET(int arg0) {
        // Байткод инструкций: 4
        // Числовые константы: 268435455
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getResourceByteOffset(int arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int RES_GET_INT(int arg0) {
        // Байткод инструкций: 6
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int RES_GET_UINT(int arg0) {
        // Байткод инструкций: 4
        // Числовые константы: 268435455
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static boolean URES_IS_ARRAY(int arg0) {
        // Байткод инструкций: 13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean URES_IS_TABLE(int arg0) {
        // Байткод инструкций: 16
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private char[] getChars(int arg0, int arg1) {
        // Байткод инструкций: 42
        // Вызовы методов: java.nio.ByteBuffer.getChar, java.nio.ByteBuffer.asCharBuffer, java.nio.CharBuffer.position, java.nio.CharBuffer.get
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundleReader.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int getInt(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.nio.ByteBuffer.getInt
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundleReader.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int[] getInts(int arg0, int arg1) {
        // Байткод инструкций: 42
        // Вызовы методов: java.nio.ByteBuffer.getInt, java.nio.ByteBuffer.asIntBuffer, java.nio.IntBuffer.position, java.nio.IntBuffer.get
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundleReader.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private char[] getTable16KeyOffsets(int arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: java.nio.CharBuffer.charAt, java.nio.CharBuffer.duplicate, java.nio.CharBuffer.position, java.nio.CharBuffer.get и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundleReader.b16BitUnits, com.ibm.icu.impl.ICUResourceBundleReader.emptyChars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private char[] getTableKeyOffsets(int arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.nio.ByteBuffer.getChar, com.ibm.icu.impl.ICUResourceBundleReader.getChars
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundleReader.bytes, com.ibm.icu.impl.ICUResourceBundleReader.emptyChars
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int[] getTable32KeyOffsets(int arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundleReader.getInt, com.ibm.icu.impl.ICUResourceBundleReader.getInts
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundleReader.emptyInts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String makeKeyStringFromBytes(byte[] arg0, int arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String getKey16String(int arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundleReader.makeKeyStringFromBytes
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundleReader.localKeyLimit, com.ibm.icu.impl.ICUResourceBundleReader.keyBytes, com.ibm.icu.impl.ICUResourceBundleReader.poolBundleReader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String getKey32String(int arg0) {
        // Байткод инструкций: 16
        // Числовые константы: 2147483647
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundleReader.makeKeyStringFromBytes
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundleReader.keyBytes, com.ibm.icu.impl.ICUResourceBundleReader.poolBundleReader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void setKeyFromKey16(int arg0, com.ibm.icu.impl.UResource$Key arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: com.ibm.icu.impl.UResource$Key.setBytes
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundleReader.localKeyLimit, com.ibm.icu.impl.ICUResourceBundleReader.keyBytes, com.ibm.icu.impl.ICUResourceBundleReader.poolBundleReader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setKeyFromKey32(int arg0, com.ibm.icu.impl.UResource$Key arg1) {
        // Байткод инструкций: 21
        // Числовые константы: 2147483647
        // Вызовы методов: com.ibm.icu.impl.UResource$Key.setBytes
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundleReader.keyBytes, com.ibm.icu.impl.ICUResourceBundleReader.poolBundleReader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int compareKeys(java.lang.CharSequence arg0, char arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: com.ibm.icu.impl.ICUBinary.compareKeys
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundleReader.localKeyLimit, com.ibm.icu.impl.ICUResourceBundleReader.keyBytes, com.ibm.icu.impl.ICUResourceBundleReader.poolBundleReader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int compareKeys32(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 18
        // Числовые константы: 2147483647
        // Вызовы методов: com.ibm.icu.impl.ICUBinary.compareKeys
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundleReader.keyBytes, com.ibm.icu.impl.ICUResourceBundleReader.poolBundleReader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    java.lang.String getStringV2(int arg0) {
        // Байткод инструкций: 146
        // Строковые константы: ""
        // Числовые константы: 56320, 57327, 57343, 57327
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundleReader.RES_GET_TYPE, java.lang.AssertionError.<init>, com.ibm.icu.impl.ICUResourceBundleReader.RES_GET_OFFSET, com.ibm.icu.impl.ICUResourceBundleReader$ResourceCache.get, java.nio.CharBuffer.charAt и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundleReader.$assertionsDisabled, com.ibm.icu.impl.ICUResourceBundleReader.resourceCache, com.ibm.icu.impl.ICUResourceBundleReader.b16BitUnits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String makeStringFromBytes(int arg0, int arg1) {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.StringBuilder.<init>, java.nio.ByteBuffer.getChar, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.nio.ByteBuffer.asCharBuffer
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundleReader.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.String getString(int arg0) {
        // Байткод инструкций: 76
        // Строковые константы: ""
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundleReader.RES_GET_OFFSET, com.ibm.icu.impl.ICUResourceBundleReader.RES_GET_TYPE, com.ibm.icu.impl.ICUResourceBundleReader.getStringV2, com.ibm.icu.impl.ICUResourceBundleReader$ResourceCache.get, com.ibm.icu.impl.ICUResourceBundleReader.getResourceByteOffset и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundleReader.poolStringIndexLimit, com.ibm.icu.impl.ICUResourceBundleReader.poolBundleReader, com.ibm.icu.impl.ICUResourceBundleReader.resourceCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean isNoInheritanceMarker(int arg0) {
        // Байткод инструкций: 74
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundleReader.RES_GET_OFFSET, com.ibm.icu.impl.ICUResourceBundleReader.getResourceByteOffset, com.ibm.icu.impl.ICUResourceBundleReader.getInt, java.nio.ByteBuffer.getChar, com.ibm.icu.impl.ICUResourceBundleReader.RES_GET_TYPE и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundleReader.bytes, com.ibm.icu.impl.ICUResourceBundleReader.poolStringIndexLimit, com.ibm.icu.impl.ICUResourceBundleReader.poolBundleReader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isStringV2NoInheritanceMarker(int arg0) {
        // Байткод инструкций: 74
        // Числовые константы: 56323
        // Вызовы методов: java.nio.CharBuffer.charAt и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundleReader.b16BitUnits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    java.lang.String getAlias(int arg0) {
        // Байткод инструкций: 51
        // Строковые константы: ""
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundleReader.RES_GET_OFFSET, com.ibm.icu.impl.ICUResourceBundleReader.RES_GET_TYPE, com.ibm.icu.impl.ICUResourceBundleReader$ResourceCache.get, com.ibm.icu.impl.ICUResourceBundleReader.getResourceByteOffset, com.ibm.icu.impl.ICUResourceBundleReader.getInt и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundleReader.resourceCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    byte[] getBinary(int arg0, byte[] arg1) {
        // Байткод инструкций: 77
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundleReader.RES_GET_OFFSET, com.ibm.icu.impl.ICUResourceBundleReader.RES_GET_TYPE, com.ibm.icu.impl.ICUResourceBundleReader.getResourceByteOffset, com.ibm.icu.impl.ICUResourceBundleReader.getInt, java.nio.ByteBuffer.get и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundleReader.emptyBytes, com.ibm.icu.impl.ICUResourceBundleReader.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.nio.ByteBuffer getBinary(int arg0) {
        // Байткод инструкций: 55
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundleReader.RES_GET_OFFSET, com.ibm.icu.impl.ICUResourceBundleReader.RES_GET_TYPE, java.nio.ByteBuffer.duplicate, com.ibm.icu.impl.ICUResourceBundleReader.getResourceByteOffset, com.ibm.icu.impl.ICUResourceBundleReader.getInt и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundleReader.emptyByteBuffer, com.ibm.icu.impl.ICUResourceBundleReader.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int[] getIntVector(int arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundleReader.RES_GET_OFFSET, com.ibm.icu.impl.ICUResourceBundleReader.RES_GET_TYPE, com.ibm.icu.impl.ICUResourceBundleReader.getResourceByteOffset, com.ibm.icu.impl.ICUResourceBundleReader.getInt, com.ibm.icu.impl.ICUResourceBundleReader.getInts
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundleReader.emptyInts
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.ibm.icu.impl.ICUResourceBundleReader$Array getArray(int arg0) {
        // Байткод инструкций: 53
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundleReader.RES_GET_TYPE, com.ibm.icu.impl.ICUResourceBundleReader.URES_IS_ARRAY, com.ibm.icu.impl.ICUResourceBundleReader.RES_GET_OFFSET, com.ibm.icu.impl.ICUResourceBundleReader$ResourceCache.get, com.ibm.icu.impl.ICUResourceBundleReader$Array32.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundleReader.EMPTY_ARRAY, com.ibm.icu.impl.ICUResourceBundleReader.resourceCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.ibm.icu.impl.ICUResourceBundleReader$Table getTable(int arg0) {
        // Байткод инструкций: 80
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundleReader.RES_GET_TYPE, com.ibm.icu.impl.ICUResourceBundleReader.URES_IS_TABLE, com.ibm.icu.impl.ICUResourceBundleReader.RES_GET_OFFSET, com.ibm.icu.impl.ICUResourceBundleReader$ResourceCache.get, com.ibm.icu.impl.ICUResourceBundleReader$Table1632.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundleReader.EMPTY_TABLE, com.ibm.icu.impl.ICUResourceBundleReader.resourceCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getFullName(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 95
        // Строковые константы: ".res", "/", ".res" и еще 4
        // Вызовы методов: java.lang.String.length, com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.ULocale.toString, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.impl.ICUResourceBundleReader access$200() {
        // Байткод инструкций: 2
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundleReader.NULL_READER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    ICUResourceBundleReader(java.nio.ByteBuffer arg0, java.lang.String arg1, java.lang.String arg2, java.lang.ClassLoader arg3, com.ibm.icu.impl.ICUResourceBundleReader$1 arg4) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundleReader.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static int[] access$400() {
        // Байткод инструкций: 2
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundleReader.PUBLIC_TYPES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$500(com.ibm.icu.impl.ICUResourceBundleReader arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundleReader.isNoInheritanceMarker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.nio.CharBuffer access$600(com.ibm.icu.impl.ICUResourceBundleReader arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundleReader.b16BitUnits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$700(com.ibm.icu.impl.ICUResourceBundleReader arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundleReader.poolStringIndex16Limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$800(com.ibm.icu.impl.ICUResourceBundleReader arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.ICUResourceBundleReader.poolStringIndexLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$900(com.ibm.icu.impl.ICUResourceBundleReader arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundleReader.getInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$1000(com.ibm.icu.impl.ICUResourceBundleReader arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundleReader.getResourceByteOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static java.lang.String access$1100(com.ibm.icu.impl.ICUResourceBundleReader arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundleReader.getKey16String
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String access$1200(com.ibm.icu.impl.ICUResourceBundleReader arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundleReader.getKey32String
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$1300(com.ibm.icu.impl.ICUResourceBundleReader arg0, java.lang.CharSequence arg1, char arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundleReader.compareKeys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$1400(com.ibm.icu.impl.ICUResourceBundleReader arg0, java.lang.CharSequence arg1, int arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundleReader.compareKeys32
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static void access$1500(com.ibm.icu.impl.ICUResourceBundleReader arg0, int arg1, com.ibm.icu.impl.UResource$Key arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundleReader.setKeyFromKey16
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$1600(com.ibm.icu.impl.ICUResourceBundleReader arg0, int arg1, com.ibm.icu.impl.UResource$Key arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundleReader.setKeyFromKey32
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static char[] access$1700(com.ibm.icu.impl.ICUResourceBundleReader arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundleReader.getTableKeyOffsets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static char[] access$1800(com.ibm.icu.impl.ICUResourceBundleReader arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundleReader.getTable16KeyOffsets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int[] access$1900(com.ibm.icu.impl.ICUResourceBundleReader arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundleReader.getTable32KeyOffsets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$2200(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.ICUResourceBundleReader.RES_GET_OFFSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
