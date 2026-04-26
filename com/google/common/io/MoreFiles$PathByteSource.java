package com.google.common.io;

// Декомпилировано с демаппингом из: com/google/common/io/MoreFiles$PathByteSource.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class MoreFiles$PathByteSource extends com.google.common.io.ByteSource {

    // ========== ПОЛЯ ==========
    private static final java.nio.file.LinkOption[] FOLLOW_LINKS;
    private final java.nio.file.Path path;
    private final java.nio.file.OpenOption[] options;
    private final boolean followLinks;

    // ========== МЕТОДЫ ==========

    private MoreFiles$PathByteSource(java.nio.file.Path arg0, java.nio.file.OpenOption[] arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: com.google.common.io.ByteSource.<init>, com.google.common.base.Preconditions.checkNotNull, [Ljava.nio.file.OpenOption;.clone, com.google.common.io.MoreFiles$PathByteSource.followLinks
        // Доступ к полям: com.google.common.io.MoreFiles$PathByteSource.path, com.google.common.io.MoreFiles$PathByteSource.options, com.google.common.io.MoreFiles$PathByteSource.followLinks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean followLinks(java.nio.file.OpenOption[] arg0) {
        // Байткод инструкций: 26
        // Доступ к полям: java.nio.file.LinkOption.NOFOLLOW_LINKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.io.InputStream openStream() throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.file.Files.newInputStream
        // Доступ к полям: com.google.common.io.MoreFiles$PathByteSource.path, com.google.common.io.MoreFiles$PathByteSource.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.nio.file.attribute.BasicFileAttributes readAttributes() throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: java.nio.file.Files.readAttributes
        // Доступ к полям: com.google.common.io.MoreFiles$PathByteSource.path, com.google.common.io.MoreFiles$PathByteSource.followLinks, com.google.common.io.MoreFiles$PathByteSource.FOLLOW_LINKS, java.nio.file.LinkOption.NOFOLLOW_LINKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.common.base.Optional sizeIfKnown() {
        // Байткод инструкций: 26
        // Вызовы методов: com.google.common.io.MoreFiles$PathByteSource.readAttributes, com.google.common.base.Optional.absent, java.nio.file.attribute.BasicFileAttributes.isDirectory, java.nio.file.attribute.BasicFileAttributes.isSymbolicLink, java.nio.file.attribute.BasicFileAttributes.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long size() throws java.io.IOException {
        // Байткод инструкций: 24
        // Строковые константы: "can't read: is a directory", "can't read: is a symbolic link"
        // Вызовы методов: com.google.common.io.MoreFiles$PathByteSource.readAttributes, java.nio.file.attribute.BasicFileAttributes.isDirectory, java.io.IOException.<init>, java.nio.file.attribute.BasicFileAttributes.isSymbolicLink, java.nio.file.attribute.BasicFileAttributes.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public byte[] read() throws java.io.IOException {
        // Байткод инструкций: 67
        // Вызовы методов: java.nio.file.Files.newByteChannel, java.nio.channels.Channels.newInputStream, java.nio.channels.SeekableByteChannel.size, com.google.common.io.Files.readFile, java.nio.channels.SeekableByteChannel.close и другие...
        // Доступ к полям: com.google.common.io.MoreFiles$PathByteSource.path, com.google.common.io.MoreFiles$PathByteSource.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 18
        // Строковые константы: "MoreFiles.asByteSource(", ", ", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.util.Arrays.toString, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.common.io.MoreFiles$PathByteSource.path, com.google.common.io.MoreFiles$PathByteSource.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    MoreFiles$PathByteSource(java.nio.file.Path arg0, java.nio.file.OpenOption[] arg1, com.google.common.io.MoreFiles$1 arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.io.MoreFiles$PathByteSource.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
