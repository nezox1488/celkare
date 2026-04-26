package org.apache.commons.compress.archivers.zip;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/zip/BinaryTree.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class BinaryTree {

    // ========== ПОЛЯ ==========
    private static final int UNDEFINED = -1;
    private static final int NODE = -2;
    private final int[] tree;

    // ========== МЕТОДЫ ==========

    public BinaryTree(int arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Object.<init>, java.util.Arrays.fill
        // Доступ к полям: org.apache.commons.compress.archivers.zip.BinaryTree.tree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addLeaf(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 64
        // Строковые константы: "Tree value at index ", " has already been assigned (", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, org.apache.commons.compress.archivers.zip.BinaryTree.addLeaf и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.BinaryTree.tree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int read(org.apache.commons.compress.archivers.zip.BitStream arg0) throws java.io.IOException {
        // Байткод инструкций: 58
        // Строковые константы: "The child ", " of node at index ", " is not defined"
        // Вызовы методов: org.apache.commons.compress.archivers.zip.BitStream.nextBit, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.io.IOException.<init> и другие...
        // Доступ к полям: org.apache.commons.compress.archivers.zip.BinaryTree.tree
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static org.apache.commons.compress.archivers.zip.BinaryTree decode(java.io.InputStream arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 218
        // Строковые константы: "Cannot read the size of the en..."
        // Вызовы методов: java.io.InputStream.read, java.io.IOException.<init>, java.io.DataInputStream.<init>, java.io.DataInputStream.readFully, java.lang.Math.max и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
