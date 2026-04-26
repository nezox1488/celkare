package com.viaversion.viaversion.api.protocol.remapper;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/protocol/remapper/PacketRemapper.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class PacketRemapper {

    // ========== ПОЛЯ ==========
    private final java.util.List valueRemappers;

    // ========== МЕТОДЫ ==========

    protected PacketRemapper() {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayList.<init>, com.viaversion.viaversion.api.protocol.remapper.PacketRemapper.registerMap
        // Доступ к полям: com.viaversion.viaversion.api.protocol.remapper.PacketRemapper.valueRemappers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void map(com.viaversion.viaversion.api.type.Type arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.api.protocol.remapper.PacketRemapper.handler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void map(com.viaversion.viaversion.api.type.Type arg0, com.viaversion.viaversion.api.type.Type arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.api.protocol.remapper.PacketRemapper.handler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void map(com.viaversion.viaversion.api.type.Type arg0, com.viaversion.viaversion.api.type.Type arg1, java.util.function.Function arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.api.protocol.remapper.PacketRemapper$1.<init>, com.viaversion.viaversion.api.protocol.remapper.PacketRemapper.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void map(com.viaversion.viaversion.api.protocol.remapper.ValueTransformer arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "Use map(Type<T1>, ValueTransfo..."
        // Вызовы методов: com.viaversion.viaversion.api.protocol.remapper.ValueTransformer.getInputType, java.lang.IllegalArgumentException.<init>, com.viaversion.viaversion.api.protocol.remapper.PacketRemapper.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void map(com.viaversion.viaversion.api.type.Type arg0, com.viaversion.viaversion.api.protocol.remapper.ValueTransformer arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.api.protocol.remapper.TypeRemapper.<init>, com.viaversion.viaversion.api.protocol.remapper.PacketRemapper.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void map(com.viaversion.viaversion.api.protocol.remapper.ValueReader arg0, com.viaversion.viaversion.api.protocol.remapper.ValueWriter arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.api.protocol.remapper.PacketRemapper.handler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handler(com.viaversion.viaversion.api.protocol.remapper.PacketHandler arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.List.add
        // Доступ к полям: com.viaversion.viaversion.api.protocol.remapper.PacketRemapper.valueRemappers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void create(com.viaversion.viaversion.api.type.Type arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.api.protocol.remapper.PacketRemapper.handler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void read(com.viaversion.viaversion.api.type.Type arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.api.protocol.remapper.PacketRemapper.handler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract void registerMap();

    public void remap(com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg0) throws java.lang.Exception {
        // Байткод инструкций: 48
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.api.protocol.remapper.PacketHandler.handle, java.lang.Object.getClass
        // Доступ к полям: com.viaversion.viaversion.api.protocol.remapper.PacketRemapper.valueRemappers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$read$4(com.viaversion.viaversion.api.type.Type arg0, com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg1) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$create$3(com.viaversion.viaversion.api.type.Type arg0, java.lang.Object arg1, com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg2) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$map$2(com.viaversion.viaversion.api.protocol.remapper.ValueWriter arg0, com.viaversion.viaversion.api.protocol.remapper.ValueReader arg1, com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.api.protocol.remapper.ValueReader.read, com.viaversion.viaversion.api.protocol.remapper.ValueWriter.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$map$1(com.viaversion.viaversion.api.type.Type arg0, com.viaversion.viaversion.api.type.Type arg1, com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.read, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$map$0(com.viaversion.viaversion.api.type.Type arg0, com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg1) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.api.protocol.packet.PacketWrapper.read, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
