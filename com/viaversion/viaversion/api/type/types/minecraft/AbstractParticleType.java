package com.viaversion.viaversion.api.type.types.minecraft;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/type/types/minecraft/AbstractParticleType.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class AbstractParticleType extends com.viaversion.viaversion.api.type.Type {

    // ========== ПОЛЯ ==========
    protected final com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap readers;

    // ========== МЕТОДЫ ==========

    protected AbstractParticleType() {
        // Байткод инструкций: 10
        // Строковые константы: "Particle"
        // Вызовы методов: com.viaversion.viaversion.api.type.Type.<init>, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap.<init>
        // Доступ к полям: com.viaversion.viaversion.api.type.types.minecraft.AbstractParticleType.readers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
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
        // Вызовы методов: com.viaversion.viaversion.api.type.types.VarIntType.readPrimitive, com.viaversion.viaversion.api.type.types.Particle.<init>, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.get, com.viaversion.viaversion.api.type.types.minecraft.AbstractParticleType$ParticleReader.read
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.VAR_INT, com.viaversion.viaversion.api.type.types.minecraft.AbstractParticleType.readers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.viaversion.viaversion.api.type.types.minecraft.AbstractParticleType$ParticleReader blockHandler() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.viaversion.viaversion.api.type.types.minecraft.AbstractParticleType$ParticleReader itemHandler(com.viaversion.viaversion.api.type.Type arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.viaversion.viaversion.api.type.types.minecraft.AbstractParticleType$ParticleReader dustHandler() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.viaversion.viaversion.api.type.types.minecraft.AbstractParticleType$ParticleReader dustTransitionHandler() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.viaversion.viaversion.api.type.types.minecraft.AbstractParticleType$ParticleReader vibrationHandler(com.viaversion.viaversion.api.type.Type arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object read(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.type.types.minecraft.AbstractParticleType.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(io.netty.buffer.ByteBuf arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.api.type.types.minecraft.AbstractParticleType.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$vibrationHandler$4(com.viaversion.viaversion.api.type.Type arg0, io.netty.buffer.ByteBuf arg1, com.viaversion.viaversion.api.type.types.Particle arg2) throws java.lang.Exception {
        // Байткод инструкций: 76
        // Строковые константы: "block", "entity", "Unknown vibration path positio..."
        // Вызовы методов: com.viaversion.viaversion.api.type.types.Particle.getArguments, com.viaversion.viaversion.api.type.Type.read, com.viaversion.viaversion.api.type.types.Particle$ParticleData.<init>, java.util.List.add, java.lang.String.equals и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.STRING, com.viaversion.viaversion.api.type.Type.VAR_INT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$dustTransitionHandler$3(io.netty.buffer.ByteBuf arg0, com.viaversion.viaversion.api.type.types.Particle arg1) throws java.lang.Exception {
        // Байткод инструкций: 85
        // Вызовы методов: com.viaversion.viaversion.api.type.types.Particle.getArguments, com.viaversion.viaversion.api.type.types.FloatType.readPrimitive, java.lang.Float.valueOf, com.viaversion.viaversion.api.type.types.Particle$ParticleData.<init>, java.util.List.add и другие...
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.FLOAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$dustHandler$2(io.netty.buffer.ByteBuf arg0, com.viaversion.viaversion.api.type.types.Particle arg1) throws java.lang.Exception {
        // Байткод инструкций: 49
        // Вызовы методов: com.viaversion.viaversion.api.type.types.Particle.getArguments, com.viaversion.viaversion.api.type.types.FloatType.readPrimitive, java.lang.Float.valueOf, com.viaversion.viaversion.api.type.types.Particle$ParticleData.<init>, java.util.List.add
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.FLOAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$itemHandler$1(com.viaversion.viaversion.api.type.Type arg0, io.netty.buffer.ByteBuf arg1, com.viaversion.viaversion.api.type.types.Particle arg2) throws java.lang.Exception {
        // Байткод инструкций: 12
        // Вызовы методов: com.viaversion.viaversion.api.type.types.Particle.getArguments, com.viaversion.viaversion.api.type.Type.read, com.viaversion.viaversion.api.type.types.Particle$ParticleData.<init>, java.util.List.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$blockHandler$0(io.netty.buffer.ByteBuf arg0, com.viaversion.viaversion.api.type.types.Particle arg1) throws java.lang.Exception {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.api.type.types.Particle.getArguments, com.viaversion.viaversion.api.type.types.VarIntType.readPrimitive, java.lang.Integer.valueOf, com.viaversion.viaversion.api.type.types.Particle$ParticleData.<init>, java.util.List.add
        // Доступ к полям: com.viaversion.viaversion.api.type.Type.VAR_INT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
