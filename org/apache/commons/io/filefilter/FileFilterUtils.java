package org.apache.commons.io.filefilter;

// Декомпилировано с демаппингом из: org/apache/commons/io/filefilter/FileFilterUtils.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class FileFilterUtils {

    // ========== ПОЛЯ ==========
    private static final org.apache.commons.io.filefilter.IOFileFilter cvsFilter;
    private static final org.apache.commons.io.filefilter.IOFileFilter svnFilter;

    // ========== МЕТОДЫ ==========

    public FileFilterUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.io.File[] filter(org.apache.commons.io.filefilter.IOFileFilter arg0, java.io.File[] arg1) {
        // Байткод инструкций: 60
        // Строковые константы: "file filter is null", "file array contains null"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.util.ArrayList.<init>, org.apache.commons.io.filefilter.IOFileFilter.accept, java.util.List.add, java.util.List.size и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.io.File[] filter(org.apache.commons.io.filefilter.IOFileFilter arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.io.filefilter.FileFilterUtils.filterList, java.util.List.size, java.util.List.toArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List filterList(org.apache.commons.io.filefilter.IOFileFilter arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.ArrayList.<init>, org.apache.commons.io.filefilter.FileFilterUtils.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List filterList(org.apache.commons.io.filefilter.IOFileFilter arg0, java.io.File[] arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.io.filefilter.FileFilterUtils.filter, java.util.Arrays.asList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Set filterSet(org.apache.commons.io.filefilter.IOFileFilter arg0, java.io.File[] arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.io.filefilter.FileFilterUtils.filter, java.util.Arrays.asList, java.util.HashSet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Set filterSet(org.apache.commons.io.filefilter.IOFileFilter arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.HashSet.<init>, org.apache.commons.io.filefilter.FileFilterUtils.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Collection filter(org.apache.commons.io.filefilter.IOFileFilter arg0, java.lang.Iterable arg1, java.util.Collection arg2) {
        // Байткод инструкций: 42
        // Строковые константы: "file filter is null", "file collection contains null"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.commons.io.filefilter.IOFileFilter.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.io.filefilter.IOFileFilter prefixFileFilter(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.filefilter.PrefixFileFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.io.filefilter.IOFileFilter prefixFileFilter(java.lang.String arg0, org.apache.commons.io.IOCase arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.filefilter.PrefixFileFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.io.filefilter.IOFileFilter suffixFileFilter(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.filefilter.SuffixFileFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.io.filefilter.IOFileFilter suffixFileFilter(java.lang.String arg0, org.apache.commons.io.IOCase arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.filefilter.SuffixFileFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.io.filefilter.IOFileFilter nameFileFilter(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.filefilter.NameFileFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.io.filefilter.IOFileFilter nameFileFilter(java.lang.String arg0, org.apache.commons.io.IOCase arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.filefilter.NameFileFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.io.filefilter.IOFileFilter directoryFileFilter() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.commons.io.filefilter.DirectoryFileFilter.DIRECTORY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.io.filefilter.IOFileFilter fileFileFilter() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.commons.io.filefilter.FileFileFilter.FILE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.io.filefilter.IOFileFilter andFileFilter(org.apache.commons.io.filefilter.IOFileFilter arg0, org.apache.commons.io.filefilter.IOFileFilter arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.filefilter.AndFileFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.io.filefilter.IOFileFilter orFileFilter(org.apache.commons.io.filefilter.IOFileFilter arg0, org.apache.commons.io.filefilter.IOFileFilter arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.filefilter.OrFileFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.io.filefilter.IOFileFilter and(org.apache.commons.io.filefilter.IOFileFilter[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.filefilter.FileFilterUtils.toList, org.apache.commons.io.filefilter.AndFileFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.io.filefilter.IOFileFilter method4(org.apache.commons.io.filefilter.IOFileFilter[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.filefilter.FileFilterUtils.toList, org.apache.commons.io.filefilter.OrFileFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List toList(org.apache.commons.io.filefilter.IOFileFilter[] arg0) {
        // Байткод инструкций: 51
        // Строковые константы: "The filters must not be null", "The filter[", "] is null"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.util.ArrayList.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.io.filefilter.IOFileFilter notFileFilter(org.apache.commons.io.filefilter.IOFileFilter arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.filefilter.NotFileFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.io.filefilter.IOFileFilter trueFileFilter() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.commons.io.filefilter.TrueFileFilter.TRUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.io.filefilter.IOFileFilter falseFileFilter() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.commons.io.filefilter.FalseFileFilter.FALSE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.io.filefilter.IOFileFilter asFileFilter(java.io.FileFilter arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.filefilter.DelegateFileFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.io.filefilter.IOFileFilter asFileFilter(java.io.FilenameFilter arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.filefilter.DelegateFileFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.io.filefilter.IOFileFilter ageFileFilter(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.filefilter.AgeFileFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.io.filefilter.IOFileFilter ageFileFilter(long arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.filefilter.AgeFileFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.io.filefilter.IOFileFilter ageFileFilter(java.util.Date arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.filefilter.AgeFileFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.io.filefilter.IOFileFilter ageFileFilter(java.util.Date arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.filefilter.AgeFileFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.io.filefilter.IOFileFilter ageFileFilter(java.io.File arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.filefilter.AgeFileFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.io.filefilter.IOFileFilter ageFileFilter(java.io.File arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.filefilter.AgeFileFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.io.filefilter.IOFileFilter sizeFileFilter(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.filefilter.SizeFileFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.io.filefilter.IOFileFilter sizeFileFilter(long arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.filefilter.SizeFileFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.io.filefilter.IOFileFilter sizeRangeFileFilter(long arg0, long arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.commons.io.filefilter.SizeFileFilter.<init>, org.apache.commons.io.filefilter.AndFileFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.io.filefilter.IOFileFilter magicNumberFileFilter(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.filefilter.MagicNumberFileFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.io.filefilter.IOFileFilter magicNumberFileFilter(java.lang.String arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.filefilter.MagicNumberFileFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.io.filefilter.IOFileFilter magicNumberFileFilter(byte[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.io.filefilter.MagicNumberFileFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.io.filefilter.IOFileFilter magicNumberFileFilter(byte[] arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.filefilter.MagicNumberFileFilter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.io.filefilter.IOFileFilter makeCVSAware(org.apache.commons.io.filefilter.IOFileFilter arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.commons.io.filefilter.FileFilterUtils.and
        // Доступ к полям: org.apache.commons.io.filefilter.FileFilterUtils.cvsFilter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.io.filefilter.IOFileFilter makeSVNAware(org.apache.commons.io.filefilter.IOFileFilter arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.commons.io.filefilter.FileFilterUtils.and
        // Доступ к полям: org.apache.commons.io.filefilter.FileFilterUtils.svnFilter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.io.filefilter.IOFileFilter makeDirectoryOnly(org.apache.commons.io.filefilter.IOFileFilter arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.io.filefilter.AndFileFilter.<init>
        // Доступ к полям: org.apache.commons.io.filefilter.DirectoryFileFilter.DIRECTORY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.io.filefilter.IOFileFilter makeFileOnly(org.apache.commons.io.filefilter.IOFileFilter arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.io.filefilter.AndFileFilter.<init>
        // Доступ к полям: org.apache.commons.io.filefilter.FileFileFilter.FILE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
