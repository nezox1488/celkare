package com.google.common.io;

// Декомпилировано с демаппингом из: com/google/common/io/Files.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Files {

    // ========== ПОЛЯ ==========
    private static final int TEMP_DIR_ATTEMPTS = 10000;
    private static final com.google.common.collect.TreeTraverser FILE_TREE_TRAVERSER;

    // ========== МЕТОДЫ ==========

    private Files() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.io.BufferedReader newReader(java.io.File arg0, java.nio.charset.Charset arg1) throws java.io.FileNotFoundException {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.io.FileInputStream.<init>, java.io.InputStreamReader.<init>, java.io.BufferedReader.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.io.BufferedWriter newWriter(java.io.File arg0, java.nio.charset.Charset arg1) throws java.io.FileNotFoundException {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.io.FileOutputStream.<init>, java.io.OutputStreamWriter.<init>, java.io.BufferedWriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.io.ByteSource asByteSource(java.io.File arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.io.Files$FileByteSource.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static byte[] readFile(java.io.InputStream arg0, long arg1) throws java.io.IOException {
        // Байткод инструкций: 33
        // Строковые константы: "file is too large to fit in a ...", " bytes"
        // Числовые константы: 2147483647
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.OutOfMemoryError.<init>, com.google.common.io.ByteStreams.toByteArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.io.ByteSink asByteSink(java.io.File arg0, com.google.common.io.FileWriteMode[] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.io.Files$FileByteSink.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.io.CharSource asCharSource(java.io.File arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.io.Files.asByteSource, com.google.common.io.ByteSource.asCharSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.io.CharSink asCharSink(java.io.File arg0, java.nio.charset.Charset arg1, com.google.common.io.FileWriteMode[] arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.io.Files.asByteSink, com.google.common.io.ByteSink.asCharSink
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.google.common.io.FileWriteMode[] modes(boolean arg0) {
        // Байткод инструкций: 14
        // Доступ к полям: com.google.common.io.FileWriteMode.APPEND
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] toByteArray(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.io.Files.asByteSource, com.google.common.io.ByteSource.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String toString(java.io.File arg0, java.nio.charset.Charset arg1) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.io.Files.asCharSource, com.google.common.io.CharSource.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void write(byte[] arg0, java.io.File arg1) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.io.Files.asByteSink, com.google.common.io.ByteSink.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copy(java.io.File arg0, java.io.OutputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.io.Files.asByteSource, com.google.common.io.ByteSource.copyTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copy(java.io.File arg0, java.io.File arg1) throws java.io.IOException {
        // Байткод инструкций: 22
        // Строковые константы: "Source %s and destination %s m..."
        // Вызовы методов: java.io.File.equals, com.google.common.base.Preconditions.checkArgument, com.google.common.io.Files.asByteSource, com.google.common.io.Files.asByteSink, com.google.common.io.ByteSource.copyTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void write(java.lang.CharSequence arg0, java.io.File arg1, java.nio.charset.Charset arg2) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.io.Files.asCharSink, com.google.common.io.CharSink.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void append(java.lang.CharSequence arg0, java.io.File arg1, java.nio.charset.Charset arg2) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.io.Files.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void write(java.lang.CharSequence arg0, java.io.File arg1, java.nio.charset.Charset arg2, boolean arg3) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.io.Files.modes, com.google.common.io.Files.asCharSink, com.google.common.io.CharSink.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copy(java.io.File arg0, java.nio.charset.Charset arg1, java.lang.Appendable arg2) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.io.Files.asCharSource, com.google.common.io.CharSource.copyTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean equal(java.io.File arg0, java.io.File arg1) throws java.io.IOException {
        // Байткод инструкций: 44
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.io.File.equals, java.io.File.length, com.google.common.io.Files.asByteSource, com.google.common.io.ByteSource.contentEquals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.io.File createTempDir() {
        // Байткод инструкций: 63
        // Строковые константы: "java.io.tmpdir", "-", "Failed to create directory wit..." и еще 1
        // Вызовы методов: java.lang.System.getProperty, java.io.File.<init>, java.lang.StringBuilder.<init>, java.lang.System.currentTimeMillis, java.lang.StringBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void touch(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 24
        // Строковые константы: "Unable to update modification ..."
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.io.File.createNewFile, java.lang.System.currentTimeMillis, java.io.File.setLastModified, java.lang.StringBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void createParentDirs(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 31
        // Строковые константы: "Unable to create parent direct..."
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.io.File.getCanonicalFile, java.io.File.getParentFile, java.io.File.mkdirs, java.io.File.isDirectory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void move(java.io.File arg0, java.io.File arg1) throws java.io.IOException {
        // Байткод инструкций: 59
        // Строковые константы: "Source %s and destination %s m...", "Unable to delete ", "Unable to delete "
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.io.File.equals, com.google.common.base.Preconditions.checkArgument, java.io.File.renameTo, com.google.common.io.Files.copy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String readFirstLine(java.io.File arg0, java.nio.charset.Charset arg1) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.io.Files.asCharSource, com.google.common.io.CharSource.readFirstLine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List readLines(java.io.File arg0, java.nio.charset.Charset arg1) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.io.Files$1.<init>, com.google.common.io.Files.readLines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object readLines(java.io.File arg0, java.nio.charset.Charset arg1, com.google.common.io.LineProcessor arg2) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.io.Files.asCharSource, com.google.common.io.CharSource.readLines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object readBytes(java.io.File arg0, com.google.common.io.ByteProcessor arg1) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.io.Files.asByteSource, com.google.common.io.ByteSource.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.hash.HashCode hash(java.io.File arg0, com.google.common.hash.HashFunction arg1) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.io.Files.asByteSource, com.google.common.io.ByteSource.hash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.MappedByteBuffer map(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.io.Files.map
        // Доступ к полям: java.nio.channels.FileChannel$MapMode.READ_ONLY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.MappedByteBuffer map(java.io.File arg0, java.nio.channels.FileChannel$MapMode arg1) throws java.io.IOException {
        // Байткод инструкций: 22
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.io.File.exists, java.io.File.toString, java.io.FileNotFoundException.<init>, java.io.File.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.MappedByteBuffer map(java.io.File arg0, java.nio.channels.FileChannel$MapMode arg1, long arg2) throws java.io.FileNotFoundException, java.io.IOException {
        // Байткод инструкций: 48
        // Строковые константы: "r", "rw"
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.io.Closer.create, java.io.RandomAccessFile.<init>, com.google.common.io.Closer.register, com.google.common.io.Files.map
        // Доступ к полям: java.nio.channels.FileChannel$MapMode.READ_ONLY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.nio.MappedByteBuffer map(java.io.RandomAccessFile arg0, java.nio.channels.FileChannel$MapMode arg1, long arg2) throws java.io.IOException {
        // Байткод инструкций: 33
        // Вызовы методов: com.google.common.io.Closer.create, java.io.RandomAccessFile.getChannel, com.google.common.io.Closer.register, java.nio.channels.FileChannel.map, com.google.common.io.Closer.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String simplifyPath(java.lang.String arg0) {
        // Байткод инструкций: 122
        // Строковые константы: ".", ".", ".." и еще 8
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.lang.String.length, com.google.common.base.Splitter.on, com.google.common.base.Splitter.omitEmptyStrings, com.google.common.base.Splitter.split и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getFileExtension(java.lang.String arg0) {
        // Байткод инструкций: 26
        // Строковые константы: ""
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.io.File.<init>, java.io.File.getName, java.lang.String.lastIndexOf, java.lang.String.substring
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getNameWithoutExtension(java.lang.String arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.io.File.<init>, java.io.File.getName, java.lang.String.lastIndexOf, java.lang.String.substring
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.TreeTraverser fileTreeTraverser() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.io.Files.FILE_TREE_TRAVERSER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.Predicate isDirectory() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.io.Files$FilePredicate.IS_DIRECTORY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.Predicate isFile() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.io.Files$FilePredicate.IS_FILE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
