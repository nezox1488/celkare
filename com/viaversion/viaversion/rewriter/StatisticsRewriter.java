package com.viaversion.viaversion.rewriter;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/rewriter/StatisticsRewriter.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class StatisticsRewriter {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.api.protocol.Protocol protocol;
    private final int customStatsCategory = 8;

    // ========== МЕТОДЫ ==========

    public StatisticsRewriter(com.viaversion.viaversion.api.protocol.Protocol arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.rewriter.StatisticsRewriter.customStatsCategory, com.viaversion.viaversion.rewriter.StatisticsRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void register(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.rewriter.StatisticsRewriter$1.<init>, com.viaversion.viaversion.api.protocol.Protocol.registerClientbound
        // Доступ к полям: com.viaversion.viaversion.rewriter.StatisticsRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.viaversion.viaversion.rewriter.IdRewriteFunction getRewriter(com.viaversion.viaversion.api.minecraft.RegistryType arg0) {
        // Байткод инструкций: 56
        // Строковые константы: "Unknown registry type in stati..."
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.RegistryType.ordinal, com.viaversion.viaversion.api.protocol.Protocol.getMappingData, com.viaversion.viaversion.api.data.MappingData.getBlockMappings, com.viaversion.viaversion.api.data.MappingData.getItemMappings, com.viaversion.viaversion.api.protocol.Protocol.getEntityRewriter и другие...
        // Доступ к полям: com.viaversion.viaversion.rewriter.StatisticsRewriter$2.$SwitchMap$com$viaversion$viaversion$api$minecraft$RegistryType, com.viaversion.viaversion.rewriter.StatisticsRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.minecraft.RegistryType getRegistryTypeForStatistic(int arg0) {
        // Байткод инструкций: 14
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.RegistryType.BLOCK, com.viaversion.viaversion.api.minecraft.RegistryType.ITEM, com.viaversion.viaversion.api.minecraft.RegistryType.ENTITY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int lambda$getRewriter$2(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.api.protocol.Protocol.getEntityRewriter, com.viaversion.viaversion.api.rewriter.EntityRewriter.newEntityId
        // Доступ к полям: com.viaversion.viaversion.rewriter.StatisticsRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int lambda$getRewriter$1(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.api.protocol.Protocol.getMappingData, com.viaversion.viaversion.api.data.MappingData.getNewItemId
        // Доступ к полям: com.viaversion.viaversion.rewriter.StatisticsRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int lambda$getRewriter$0(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.api.protocol.Protocol.getMappingData, com.viaversion.viaversion.api.data.MappingData.getNewBlockId
        // Доступ к полям: com.viaversion.viaversion.rewriter.StatisticsRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static com.viaversion.viaversion.api.protocol.Protocol access$000(com.viaversion.viaversion.rewriter.StatisticsRewriter arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.rewriter.StatisticsRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
