package javafx.scene.canvas;

// Декомпилировано с демаппингом из: javafx/scene/canvas/GraphicsContext$1.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class GraphicsContext$1 implements javafx.scene.image.PixelWriter {

    // ========== ПОЛЯ ==========
    final javafx.scene.canvas.GraphicsContext this$0;

    // ========== МЕТОДЫ ==========

    GraphicsContext$1(javafx.scene.canvas.GraphicsContext arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: javafx.scene.canvas.GraphicsContext$1.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.scene.image.PixelFormat getPixelFormat() {
        // Байткод инструкций: 2
        // Вызовы методов: javafx.scene.image.PixelFormat.getByteBgraPreInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.image.BytePixelSetter getSetter() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.javafx.image.impl.ByteBgraPre.setter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setArgb(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: javafx.scene.canvas.GraphicsContext.getBuffer, com.sun.javafx.sg.prism.GrowableDataBuffer.putByte, com.sun.javafx.sg.prism.GrowableDataBuffer.putInt
        // Доступ к полям: javafx.scene.canvas.GraphicsContext$1.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setColor(int arg0, int arg1, javafx.scene.paint.Color arg2) {
        // Байткод инструкций: 54
        // Строковые константы: "Color cannot be null"
        // Числовые константы: 255.0, 255.0, 255.0, 255.0
        // Вызовы методов: java.lang.NullPointerException.<init>, javafx.scene.paint.Color.getOpacity, java.lang.Math.round, javafx.scene.paint.Color.getRed, javafx.scene.paint.Color.getGreen и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writePixelBuffer(int arg0, int arg1, int arg2, int arg3, byte[] arg4) {
        // Байткод инструкций: 23
        // Вызовы методов: javafx.scene.canvas.GraphicsContext.getBuffer, com.sun.javafx.sg.prism.GrowableDataBuffer.putByte, com.sun.javafx.sg.prism.GrowableDataBuffer.putInt, com.sun.javafx.sg.prism.GrowableDataBuffer.putObject
        // Доступ к полям: javafx.scene.canvas.GraphicsContext$1.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int[] checkBounds(int arg0, int arg1, int arg2, int arg3, javafx.scene.image.PixelFormat arg4, int arg5) {
        // Байткод инструкций: 155
        // Строковые константы: "unknown Pixel Format"
        // Вызовы методов: javafx.scene.canvas.Canvas.getWidth, java.lang.Math.ceil, javafx.scene.canvas.Canvas.getHeight, javafx.scene.image.PixelFormat.getType, javafx.scene.image.PixelFormat$Type.ordinal и другие...
        // Доступ к полям: javafx.scene.canvas.GraphicsContext$1.this$0, javafx.scene.canvas.GraphicsContext.theCanvas, javafx.scene.canvas.GraphicsContext$2.$SwitchMap$javafx$scene$image$PixelFormat$Type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPixels(int arg0, int arg1, int arg2, int arg3, javafx.scene.image.PixelFormat arg4, java.nio.Buffer arg5, int arg6) {
        // Байткод инструкций: 98
        // Строковые константы: "PixelFormat cannot be null", "Buffer cannot be null"
        // Вызовы методов: java.lang.NullPointerException.<init>, java.nio.Buffer.position, javafx.scene.canvas.GraphicsContext$1.checkBounds, java.nio.ByteBuffer.wrap, com.sun.javafx.image.PixelUtils.getGetter и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setPixels(int arg0, int arg1, int arg2, int arg3, javafx.scene.image.PixelFormat arg4, byte[] arg5, int arg6, int arg7) {
        // Байткод инструкций: 92
        // Строковые константы: "PixelFormat cannot be null", "Buffer cannot be null"
        // Вызовы методов: java.lang.NullPointerException.<init>, javafx.scene.canvas.GraphicsContext$1.checkBounds, com.sun.javafx.image.PixelUtils.getByteGetter, javafx.scene.canvas.GraphicsContext$1.getSetter, com.sun.javafx.image.PixelUtils.getB2BConverter и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setPixels(int arg0, int arg1, int arg2, int arg3, javafx.scene.image.PixelFormat arg4, int[] arg5, int arg6, int arg7) {
        // Байткод инструкций: 92
        // Строковые константы: "PixelFormat cannot be null", "Buffer cannot be null"
        // Вызовы методов: java.lang.NullPointerException.<init>, javafx.scene.canvas.GraphicsContext$1.checkBounds, com.sun.javafx.image.PixelUtils.getIntGetter, javafx.scene.canvas.GraphicsContext$1.getSetter, com.sun.javafx.image.PixelUtils.getI2BConverter и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setPixels(int arg0, int arg1, int arg2, int arg3, javafx.scene.image.PixelReader arg4, int arg5, int arg6) {
        // Байткод инструкций: 86
        // Строковые константы: "Reader cannot be null"
        // Вызовы методов: java.lang.NullPointerException.<init>, javafx.scene.canvas.GraphicsContext$1.checkBounds, javafx.scene.image.PixelFormat.getByteBgraPreInstance, javafx.scene.image.PixelReader.getPixels, javafx.scene.canvas.GraphicsContext$1.writePixelBuffer и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
