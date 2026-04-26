package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/ReadOnlyHttpHeaders.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class ReadOnlyHttpHeaders extends io.netty.handler.codec.http.HttpHeaders {

    // ========== ПОЛЯ ==========
    private final java.lang.CharSequence[] nameValuePairs;

    // ========== МЕТОДЫ ==========

    public ReadOnlyHttpHeaders(boolean arg0, java.lang.CharSequence[] arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.handler.codec.http.HttpHeaders.<init>, io.netty.handler.codec.http.ReadOnlyHttpHeaders.newInvalidArraySizeException, io.netty.handler.codec.http.ReadOnlyHttpHeaders.validateHeaders
        // Доступ к полям: io.netty.handler.codec.http.ReadOnlyHttpHeaders.nameValuePairs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.IllegalArgumentException newInvalidArraySizeException() {
        // Байткод инструкций: 5
        // Строковые константы: "nameValuePairs must be arrays ..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void validateHeaders(java.lang.CharSequence[] arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.handler.codec.DefaultHeaders$NameValidator.validateName
        // Доступ к полям: io.netty.handler.codec.http.DefaultHttpHeaders.HttpNameValidator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.CharSequence get0(java.lang.CharSequence arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: io.netty.util.AsciiString.hashCode, io.netty.util.AsciiString.contentEqualsIgnoreCase
        // Доступ к полям: io.netty.handler.codec.http.ReadOnlyHttpHeaders.nameValuePairs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String get(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http.ReadOnlyHttpHeaders.get0, java.lang.CharSequence.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Integer getInt(java.lang.CharSequence arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.http.ReadOnlyHttpHeaders.get0, io.netty.handler.codec.CharSequenceValueConverter.convertToInt, java.lang.Integer.valueOf
        // Доступ к полям: io.netty.handler.codec.CharSequenceValueConverter.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getInt(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.handler.codec.http.ReadOnlyHttpHeaders.get0, io.netty.handler.codec.CharSequenceValueConverter.convertToInt
        // Доступ к полям: io.netty.handler.codec.CharSequenceValueConverter.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Short getShort(java.lang.CharSequence arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.http.ReadOnlyHttpHeaders.get0, io.netty.handler.codec.CharSequenceValueConverter.convertToShort, java.lang.Short.valueOf
        // Доступ к полям: io.netty.handler.codec.CharSequenceValueConverter.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public short getShort(java.lang.CharSequence arg0, short arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.handler.codec.http.ReadOnlyHttpHeaders.get0, io.netty.handler.codec.CharSequenceValueConverter.convertToShort
        // Доступ к полям: io.netty.handler.codec.CharSequenceValueConverter.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Long getTimeMillis(java.lang.CharSequence arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.http.ReadOnlyHttpHeaders.get0, io.netty.handler.codec.CharSequenceValueConverter.convertToTimeMillis, java.lang.Long.valueOf
        // Доступ к полям: io.netty.handler.codec.CharSequenceValueConverter.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long getTimeMillis(java.lang.CharSequence arg0, long arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.handler.codec.http.ReadOnlyHttpHeaders.get0, io.netty.handler.codec.CharSequenceValueConverter.convertToTimeMillis
        // Доступ к полям: io.netty.handler.codec.CharSequenceValueConverter.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.util.List getAll(java.lang.String arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: io.netty.handler.codec.http.ReadOnlyHttpHeaders.isEmpty, java.util.Collections.emptyList, io.netty.util.AsciiString.hashCode, java.util.ArrayList.<init>, io.netty.util.AsciiString.contentEqualsIgnoreCase и другие...
        // Доступ к полям: io.netty.handler.codec.http.ReadOnlyHttpHeaders.nameValuePairs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List entries() {
        // Байткод инструкций: 43
        // Вызовы методов: io.netty.handler.codec.http.ReadOnlyHttpHeaders.isEmpty, java.util.Collections.emptyList, io.netty.handler.codec.http.ReadOnlyHttpHeaders.size, java.util.ArrayList.<init>, java.lang.CharSequence.toString
        // Доступ к полям: io.netty.handler.codec.http.ReadOnlyHttpHeaders.nameValuePairs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean contains(java.lang.String arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.http.ReadOnlyHttpHeaders.get0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(java.lang.String arg0, java.lang.String arg1, boolean arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.ReadOnlyHttpHeaders.containsValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.CharSequence arg0, java.lang.CharSequence arg1, boolean arg2) {
        // Байткод инструкций: 66
        // Вызовы методов: io.netty.util.AsciiString.contentEqualsIgnoreCase, io.netty.util.AsciiString.contentEquals и другие...
        // Доступ к полям: io.netty.handler.codec.http.ReadOnlyHttpHeaders.nameValuePairs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Iterator valueStringIterator(java.lang.CharSequence arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.ReadOnlyHttpHeaders$ReadOnlyStringValueIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator valueCharSequenceIterator(java.lang.CharSequence arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.ReadOnlyHttpHeaders$ReadOnlyValueIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.ReadOnlyHttpHeaders$ReadOnlyStringIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Iterator iteratorCharSequence() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.ReadOnlyHttpHeaders$ReadOnlyIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 10
        // Доступ к полям: io.netty.handler.codec.http.ReadOnlyHttpHeaders.nameValuePairs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 6
        // Доступ к полям: io.netty.handler.codec.http.ReadOnlyHttpHeaders.nameValuePairs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.Set names() {
        // Байткод инструкций: 33
        // Вызовы методов: io.netty.handler.codec.http.ReadOnlyHttpHeaders.isEmpty, java.util.Collections.emptySet, io.netty.handler.codec.http.ReadOnlyHttpHeaders.size, java.util.LinkedHashSet.<init>, java.lang.CharSequence.toString
        // Доступ к полям: io.netty.handler.codec.http.ReadOnlyHttpHeaders.nameValuePairs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpHeaders add(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpHeaders add(java.lang.String arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpHeaders addInt(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpHeaders addShort(java.lang.CharSequence arg0, short arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpHeaders set(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpHeaders set(java.lang.String arg0, java.lang.Iterable arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpHeaders setInt(java.lang.CharSequence arg0, int arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpHeaders setShort(java.lang.CharSequence arg0, short arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpHeaders remove(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpHeaders clear() {
        // Байткод инструкций: 5
        // Строковые константы: "read only"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.CharSequence[] access$200(io.netty.handler.codec.http.ReadOnlyHttpHeaders arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.ReadOnlyHttpHeaders.nameValuePairs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
