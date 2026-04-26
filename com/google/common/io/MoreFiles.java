package com.google.common.io;

// Декомпилировано с демаппингом из: com/google/common/io/MoreFiles.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class MoreFiles {

    // ========== МЕТОДЫ ==========

    private MoreFiles() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.google.common.io.ByteSource asByteSource(java.nio.file.Path arg0, java.nio.file.OpenOption[] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.io.MoreFiles$PathByteSource.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.io.ByteSink asByteSink(java.nio.file.Path arg0, java.nio.file.OpenOption[] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.io.MoreFiles$PathByteSink.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.io.CharSource asCharSource(java.nio.file.Path arg0, java.nio.charset.Charset arg1, java.nio.file.OpenOption[] arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.io.MoreFiles.asByteSource, com.google.common.io.ByteSource.asCharSource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.io.CharSink asCharSink(java.nio.file.Path arg0, java.nio.charset.Charset arg1, java.nio.file.OpenOption[] arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.io.MoreFiles.asByteSink, com.google.common.io.ByteSink.asCharSink
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.ImmutableList listFiles(java.nio.file.Path arg0) throws java.io.IOException {
        // Байткод инструкций: 67
        // Вызовы методов: java.nio.file.Files.newDirectoryStream, com.google.common.collect.ImmutableList.copyOf, java.nio.file.DirectoryStream.close, java.lang.Throwable.addSuppressed, java.nio.file.DirectoryIteratorException.getCause и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.collect.TreeTraverser directoryTreeTraverser() {
        // Байткод инструкций: 2
        // Вызовы методов: com.google.common.io.MoreFiles$DirectoryTreeTraverser.access$200
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.Predicate isDirectory(java.nio.file.LinkOption[] arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: [Ljava.nio.file.LinkOption;.clone, com.google.common.io.MoreFiles$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.base.Predicate isRegularFile(java.nio.file.LinkOption[] arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: [Ljava.nio.file.LinkOption;.clone, com.google.common.io.MoreFiles$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void touch(java.nio.file.Path arg0) throws java.io.IOException {
        // Байткод инструкций: 25
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.lang.System.currentTimeMillis, java.nio.file.attribute.FileTime.fromMillis, java.nio.file.Files.setLastModifiedTime, java.nio.file.Files.createFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void createParentDirectories(java.nio.file.Path arg0, java.nio.file.attribute.FileAttribute[] arg1) throws java.io.IOException {
        // Байткод инструкций: 39
        // Строковые константы: "Unable to create parent direct..."
        // Вызовы методов: java.nio.file.Path.toAbsolutePath, java.nio.file.Path.normalize, java.nio.file.Path.getParent, java.nio.file.Files.isDirectory, java.nio.file.Files.createDirectories
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String getFileExtension(java.nio.file.Path arg0) {
        // Байткод инструкций: 28
        // Строковые константы: "", ""
        // Вызовы методов: java.nio.file.Path.getFileName, java.nio.file.Path.toString, java.lang.String.lastIndexOf, java.lang.String.substring
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getNameWithoutExtension(java.nio.file.Path arg0) {
        // Байткод инструкций: 27
        // Строковые константы: ""
        // Вызовы методов: java.nio.file.Path.getFileName, java.nio.file.Path.toString, java.lang.String.lastIndexOf, java.lang.String.substring
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void deleteRecursively(java.nio.file.Path arg0, com.google.common.io.RecursiveDeleteOption[] arg1) throws java.io.IOException {
        // Байткод инструкций: 116
        // Строковые константы: "can't delete recursively"
        // Вызовы методов: com.google.common.io.MoreFiles.getParentPath, java.nio.file.Path.toString, java.nio.file.FileSystemException.<init>, java.nio.file.Files.newDirectoryStream, java.nio.file.Path.getFileName и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void deleteDirectoryContents(java.nio.file.Path arg0, com.google.common.io.RecursiveDeleteOption[] arg1) throws java.io.IOException {
        // Байткод инструкций: 97
        // Вызовы методов: java.nio.file.Files.newDirectoryStream, com.google.common.io.MoreFiles.deleteDirectoryContentsSecure, com.google.common.io.MoreFiles.checkAllowsInsecure, com.google.common.io.MoreFiles.deleteDirectoryContentsInsecure, java.nio.file.DirectoryStream.close и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.util.Collection deleteRecursivelySecure(java.nio.file.SecureDirectoryStream arg0, java.nio.file.Path arg1) {
        // Байткод инструкций: 100
        // Вызовы методов: com.google.common.io.MoreFiles.isDirectory, java.nio.file.SecureDirectoryStream.newDirectoryStream, com.google.common.io.MoreFiles.deleteDirectoryContentsSecure, java.nio.file.SecureDirectoryStream.close, java.lang.Throwable.addSuppressed и другие...
        // Доступ к полям: java.nio.file.LinkOption.NOFOLLOW_LINKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Collection deleteDirectoryContentsSecure(java.nio.file.SecureDirectoryStream arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: java.nio.file.SecureDirectoryStream.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.nio.file.Path.getFileName, com.google.common.io.MoreFiles.deleteRecursivelySecure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Collection deleteRecursivelyInsecure(java.nio.file.Path arg0) {
        // Байткод инструкций: 86
        // Вызовы методов: java.nio.file.Files.isDirectory, java.nio.file.Files.newDirectoryStream, com.google.common.io.MoreFiles.deleteDirectoryContentsInsecure, java.nio.file.DirectoryStream.close, java.lang.Throwable.addSuppressed и другие...
        // Доступ к полям: java.nio.file.LinkOption.NOFOLLOW_LINKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Collection deleteDirectoryContentsInsecure(java.nio.file.DirectoryStream arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: java.nio.file.DirectoryStream.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.io.MoreFiles.deleteRecursivelyInsecure, com.google.common.io.MoreFiles.concat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.nio.file.Path getParentPath(java.nio.file.Path arg0) throws java.io.IOException {
        // Байткод инструкций: 21
        // Строковые константы: "."
        // Вызовы методов: java.nio.file.Path.getParent, java.nio.file.Path.getNameCount, java.nio.file.Path.getFileSystem, java.nio.file.FileSystem.getPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void checkAllowsInsecure(java.nio.file.Path arg0, com.google.common.io.RecursiveDeleteOption[] arg1) throws com.google.common.io.InsecureRecursiveDeleteException {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.Arrays.asList, java.util.List.contains, java.nio.file.Path.toString, com.google.common.io.InsecureRecursiveDeleteException.<init>
        // Доступ к полям: com.google.common.io.RecursiveDeleteOption.ALLOW_INSECURE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean isDirectory(java.nio.file.SecureDirectoryStream arg0, java.nio.file.Path arg1, java.nio.file.LinkOption[] arg2) throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: java.nio.file.SecureDirectoryStream.getFileAttributeView, java.nio.file.attribute.BasicFileAttributeView.readAttributes, java.nio.file.attribute.BasicFileAttributes.isDirectory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.util.Collection addException(java.util.Collection arg0, java.io.IOException arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.ArrayList.<init>, java.util.Collection.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Collection concat(java.util.Collection arg0, java.util.Collection arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.Collection.addAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void throwDeleteFailed(java.nio.file.Path arg0, java.util.Collection arg1) throws java.nio.file.FileSystemException {
        // Байткод инструкций: 26
        // Строковые константы: "failed to delete one or more f..."
        // Вызовы методов: java.nio.file.Path.toString, java.nio.file.FileSystemException.<init>, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
