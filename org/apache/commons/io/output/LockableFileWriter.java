package org.apache.commons.io.output;

// Декомпилировано с демаппингом из: org/apache/commons/io/output/LockableFileWriter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class LockableFileWriter extends java.io.Writer {

    // ========== ПОЛЯ ==========
    private static final java.lang.String LCK = ".lck";
    private final java.io.Writer out;
    private final java.io.File lockFile;

    // ========== МЕТОДЫ ==========

    public LockableFileWriter(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.output.LockableFileWriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LockableFileWriter(java.lang.String arg0, boolean arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.output.LockableFileWriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LockableFileWriter(java.lang.String arg0, boolean arg1, java.lang.String arg2) throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: java.io.File.<init>, org.apache.commons.io.output.LockableFileWriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LockableFileWriter(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.output.LockableFileWriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LockableFileWriter(java.io.File arg0, boolean arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.output.LockableFileWriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LockableFileWriter(java.io.File arg0, boolean arg1, java.lang.String arg2) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.nio.charset.Charset.defaultCharset, org.apache.commons.io.output.LockableFileWriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LockableFileWriter(java.io.File arg0, java.nio.charset.Charset arg1) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.io.output.LockableFileWriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LockableFileWriter(java.io.File arg0, java.lang.String arg1) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.io.output.LockableFileWriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LockableFileWriter(java.io.File arg0, java.nio.charset.Charset arg1, boolean arg2, java.lang.String arg3) throws java.io.IOException {
        // Байткод инструкций: 62
        // Строковые константы: "File specified is a directory", "java.io.tmpdir", ".lck"
        // Вызовы методов: java.io.Writer.<init>, java.io.File.getAbsoluteFile, java.io.File.getParentFile, org.apache.commons.io.FileUtils.forceMkdir, java.io.File.isDirectory и другие...
        // Доступ к полям: org.apache.commons.io.output.LockableFileWriter.lockFile, org.apache.commons.io.output.LockableFileWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LockableFileWriter(java.io.File arg0, java.lang.String arg1, boolean arg2, java.lang.String arg3) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.io.Charsets.toCharset, org.apache.commons.io.output.LockableFileWriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void testLockDir(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 35
        // Строковые константы: "Could not find lockDir: ", "Could not write to lockDir: "
        // Вызовы методов: java.io.File.exists, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.io.File.getAbsolutePath, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void createLock() throws java.io.IOException {
        // Байткод инструкций: 42
        // Строковые константы: "Can't write file, lock ", " exists"
        // Вызовы методов: java.io.File.createNewFile, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.io.File.getAbsolutePath, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.commons.io.output.LockableFileWriter.lockFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.io.Writer initWriter(java.io.File arg0, java.nio.charset.Charset arg1, boolean arg2) throws java.io.IOException {
        // Байткод инструкций: 63
        // Вызовы методов: java.io.File.exists, java.io.File.getAbsolutePath, java.io.FileOutputStream.<init>, org.apache.commons.io.Charsets.toCharset, java.io.OutputStreamWriter.<init> и другие...
        // Доступ к полям: org.apache.commons.io.output.LockableFileWriter.lockFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: java.io.Writer.close, java.io.File.delete
        // Доступ к полям: org.apache.commons.io.output.LockableFileWriter.out, org.apache.commons.io.output.LockableFileWriter.lockFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(int arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: java.io.Writer.write
        // Доступ к полям: org.apache.commons.io.output.LockableFileWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(char[] arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: java.io.Writer.write
        // Доступ к полям: org.apache.commons.io.output.LockableFileWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(char[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.io.Writer.write
        // Доступ к полям: org.apache.commons.io.output.LockableFileWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: java.io.Writer.write
        // Доступ к полям: org.apache.commons.io.output.LockableFileWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(java.lang.String arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.io.Writer.write
        // Доступ к полям: org.apache.commons.io.output.LockableFileWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void flush() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.Writer.flush
        // Доступ к полям: org.apache.commons.io.output.LockableFileWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
