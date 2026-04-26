package com.viaversion.viaversion.api.type.types.minecraft;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/type/types/minecraft/ParticleType.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ParticleType extends com.viaversion.viaversion.api.type.Type {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap readers;

    // ========== МЕТОДЫ ==========

    public ParticleType(com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "Particle"
        // Вызовы методов: com.viaversion.viaversion.api.type.Type.<init>
        // Доступ к полям: com.viaversion.viaversion.api.type.types.minecraft.ParticleType.readers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ParticleType() {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.<init>, com.viaversion.viaversion.api.type.types.minecraft.ParticleType.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.type.types.minecraft.ParticleType$ParticleTypeFiller filler(com.viaversion.viaversion.api.protocol.Protocol arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.api.type.types.minecraft.ParticleType.filler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.type.types.minecraft.ParticleType$ParticleTypeFiller filler(com.viaversion.viaversion.api.protocol.Protocol arg0, boolean arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.api.type.types.minecraft.ParticleType$ParticleTypeFiller.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(io.netty.buffer.ByteBuf arg0, com.viaversion.viaversion.api.type.types.Particle arg1) throws java.lang.Exception {
        // Байткод инструкций: 26
        // Вызовы методов: com.viaversion.viaversion.api.type.types.Particle.getId, com.viaversion.viaversion.api.type.types.VarIntType.writePrimitive, com.viaversion.viaversion.api.type.types.Particle.getArguments, java.util.List.iterator, java.util.Iterator.hasNext
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.VAR_INT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.type.types.Particle read(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 24
        // Вызовы методов: com.viaversion.viaversion.api.type.types.VarIntType.readPrimitive, com.viaversion.viaversion.api.type.types.Particle.<init>, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.get, com.viaversion.viaversion.api.type.types.minecraft.ParticleType$ParticleReader.read
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.VAR_INT, com.viaversion.viaversion.api.type.types.minecraft.ParticleType.readers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.api.type.types.minecraft.ParticleType$ParticleReader itemHandler(com.viaversion.viaversion.api.type.Type arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object read(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.type.types.minecraft.ParticleType.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(io.netty.buffer.ByteBuf arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.api.type.types.minecraft.ParticleType.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$itemHandler$0(com.viaversion.viaversion.api.type.Type arg0, io.netty.buffer.ByteBuf arg1, com.viaversion.viaversion.api.type.types.Particle arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.api.type.Type.read, com.viaversion.viaversion.api.type.types.Particle.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap access$100(com.viaversion.viaversion.api.type.types.minecraft.ParticleType arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.api.type.types.minecraft.ParticleType.readers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
