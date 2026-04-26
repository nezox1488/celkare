package org.apache.commons.compress.compressors.bzip2;

// Декомпилировано с демаппингом из: org/apache/commons/compress/compressors/bzip2/BZip2CompressorInputStream.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class BZip2CompressorInputStream extends org.apache.commons.compress.compressors.CompressorInputStream implements org.apache.commons.compress.compressors.bzip2.BZip2Constants {

    // ========== ПОЛЯ ==========
    private int last;
    private int origPtr;
    private int blockSize100k;
    private boolean blockRandomised;
    private int bsBuff;
    private int bsLive;
    private final org.apache.commons.compress.compressors.bzip2.CRC crc;
    private int nInUse;
    private java.io.InputStream field42;
    private final boolean decompressConcatenated;
    private static final int EOF = 0;
    private static final int START_BLOCK_STATE = 1;
    private static final int RAND_PART_A_STATE = 2;
    private static final int RAND_PART_B_STATE = 3;
    private static final int RAND_PART_C_STATE = 4;
    private static final int NO_RAND_PART_A_STATE = 5;
    private static final int NO_RAND_PART_B_STATE = 6;
    private static final int NO_RAND_PART_C_STATE = 7;
    private int currentState;
    private int storedBlockCRC;
    private int storedCombinedCRC;
    private int computedBlockCRC;
    private int computedCombinedCRC;
    private int su_count;
    private int su_ch2;
    private int su_chPrev;
    private int su_i2;
    private int su_j2;
    private int su_rNToGo;
    private int su_rTPos;
    private int su_tPos;
    private char su_z;
    private org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream$Data data;

    // ========== МЕТОДЫ ==========

    public BZip2CompressorInputStream(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BZip2CompressorInputStream(java.io.InputStream arg0, boolean arg1) throws java.io.IOException {
        // Байткод инструкций: 23
        // Вызовы методов: org.apache.commons.compress.compressors.CompressorInputStream.<init>, org.apache.commons.compress.compressors.bzip2.CRC.<init>, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.init, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.crc, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.currentState, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.in, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.decompressConcatenated
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 23
        // Строковые константы: "stream closed"
        // Вызовы методов: org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.read0, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.count, java.io.IOException.<init>
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 112
        // Строковые константы: "offs(", ") < 0.", "len(" и еще 6
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, java.io.IOException.<init> и другие...
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void makeMaps() {
        // Байткод инструкций: 34
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.data, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream$Data.inUse, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream$Data.seqToUnseq, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.nInUse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int read0() throws java.io.IOException {
        // Байткод инструкций: 41
        // Вызовы методов: org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupBlock, java.lang.IllegalStateException.<init>, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupRandPartB, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupRandPartC, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartB
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.currentState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private boolean init(boolean arg0) throws java.io.IOException {
        // Байткод инструкций: 82
        // Строковые константы: "No InputStream", "Stream is not in the BZip2 for...", "Garbage after a valid BZip2 st..." и еще 1
        // Вызовы методов: java.io.IOException.<init>, java.io.InputStream.read и другие...
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.in, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.blockSize100k, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.bsLive, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.computedCombinedCRC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void initBlock() throws java.io.IOException {
        // Байткод инструкций: 108
        // Строковые константы: "bad block header"
        // Вызовы методов: org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.bsGetUByte, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.complete, java.io.IOException.<init>, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.bsGetInt, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.bsR и другие...
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.currentState, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.storedBlockCRC, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.blockRandomised, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.data, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.blockSize100k
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void endBlock() throws java.io.IOException {
        // Байткод инструкций: 53
        // Строковые константы: "BZip2 CRC error"
        // Вызовы методов: org.apache.commons.compress.compressors.bzip2.CRC.getFinalCRC, java.io.IOException.<init> и другие...
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.crc, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.computedBlockCRC, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.storedBlockCRC, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.storedCombinedCRC, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.computedCombinedCRC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean complete() throws java.io.IOException {
        // Байткод инструкций: 35
        // Строковые константы: "BZip2 CRC error"
        // Вызовы методов: org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.bsGetInt, java.io.IOException.<init>, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.init
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.storedCombinedCRC, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.currentState, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.data, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.computedCombinedCRC, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.decompressConcatenated
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 32
        // Вызовы методов: java.io.InputStream.close
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.in, java.lang.System.in, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int bsR(int arg0) throws java.io.IOException {
        // Байткод инструкций: 55
        // Строковые константы: "unexpected end of stream"
        // Вызовы методов: java.io.InputStream.read, java.io.IOException.<init> и другие...
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.bsLive, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.bsBuff, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private boolean bsGetBit() throws java.io.IOException {
        // Байткод инструкций: 51
        // Строковые константы: "unexpected end of stream"
        // Вызовы методов: java.io.InputStream.read, java.io.IOException.<init> и другие...
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.bsLive, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.bsBuff, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private char bsGetUByte() throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.bsR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    private int bsGetInt() throws java.io.IOException {
        // Байткод инструкций: 22
        // Вызовы методов: org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.bsR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void hbCreateDecodeTables(int[] arg0, int[] arg1, int[] arg2, char[] arg3, int arg4, int arg5, int arg6) {
        // Байткод инструкций: 157
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void recvDecodingTables() throws java.io.IOException {
        // Байткод инструкций: 234
        // Вызовы методов: org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.bsGetBit, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.makeMaps, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.bsR, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.createHuffmanDecodingTables и другие...
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.data, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream$Data.inUse, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream$Data.recvDecodingTables_pos, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream$Data.selector, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream$Data.selectorMtf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void createHuffmanDecodingTables(int arg0, int arg1) {
        // Байткод инструкций: 80
        // Вызовы методов: org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.hbCreateDecodeTables и другие...
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.data, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream$Data.temp_charArray2d, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream$Data.minLens, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream$Data.limit, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream$Data.base
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void getAndMoveToFrontDecode() throws java.io.IOException {
        // Байткод инструкций: 512
        // Строковые константы: "unexpected end of stream", "unexpected end of stream", "block overrun" и еще 3
        // Числовые константы: 100000
        // Вызовы методов: org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.bsR, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.recvDecodingTables, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.getAndMoveToFrontDecode0, java.io.InputStream.read, java.io.IOException.<init> и другие...
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.origPtr, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.in, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.data, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream$Data.ll8, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream$Data.unzftab
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int getAndMoveToFrontDecode0(int arg0) throws java.io.IOException {
        // Байткод инструкций: 97
        // Строковые константы: "unexpected end of stream"
        // Вызовы методов: org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.bsR, java.io.InputStream.read, java.io.IOException.<init> и другие...
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.in, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.data, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream$Data.selector, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream$Data.limit, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream$Data.minLens
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int setupBlock() throws java.io.IOException {
        // Байткод инструкций: 134
        // Строковые константы: "stream corrupted"
        // Вызовы методов: org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream$Data.initTT, java.lang.System.arraycopy, java.io.IOException.<init>, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupRandPartA, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA и другие...
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.currentState, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.data, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream$Data.cftab, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.last, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream$Data.ll8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int setupRandPartA() throws java.io.IOException {
        // Байткод инструкций: 95
        // Вызовы методов: org.apache.commons.compress.compressors.bzip2.Rand.rNums, org.apache.commons.compress.compressors.bzip2.CRC.updateCRC, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.endBlock, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupBlock и другие...
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.su_i2, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.last, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.su_ch2, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.su_chPrev, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int setupNoRandPartA() throws java.io.IOException {
        // Байткод инструкций: 55
        // Вызовы методов: org.apache.commons.compress.compressors.bzip2.CRC.updateCRC, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.endBlock, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.initBlock, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupBlock и другие...
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.su_i2, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.last, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.su_ch2, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.su_chPrev, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int setupRandPartB() throws java.io.IOException {
        // Байткод инструкций: 102
        // Вызовы методов: org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupRandPartA, org.apache.commons.compress.compressors.bzip2.Rand.rNums, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupRandPartC и другие...
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.su_ch2, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.su_chPrev, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.currentState, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.su_count, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int setupRandPartC() throws java.io.IOException {
        // Байткод инструкций: 35
        // Вызовы методов: org.apache.commons.compress.compressors.bzip2.CRC.updateCRC, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupRandPartA
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.su_j2, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.su_z, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.crc, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.su_ch2, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.currentState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int setupNoRandPartB() throws java.io.IOException {
        // Байткод инструкций: 50
        // Вызовы методов: org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartC
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.su_ch2, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.su_chPrev, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.su_count, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.data, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream$Data.ll8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int setupNoRandPartC() throws java.io.IOException {
        // Байткод инструкций: 36
        // Вызовы методов: org.apache.commons.compress.compressors.bzip2.CRC.updateCRC, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.setupNoRandPartA
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.su_j2, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.su_z, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.su_ch2, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.crc, org.apache.commons.compress.compressors.bzip2.BZip2CompressorInputStream.currentState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean matches(byte[] arg0, int arg1) {
        // Байткод инструкций: 32
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
