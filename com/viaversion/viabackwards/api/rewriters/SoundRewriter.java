package com.viaversion.viabackwards.api.rewriters;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/api/rewriters/SoundRewriter.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class SoundRewriter extends com.viaversion.viaversion.rewriter.SoundRewriter {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viabackwards.api.BackwardsProtocol protocol;

    // ========== МЕТОДЫ ==========

    public SoundRewriter(com.viaversion.viabackwards.api.BackwardsProtocol arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.rewriter.SoundRewriter.<init>
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.SoundRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerNamedSound(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.SoundRewriter$1.<init>, com.viaversion.viabackwards.api.BackwardsProtocol.registerClientbound
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.SoundRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerStopSound(com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viabackwards.api.rewriters.SoundRewriter$2.<init>, com.viaversion.viabackwards.api.BackwardsProtocol.registerClientbound
        // Доступ к полям: com.viaversion.viabackwards.api.rewriters.SoundRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.protocol.remapper.PacketHandler getNamedSoundHandler() {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.protocol.remapper.PacketHandler getStopSoundHandler() {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.protocol.remapper.PacketHandler get1_19_3SoundHandler() {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$get1_19_3SoundHandler$2(com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg0) throws java.lang.Exception {
        // Байткод инструкций: 64
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.read, java.lang.Integer.intValue, com.viaversion.viaversion.rewriter.IdRewriteFunction.rewrite, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.cancel, java.lang.Integer.valueOf и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.VAR_INT, com.viaversion.viabackwards.api.rewriters.SoundRewriter.idRewriter, com.viaversion.viaversion.api.type.Type.STRING, com.viaversion.viabackwards.api.rewriters.SoundRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$getStopSoundHandler$1(com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg0) throws java.lang.Exception {
        // Байткод инструкций: 53
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.passthrough, java.lang.Byte.byteValue, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.read, com.viaversion.viabackwards.api.BackwardsProtocol.getMappingData, com.viaversion.viabackwards.api.data.BackwardsMappings.getMappedNamedSound и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.BYTE, com.viaversion.viaversion.api.type.Type.VAR_INT, com.viaversion.viaversion.api.type.Type.STRING, com.viaversion.viabackwards.api.rewriters.SoundRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$getNamedSoundHandler$0(com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg0) throws java.lang.Exception {
        // Байткод инструкций: 30
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.get, com.viaversion.viabackwards.api.BackwardsProtocol.getMappingData, com.viaversion.viabackwards.api.data.BackwardsMappings.getMappedNamedSound, java.lang.String.isEmpty, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.set
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.STRING, com.viaversion.viabackwards.api.rewriters.SoundRewriter.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
