package org.apache.commons.io.input;

// Декомпилировано с демаппингом из: org/apache/commons/io/input/BOMInputStream.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class BOMInputStream extends org.apache.commons.io.input.ProxyInputStream {

    // ========== ПОЛЯ ==========
    private final boolean include;
    private final java.util.List boms;
    private org.apache.commons.io.ByteOrderMark byteOrderMark;
    private int[] firstBytes;
    private int fbLength;
    private int fbIndex;
    private int markFbIndex;
    private boolean markedAtStart;
    private static final java.util.Comparator ByteOrderMarkLengthComparator;

    // ========== МЕТОДЫ ==========

    public BOMInputStream(java.io.InputStream arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.io.input.BOMInputStream.<init>
        // Доступ к полям: org.apache.commons.io.ByteOrderMark.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BOMInputStream(java.io.InputStream arg0, boolean arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.io.input.BOMInputStream.<init>
        // Доступ к полям: org.apache.commons.io.ByteOrderMark.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BOMInputStream(java.io.InputStream arg0, org.apache.commons.io.ByteOrderMark[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.input.BOMInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BOMInputStream(java.io.InputStream arg0, boolean arg1, org.apache.commons.io.ByteOrderMark[] arg2) {
        // Байткод инструкций: 26
        // Строковые константы: "No BOMs specified"
        // Вызовы методов: org.apache.commons.io.input.ProxyInputStream.<init>, java.lang.IllegalArgumentException.<init>, java.util.Arrays.sort, java.util.Arrays.asList
        // Доступ к полям: org.apache.commons.io.input.BOMInputStream.include, org.apache.commons.io.input.BOMInputStream.ByteOrderMarkLengthComparator, org.apache.commons.io.input.BOMInputStream.boms
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasBOM() throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.commons.io.input.BOMInputStream.getBOM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasBOM(org.apache.commons.io.ByteOrderMark arg0) throws java.io.IOException {
        // Байткод инструкций: 32
        // Строковые константы: "Stream not configure to detect..."
        // Вызовы методов: java.util.List.contains, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: org.apache.commons.io.input.BOMInputStream.boms, org.apache.commons.io.input.BOMInputStream.byteOrderMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.commons.io.ByteOrderMark getBOM() throws java.io.IOException {
        // Байткод инструкций: 79
        // Вызовы методов: java.util.List.get, org.apache.commons.io.ByteOrderMark.length, java.io.InputStream.read, org.apache.commons.io.input.BOMInputStream.find и другие...
        // Доступ к полям: org.apache.commons.io.input.BOMInputStream.firstBytes, org.apache.commons.io.input.BOMInputStream.fbLength, org.apache.commons.io.input.BOMInputStream.boms, org.apache.commons.io.input.BOMInputStream.in, org.apache.commons.io.input.BOMInputStream.byteOrderMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getBOMCharsetName() throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.commons.io.input.BOMInputStream.getBOM, org.apache.commons.io.ByteOrderMark.getCharsetName
        // Доступ к полям: org.apache.commons.io.input.BOMInputStream.byteOrderMark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int readFirstBytes() throws java.io.IOException {
        // Байткод инструкций: 23
        // Вызовы методов: org.apache.commons.io.input.BOMInputStream.getBOM
        // Доступ к полям: org.apache.commons.io.input.BOMInputStream.fbIndex, org.apache.commons.io.input.BOMInputStream.fbLength, org.apache.commons.io.input.BOMInputStream.firstBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private org.apache.commons.io.ByteOrderMark find() {
        // Байткод инструкций: 23
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.commons.io.input.BOMInputStream.matches
        // Доступ к полям: org.apache.commons.io.input.BOMInputStream.boms
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean matches(org.apache.commons.io.ByteOrderMark arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: org.apache.commons.io.ByteOrderMark.length, org.apache.commons.io.ByteOrderMark.get
        // Доступ к полям: org.apache.commons.io.input.BOMInputStream.firstBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.commons.io.input.BOMInputStream.readFirstBytes, java.io.InputStream.read
        // Доступ к полям: org.apache.commons.io.input.BOMInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 48
        // Вызовы методов: org.apache.commons.io.input.BOMInputStream.readFirstBytes, java.io.InputStream.read
        // Доступ к полям: org.apache.commons.io.input.BOMInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.io.input.BOMInputStream.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public synchronized void mark(int arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.io.InputStream.mark
        // Доступ к полям: org.apache.commons.io.input.BOMInputStream.fbIndex, org.apache.commons.io.input.BOMInputStream.markFbIndex, org.apache.commons.io.input.BOMInputStream.firstBytes, org.apache.commons.io.input.BOMInputStream.markedAtStart, org.apache.commons.io.input.BOMInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void reset() throws java.io.IOException {
        // Байткод инструкций: 15
        // Вызовы методов: java.io.InputStream.reset
        // Доступ к полям: org.apache.commons.io.input.BOMInputStream.markFbIndex, org.apache.commons.io.input.BOMInputStream.fbIndex, org.apache.commons.io.input.BOMInputStream.markedAtStart, org.apache.commons.io.input.BOMInputStream.firstBytes, org.apache.commons.io.input.BOMInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long skip(long arg0) throws java.io.IOException {
        // Байткод инструкций: 25
        // Вызовы методов: org.apache.commons.io.input.BOMInputStream.readFirstBytes, java.io.InputStream.skip
        // Доступ к полям: org.apache.commons.io.input.BOMInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
