package com.mojang.datafixers;

// Декомпилировано с демаппингом из: com/mojang/datafixers/DataFixerUpper.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class DataFixerUpper implements com.mojang.datafixers.DataFixer {

    // ========== ПОЛЯ ==========
    public static boolean ERRORS_ARE_FATAL;
    private static final org.apache.logging.log4j.Logger LOGGER;
    protected static final com.mojang.datafixers.functions.PointFreeRule OPTIMIZATION_RULE;
    private final it.unimi.dsi.fastutil.ints.Int2ObjectSortedMap schemas;
    private final java.util.List globalList;
    private final it.unimi.dsi.fastutil.ints.IntSortedSet fixerVersions;
    private final it.unimi.dsi.fastutil.longs.Long2ObjectMap rules;

    // ========== МЕТОДЫ ==========

    protected DataFixerUpper(it.unimi.dsi.fastutil.ints.Int2ObjectSortedMap arg0, java.util.List arg1, it.unimi.dsi.fastutil.ints.IntSortedSet arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>, it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap.<init>, it.unimi.dsi.fastutil.longs.Long2ObjectMaps.synchronize
        // Доступ к полям: com.mojang.datafixers.DataFixerUpper.rules, com.mojang.datafixers.DataFixerUpper.schemas, com.mojang.datafixers.DataFixerUpper.globalList, com.mojang.datafixers.DataFixerUpper.fixerVersions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.mojang.serialization.Dynamic update(com.mojang.datafixers.DSL$TypeReference arg0, com.mojang.serialization.Dynamic arg1, int arg2, int arg3) {
        // Байткод инструкций: 45
        // Вызовы методов: com.mojang.datafixers.DataFixerUpper.getType, com.mojang.serialization.Dynamic.getOps, com.mojang.datafixers.DataFixerUpper.getRule, com.mojang.serialization.Dynamic.getValue, com.mojang.datafixers.types.Type.readAndWrite
        // Доступ к полям: com.mojang.datafixers.DataFixerUpper.OPTIMIZATION_RULE, com.mojang.datafixers.DataFixerUpper.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.mojang.datafixers.schemas.Schema getSchema(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.mojang.datafixers.DataFixerUpper.getLowestSchemaSameVersion, it.unimi.dsi.fastutil.ints.Int2ObjectSortedMap.get
        // Доступ к полям: com.mojang.datafixers.DataFixerUpper.schemas
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.mojang.datafixers.types.Type getType(com.mojang.datafixers.DSL$TypeReference arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.mojang.datafixers.DataFixUtils.makeKey, com.mojang.datafixers.DataFixerUpper.getSchema, com.mojang.datafixers.schemas.Schema.getType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static int getLowestSchemaSameVersion(it.unimi.dsi.fastutil.ints.Int2ObjectSortedMap arg0, int arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ObjectSortedMap.firstIntKey, it.unimi.dsi.fastutil.ints.Int2ObjectSortedMap.subMap, it.unimi.dsi.fastutil.ints.Int2ObjectSortedMap.lastIntKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getLowestFixSameVersion(int arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: it.unimi.dsi.fastutil.ints.IntSortedSet.firstInt, it.unimi.dsi.fastutil.ints.IntSortedSet.subSet, it.unimi.dsi.fastutil.ints.IntSortedSet.lastInt
        // Доступ к полям: com.mojang.datafixers.DataFixerUpper.fixerVersions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected com.mojang.datafixers.TypeRewriteRule getRule(int arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: com.mojang.datafixers.TypeRewriteRule.nop, com.mojang.datafixers.DataFixUtils.makeKey, com.mojang.datafixers.DataFixerUpper.getLowestFixSameVersion, java.lang.Long.valueOf, it.unimi.dsi.fastutil.longs.Long2ObjectMap.computeIfAbsent
        // Доступ к полям: com.mojang.datafixers.DataFixerUpper.rules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected it.unimi.dsi.fastutil.ints.IntSortedSet fixerVersions() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.datafixers.DataFixerUpper.fixerVersions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.mojang.datafixers.TypeRewriteRule lambda$getRule$6(int arg0, int arg1, java.lang.Long arg2) {
        // Байткод инструкций: 41
        // Вызовы методов: com.google.common.collect.Lists.newArrayList, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.mojang.datafixers.DataFix.getVersionKey
        // Доступ к полям: com.mojang.datafixers.DataFixerUpper.globalList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.functions.PointFreeRule lambda$static$5() {
        // Байткод инструкций: 43
        // Вызовы методов: com.mojang.datafixers.functions.PointFreeRule.orElse, com.mojang.datafixers.functions.PointFreeRule.once, com.mojang.datafixers.functions.PointFreeRule.many, com.google.common.collect.ImmutableList.of, com.mojang.datafixers.functions.PointFreeRule.seq
        // Доступ к полям: com.mojang.datafixers.functions.PointFreeRule$CataFuseSame.INSTANCE, com.mojang.datafixers.functions.PointFreeRule$CataFuseDifferent.INSTANCE, com.mojang.datafixers.functions.PointFreeRule$LensAppId.INSTANCE, com.mojang.datafixers.functions.PointFreeRule$LensComp.INSTANCE, com.mojang.datafixers.functions.PointFreeRule$AppNest.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.functions.PointFreeRule lambda$null$4(com.mojang.datafixers.functions.PointFreeRule arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.functions.PointFreeRule lambda$null$3(com.mojang.datafixers.functions.PointFreeRule arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.functions.PointFreeRule lambda$null$2(com.mojang.datafixers.functions.PointFreeRule arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.functions.PointFreeRule lambda$null$1(com.mojang.datafixers.functions.PointFreeRule arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.mojang.datafixers.functions.PointFreeRule lambda$null$0(com.mojang.datafixers.functions.PointFreeRule arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
