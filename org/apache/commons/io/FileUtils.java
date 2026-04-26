package org.apache.commons.io;

// Декомпилировано с демаппингом из: org/apache/commons/io/FileUtils.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class FileUtils {

    // ========== ПОЛЯ ==========
    public static final long ONE_KB = 1024;
    public static final java.math.BigInteger ONE_KB_BI;
    public static final long ONE_MB = 1048576;
    public static final java.math.BigInteger ONE_MB_BI;
    private static final long FILE_COPY_BUFFER_SIZE = 31457280;
    public static final long ONE_GB = 1073741824;
    public static final java.math.BigInteger ONE_GB_BI;
    public static final long ONE_TB = 1099511627776;
    public static final java.math.BigInteger ONE_TB_BI;
    public static final long ONE_PB = 1125899906842624;
    public static final java.math.BigInteger ONE_PB_BI;
    public static final long ONE_EB = 1152921504606846976;
    public static final java.math.BigInteger ONE_EB_BI;
    public static final java.math.BigInteger ONE_ZB;
    public static final java.math.BigInteger ONE_YB;
    public static final java.io.File[] EMPTY_FILE_ARRAY;

    // ========== МЕТОДЫ ==========

    public FileUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.io.File getFile(java.io.File arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 44
        // Строковые константы: "directory must not be null", "names must not be null"
        // Вызовы методов: java.lang.NullPointerException.<init>, java.io.File.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.io.File getFile(java.lang.String[] arg0) {
        // Байткод инструкций: 46
        // Строковые константы: "names must not be null"
        // Вызовы методов: java.lang.NullPointerException.<init>, java.io.File.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getTempDirectoryPath() {
        // Байткод инструкций: 3
        // Строковые константы: "java.io.tmpdir"
        // Вызовы методов: java.lang.System.getProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.io.File getTempDirectory() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.FileUtils.getTempDirectoryPath, java.io.File.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getUserDirectoryPath() {
        // Байткод инструкций: 3
        // Строковые константы: "user.home"
        // Вызовы методов: java.lang.System.getProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.io.File getUserDirectory() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.FileUtils.getUserDirectoryPath, java.io.File.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.io.FileInputStream openInputStream(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 59
        // Строковые константы: "File '", "' exists but is a directory", "File '" и еще 3
        // Вызовы методов: java.io.File.exists, java.io.File.isDirectory, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.io.FileOutputStream openOutputStream(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.io.FileUtils.openOutputStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.io.FileOutputStream openOutputStream(java.io.File arg0, boolean arg1) throws java.io.IOException {
        // Байткод инструкций: 71
        // Строковые константы: "File '", "' exists but is a directory", "File '" и еще 3
        // Вызовы методов: java.io.File.exists, java.io.File.isDirectory, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String byteCountToDisplaySize(java.math.BigInteger arg0) {
        // Байткод инструкций: 133
        // Строковые константы: " EB", " PB", " TB" и еще 4
        // Вызовы методов: java.math.BigInteger.divide, java.math.BigInteger.compareTo, java.lang.StringBuilder.<init>, java.lang.String.valueOf, java.lang.StringBuilder.append и другие...
        // Доступ к полям: org.apache.commons.io.FileUtils.ONE_EB_BI, java.math.BigInteger.ZERO, org.apache.commons.io.FileUtils.ONE_PB_BI, org.apache.commons.io.FileUtils.ONE_TB_BI, org.apache.commons.io.FileUtils.ONE_GB_BI
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String byteCountToDisplaySize(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.math.BigInteger.valueOf, org.apache.commons.io.FileUtils.byteCountToDisplaySize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void touch(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 29
        // Строковые константы: "Unable to set the last modific..."
        // Вызовы методов: java.io.File.exists, org.apache.commons.io.FileUtils.openOutputStream, org.apache.commons.io.IOUtils.closeQuietly, java.lang.System.currentTimeMillis, java.io.File.setLastModified
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.io.File[] convertFileCollectionToFileArray(java.util.Collection arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Collection.size, java.util.Collection.toArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void innerListFiles(java.util.Collection arg0, java.io.File arg1, org.apache.commons.io.filefilter.IOFileFilter arg2, boolean arg3) {
        // Байткод инструкций: 47
        // Вызовы методов: java.io.File.listFiles, java.io.File.isDirectory, java.util.Collection.add, org.apache.commons.io.FileUtils.innerListFiles
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.util.Collection listFiles(java.io.File arg0, org.apache.commons.io.filefilter.IOFileFilter arg1, org.apache.commons.io.filefilter.IOFileFilter arg2) {
        // Байткод инструкций: 30
        // Вызовы методов: org.apache.commons.io.FileUtils.validateListFilesParameters, org.apache.commons.io.FileUtils.setUpEffectiveFileFilter, org.apache.commons.io.FileUtils.setUpEffectiveDirFilter, java.util.LinkedList.<init>, org.apache.commons.io.filefilter.FileFilterUtils.or
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void validateListFilesParameters(java.io.File arg0, org.apache.commons.io.filefilter.IOFileFilter arg1) {
        // Байткод инструкций: 25
        // Строковые константы: "Parameter 'directory' is not a...", "Parameter 'fileFilter' is null"
        // Вызовы методов: java.io.File.isDirectory, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static org.apache.commons.io.filefilter.IOFileFilter setUpEffectiveFileFilter(org.apache.commons.io.filefilter.IOFileFilter arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.commons.io.filefilter.FileFilterUtils.notFileFilter, org.apache.commons.io.filefilter.FileFilterUtils.and
        // Доступ к полям: org.apache.commons.io.filefilter.DirectoryFileFilter.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.apache.commons.io.filefilter.IOFileFilter setUpEffectiveDirFilter(org.apache.commons.io.filefilter.IOFileFilter arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.commons.io.filefilter.FileFilterUtils.and
        // Доступ к полям: org.apache.commons.io.filefilter.FalseFileFilter.INSTANCE, org.apache.commons.io.filefilter.DirectoryFileFilter.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Collection listFilesAndDirs(java.io.File arg0, org.apache.commons.io.filefilter.IOFileFilter arg1, org.apache.commons.io.filefilter.IOFileFilter arg2) {
        // Байткод инструкций: 38
        // Вызовы методов: org.apache.commons.io.FileUtils.validateListFilesParameters, org.apache.commons.io.FileUtils.setUpEffectiveFileFilter, org.apache.commons.io.FileUtils.setUpEffectiveDirFilter, java.util.LinkedList.<init>, java.io.File.isDirectory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Iterator iterateFiles(java.io.File arg0, org.apache.commons.io.filefilter.IOFileFilter arg1, org.apache.commons.io.filefilter.IOFileFilter arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.FileUtils.listFiles, java.util.Collection.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Iterator iterateFilesAndDirs(java.io.File arg0, org.apache.commons.io.filefilter.IOFileFilter arg1, org.apache.commons.io.filefilter.IOFileFilter arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.FileUtils.listFilesAndDirs, java.util.Collection.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String[] toSuffixes(java.lang.String[] arg0) {
        // Байткод инструкций: 29
        // Строковые константы: "."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Collection listFiles(java.io.File arg0, java.lang.String[] arg1, boolean arg2) {
        // Байткод инструкций: 26
        // Вызовы методов: org.apache.commons.io.FileUtils.toSuffixes, org.apache.commons.io.filefilter.SuffixFileFilter.<init>, org.apache.commons.io.FileUtils.listFiles
        // Доступ к полям: org.apache.commons.io.filefilter.TrueFileFilter.INSTANCE, org.apache.commons.io.filefilter.FalseFileFilter.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Iterator iterateFiles(java.io.File arg0, java.lang.String[] arg1, boolean arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.FileUtils.listFiles, java.util.Collection.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean contentEquals(java.io.File arg0, java.io.File arg1) throws java.io.IOException {
        // Байткод инструкций: 81
        // Строковые константы: "Can't compare directories, onl..."
        // Вызовы методов: java.io.File.exists, java.io.File.isDirectory, java.io.IOException.<init>, java.io.File.length, java.io.File.getCanonicalFile и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean contentEqualsIgnoreEOL(java.io.File arg0, java.io.File arg1, java.lang.String arg2) throws java.io.IOException {
        // Байткод инструкций: 103
        // Строковые константы: "Can't compare directories, onl..."
        // Вызовы методов: java.io.File.exists, java.io.File.isDirectory, java.io.IOException.<init>, java.io.File.getCanonicalFile, java.io.File.equals и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.io.File toFile(java.net.URL arg0) {
        // Байткод инструкций: 25
        // Строковые константы: "file"
        // Вызовы методов: java.net.URL.getProtocol, java.lang.String.equalsIgnoreCase, java.net.URL.getFile, java.lang.String.replace, org.apache.commons.io.FileUtils.decodeUrl
        // Доступ к полям: java.io.File.separatorChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String decodeUrl(java.lang.String arg0) {
        // Байткод инструкций: 131
        // Вызовы методов: java.lang.String.indexOf, java.lang.String.length, java.lang.StringBuilder.<init>, java.nio.ByteBuffer.allocate, java.lang.String.charAt и другие...
        // Доступ к полям: org.apache.commons.io.Charsets.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.io.File[] toFiles(java.net.URL[] arg0) {
        // Байткод инструкций: 55
        // Строковые константы: "file", "URL could not be converted to ..."
        // Вызовы методов: java.net.URL.getProtocol, java.lang.String.equals, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.commons.io.FileUtils.EMPTY_FILE_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.net.URL[] toURLs(java.io.File[] arg0) throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: java.io.File.toURI, java.net.URI.toURL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void copyFileToDirectory(java.io.File arg0, java.io.File arg1) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.FileUtils.copyFileToDirectory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copyFileToDirectory(java.io.File arg0, java.io.File arg1, boolean arg2) throws java.io.IOException {
        // Байткод инструкций: 41
        // Строковые константы: "Destination must not be null", "Destination '", "' is not a directory"
        // Вызовы методов: java.lang.NullPointerException.<init>, java.io.File.exists, java.io.File.isDirectory, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copyFile(java.io.File arg0, java.io.File arg1) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.FileUtils.copyFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copyFile(java.io.File arg0, java.io.File arg1, boolean arg2) throws java.io.IOException {
        // Байткод инструкций: 98
        // Строковые константы: "Source '", "' exists but is a directory", "Source '" и еще 6
        // Вызовы методов: org.apache.commons.io.FileUtils.checkFileRequirements, java.io.File.isDirectory, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long copyFile(java.io.File arg0, java.io.OutputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 22
        // Вызовы методов: java.io.FileInputStream.<init>, org.apache.commons.io.IOUtils.copyLarge, java.io.FileInputStream.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static void doCopyFile(java.io.File arg0, java.io.File arg1, boolean arg2) throws java.io.IOException {
        // Байткод инструкций: 179
        // Строковые константы: "Destination '", "' exists but is a directory", "Failed to copy full contents f..." и еще 3
        // Числовые константы: 31457280, 31457280
        // Вызовы методов: java.io.File.exists, java.io.File.isDirectory, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copyDirectoryToDirectory(java.io.File arg0, java.io.File arg1) throws java.io.IOException {
        // Байткод инструкций: 68
        // Строковые константы: "Source must not be null", "Source '", "' is not a directory" и еще 3
        // Вызовы методов: java.lang.NullPointerException.<init>, java.io.File.exists, java.io.File.isDirectory, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copyDirectory(java.io.File arg0, java.io.File arg1) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.FileUtils.copyDirectory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copyDirectory(java.io.File arg0, java.io.File arg1, boolean arg2) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.FileUtils.copyDirectory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copyDirectory(java.io.File arg0, java.io.File arg1, java.io.FileFilter arg2) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.FileUtils.copyDirectory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copyDirectory(java.io.File arg0, java.io.File arg1, java.io.FileFilter arg2, boolean arg3) throws java.io.IOException {
        // Байткод инструкций: 113
        // Строковые константы: "Source '", "' exists but is not a director...", "Source '" и еще 2
        // Вызовы методов: org.apache.commons.io.FileUtils.checkFileRequirements, java.io.File.isDirectory, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void checkFileRequirements(java.io.File arg0, java.io.File arg1) throws java.io.FileNotFoundException {
        // Байткод инструкций: 35
        // Строковые константы: "Source must not be null", "Destination must not be null", "Source '" и еще 1
        // Вызовы методов: java.lang.NullPointerException.<init>, java.io.File.exists, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void doCopyDirectory(java.io.File arg0, java.io.File arg1, java.io.FileFilter arg2, boolean arg3, java.util.List arg4) throws java.io.IOException {
        // Байткод инструкций: 144
        // Строковые константы: "Failed to list contents of ", "Destination '", "' exists but is not a director..." и еще 4
        // Вызовы методов: java.io.File.listFiles, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.io.IOException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copyURLToFile(java.net.URL arg0, java.io.File arg1) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: java.net.URL.openStream, org.apache.commons.io.FileUtils.copyInputStreamToFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copyURLToFile(java.net.URL arg0, java.io.File arg1, int arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: java.net.URL.openConnection, java.net.URLConnection.setConnectTimeout, java.net.URLConnection.setReadTimeout, java.net.URLConnection.getInputStream, org.apache.commons.io.FileUtils.copyInputStreamToFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copyInputStreamToFile(java.io.InputStream arg0, java.io.File arg1) throws java.io.IOException {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.commons.io.FileUtils.copyToFile, org.apache.commons.io.IOUtils.closeQuietly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void copyToFile(java.io.InputStream arg0, java.io.File arg1) throws java.io.IOException {
        // Байткод инструкций: 23
        // Вызовы методов: org.apache.commons.io.FileUtils.openOutputStream, org.apache.commons.io.IOUtils.copy, java.io.FileOutputStream.close, org.apache.commons.io.IOUtils.closeQuietly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void deleteDirectory(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 32
        // Строковые константы: "Unable to delete directory ", "."
        // Вызовы методов: java.io.File.exists, org.apache.commons.io.FileUtils.isSymlink, org.apache.commons.io.FileUtils.cleanDirectory, java.io.File.delete, java.lang.StringBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean deleteQuietly(java.io.File arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.io.File.isDirectory, org.apache.commons.io.FileUtils.cleanDirectory, java.io.File.delete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean directoryContains(java.io.File arg0, java.io.File arg1) throws java.io.IOException {
        // Байткод инструкций: 49
        // Строковые константы: "Directory must not be null", "Not a directory: "
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.io.File.isDirectory, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void cleanDirectory(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 40
        // Вызовы методов: org.apache.commons.io.FileUtils.verifiedListFiles, org.apache.commons.io.FileUtils.forceDelete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.io.File[] verifiedListFiles(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 56
        // Строковые константы: " does not exist", " is not a directory", "Failed to list contents of "
        // Вызовы методов: java.io.File.exists, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean waitFor(java.io.File arg0, int arg1) {
        // Байткод инструкций: 67
        // Числовые константы: 1000, 100
        // Вызовы методов: java.lang.System.currentTimeMillis, java.io.File.exists, java.lang.Thread.currentThread, java.lang.Thread.interrupt, java.lang.Math.min и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.String readFileToString(java.io.File arg0, java.nio.charset.Charset arg1) throws java.io.IOException {
        // Байткод инструкций: 23
        // Вызовы методов: org.apache.commons.io.FileUtils.openInputStream, org.apache.commons.io.Charsets.toCharset, org.apache.commons.io.IOUtils.toString, org.apache.commons.io.IOUtils.closeQuietly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String readFileToString(java.io.File arg0, java.lang.String arg1) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.Charsets.toCharset, org.apache.commons.io.FileUtils.readFileToString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String readFileToString(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.charset.Charset.defaultCharset, org.apache.commons.io.FileUtils.readFileToString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] readFileToByteArray(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: org.apache.commons.io.FileUtils.openInputStream, org.apache.commons.io.IOUtils.toByteArray, org.apache.commons.io.IOUtils.closeQuietly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List readLines(java.io.File arg0, java.nio.charset.Charset arg1) throws java.io.IOException {
        // Байткод инструкций: 23
        // Вызовы методов: org.apache.commons.io.FileUtils.openInputStream, org.apache.commons.io.Charsets.toCharset, org.apache.commons.io.IOUtils.readLines, org.apache.commons.io.IOUtils.closeQuietly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List readLines(java.io.File arg0, java.lang.String arg1) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.Charsets.toCharset, org.apache.commons.io.FileUtils.readLines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List readLines(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.charset.Charset.defaultCharset, org.apache.commons.io.FileUtils.readLines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.io.LineIterator lineIterator(java.io.File arg0, java.lang.String arg1) throws java.io.IOException {
        // Байткод инструкций: 23
        // Вызовы методов: org.apache.commons.io.FileUtils.openInputStream, org.apache.commons.io.IOUtils.lineIterator, org.apache.commons.io.IOUtils.closeQuietly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.io.LineIterator lineIterator(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.io.FileUtils.lineIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void writeStringToFile(java.io.File arg0, java.lang.String arg1, java.nio.charset.Charset arg2) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.FileUtils.writeStringToFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void writeStringToFile(java.io.File arg0, java.lang.String arg1, java.lang.String arg2) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.FileUtils.writeStringToFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void writeStringToFile(java.io.File arg0, java.lang.String arg1, java.nio.charset.Charset arg2, boolean arg3) throws java.io.IOException {
        // Байткод инструкций: 26
        // Вызовы методов: org.apache.commons.io.FileUtils.openOutputStream, org.apache.commons.io.IOUtils.write, java.io.OutputStream.close, org.apache.commons.io.IOUtils.closeQuietly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void writeStringToFile(java.io.File arg0, java.lang.String arg1, java.lang.String arg2, boolean arg3) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.io.Charsets.toCharset, org.apache.commons.io.FileUtils.writeStringToFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void writeStringToFile(java.io.File arg0, java.lang.String arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.charset.Charset.defaultCharset, org.apache.commons.io.FileUtils.writeStringToFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void writeStringToFile(java.io.File arg0, java.lang.String arg1, boolean arg2) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.charset.Charset.defaultCharset, org.apache.commons.io.FileUtils.writeStringToFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void write(java.io.File arg0, java.lang.CharSequence arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.charset.Charset.defaultCharset, org.apache.commons.io.FileUtils.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void write(java.io.File arg0, java.lang.CharSequence arg1, boolean arg2) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.charset.Charset.defaultCharset, org.apache.commons.io.FileUtils.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void write(java.io.File arg0, java.lang.CharSequence arg1, java.nio.charset.Charset arg2) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.FileUtils.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void write(java.io.File arg0, java.lang.CharSequence arg1, java.lang.String arg2) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.FileUtils.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void write(java.io.File arg0, java.lang.CharSequence arg1, java.nio.charset.Charset arg2, boolean arg3) throws java.io.IOException {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.CharSequence.toString, org.apache.commons.io.FileUtils.writeStringToFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void write(java.io.File arg0, java.lang.CharSequence arg1, java.lang.String arg2, boolean arg3) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.io.Charsets.toCharset, org.apache.commons.io.FileUtils.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void writeByteArrayToFile(java.io.File arg0, byte[] arg1) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.FileUtils.writeByteArrayToFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void writeByteArrayToFile(java.io.File arg0, byte[] arg1, boolean arg2) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.io.FileUtils.writeByteArrayToFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void writeByteArrayToFile(java.io.File arg0, byte[] arg1, int arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.io.FileUtils.writeByteArrayToFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void writeByteArrayToFile(java.io.File arg0, byte[] arg1, int arg2, int arg3, boolean arg4) throws java.io.IOException {
        // Байткод инструкций: 27
        // Вызовы методов: org.apache.commons.io.FileUtils.openOutputStream, java.io.OutputStream.write, java.io.OutputStream.close, org.apache.commons.io.IOUtils.closeQuietly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void writeLines(java.io.File arg0, java.lang.String arg1, java.util.Collection arg2) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.io.FileUtils.writeLines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void writeLines(java.io.File arg0, java.lang.String arg1, java.util.Collection arg2, boolean arg3) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.io.FileUtils.writeLines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void writeLines(java.io.File arg0, java.util.Collection arg1) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.io.FileUtils.writeLines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void writeLines(java.io.File arg0, java.util.Collection arg1, boolean arg2) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.io.FileUtils.writeLines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void writeLines(java.io.File arg0, java.lang.String arg1, java.util.Collection arg2, java.lang.String arg3) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.io.FileUtils.writeLines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void writeLines(java.io.File arg0, java.lang.String arg1, java.util.Collection arg2, java.lang.String arg3, boolean arg4) throws java.io.IOException {
        // Байткод инструкций: 34
        // Вызовы методов: org.apache.commons.io.FileUtils.openOutputStream, java.io.BufferedOutputStream.<init>, org.apache.commons.io.IOUtils.writeLines, java.io.BufferedOutputStream.flush, java.io.FileOutputStream.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void writeLines(java.io.File arg0, java.util.Collection arg1, java.lang.String arg2) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.io.FileUtils.writeLines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void writeLines(java.io.File arg0, java.util.Collection arg1, java.lang.String arg2, boolean arg3) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.io.FileUtils.writeLines
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void forceDelete(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 44
        // Строковые константы: "File does not exist: ", "Unable to delete file: "
        // Вызовы методов: java.io.File.isDirectory, org.apache.commons.io.FileUtils.deleteDirectory, java.io.File.exists, java.io.File.delete, java.lang.StringBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void forceDeleteOnExit(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: java.io.File.isDirectory, org.apache.commons.io.FileUtils.deleteDirectoryOnExit, java.io.File.deleteOnExit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void deleteDirectoryOnExit(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: java.io.File.exists, java.io.File.deleteOnExit, org.apache.commons.io.FileUtils.isSymlink, org.apache.commons.io.FileUtils.cleanDirectoryOnExit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void cleanDirectoryOnExit(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 40
        // Вызовы методов: org.apache.commons.io.FileUtils.verifiedListFiles, org.apache.commons.io.FileUtils.forceDeleteOnExit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void forceMkdir(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 47
        // Строковые константы: "File ", " exists and is ", "not a directory. Unable to cre..." и еще 1
        // Вызовы методов: java.io.File.exists, java.io.File.isDirectory, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void forceMkdirParent(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: java.io.File.getParentFile, org.apache.commons.io.FileUtils.forceMkdir
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long sizeOf(java.io.File arg0) {
        // Байткод инструкций: 28
        // Строковые константы: " does not exist"
        // Вызовы методов: java.io.File.exists, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.math.BigInteger sizeOfAsBigInteger(java.io.File arg0) {
        // Байткод инструкций: 29
        // Строковые константы: " does not exist"
        // Вызовы методов: java.io.File.exists, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long sizeOfDirectory(java.io.File arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.FileUtils.checkDirectory, org.apache.commons.io.FileUtils.sizeOfDirectory0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long sizeOfDirectory0(java.io.File arg0) {
        // Байткод инструкций: 50
        // Вызовы методов: java.io.File.listFiles, org.apache.commons.io.FileUtils.isSymlink, org.apache.commons.io.FileUtils.sizeOf0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long sizeOf0(java.io.File arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.io.File.isDirectory, org.apache.commons.io.FileUtils.sizeOfDirectory0, java.io.File.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.math.BigInteger sizeOfDirectoryAsBigInteger(java.io.File arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.FileUtils.checkDirectory, org.apache.commons.io.FileUtils.sizeOfDirectoryBig0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.math.BigInteger sizeOfDirectoryBig0(java.io.File arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: java.io.File.listFiles, org.apache.commons.io.FileUtils.isSymlink, org.apache.commons.io.FileUtils.sizeOfBig0, java.math.BigInteger.add
        // Доступ к полям: java.math.BigInteger.ZERO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.math.BigInteger sizeOfBig0(java.io.File arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.io.File.isDirectory, org.apache.commons.io.FileUtils.sizeOfDirectoryBig0, java.io.File.length, java.math.BigInteger.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void checkDirectory(java.io.File arg0) {
        // Байткод инструкций: 33
        // Строковые константы: " does not exist", " is not a directory"
        // Вызовы методов: java.io.File.exists, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isFileNewer(java.io.File arg0, java.io.File arg1) {
        // Байткод инструкций: 31
        // Строковые константы: "No specified reference file", "The reference file '", "' doesn't exist"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.io.File.exists, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isFileNewer(java.io.File arg0, java.util.Date arg1) {
        // Байткод инструкций: 13
        // Строковые константы: "No specified date"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.util.Date.getTime, org.apache.commons.io.FileUtils.isFileNewer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isFileNewer(java.io.File arg0, long arg1) {
        // Байткод инструкций: 25
        // Строковые константы: "No specified file"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.io.File.exists, java.io.File.lastModified
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isFileOlder(java.io.File arg0, java.io.File arg1) {
        // Байткод инструкций: 31
        // Строковые константы: "No specified reference file", "The reference file '", "' doesn't exist"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.io.File.exists, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isFileOlder(java.io.File arg0, java.util.Date arg1) {
        // Байткод инструкций: 13
        // Строковые константы: "No specified date"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.util.Date.getTime, org.apache.commons.io.FileUtils.isFileOlder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isFileOlder(java.io.File arg0, long arg1) {
        // Байткод инструкций: 25
        // Строковые константы: "No specified file"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.io.File.exists, java.io.File.lastModified
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static long checksumCRC32(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.zip.CRC32.<init>, org.apache.commons.io.FileUtils.checksum, java.util.zip.CRC32.getValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static java.util.zip.Checksum checksum(java.io.File arg0, java.util.zip.Checksum arg1) throws java.io.IOException {
        // Байткод инструкций: 41
        // Строковые константы: "Checksums can't be computed on..."
        // Вызовы методов: java.io.File.isDirectory, java.lang.IllegalArgumentException.<init>, java.io.FileInputStream.<init>, java.util.zip.CheckedInputStream.<init>, org.apache.commons.io.output.NullOutputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void moveDirectory(java.io.File arg0, java.io.File arg1) throws java.io.IOException {
        // Байткод инструкций: 134
        // Строковые константы: "Source must not be null", "Destination must not be null", "Source '" и еще 10
        // Вызовы методов: java.lang.NullPointerException.<init>, java.io.File.exists, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: java.io.File.separator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void moveDirectoryToDirectory(java.io.File arg0, java.io.File arg1, boolean arg2) throws java.io.IOException {
        // Байткод инструкций: 74
        // Строковые константы: "Source must not be null", "Destination directory must not...", "Destination directory '" и еще 4
        // Вызовы методов: java.lang.NullPointerException.<init>, java.io.File.exists, java.io.File.mkdirs, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void moveFile(java.io.File arg0, java.io.File arg1) throws java.io.IOException {
        // Байткод инструкций: 123
        // Строковые константы: "Source must not be null", "Destination must not be null", "Source '" и еще 10
        // Вызовы методов: java.lang.NullPointerException.<init>, java.io.File.exists, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void moveFileToDirectory(java.io.File arg0, java.io.File arg1, boolean arg2) throws java.io.IOException {
        // Байткод инструкций: 74
        // Строковые константы: "Source must not be null", "Destination directory must not...", "Destination directory '" и еще 4
        // Вызовы методов: java.lang.NullPointerException.<init>, java.io.File.exists, java.io.File.mkdirs, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void moveToDirectory(java.io.File arg0, java.io.File arg1, boolean arg2) throws java.io.IOException {
        // Байткод инструкций: 49
        // Строковые константы: "Source must not be null", "Destination must not be null", "Source '" и еще 1
        // Вызовы методов: java.lang.NullPointerException.<init>, java.io.File.exists, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isSymlink(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 52
        // Строковые константы: "File must not be null"
        // Вызовы методов: org.apache.commons.io.Java7Support.isAtLeastJava7, org.apache.commons.io.Java7Support.isSymLink, java.lang.NullPointerException.<init>, org.apache.commons.io.FilenameUtils.isSystemWindows, java.io.File.getParent и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isBrokenSymlink(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 39
        // Вызовы методов: java.io.File.exists, java.io.File.getCanonicalFile, java.io.File.getParentFile, org.apache.commons.io.FileUtils$1.<init>, java.io.File.listFiles
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
