package com.viaversion.viabackwards.api.rewriters;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/api/rewriters/EntityRewriterBase.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class EntityRewriterBase extends com.viaversion.viaversion.rewriter.EntityRewriter {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap entityDataMappings;
    private final com.viaversion.viaversion.api.minecraft.metadata.MetaType displayNameMetaType;
    private final com.viaversion.viaversion.api.minecraft.metadata.MetaType displayVisibilityMetaType;
    private final int displayNameIndex;
    private final int displayVisibilityIndex;

    // ========== МЕТОДЫ ==========

    EntityRewriterBase(com.viaversion.viabackwards.api.BackwardsProtocol arg0, com.viaversion.viaversion.api.minecraft.metadata.MetaType arg1, int arg2, com.viaversion.viaversion.api.minecraft.metadata.MetaType arg3, int arg4) {
        // Байткод инструкций: 22
        // Вызовы методов: com.viaversion.viaversion.rewriter.EntityRewriter.<init>, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.<init>
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.EntityRewriterBase.entityDataMappings, com.viaversion.viabackwards.api.rewriters.EntityRewriterBase.displayNameMetaType, com.viaversion.viabackwards.api.rewriters.EntityRewriterBase.displayNameIndex, com.viaversion.viabackwards.api.rewriters.EntityRewriterBase.displayVisibilityMetaType, com.viaversion.viabackwards.api.rewriters.EntityRewriterBase.displayVisibilityIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handleMetadata(int arg0, java.util.List arg1, com.viaversion.viaversion.api.connection.UserConnection arg2) {
        // Байткод инструкций: 87
        // Вызовы методов: com.viaversion.viaversion.rewriter.EntityRewriter.handleMetadata, com.viaversion.viabackwards.api.rewriters.EntityRewriterBase.tracker, com.viaversion.viaversion.api.data.entity.EntityTracker.entityType, com.viaversion.viabackwards.api.rewriters.EntityRewriterBase.entityDataForType, com.viaversion.viabackwards.api.rewriters.EntityRewriterBase.getMeta и другие...
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.EntityRewriterBase.displayNameIndex, com.viaversion.viabackwards.api.rewriters.EntityRewriterBase.displayNameMetaType, com.viaversion.viabackwards.api.rewriters.EntityRewriterBase.displayVisibilityIndex, com.viaversion.viabackwards.api.rewriters.EntityRewriterBase.displayVisibilityMetaType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.viaversion.viaversion.api.minecraft.metadata.Metadata getMeta(int arg0, java.util.List arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.api.minecraft.metadata.Metadata.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void removeMeta(int arg0, java.util.List arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.List.removeIf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean hasData(com.viaversion.viaversion.api.minecraft.entities.EntityType arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.entities.EntityType.getId, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.containsKey
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.EntityRewriterBase.entityDataMappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected com.viaversion.viabackwards.api.entities.storage.EntityData entityDataForType(com.viaversion.viaversion.api.minecraft.entities.EntityType arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.entities.EntityType.getId, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.get
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.EntityRewriterBase.entityDataMappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.viaversion.viaversion.api.data.entity.StoredEntityData storedEntityData(com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent.user, com.viaversion.viabackwards.api.rewriters.EntityRewriterBase.tracker, com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent.entityId, com.viaversion.viaversion.api.data.entity.EntityTracker.entityData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.viaversion.viabackwards.api.entities.storage.EntityData mapEntityTypeWithData(com.viaversion.viaversion.api.minecraft.entities.EntityType arg0, com.viaversion.viaversion.api.minecraft.entities.EntityType arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: java.lang.Object.getClass, com.google.common.base.Preconditions.checkArgument, com.viaversion.viaversion.api.minecraft.entities.EntityType.getId, com.viaversion.viabackwards.api.rewriters.EntityRewriterBase.newEntityId, com.viaversion.viabackwards.api.entities.storage.EntityData.<init>
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.EntityRewriterBase.protocol, com.viaversion.viabackwards.api.rewriters.EntityRewriterBase.entityDataMappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void mapTypes(com.viaversion.viaversion.api.minecraft.entities.EntityType[] arg0, java.lang.Class arg1) {
        // Байткод инструкций: 45
        // Вызовы методов: com.viaversion.viaversion.api.data.Int2IntMapMappings.of, com.viaversion.viaversion.api.minecraft.entities.EntityType.name, java.lang.Enum.valueOf, com.viaversion.viaversion.api.minecraft.entities.EntityType.getId, com.viaversion.viaversion.api.data.Mappings.setNewId
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.EntityRewriterBase.typeMappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerMetaTypeHandler(com.viaversion.viaversion.api.minecraft.metadata.MetaType arg0, com.viaversion.viaversion.api.minecraft.metadata.MetaType arg1, com.viaversion.viaversion.api.minecraft.metadata.MetaType arg2, com.viaversion.viaversion.api.minecraft.metadata.MetaType arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.EntityRewriterBase.filter, com.viaversion.viaversion.rewriter.meta.MetaFilter$Builder.handler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.viaversion.viaversion.api.protocol.remapper.PacketHandler getTrackerHandler(com.viaversion.viaversion.api.type.Type arg0, int arg1) {
        // Байткод инструкций: 5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.viaversion.viaversion.api.protocol.remapper.PacketHandler getTrackerHandler() {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.EntityRewriterBase.getTrackerHandler
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.VAR_INT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.viaversion.viaversion.api.protocol.remapper.PacketHandler getTrackerHandler(com.viaversion.viaversion.api.minecraft.entities.EntityType arg0, com.viaversion.viaversion.api.type.Type arg1) {
        // Байткод инструкций: 5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.viaversion.viaversion.api.protocol.remapper.PacketHandler getDimensionHandler(int arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void lambda$getDimensionHandler$4(int arg0, com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg1) throws java.lang.Exception {
        // Байткод инструкций: 17
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.user, com.viaversion.viaversion.api.connection.UserConnection.get, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.get, java.lang.Integer.intValue, com.viaversion.viaversion.protocols.protocol1_9_3to1_9_1_2.storage.ClientWorld.setEnvironment
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.INT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$getTrackerHandler$3(com.viaversion.viaversion.api.type.Type arg0, com.viaversion.viaversion.api.minecraft.entities.EntityType arg1, com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg2) throws java.lang.Exception {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.user, com.viaversion.viabackwards.api.rewriters.EntityRewriterBase.tracker, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.get, java.lang.Integer.intValue, com.viaversion.viaversion.api.data.entity.EntityTracker.addEntity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$getTrackerHandler$2(com.viaversion.viaversion.api.type.Type arg0, int arg1, com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg2) throws java.lang.Exception {
        // Байткод инструкций: 22
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.get, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.user, com.viaversion.viabackwards.api.rewriters.EntityRewriterBase.tracker, java.lang.Integer.intValue, java.lang.Number.intValue
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.VAR_INT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$registerMetaTypeHandler$1(com.viaversion.viaversion.api.minecraft.metadata.MetaType arg0, com.viaversion.viaversion.api.minecraft.metadata.MetaType arg1, com.viaversion.viaversion.api.minecraft.metadata.MetaType arg2, com.viaversion.viaversion.api.minecraft.metadata.MetaType arg3, com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent arg4, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg5) {
        // Байткод инструкций: 71
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.metadata.Metadata.metaType, com.viaversion.viabackwards.api.BackwardsProtocol.getItemRewriter, com.viaversion.viaversion.api.minecraft.metadata.Metadata.value, com.viaversion.viaversion.api.rewriter.ItemRewriter.handleItemToClient, java.lang.Integer.intValue и другие...
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.EntityRewriterBase.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean lambda$removeMeta$0(int arg0, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.metadata.Metadata.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
