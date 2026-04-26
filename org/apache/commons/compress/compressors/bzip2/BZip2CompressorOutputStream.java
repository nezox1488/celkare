package org.apache.commons.compress.compressors.bzip2;

// Декомпилировано с демаппингом из: org/apache/commons/compress/compressors/bzip2/BZip2CompressorOutputStream.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class BZip2CompressorOutputStream extends org.apache.commons.compress.compressors.CompressorOutputStream implements org.apache.commons.compress.compressors.bzip2.BZip2Constants {

    // ========== ПОЛЯ ==========
    public static final int MIN_BLOCKSIZE = 1;
    public static final int MAX_BLOCKSIZE = 9;
    private static final int GREATER_ICOST = 15;
    private static final int LESSER_ICOST = 0;
    private int last;
    private final int blockSize100k;
    private int bsBuff;
    private int bsLive;
    private final org.apache.commons.compress.compressors.bzip2.CRC crc;
    private int nInUse;
    private int nMTF;
    private int currentChar;
    private int runLength;
    private int blockCRC;
    private int combinedCRC;
    private final int allowableBlockSize;
    private org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data data;
    private org.apache.commons.compress.compressors.bzip2.BlockSort blockSorter;
    private java.io.OutputStream out;

    // ========== МЕТОДЫ ==========

    private static void hbMakeCodeLengths(byte[] arg0, int[] arg1, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data arg2, int arg3, int arg4) {
        // Байткод инструкций: 426
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data.heap, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data.weight, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int chooseBlockSize(long arg0) {
        // Байткод инструкций: 17
        // Числовые константы: 132000, 9
        // Вызовы методов: java.lang.Math.min
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public BZip2CompressorOutputStream(java.io.OutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BZip2CompressorOutputStream(java.io.OutputStream arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 66
        // Строковые константы: "blockSize(", ") < 1", "blockSize(" и еще 1
        // Числовые константы: 100000
        // Вызовы методов: org.apache.commons.compress.compressors.CompressorOutputStream.<init>, org.apache.commons.compress.compressors.bzip2.CRC.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.crc, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.currentChar, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.runLength, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.blockSize100k, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(int arg0) throws java.io.IOException {
        // Байткод инструкций: 15
        // Строковые константы: "closed"
        // Вызовы методов: org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.write0, java.io.IOException.<init>
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeRun() throws java.io.IOException {
        // Байткод инструкций: 151
        // Вызовы методов: org.apache.commons.compress.compressors.bzip2.CRC.updateCRC, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.endBlock, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.initBlock, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.writeRun и другие...
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.last, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.allowableBlockSize, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.currentChar, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.data, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data.inUse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void finalize() throws java.lang.Throwable {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.finish, java.lang.Object.finalize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void finish() throws java.io.IOException {
        // Байткод инструкций: 44
        // Вызовы методов: org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.writeRun, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.endBlock, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.endCompression
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.out, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.runLength, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.currentChar, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.data, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.blockSorter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.finish, java.io.OutputStream.close
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void flush() throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: java.io.OutputStream.flush
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void init() throws java.io.IOException {
        // Байткод инструкций: 35
        // Вызовы методов: org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.bsPutUByte, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data.<init>, org.apache.commons.compress.compressors.bzip2.BlockSort.<init>, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.initBlock
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.blockSize100k, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.data, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.blockSorter, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.combinedCRC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void initBlock() {
        // Байткод инструкций: 23
        // Вызовы методов: org.apache.commons.compress.compressors.bzip2.CRC.initialiseCRC
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.crc, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.last, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.data, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data.inUse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void endBlock() throws java.io.IOException {
        // Байткод инструкций: 60
        // Вызовы методов: org.apache.commons.compress.compressors.bzip2.CRC.getFinalCRC, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.blockSort, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.bsPutUByte, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.bsPutInt, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.bsW и другие...
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.crc, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.blockCRC, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.combinedCRC, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void endCompression() throws java.io.IOException {
        // Байткод инструкций: 25
        // Вызовы методов: org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.bsPutUByte, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.bsPutInt, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.bsFinishedWithStream
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.combinedCRC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int getBlockSize() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.blockSize100k
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void write(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 90
        // Строковые константы: "offs(", ") < 0.", "len(" и еще 6
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>, java.io.IOException.<init> и другие...
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void write0(int arg0) throws java.io.IOException {
        // Байткод инструкций: 54
        // Вызовы методов: org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.writeRun и другие...
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.currentChar, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.runLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void hbAssignCodes(int[] arg0, byte[] arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 38
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void bsFinishedWithStream() throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: java.io.OutputStream.write
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.bsLive, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.bsBuff, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void bsW(int arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 42
        // Вызовы методов: java.io.OutputStream.write
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.out, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.bsLive, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.bsBuff
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void bsPutUByte(int arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.bsW
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void bsPutInt(int arg0) throws java.io.IOException {
        // Байткод инструкций: 31
        // Вызовы методов: org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.bsW
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void sendMTFValues() throws java.io.IOException {
        // Байткод инструкций: 94
        // Вызовы методов: org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.sendMTFValues0, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.sendMTFValues1, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.sendMTFValues2, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.sendMTFValues3, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.sendMTFValues4 и другие...
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.data, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data.sendMTFValues_len, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.nInUse, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.nMTF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void sendMTFValues0(int arg0, int arg1) {
        // Байткод инструкций: 113
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.data, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data.sendMTFValues_len, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data.mtfFreq, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.nMTF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int sendMTFValues1(int arg0, int arg1) {
        // Байткод инструкций: 348
        // Числовые константы: 999999999
        // Вызовы методов: java.lang.Math.min, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.hbMakeCodeLengths и другие...
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.data, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data.sendMTFValues_rfreq, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data.sendMTFValues_fave, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data.sendMTFValues_cost, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data.sfmap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void sendMTFValues2(int arg0, int arg1) {
        // Байткод инструкций: 67
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.data, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data.sendMTFValues2_pos, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data.selector, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data.selectorMtf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void sendMTFValues3(int arg0, int arg1) {
        // Байткод инструкций: 62
        // Вызовы методов: org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.hbAssignCodes и другие...
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.data, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data.sendMTFValues_code, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data.sendMTFValues_len
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void sendMTFValues4() throws java.io.IOException {
        // Байткод инструкций: 139
        // Вызовы методов: org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.bsW, java.io.OutputStream.write и другие...
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.data, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data.inUse, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data.sentMTFValues4_inUse16, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.out, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.bsLive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void sendMTFValues5(int arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 95
        // Вызовы методов: org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.bsW, java.io.OutputStream.write и другие...
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.out, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.data, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data.selectorMtf, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.bsLive, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.bsBuff
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void sendMTFValues6(int arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 164
        // Вызовы методов: java.io.OutputStream.write и другие...
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.data, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data.sendMTFValues_len, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.out, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.bsLive, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.bsBuff
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void sendMTFValues7() throws java.io.IOException {
        // Байткод инструкций: 122
        // Вызовы методов: java.lang.Math.min, java.io.OutputStream.write и другие...
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.data, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data.sendMTFValues_len, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data.sendMTFValues_code, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.out, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data.selector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void moveToFrontCodeAndSend() throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.bsW, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.generateMTFValues, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.sendMTFValues
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.data, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data.origPtr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void blockSort() {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.compress.compressors.bzip2.BlockSort.blockSort
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.blockSorter, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.data, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void generateMTFValues() {
        // Байткод инструкций: 267
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.last, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream.data, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data.inUse, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data.block, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data.fmap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
