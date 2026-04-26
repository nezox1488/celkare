package com.viaversion.viaversion.rewriter;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/rewriter/TagRewriter.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class TagRewriter {

    // ========== ПОЛЯ ==========
    private static final int[] EMPTY_ARRAY;
    private final com.viaversion.viaversion.api.protocol.Protocol protocol;
    private final java.util.Map newTags;
    private final java.util.Map toRename;
    private final java.util.Set toRemove;

    // ========== МЕТОДЫ ==========

    public TagRewriter(com.viaversion.viaversion.api.protocol.Protocol arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.Object.<init>, java.util.EnumMap.<init>, java.util.HashSet.<init>
        // Доступ к полям: com.viaversion.viaversion.rewriter.TagRewriter.newTags, com.viaversion.viaversion.rewriter.TagRewriter.toRename, com.viaversion.viaversion.rewriter.TagRewriter.toRemove, com.viaversion.viaversion.rewriter.TagRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void loadFromMappingData() {
        // Байткод инструкций: 34
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.RegistryType.getValues, com.viaversion.viaversion.api.protocol.Protocol.getMappingData, com.viaversion.viaversion.api.data.MappingData.getTags, com.viaversion.viaversion.rewriter.TagRewriter.getOrComputeNewTags, java.util.List.addAll
        // Доступ к полям: com.viaversion.viaversion.rewriter.TagRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeTags(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Set.add
        // Доступ к полям: com.viaversion.viaversion.rewriter.TagRewriter.toRemove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void renameTag(com.viaversion.viaversion.api.minecraft.RegistryType arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Map.computeIfAbsent, java.util.Map.put
        // Доступ к полям: com.viaversion.viaversion.rewriter.TagRewriter.toRename
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addEmptyTag(com.viaversion.viaversion.api.minecraft.RegistryType arg0, java.lang.String arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.rewriter.TagRewriter.getOrComputeNewTags, com.viaversion.viaversion.api.minecraft.TagData.<init>, java.util.List.add
        // Доступ к полям: com.viaversion.viaversion.rewriter.TagRewriter.EMPTY_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addEmptyTags(com.viaversion.viaversion.api.minecraft.RegistryType arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: com.viaversion.viaversion.rewriter.TagRewriter.getOrComputeNewTags, com.viaversion.viaversion.api.minecraft.TagData.<init>, java.util.List.add
        // Доступ к полям: com.viaversion.viaversion.rewriter.TagRewriter.EMPTY_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addEntityTag(java.lang.String arg0, com.viaversion.viaversion.api.minecraft.entities.EntityType[] arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.entities.EntityType.getId, com.viaversion.viaversion.rewriter.TagRewriter.addTagRaw
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.RegistryType.ENTITY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addTag(com.viaversion.viaversion.api.minecraft.RegistryType arg0, java.lang.String arg1, int[] arg2) {
        // Байткод инструкций: 37
        // Вызовы методов: com.viaversion.viaversion.rewriter.TagRewriter.getOrComputeNewTags, com.viaversion.viaversion.rewriter.TagRewriter.getRewriter, com.viaversion.viaversion.rewriter.IdRewriteFunction.rewrite, com.viaversion.viaversion.api.minecraft.TagData.<init>, java.util.List.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addTagRaw(com.viaversion.viaversion.api.minecraft.RegistryType arg0, java.lang.String arg1, int[] arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.rewriter.TagRewriter.getOrComputeNewTags, com.viaversion.viaversion.api.minecraft.TagData.<init>, java.util.List.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void register(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0, com.viaversion.viaversion.api.minecraft.RegistryType arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.rewriter.TagRewriter$1.<init>, com.viaversion.viaversion.api.protocol.Protocol.registerClientbound
        // Доступ к полям: com.viaversion.viaversion.rewriter.TagRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerGeneric(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.rewriter.TagRewriter$2.<init>, com.viaversion.viaversion.api.protocol.Protocol.registerClientbound
        // Доступ к полям: com.viaversion.viaversion.rewriter.TagRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.protocol.remapper.PacketHandler getHandler(com.viaversion.viaversion.api.minecraft.RegistryType arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.protocol.remapper.PacketHandler getGenericHandler() {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void handle(com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg0, com.viaversion.viaversion.rewriter.IdRewriteFunction arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.rewriter.TagRewriter.handle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handle(com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg0, com.viaversion.viaversion.rewriter.IdRewriteFunction arg1, java.util.List arg2, java.util.Map arg3) throws java.lang.Exception {
        // Байткод инструкций: 132
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.read, java.lang.Integer.intValue, java.util.List.size, java.lang.Integer.valueOf, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.write и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.VAR_INT, com.viaversion.viaversion.api.type.Type.STRING, com.viaversion.viaversion.api.type.Type.VAR_INT_ARRAY_PRIMITIVE, com.viaversion.viaversion.rewriter.TagRewriter.EMPTY_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List getNewTags(com.viaversion.viaversion.api.minecraft.RegistryType arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: com.viaversion.viaversion.rewriter.TagRewriter.newTags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getOrComputeNewTags(com.viaversion.viaversion.api.minecraft.RegistryType arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Map.computeIfAbsent
        // Доступ к полям: com.viaversion.viaversion.rewriter.TagRewriter.newTags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.rewriter.IdRewriteFunction getRewriter(com.viaversion.viaversion.api.minecraft.RegistryType arg0) {
        // Байткод инструкций: 56
        // Вызовы методов: com.viaversion.viaversion.api.protocol.Protocol.getMappingData, com.viaversion.viaversion.api.minecraft.RegistryType.ordinal, com.viaversion.viaversion.api.data.MappingData.getBlockMappings, java.lang.Object.getClass, com.viaversion.viaversion.api.data.MappingData.getItemMappings и другие...
        // Доступ к полям: com.viaversion.viaversion.rewriter.TagRewriter.protocol, com.viaversion.viaversion.rewriter.TagRewriter$3.$SwitchMap$com$viaversion$viaversion$api$minecraft$RegistryType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int lambda$getRewriter$4(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.api.protocol.Protocol.getEntityRewriter, com.viaversion.viaversion.api.rewriter.EntityRewriter.newEntityId
        // Доступ к полям: com.viaversion.viaversion.rewriter.TagRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static java.util.List lambda$getOrComputeNewTags$3(com.viaversion.viaversion.api.minecraft.RegistryType arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.ArrayList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$getGenericHandler$2(com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg0) throws java.lang.Exception {
        // Байткод инструкций: 101
        // Строковые константы: "minecraft:"
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.passthrough, java.lang.Integer.intValue, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.read, java.util.Set.contains, java.lang.Integer.valueOf и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.VAR_INT, com.viaversion.viaversion.api.type.Type.STRING, com.viaversion.viaversion.rewriter.TagRewriter.toRemove, com.viaversion.viaversion.api.type.Type.VAR_INT_ARRAY_PRIMITIVE, com.viaversion.viaversion.rewriter.TagRewriter.toRename
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$getHandler$1(com.viaversion.viaversion.api.minecraft.RegistryType arg0, com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg1) throws java.lang.Exception {
        // Байткод инструкций: 38
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.RegistryType.getValues, com.viaversion.viaversion.rewriter.TagRewriter.getRewriter, com.viaversion.viaversion.rewriter.TagRewriter.getNewTags, java.util.Map.get, com.viaversion.viaversion.rewriter.TagRewriter.handle
        // Доступ к полям: com.viaversion.viaversion.rewriter.TagRewriter.toRename
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.util.Map lambda$renameTag$0(com.viaversion.viaversion.api.minecraft.RegistryType arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.HashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
