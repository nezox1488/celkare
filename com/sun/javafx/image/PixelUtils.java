package com.sun.javafx.image;

// Декомпилировано с демаппингом из: com/sun/javafx/image/PixelUtils.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class PixelUtils {

    // ========== МЕТОДЫ ==========

    private PixelUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int RgbToGray(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 16
        // Числовые константы: 0.3, 0.59, 0.11
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int RgbToGray(int arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.javafx.image.PixelUtils.RgbToGray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int NonPretoPre(int arg0, int arg1) {
        // Байткод инструкций: 19
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int PreToNonPre(int arg0, int arg1) {
        // Байткод инструкций: 26
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int NonPretoPre(int arg0) {
        // Байткод инструкций: 69
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int PretoNonPre(int arg0) {
        // Байткод инструкций: 92
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static com.sun.javafx.image.BytePixelGetter getByteGetter(javafx.scene.image.PixelFormat arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: javafx.scene.image.PixelFormat.getType, javafx.scene.image.PixelFormat$Type.ordinal, com.sun.javafx.image.impl.ByteIndexed.createGetter
        // Доступ к полям: com.sun.javafx.image.PixelUtils$1.$SwitchMap$javafx$scene$image$PixelFormat$Type, com.sun.javafx.image.impl.ByteBgra.getter, com.sun.javafx.image.impl.ByteBgraPre.getter, com.sun.javafx.image.impl.ByteRgb.getter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.javafx.image.IntPixelGetter getIntGetter(javafx.scene.image.PixelFormat arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.image.PixelFormat.getType, javafx.scene.image.PixelFormat$Type.ordinal
        // Доступ к полям: com.sun.javafx.image.PixelUtils$1.$SwitchMap$javafx$scene$image$PixelFormat$Type, com.sun.javafx.image.impl.IntArgb.getter, com.sun.javafx.image.impl.IntArgbPre.getter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.javafx.image.PixelGetter getGetter(javafx.scene.image.PixelFormat arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: javafx.scene.image.PixelFormat.getType, javafx.scene.image.PixelFormat$Type.ordinal, com.sun.javafx.image.PixelUtils.getByteGetter, com.sun.javafx.image.PixelUtils.getIntGetter
        // Доступ к полям: com.sun.javafx.image.PixelUtils$1.$SwitchMap$javafx$scene$image$PixelFormat$Type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.javafx.image.BytePixelSetter getByteSetter(javafx.scene.image.WritablePixelFormat arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.image.WritablePixelFormat.getType, javafx.scene.image.PixelFormat$Type.ordinal
        // Доступ к полям: com.sun.javafx.image.PixelUtils$1.$SwitchMap$javafx$scene$image$PixelFormat$Type, com.sun.javafx.image.impl.ByteBgra.setter, com.sun.javafx.image.impl.ByteBgraPre.setter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.javafx.image.IntPixelSetter getIntSetter(javafx.scene.image.WritablePixelFormat arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.scene.image.WritablePixelFormat.getType, javafx.scene.image.PixelFormat$Type.ordinal
        // Доступ к полям: com.sun.javafx.image.PixelUtils$1.$SwitchMap$javafx$scene$image$PixelFormat$Type, com.sun.javafx.image.impl.IntArgb.setter, com.sun.javafx.image.impl.IntArgbPre.setter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.javafx.image.PixelSetter getSetter(javafx.scene.image.WritablePixelFormat arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: javafx.scene.image.WritablePixelFormat.getType, javafx.scene.image.PixelFormat$Type.ordinal, com.sun.javafx.image.PixelUtils.getByteSetter, com.sun.javafx.image.PixelUtils.getIntSetter
        // Доступ к полям: com.sun.javafx.image.PixelUtils$1.$SwitchMap$javafx$scene$image$PixelFormat$Type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.javafx.image.PixelConverter getConverter(com.sun.javafx.image.PixelGetter arg0, com.sun.javafx.image.PixelSetter arg1) {
        // Байткод инструкций: 36
        // Вызовы методов: com.sun.javafx.image.PixelUtils.getB2BConverter, com.sun.javafx.image.PixelUtils.getB2IConverter, com.sun.javafx.image.PixelUtils.getI2BConverter, com.sun.javafx.image.PixelUtils.getI2IConverter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.javafx.image.ByteToBytePixelConverter getB2BConverter(com.sun.javafx.image.PixelGetter arg0, com.sun.javafx.image.PixelSetter arg1) {
        // Байткод инструкций: 139
        // Вызовы методов: com.sun.javafx.image.impl.ByteBgra.ToByteBgraConverter, com.sun.javafx.image.impl.ByteBgra.ToByteBgraPreConverter, com.sun.javafx.image.impl.ByteBgraPre.ToByteBgraConverter, com.sun.javafx.image.impl.ByteBgraPre.ToByteBgraPreConverter, com.sun.javafx.image.impl.ByteRgb.ToByteBgraConverter и другие...
        // Доступ к полям: com.sun.javafx.image.impl.ByteBgra.getter, com.sun.javafx.image.impl.ByteBgra.setter, com.sun.javafx.image.impl.ByteBgraPre.setter, com.sun.javafx.image.impl.ByteBgraPre.getter, com.sun.javafx.image.impl.ByteRgb.getter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.javafx.image.ByteToIntPixelConverter getB2IConverter(com.sun.javafx.image.PixelGetter arg0, com.sun.javafx.image.PixelSetter arg1) {
        // Байткод инструкций: 109
        // Вызовы методов: com.sun.javafx.image.impl.ByteBgra.ToIntArgbConverter, com.sun.javafx.image.impl.ByteBgra.ToIntArgbPreConverter, com.sun.javafx.image.impl.ByteBgraPre.ToIntArgbConverter, com.sun.javafx.image.impl.ByteBgraPre.ToIntArgbPreConverter, com.sun.javafx.image.impl.ByteRgb.ToIntArgbConverter и другие...
        // Доступ к полям: com.sun.javafx.image.impl.ByteBgra.getter, com.sun.javafx.image.impl.IntArgb.setter, com.sun.javafx.image.impl.IntArgbPre.setter, com.sun.javafx.image.impl.ByteBgraPre.getter, com.sun.javafx.image.impl.ByteRgb.getter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.javafx.image.IntToBytePixelConverter getI2BConverter(com.sun.javafx.image.PixelGetter arg0, com.sun.javafx.image.PixelSetter arg1) {
        // Байткод инструкций: 53
        // Вызовы методов: com.sun.javafx.image.impl.IntArgb.ToByteBgraConverter, com.sun.javafx.image.impl.IntArgb.ToByteBgraPreConverter, com.sun.javafx.image.impl.IntArgbPre.ToByteBgraConverter, com.sun.javafx.image.impl.IntArgbPre.ToByteBgraPreConverter, com.sun.javafx.image.PixelGetter.getAlphaType и другие...
        // Доступ к полям: com.sun.javafx.image.impl.IntArgb.getter, com.sun.javafx.image.impl.ByteBgra.setter, com.sun.javafx.image.impl.ByteBgraPre.setter, com.sun.javafx.image.impl.IntArgbPre.getter, com.sun.javafx.image.impl.ByteGray.setter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.javafx.image.IntToIntPixelConverter getI2IConverter(com.sun.javafx.image.PixelGetter arg0, com.sun.javafx.image.PixelSetter arg1) {
        // Байткод инструкций: 47
        // Вызовы методов: com.sun.javafx.image.impl.IntArgb.ToIntArgbConverter, com.sun.javafx.image.impl.IntArgb.ToIntArgbPreConverter, com.sun.javafx.image.impl.IntArgbPre.ToIntArgbConverter, com.sun.javafx.image.impl.IntArgbPre.ToIntArgbPreConverter, com.sun.javafx.image.PixelGetter.getAlphaType
        // Доступ к полям: com.sun.javafx.image.impl.IntArgb.getter, com.sun.javafx.image.impl.IntArgb.setter, com.sun.javafx.image.impl.IntArgbPre.setter, com.sun.javafx.image.impl.IntArgbPre.getter, com.sun.javafx.image.AlphaType.OPAQUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
