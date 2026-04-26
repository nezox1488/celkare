package javafx.scene.canvas;

// Декомпилировано с демаппингом из: javafx/scene/canvas/Canvas.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class Canvas extends javafx.scene.Node {

    // ========== ПОЛЯ ==========
    static final int DEFAULT_VAL_BUF_SIZE = 1024;
    static final int DEFAULT_OBJ_BUF_SIZE = 32;
    private static final int SIZE_HISTORY = 5;
    private com.sun.javafx.sg.prism.GrowableDataBuffer current;
    private boolean rendererBehind;
    private int[] recentvalsizes;
    private int[] recentobjsizes;
    private int lastsizeindex;
    private javafx.scene.canvas.GraphicsContext theContext;
    private javafx.beans.property.DoubleProperty width;
    private javafx.beans.property.DoubleProperty height;

    // ========== МЕТОДЫ ==========

    public Canvas() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.canvas.Canvas.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Canvas(double arg0, double arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: javafx.scene.Node.<init>, com.sun.javafx.scene.canvas.CanvasHelper.initHelper, javafx.scene.canvas.Canvas.setNodeOrientation, javafx.scene.canvas.Canvas.setWidth, javafx.scene.canvas.Canvas.setHeight
        // Доступ к полям: javafx.scene.canvas.Canvas.recentvalsizes, javafx.scene.canvas.Canvas.recentobjsizes, javafx.geometry.NodeOrientation.LEFT_TO_RIGHT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int max(int[] arg0, int arg1) {
        // Байткод инструкций: 26
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    com.sun.javafx.sg.prism.GrowableDataBuffer getBuffer() {
        // Байткод инструкций: 31
        // Вызовы методов: com.sun.javafx.scene.NodeHelper.markDirty, javafx.scene.canvas.Canvas.max, com.sun.javafx.sg.prism.GrowableDataBuffer.getBuffer, javafx.scene.canvas.GraphicsContext.updateDimensions
        // Доступ к полям: com.sun.javafx.scene.DirtyBits.NODE_CONTENTS, com.sun.javafx.scene.DirtyBits.NODE_FORCE_SYNC, javafx.scene.canvas.Canvas.current, javafx.scene.canvas.Canvas.recentvalsizes, javafx.scene.canvas.Canvas.recentobjsizes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean isRendererFallingBehind() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.canvas.Canvas.rendererBehind
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public javafx.scene.canvas.GraphicsContext getGraphicsContext2D() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.canvas.GraphicsContext.<init>
        // Доступ к полям: javafx.scene.canvas.Canvas.theContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setWidth(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.canvas.Canvas.widthProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getWidth() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.canvas.Canvas.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty widthProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.canvas.Canvas$2.<init>
        // Доступ к полям: javafx.scene.canvas.Canvas.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setHeight(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.canvas.Canvas.heightProperty, javafx.beans.property.DoubleProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getHeight() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.beans.property.DoubleProperty.get
        // Доступ к полям: javafx.scene.canvas.Canvas.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final javafx.beans.property.DoubleProperty heightProperty() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.canvas.Canvas$3.<init>
        // Доступ к полям: javafx.scene.canvas.Canvas.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.sg.prism.NGNode doCreatePeer() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.sg.prism.NGCanvas.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void doUpdatePeer() {
        // Байткод инструкций: 71
        // Вызовы методов: com.sun.javafx.scene.NodeHelper.isDirty, com.sun.javafx.scene.NodeHelper.getPeer, javafx.scene.canvas.Canvas.getWidth, javafx.scene.canvas.Canvas.getHeight, com.sun.javafx.sg.prism.NGCanvas.updateBounds и другие...
        // Доступ к полям: com.sun.javafx.scene.DirtyBits.NODE_GEOMETRY, com.sun.javafx.scene.DirtyBits.NODE_CONTENTS, javafx.scene.canvas.Canvas.current, javafx.scene.canvas.Canvas.lastsizeindex, javafx.scene.canvas.Canvas.recentvalsizes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean doComputeContains(double arg0, double arg1) {
        // Байткод инструкций: 36
        // Вызовы методов: javafx.scene.canvas.Canvas.getWidth, javafx.scene.canvas.Canvas.getHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private com.sun.javafx.geom.BaseBounds doComputeGeomBounds(com.sun.javafx.geom.BaseBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: javafx.scene.canvas.Canvas.getWidth, javafx.scene.canvas.Canvas.getHeight, com.sun.javafx.geom.RectBounds.<init>, com.sun.javafx.geom.transform.BaseTransform.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
