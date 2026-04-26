package com.viaversion.viaversion.libs.kyori.examination.string;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/examination/string/StringExaminer.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class StringExaminer extends com.viaversion.viaversion.libs.kyori.examination.AbstractExaminer {

    // ========== ПОЛЯ ==========
    private static final java.util.function.Function DEFAULT_ESCAPER;
    private static final java.util.stream.Collector COMMA_CURLY;
    private static final java.util.stream.Collector COMMA_SQUARE;
    private final java.util.function.Function escaper;

    // ========== МЕТОДЫ ==========

    public static com.viaversion.viaversion.libs.kyori.examination.string.StringExaminer simpleEscaping() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.examination.string.StringExaminer$Instances.SIMPLE_ESCAPING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public StringExaminer(java.util.function.Function arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.examination.AbstractExaminer.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.examination.string.StringExaminer.escaper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.String array(java.lang.Object[] arg0, java.util.stream.Stream arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.stream.Stream.collect
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.examination.string.StringExaminer.COMMA_SQUARE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String collection(java.util.Collection arg0, java.util.stream.Stream arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.stream.Stream.collect
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.examination.string.StringExaminer.COMMA_SQUARE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String examinable(java.lang.String arg0, java.util.stream.Stream arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.util.stream.Stream.map, java.util.stream.Stream.collect, java.lang.StringBuilder.toString
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.examination.string.StringExaminer.COMMA_CURLY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String map(java.util.Map arg0, java.util.stream.Stream arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.stream.Stream.map, java.util.stream.Stream.collect
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.examination.string.StringExaminer.COMMA_CURLY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String nil() {
        // Байткод инструкций: 2
        // Строковые константы: "null"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String scalar(java.lang.Object arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.String.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String examine(boolean arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.String.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String examine(byte arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.String.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String examine(char arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.String.valueOf, java.util.function.Function.apply, com.viaversion.viaversion.libs.kyori.examination.string.Strings.wrapIn
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.examination.string.StringExaminer.escaper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String examine(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.String.valueOf, com.viaversion.viaversion.libs.kyori.examination.string.Strings.withSuffix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String examine(float arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.String.valueOf, com.viaversion.viaversion.libs.kyori.examination.string.Strings.withSuffix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String examine(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.String.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String examine(long arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.String.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String examine(short arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.String.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String stream(java.util.stream.Stream arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.stream.Stream.map, java.util.stream.Stream.collect
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.examination.string.StringExaminer.COMMA_SQUARE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String stream(java.util.stream.DoubleStream arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.stream.DoubleStream.mapToObj, java.util.stream.Stream.collect
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.examination.string.StringExaminer.COMMA_SQUARE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String stream(java.util.stream.IntStream arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.stream.IntStream.mapToObj, java.util.stream.Stream.collect
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.examination.string.StringExaminer.COMMA_SQUARE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String stream(java.util.stream.LongStream arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.stream.LongStream.mapToObj, java.util.stream.Stream.collect
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.examination.string.StringExaminer.COMMA_SQUARE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String examine(java.lang.String arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.examination.string.StringExaminer.nil, java.util.function.Function.apply, com.viaversion.viaversion.libs.kyori.examination.string.Strings.wrapIn
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.examination.string.StringExaminer.escaper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String array(int arg0, java.util.function.IntFunction arg1) {
        // Байткод инструкций: 41
        // Строковые константы: ", "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.util.function.IntFunction.apply, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object array(int arg0, java.util.function.IntFunction arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.examination.string.StringExaminer.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object stream(java.util.stream.LongStream arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.examination.string.StringExaminer.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object stream(java.util.stream.IntStream arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.examination.string.StringExaminer.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object stream(java.util.stream.DoubleStream arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.examination.string.StringExaminer.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object stream(java.util.stream.Stream arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.examination.string.StringExaminer.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object scalar(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.examination.string.StringExaminer.scalar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object nil() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.examination.string.StringExaminer.nil
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object map(java.util.Map arg0, java.util.stream.Stream arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.examination.string.StringExaminer.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object examinable(java.lang.String arg0, java.util.stream.Stream arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.examination.string.StringExaminer.examinable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object collection(java.util.Collection arg0, java.util.stream.Stream arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.examination.string.StringExaminer.collection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object array(java.lang.Object[] arg0, java.util.stream.Stream arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.examination.string.StringExaminer.array
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object examine(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.examination.string.StringExaminer.examine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object examine(short arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.examination.string.StringExaminer.examine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object examine(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.examination.string.StringExaminer.examine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object examine(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.examination.string.StringExaminer.examine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object examine(float arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.examination.string.StringExaminer.examine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object examine(double arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.examination.string.StringExaminer.examine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object examine(char arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.examination.string.StringExaminer.examine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object examine(byte arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.examination.string.StringExaminer.examine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object examine(boolean arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.examination.string.StringExaminer.examine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String lambda$map$2(java.util.Map$Entry arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.StringBuilder.<init>, java.util.Map$Entry.getKey, java.lang.StringBuilder.append, java.util.Map$Entry.getValue, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String lambda$examinable$1(java.util.Map$Entry arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.StringBuilder.<init>, java.util.Map$Entry.getKey, java.lang.StringBuilder.append, java.util.Map$Entry.getValue, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String lambda$static$0(java.lang.String arg0) {
        // Байткод инструкций: 23
        // Строковые константы: """, "\"", "\" и еще 11
        // Вызовы методов: java.lang.String.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.function.Function access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.examination.string.StringExaminer.DEFAULT_ESCAPER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
