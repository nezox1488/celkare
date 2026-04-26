package org.apache.commons.compress.compressors.bzip2;

// Декомпилировано с демаппингом из: org/apache/commons/compress/compressors/bzip2/BZip2CompressorOutputStream$Data.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

final class BZip2CompressorOutputStream$Data {

    // ========== ПОЛЯ ==========
    final boolean[] inUse;
    final byte[] unseqToSeq;
    final int[] mtfFreq;
    final byte[] selector;
    final byte[] selectorMtf;
    final byte[] generateMTFValues_yy;
    final byte[][] sendMTFValues_len;
    final int[][] sendMTFValues_rfreq;
    final int[] sendMTFValues_fave;
    final short[] sendMTFValues_cost;
    final int[][] sendMTFValues_code;
    final byte[] sendMTFValues2_pos;
    final boolean[] sentMTFValues4_inUse16;
    final int[] heap;
    final int[] weight;
    final int[] parent;
    final byte[] block;
    final int[] fmap;
    final char[] sfmap;
    int origPtr;

    // ========== МЕТОДЫ ==========

    BZip2CompressorOutputStream$Data(int arg0) {
        // Байткод инструкций: 92
        // Числовые константы: 100000
        // Вызовы методов: java.lang.Object.<init> и другие...
        // Доступ к полям: org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data.inUse, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data.unseqToSeq, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data.mtfFreq, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data.selector, org.apache.commons.compress.compressors.bzip2.BZip2CompressorOutputStream$Data.selectorMtf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
