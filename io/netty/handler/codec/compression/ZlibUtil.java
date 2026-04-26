package io.netty.handler.codec.compression;

// Декомпилировано с демаппингом из: io/netty/handler/codec/compression/ZlibUtil.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class ZlibUtil {

    // ========== МЕТОДЫ ==========

    static void fail(com.jcraft.jzlib.Inflater arg0, java.lang.String arg1, int arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.compression.ZlibUtil.inflaterException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void fail(com.jcraft.jzlib.Deflater arg0, java.lang.String arg1, int arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.compression.ZlibUtil.deflaterException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.handler.codec.compression.DecompressionException inflaterException(com.jcraft.jzlib.Inflater arg0, java.lang.String arg1, int arg2) {
        // Байткод инструкций: 33
        // Строковые константы: " (", ": ", ""
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, io.netty.handler.codec.compression.DecompressionException.<init>
        // Доступ к полям: com.jcraft.jzlib.Inflater.msg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.codec.compression.CompressionException deflaterException(com.jcraft.jzlib.Deflater arg0, java.lang.String arg1, int arg2) {
        // Байткод инструкций: 33
        // Строковые константы: " (", ": ", ""
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, io.netty.handler.codec.compression.CompressionException.<init>
        // Доступ к полям: com.jcraft.jzlib.Deflater.msg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.jcraft.jzlib.JZlib$WrapperType convertWrapperType(io.netty.handler.codec.compression.ZlibWrapper arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: io.netty.handler.codec.compression.ZlibWrapper.ordinal, java.lang.Error.<init>
        // Доступ к полям: io.netty.handler.codec.compression.ZlibUtil$1.$SwitchMap$io$netty$handler$codec$compression$ZlibWrapper, com.jcraft.jzlib.JZlib.W_NONE, com.jcraft.jzlib.JZlib.W_ZLIB, com.jcraft.jzlib.JZlib.W_GZIP, com.jcraft.jzlib.JZlib.W_ANY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int wrapperOverhead(io.netty.handler.codec.compression.ZlibWrapper arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.handler.codec.compression.ZlibWrapper.ordinal, java.lang.Error.<init>
        // Доступ к полям: io.netty.handler.codec.compression.ZlibUtil$1.$SwitchMap$io$netty$handler$codec$compression$ZlibWrapper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private ZlibUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
