package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/Streams.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class Streams {

    // ========== МЕТОДЫ ==========

    public static java.util.stream.Stream stream(java.lang.Iterable arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.util.Collection.stream, java.lang.Iterable.spliterator, java.util.stream.StreamSupport.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.stream.Stream stream(java.util.Collection arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: java.util.Collection.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.stream.Stream stream(java.util.Iterator arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Spliterators.spliteratorUnknownSize, java.util.stream.StreamSupport.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.stream.Stream stream(com.google.common.base.Optional arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.base.Optional.isPresent, com.google.common.base.Optional.get, java.util.stream.Stream.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.stream.Stream stream(java.util.Optional arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.Optional.isPresent, java.util.Optional.get, java.util.stream.Stream.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.stream.Stream concat(java.util.stream.Stream[] arg0) {
        // Байткод инструкций: 62
        // Вызовы методов: com.google.common.collect.ImmutableList$Builder.<init>, java.util.stream.Stream.isParallel, java.util.stream.Stream.spliterator, com.google.common.collect.ImmutableList$Builder.add, java.util.Spliterator.characteristics и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.stream.IntStream concat(java.util.stream.IntStream[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.stream.Stream.of, java.util.stream.Stream.flatMapToInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.stream.LongStream concat(java.util.stream.LongStream[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.stream.Stream.of, java.util.stream.Stream.flatMapToLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.stream.DoubleStream concat(java.util.stream.DoubleStream[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.stream.Stream.of, java.util.stream.Stream.flatMapToDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.stream.IntStream stream(java.util.OptionalInt arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.OptionalInt.isPresent, java.util.OptionalInt.getAsInt, java.util.stream.IntStream.of, java.util.stream.IntStream.empty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.stream.LongStream stream(java.util.OptionalLong arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.OptionalLong.isPresent, java.util.OptionalLong.getAsLong, java.util.stream.LongStream.of, java.util.stream.LongStream.empty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.stream.DoubleStream stream(java.util.OptionalDouble arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.OptionalDouble.isPresent, java.util.OptionalDouble.getAsDouble, java.util.stream.DoubleStream.of, java.util.stream.DoubleStream.empty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Optional findLast(java.util.stream.Stream arg0) {
        // Байткод инструкций: 103
        // Вызовы методов: com.google.common.collect.Streams$1OptionalState.<init>, java.util.ArrayDeque.<init>, java.util.stream.Stream.spliterator, java.util.Deque.addLast, java.util.Deque.isEmpty и другие...
        // Доступ к полям: com.google.common.collect.Streams$1OptionalState.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.OptionalInt findLast(java.util.stream.IntStream arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.stream.IntStream.boxed, com.google.common.collect.Streams.findLast, java.util.Optional.isPresent, java.util.Optional.get, java.lang.Integer.intValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.OptionalLong findLast(java.util.stream.LongStream arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.stream.LongStream.boxed, com.google.common.collect.Streams.findLast, java.util.Optional.isPresent, java.util.Optional.get, java.lang.Long.longValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.OptionalDouble findLast(java.util.stream.DoubleStream arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.stream.DoubleStream.boxed, com.google.common.collect.Streams.findLast, java.util.Optional.isPresent, java.util.Optional.get, java.lang.Double.doubleValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.stream.Stream zip(java.util.stream.Stream arg0, java.util.stream.Stream arg1, java.util.function.BiFunction arg2) {
        // Байткод инструкций: 57
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.stream.Stream.isParallel, java.util.stream.Stream.spliterator, java.util.Spliterator.characteristics, java.util.Spliterators.iterator и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.stream.Stream mapWithIndex(java.util.stream.Stream arg0, com.google.common.collect.Streams$FunctionWithIndex arg1) {
        // Байткод инструкций: 43
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.stream.Stream.isParallel, java.util.stream.Stream.spliterator, java.util.Spliterator.hasCharacteristics, java.util.Spliterators.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.stream.Stream mapWithIndex(java.util.stream.IntStream arg0, com.google.common.collect.Streams$IntFunctionWithIndex arg1) {
        // Байткод инструкций: 43
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.stream.IntStream.isParallel, java.util.stream.IntStream.spliterator, java.util.Spliterator$OfInt.hasCharacteristics, java.util.Spliterators.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.stream.Stream mapWithIndex(java.util.stream.LongStream arg0, com.google.common.collect.Streams$LongFunctionWithIndex arg1) {
        // Байткод инструкций: 43
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.stream.LongStream.isParallel, java.util.stream.LongStream.spliterator, java.util.Spliterator$OfLong.hasCharacteristics, java.util.Spliterators.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.stream.Stream mapWithIndex(java.util.stream.DoubleStream arg0, com.google.common.collect.Streams$DoubleFunctionWithIndex arg1) {
        // Байткод инструкций: 43
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.stream.DoubleStream.isParallel, java.util.stream.DoubleStream.spliterator, java.util.Spliterator$OfDouble.hasCharacteristics, java.util.Spliterators.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private Streams() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.util.stream.DoubleStream lambda$concat$3(java.util.stream.DoubleStream arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.stream.LongStream lambda$concat$2(java.util.stream.LongStream arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.stream.IntStream lambda$concat$1(java.util.stream.IntStream arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Spliterator lambda$concat$0(java.util.Spliterator arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
