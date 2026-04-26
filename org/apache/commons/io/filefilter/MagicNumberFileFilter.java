package org.apache.commons.io.filefilter;

// Декомпилировано с демаппингом из: org/apache/commons/io/filefilter/MagicNumberFileFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class MagicNumberFileFilter extends org.apache.commons.io.filefilter.AbstractFileFilter implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -547733176983104172;
    private final byte[] magicNumbers;
    private final long byteOffset;

    // ========== МЕТОДЫ ==========

    public MagicNumberFileFilter(byte[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.filefilter.MagicNumberFileFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public MagicNumberFileFilter(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.filefilter.MagicNumberFileFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public MagicNumberFileFilter(java.lang.String arg0, long arg1) {
        // Байткод инструкций: 38
        // Строковые константы: "The magic number cannot be nul...", "The magic number must contain ...", "The offset cannot be negative"
        // Вызовы методов: org.apache.commons.io.filefilter.AbstractFileFilter.<init>, java.lang.IllegalArgumentException.<init>, java.lang.String.isEmpty, java.nio.charset.Charset.defaultCharset, java.lang.String.getBytes
        // Доступ к полям: org.apache.commons.io.filefilter.MagicNumberFileFilter.magicNumbers, org.apache.commons.io.filefilter.MagicNumberFileFilter.byteOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public MagicNumberFileFilter(byte[] arg0, long arg1) {
        // Байткод инструкций: 46
        // Строковые константы: "The magic number cannot be nul...", "The magic number must contain ...", "The offset cannot be negative"
        // Вызовы методов: org.apache.commons.io.filefilter.AbstractFileFilter.<init>, java.lang.IllegalArgumentException.<init>, java.lang.System.arraycopy
        // Доступ к полям: org.apache.commons.io.filefilter.MagicNumberFileFilter.magicNumbers, org.apache.commons.io.filefilter.MagicNumberFileFilter.byteOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean accept(java.io.File arg0) {
        // Байткод инструкций: 69
        // Строковые константы: "r"
        // Вызовы методов: java.io.File.isFile, java.io.File.canRead, java.io.RandomAccessFile.<init>, java.io.RandomAccessFile.seek, java.io.RandomAccessFile.read и другие...
        // Доступ к полям: org.apache.commons.io.filefilter.MagicNumberFileFilter.magicNumbers, org.apache.commons.io.filefilter.MagicNumberFileFilter.byteOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 35
        // Строковые константы: "(", ",", ")"
        // Вызовы методов: org.apache.commons.io.filefilter.AbstractFileFilter.toString, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.nio.charset.Charset.defaultCharset, java.lang.String.<init>
        // Доступ к полям: org.apache.commons.io.filefilter.MagicNumberFileFilter.magicNumbers, org.apache.commons.io.filefilter.MagicNumberFileFilter.byteOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
