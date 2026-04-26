package com.viaversion.viaversion.protocols.protocol1_14to1_13_2.metadata;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_14to1_13_2/metadata/MetadataRewriter1_14To1_13_2.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class MetadataRewriter1_14To1_13_2 extends com.viaversion.viaversion.rewriter.EntityRewriter {

    // ========== МЕТОДЫ ==========

    public MetadataRewriter1_14To1_13_2(com.viaversion.viaversion.protocols.protocol1_14to1_13_2.Protocol1_14To1_13_2 arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.rewriter.EntityRewriter.<init>, com.viaversion.viaversion.api.minecraft.entities.Entity1_13Types$EntityType.values, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.metadata.MetadataRewriter1_14To1_13_2.mapTypes, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.metadata.MetadataRewriter1_14To1_13_2.mapEntityType
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.entities.Entity1_13Types$EntityType.OCELOT, com.viaversion.viaversion.api.minecraft.entities.Entity1_14Types.CAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void handleMetadata(int arg0, com.viaversion.viaversion.api.minecraft.entities.EntityType arg1, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg2, java.util.List arg3, com.viaversion.viaversion.api.connection.UserConnection arg4) throws java.lang.Exception {
        // Байткод инструкций: 592
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.metadata.Metadata.metaType, com.viaversion.viaversion.api.minecraft.metadata.MetaType.typeId, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_14.byId, com.viaversion.viaversion.api.minecraft.metadata.Metadata.setMetaType, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.metadata.MetadataRewriter1_14To1_13_2.tracker и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.types.version.Types1_14.META_TYPES, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_14.itemType, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.metadata.MetadataRewriter1_14To1_13_2.protocol, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_14.blockStateType, com.viaversion.viaversion.api.minecraft.metadata.types.MetaTypes1_14.particleType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.minecraft.entities.EntityType typeFromId(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.entities.Entity1_14Types.getTypeFromId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isSneaking(byte arg0) {
        // Байткод инструкций: 10
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isSwimming(byte arg0) {
        // Байткод инструкций: 10
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static int getNewProfessionId(int arg0) {
        // Байткод инструкций: 23
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static boolean isFallFlying(int arg0) {
        // Байткод инструкций: 10
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int recalculatePlayerPose(int arg0, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.storage.EntityTracker1_14 arg1) {
        // Байткод инструкций: 44
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_14to1_13_2.storage.EntityTracker1_14.getEntityFlags, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.metadata.MetadataRewriter1_14To1_13_2.isFallFlying, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.storage.EntityTracker1_14.isSleeping, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.metadata.MetadataRewriter1_14To1_13_2.isSwimming, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.storage.EntityTracker1_14.isRiptide
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
