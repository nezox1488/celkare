package com.viaversion.viaversion.rewriter;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/rewriter/EntityRewriter.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class EntityRewriter extends com.viaversion.viaversion.api.rewriter.RewriterBase implements com.viaversion.viaversion.api.rewriter.EntityRewriter {

    // ========== ПОЛЯ ==========
    private static final com.viaversion.viaversion.api.minecraft.metadata.Metadata[] EMPTY_ARRAY;
    protected final java.util.List metadataFilters;
    protected final boolean trackMappedType;
    protected com.viaversion.viaversion.api.data.Mappings typeMappings;

    // ========== МЕТОДЫ ==========

    protected EntityRewriter(com.viaversion.viaversion.api.protocol.Protocol arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.rewriter.EntityRewriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected EntityRewriter(com.viaversion.viaversion.api.protocol.Protocol arg0, boolean arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.api.rewriter.RewriterBase.<init>, java.util.ArrayList.<init>, com.viaversion.viaversion.api.protocol.Protocol.put
        // Доступ к полям: com.viaversion.viaversion.rewriter.EntityRewriter.metadataFilters, com.viaversion.viaversion.rewriter.EntityRewriter.trackMappedType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.rewriter.meta.MetaFilter$Builder filter() {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.rewriter.meta.MetaFilter$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void registerFilter(com.viaversion.viaversion.rewriter.meta.MetaFilter arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.List.contains, com.google.common.base.Preconditions.checkArgument, java.util.List.add
        // Доступ к полям: com.viaversion.viaversion.rewriter.EntityRewriter.metadataFilters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handleMetadata(int arg0, java.util.List arg1, com.viaversion.viaversion.api.connection.UserConnection arg2) {
        // Байткод инструкций: 125
        // Вызовы методов: com.viaversion.viaversion.rewriter.EntityRewriter.tracker, com.viaversion.viaversion.api.data.entity.EntityTracker.entityType, java.util.List.toArray, com.viaversion.viaversion.rewriter.EntityRewriter.callOldMetaHandler, java.util.List.remove и другие...
        // Доступ к полям: com.viaversion.viaversion.rewriter.EntityRewriter.EMPTY_ARRAY, com.viaversion.viaversion.rewriter.EntityRewriter.metadataFilters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean callOldMetaHandler(int arg0, com.viaversion.viaversion.api.minecraft.entities.EntityType arg1, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg2, java.util.List arg3, com.viaversion.viaversion.api.connection.UserConnection arg4) {
        // Байткод инструкций: 21
        // Вызовы методов: com.viaversion.viaversion.rewriter.EntityRewriter.handleMetadata, com.viaversion.viaversion.rewriter.EntityRewriter.logException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void handleMetadata(int arg0, com.viaversion.viaversion.api.minecraft.entities.EntityType arg1, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg2, java.util.List arg3, com.viaversion.viaversion.api.connection.UserConnection arg4) throws java.lang.Exception {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int newEntityId(int arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.api.data.Mappings.getNewIdOrDefault
        // Доступ к полям: com.viaversion.viaversion.rewriter.EntityRewriter.typeMappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void mapEntityType(com.viaversion.viaversion.api.minecraft.entities.EntityType arg0, com.viaversion.viaversion.api.minecraft.entities.EntityType arg1) {
        // Байткод инструкций: 19
        // Строковые константы: "EntityTypes should not be of t..."
        // Вызовы методов: java.lang.Object.getClass, com.google.common.base.Preconditions.checkArgument, com.viaversion.viaversion.api.minecraft.entities.EntityType.getId, com.viaversion.viaversion.rewriter.EntityRewriter.mapEntityType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void mapEntityType(int arg0, int arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.api.data.Int2IntMapMappings.of, com.viaversion.viaversion.api.data.Mappings.setNewId
        // Доступ к полям: com.viaversion.viaversion.rewriter.EntityRewriter.typeMappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void mapTypes(com.viaversion.viaversion.api.minecraft.entities.EntityType[] arg0, java.lang.Class arg1) {
        // Байткод инструкций: 75
        // Строковые константы: "Could not find new entity type...", "! Old type: ", ", new type: "
        // Вызовы методов: com.viaversion.viaversion.api.data.Int2IntMapMappings.of, com.viaversion.viaversion.api.minecraft.entities.EntityType.name, java.lang.Enum.valueOf, com.viaversion.viaversion.api.minecraft.entities.EntityType.getId, com.viaversion.viaversion.api.data.Mappings.setNewId и другие...
        // Доступ к полям: com.viaversion.viaversion.rewriter.EntityRewriter.typeMappings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void mapTypes() {
        // Байткод инструкций: 25
        // Строковые константы: "Type mappings have already bee...", "Protocol does not have entity ..."
        // Вызовы методов: com.google.common.base.Preconditions.checkArgument, com.viaversion.viaversion.api.protocol.Protocol.getMappingData, com.viaversion.viaversion.api.data.MappingData.getEntityMappings, com.google.common.base.Preconditions.checkNotNull, com.viaversion.viaversion.api.data.FullMappings.mappings
        // Доступ к полям: com.viaversion.viaversion.rewriter.EntityRewriter.typeMappings, com.viaversion.viaversion.rewriter.EntityRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerMetaTypeHandler(com.viaversion.viaversion.api.minecraft.metadata.MetaType arg0, com.viaversion.viaversion.api.minecraft.metadata.MetaType arg1, com.viaversion.viaversion.api.minecraft.metadata.MetaType arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.rewriter.EntityRewriter.filter, com.viaversion.viaversion.rewriter.meta.MetaFilter$Builder.handler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerTracker(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.rewriter.EntityRewriter$1.<init>, com.viaversion.viaversion.api.protocol.Protocol.registerClientbound
        // Доступ к полям: com.viaversion.viaversion.rewriter.EntityRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerTrackerWithData(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0, com.viaversion.viaversion.api.minecraft.entities.EntityType arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.rewriter.EntityRewriter$2.<init>, com.viaversion.viaversion.api.protocol.Protocol.registerClientbound
        // Доступ к полям: com.viaversion.viaversion.rewriter.EntityRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerTrackerWithData1_19(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0, com.viaversion.viaversion.api.minecraft.entities.EntityType arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.rewriter.EntityRewriter$3.<init>, com.viaversion.viaversion.api.protocol.Protocol.registerClientbound
        // Доступ к полям: com.viaversion.viaversion.rewriter.EntityRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerTracker(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0, com.viaversion.viaversion.api.minecraft.entities.EntityType arg1, com.viaversion.viaversion.api.type.Type arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.rewriter.EntityRewriter$4.<init>, com.viaversion.viaversion.api.protocol.Protocol.registerClientbound
        // Доступ к полям: com.viaversion.viaversion.rewriter.EntityRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerTracker(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0, com.viaversion.viaversion.api.minecraft.entities.EntityType arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.rewriter.EntityRewriter.registerTracker
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.VAR_INT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerRemoveEntities(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.rewriter.EntityRewriter$5.<init>, com.viaversion.viaversion.api.protocol.Protocol.registerClientbound
        // Доступ к полям: com.viaversion.viaversion.rewriter.EntityRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerRemoveEntity(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.rewriter.EntityRewriter$6.<init>, com.viaversion.viaversion.api.protocol.Protocol.registerClientbound
        // Доступ к полям: com.viaversion.viaversion.rewriter.EntityRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerMetadataRewriter(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0, com.viaversion.viaversion.api.type.Type arg1, com.viaversion.viaversion.api.type.Type arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.rewriter.EntityRewriter$7.<init>, com.viaversion.viaversion.api.protocol.Protocol.registerClientbound
        // Доступ к полям: com.viaversion.viaversion.rewriter.EntityRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerMetadataRewriter(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0, com.viaversion.viaversion.api.type.Type arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.rewriter.EntityRewriter.registerMetadataRewriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.protocol.remapper.PacketHandler trackerHandler() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.rewriter.EntityRewriter.trackerAndRewriterHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.protocol.remapper.PacketHandler playerTrackerHandler() {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.protocol.remapper.PacketHandler worldDataTrackerHandler(int arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.protocol.remapper.PacketHandler worldDataTrackerHandlerByKey() {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.protocol.remapper.PacketHandler biomeSizeTracker() {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.protocol.remapper.PacketHandler dimensionDataHandler() {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.protocol.remapper.PacketHandler trackerAndRewriterHandler(com.viaversion.viaversion.api.type.Type arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.protocol.remapper.PacketHandler trackerAndRewriterHandler(com.viaversion.viaversion.api.type.Type arg0, com.viaversion.viaversion.api.minecraft.entities.EntityType arg1) {
        // Байткод инструкций: 5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.protocol.remapper.PacketHandler objectTrackerHandler() {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.viaversion.viaversion.api.minecraft.metadata.Metadata metaByIndex(int arg0, java.util.List arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.api.minecraft.metadata.Metadata.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void rewriteParticle(com.viaversion.viaversion.api.type.types.Particle arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: com.viaversion.viaversion.api.protocol.Protocol.getMappingData, com.viaversion.viaversion.api.data.MappingData.getParticleMappings, com.viaversion.viaversion.api.type.types.Particle.getId, com.viaversion.viaversion.api.data.ParticleMappings.isBlockParticle, com.viaversion.viaversion.api.type.types.Particle.getArguments и другие...
        // Доступ к полям: com.viaversion.viaversion.rewriter.EntityRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void logException(java.lang.Exception arg0, com.viaversion.viaversion.api.minecraft.entities.EntityType arg1, java.util.List arg2, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg3) {
        // Байткод инструкций: 56
        // Строковые константы: "An error occurred in metadata ...", " for ", "untracked" и еще 4
        // Вызовы методов: com.viaversion.viaversion.api.Via.getConfig, com.viaversion.viaversion.api.configuration.ViaVersionConfig.isSuppressMetadataErrors, com.viaversion.viaversion.api.Via.getManager, com.viaversion.viaversion.api.ViaManager.isDebug, com.viaversion.viaversion.api.Via.getPlatform и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$objectTrackerHandler$8(com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg0) throws java.lang.Exception {
        // Байткод инструкций: 26
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.get, java.lang.Integer.intValue, java.lang.Byte.byteValue, com.viaversion.viaversion.rewriter.EntityRewriter.objectTypeFromId, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.user
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.VAR_INT, com.viaversion.viaversion.api.type.Type.BYTE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$trackerAndRewriterHandler$7(com.viaversion.viaversion.api.minecraft.entities.EntityType arg0, com.viaversion.viaversion.api.type.Type arg1, com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg2) throws java.lang.Exception {
        // Байткод инструкций: 28
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.get, java.lang.Integer.intValue, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.user, com.viaversion.viaversion.rewriter.EntityRewriter.tracker, com.viaversion.viaversion.api.data.entity.EntityTracker.addEntity
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.VAR_INT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$trackerAndRewriterHandler$6(com.viaversion.viaversion.api.type.Type arg0, com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg1) throws java.lang.Exception {
        // Байткод инструкций: 60
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.get, java.lang.Integer.intValue, com.viaversion.viaversion.rewriter.EntityRewriter.newEntityId, java.lang.Integer.valueOf, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.set и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.VAR_INT, com.viaversion.viaversion.rewriter.EntityRewriter.trackMappedType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$dimensionDataHandler$5(com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg0) throws java.lang.Exception {
        // Байткод инструкций: 62
        // Строковые константы: "minecraft:dimension_type", "value", "element" и еще 1
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.get, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.get, com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag.size, java.util.HashMap.<init>, com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag.iterator и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.NBT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$biomeSizeTracker$4(com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg0) throws java.lang.Exception {
        // Байткод инструкций: 24
        // Строковые константы: "minecraft:worldgen/biome", "value"
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.get, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.get, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.user, com.viaversion.viaversion.rewriter.EntityRewriter.tracker, com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag.size
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.NBT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$worldDataTrackerHandlerByKey$3(com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg0) throws java.lang.Exception {
        // Байткод инструкций: 73
        // Строковые константы: "Dimension data missing for dim...", ", falling back to overworld", "minecraft:overworld" и еще 1
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.user, com.viaversion.viaversion.rewriter.EntityRewriter.tracker, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.get, com.viaversion.viaversion.api.data.entity.EntityTracker.dimensionData, com.viaversion.viaversion.api.Via.getPlatform и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.STRING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$worldDataTrackerHandler$2(int arg0, com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg1) throws java.lang.Exception {
        // Байткод инструкций: 91
        // Строковые константы: "height", "Height missing in dimension da...", "min_y" и еще 1
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.user, com.viaversion.viaversion.rewriter.EntityRewriter.tracker, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.get, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.get, com.viaversion.viaversion.libs.opennbt.tag.builtin.IntTag.asInt и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.NBT, com.viaversion.viaversion.api.type.Type.STRING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$playerTrackerHandler$1(com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg0) throws java.lang.Exception {
        // Байткод инструкций: 21
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.user, com.viaversion.viaversion.rewriter.EntityRewriter.tracker, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.get, java.lang.Integer.intValue, com.viaversion.viaversion.api.data.entity.EntityTracker.setClientEntityId
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.INT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$registerMetaTypeHandler$0(com.viaversion.viaversion.api.minecraft.metadata.MetaType arg0, com.viaversion.viaversion.api.minecraft.metadata.MetaType arg1, com.viaversion.viaversion.api.minecraft.metadata.MetaType arg2, com.viaversion.viaversion.rewriter.meta.MetaHandlerEvent arg3, com.viaversion.viaversion.api.minecraft.metadata.Metadata arg4) {
        // Байткод инструкций: 50
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.metadata.Metadata.metaType, com.viaversion.viaversion.api.protocol.Protocol.getItemRewriter, com.viaversion.viaversion.api.minecraft.metadata.Metadata.value, com.viaversion.viaversion.api.rewriter.ItemRewriter.handleItemToClient, java.lang.Integer.intValue
        // Доступ к полям: com.viaversion.viaversion.rewriter.EntityRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.viaversion.viaversion.api.protocol.Protocol access$000(com.viaversion.viaversion.rewriter.EntityRewriter arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.rewriter.EntityRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viaversion.api.protocol.Protocol access$100(com.viaversion.viaversion.rewriter.EntityRewriter arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.rewriter.EntityRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
