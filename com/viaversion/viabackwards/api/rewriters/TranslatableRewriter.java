package com.viaversion.viabackwards.api.rewriters;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/api/rewriters/TranslatableRewriter.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class TranslatableRewriter extends com.viaversion.viaversion.rewriter.ComponentRewriter {

    // ========== ПОЛЯ ==========
    private static final java.util.Map TRANSLATABLES;
    protected final java.util.Map newTranslatables;

    // ========== МЕТОДЫ ==========

    public static void loadTranslatables() {
        // Байткод инструкций: 56
        // Строковые константы: "translation-mappings.json"
        // Вызовы методов: com.viaversion.viabackwards.api.data.VBMappingDataLoader.loadFromDataDir, com.viaversion.viaversion.libs.gson.JsonObject.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.TranslatableRewriter.TRANSLATABLES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TranslatableRewriter(com.viaversion.viabackwards.api.BackwardsProtocol arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "To", "_", "."
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getSimpleName, java.lang.String.split, java.lang.String.replace, com.viaversion.viabackwards.api.rewriters.TranslatableRewriter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TranslatableRewriter(com.viaversion.viabackwards.api.BackwardsProtocol arg0, java.lang.String arg1) {
        // Байткод инструкций: 35
        // Строковые константы: "Error loading ", " translatables!"
        // Вызовы методов: com.viaversion.viaversion.rewriter.ComponentRewriter.<init>, java.util.Map.get, com.viaversion.viabackwards.ViaBackwards.getPlatform, com.viaversion.viabackwards.api.ViaBackwardsPlatform.getLogger, java.lang.StringBuilder.<init>
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.TranslatableRewriter.TRANSLATABLES, com.viaversion.viabackwards.api.rewriters.TranslatableRewriter.newTranslatables
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerPing() {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.TranslatableRewriter$1.<init>, com.viaversion.viaversion.api.protocol.Protocol.registerClientbound
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.TranslatableRewriter.protocol, com.viaversion.viaversion.api.protocol.packet.State.LOGIN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerDisconnect(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.TranslatableRewriter$2.<init>, com.viaversion.viaversion.api.protocol.Protocol.registerClientbound
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.TranslatableRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerLegacyOpenWindow(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.TranslatableRewriter$3.<init>, com.viaversion.viaversion.api.protocol.Protocol.registerClientbound
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.TranslatableRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerOpenWindow(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.TranslatableRewriter$4.<init>, com.viaversion.viaversion.api.protocol.Protocol.registerClientbound
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.TranslatableRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerTabList(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.TranslatableRewriter$5.<init>, com.viaversion.viaversion.api.protocol.Protocol.registerClientbound
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.TranslatableRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerCombatKill(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.TranslatableRewriter$6.<init>, com.viaversion.viaversion.api.protocol.Protocol.registerClientbound
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.TranslatableRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void handleTranslate(com.viaversion.viaversion.libs.gson.JsonObject arg0, java.lang.String arg1) {
        // Байткод инструкций: 14
        // Строковые константы: "translate"
        // Вызовы методов: java.util.Map.get, com.viaversion.viaversion.libs.gson.JsonObject.addProperty
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.TranslatableRewriter.newTranslatables
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
