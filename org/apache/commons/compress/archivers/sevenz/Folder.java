package org.apache.commons.compress.archivers.sevenz;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/sevenz/Folder.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class Folder {

    // ========== ПОЛЯ ==========
    org.apache.commons.compress.archivers.sevenz.Coder[] coders;
    long totalInputStreams;
    long totalOutputStreams;
    org.apache.commons.compress.archivers.sevenz.BindPair[] bindPairs;
    long[] packedStreams;
    long[] unpackSizes;
    boolean hasCrc;
    long crc;
    int numUnpackSubStreams;

    // ========== МЕТОДЫ ==========

    Folder() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.lang.Iterable getOrderedCoders() {
        // Байткод инструкций: 42
        // Вызовы методов: java.util.LinkedList.<init>, java.util.LinkedList.addLast, org.apache.commons.compress.archivers.sevenz.Folder.findBindPairForOutStream
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.Folder.packedStreams, org.apache.commons.compress.archivers.sevenz.Folder.coders, org.apache.commons.compress.archivers.sevenz.Folder.bindPairs, org.apache.commons.compress.archivers.sevenz.BindPair.inIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int findBindPairForInStream(int arg0) {
        // Байткод инструкций: 25
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.Folder.bindPairs, org.apache.commons.compress.archivers.sevenz.BindPair.inIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int findBindPairForOutStream(int arg0) {
        // Байткод инструкций: 25
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.Folder.bindPairs, org.apache.commons.compress.archivers.sevenz.BindPair.outIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    long getUnpackSize() {
        // Байткод инструкций: 32
        // Вызовы методов: org.apache.commons.compress.archivers.sevenz.Folder.findBindPairForOutStream
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.Folder.totalOutputStreams, org.apache.commons.compress.archivers.sevenz.Folder.unpackSizes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
