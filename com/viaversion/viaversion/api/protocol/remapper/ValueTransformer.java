package com.viaversion.viaversion.api.protocol.remapper;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/protocol/remapper/ValueTransformer.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class ValueTransformer implements com.viaversion.viaversion.api.protocol.remapper.ValueWriter {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.api.type.Type inputType;
    private final com.viaversion.viaversion.api.type.Type outputType;

    // ========== МЕТОДЫ ==========

    protected ValueTransformer(com.viaversion.viaversion.api.type.Type arg0, com.viaversion.viaversion.api.type.Type arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.api.protocol.remapper.ValueTransformer.inputType, com.viaversion.viaversion.api.protocol.remapper.ValueTransformer.outputType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected ValueTransformer(com.viaversion.viaversion.api.type.Type arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.api.protocol.remapper.ValueTransformer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract java.lang.Object transform(com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg0, java.lang.Object arg1) throws java.lang.Exception;

    public void write(com.viaversion.viaversion.api.protocol.packet.PacketWrapper arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 22
        // Вызовы методов: com.viaversion.viaversion.api.protocol.remapper.ValueTransformer.transform, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.write, java.lang.Object.getClass, com.viaversion.viaversion.exception.InformativeException.addSource
        // Доступ к полям: com.viaversion.viaversion.api.protocol.remapper.ValueTransformer.outputType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.type.Type getInputType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.api.protocol.remapper.ValueTransformer.inputType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.type.Type getOutputType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.api.protocol.remapper.ValueTransformer.outputType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
