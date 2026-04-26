package org.apache.commons.compress.archivers.zip;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/zip/ExplodingInputStream.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class ExplodingInputStream extends java.io.InputStream {

    // ========== ПОЛЯ ==========
    private final java.io.InputStream field42;
    private org.apache.commons.compress.archivers.zip.BitStream bits;
    private final int dictionarySize;
    private final int numberOfTrees;
    private final int minimumMatchLength;
    private org.apache.commons.compress.archivers.zip.BinaryTree literalTree;
    private org.apache.commons.compress.archivers.zip.BinaryTree lengthTree;
    private org.apache.commons.compress.archivers.zip.BinaryTree distanceTree;
    private final org.apache.commons.compress.archivers.zip.CircularBuffer buffer;

    // ========== МЕТОДЫ ==========

    public ExplodingInputStream(int arg0, int arg1, java.io.InputStream arg2) {
        // Байткод инструкций: 45
        // Строковые константы: "The dictionary size must be 40...", "The number of trees must be 2 ..."
        // Числовые константы: 32768
        // Вызовы методов: java.io.InputStream.<init>, org.apache.commons.compress.archivers.zip.CircularBuffer.<init>, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ExplodingInputStream.buffer, org.apache.commons.compress.archivers.zip.ExplodingInputStream.dictionarySize, org.apache.commons.compress.archivers.zip.ExplodingInputStream.numberOfTrees, org.apache.commons.compress.archivers.zip.ExplodingInputStream.minimumMatchLength, org.apache.commons.compress.archivers.zip.ExplodingInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void init() throws java.io.IOException {
        // Байткод инструкций: 35
        // Вызовы методов: org.apache.commons.compress.archivers.zip.BinaryTree.decode, org.apache.commons.compress.archivers.zip.BitStream.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ExplodingInputStream.bits, org.apache.commons.compress.archivers.zip.ExplodingInputStream.numberOfTrees, org.apache.commons.compress.archivers.zip.ExplodingInputStream.in, org.apache.commons.compress.archivers.zip.ExplodingInputStream.literalTree, org.apache.commons.compress.archivers.zip.ExplodingInputStream.lengthTree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.compress.archivers.zip.CircularBuffer.available, org.apache.commons.compress.archivers.zip.ExplodingInputStream.fillBuffer, org.apache.commons.compress.archivers.zip.CircularBuffer.get
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ExplodingInputStream.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void fillBuffer() throws java.io.IOException {
        // Байткод инструкций: 104
        // Вызовы методов: org.apache.commons.compress.archivers.zip.ExplodingInputStream.init, org.apache.commons.compress.archivers.zip.BitStream.nextBit, org.apache.commons.compress.archivers.zip.BinaryTree.read, org.apache.commons.compress.archivers.zip.BitStream.nextBits, org.apache.commons.compress.archivers.zip.CircularBuffer.put и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.ExplodingInputStream.bits, org.apache.commons.compress.archivers.zip.ExplodingInputStream.literalTree, org.apache.commons.compress.archivers.zip.ExplodingInputStream.buffer, org.apache.commons.compress.archivers.zip.ExplodingInputStream.dictionarySize, org.apache.commons.compress.archivers.zip.ExplodingInputStream.distanceTree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
