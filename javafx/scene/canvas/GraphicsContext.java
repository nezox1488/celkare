package javafx.scene.canvas;

// Декомпилировано с демаппингом из: javafx/scene/canvas/GraphicsContext.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class GraphicsContext {

    // ========== ПОЛЯ ==========
    javafx.scene.canvas.Canvas theCanvas;
    com.sun.javafx.geom.Path2D path;
    boolean pathDirty;
    javafx.scene.canvas.GraphicsContext$State curState;
    java.util.LinkedList stateStack;
    java.util.LinkedList clipStack;
    private float[] coords;
    private static final byte[] pgtype;
    private static final int[] numsegs;
    private float[] polybuf;
    private boolean txdirty;
    private javafx.scene.image.PixelWriter writer;

    // ========== МЕТОДЫ ==========

    GraphicsContext(javafx.scene.canvas.Canvas arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.Object.<init>, com.sun.javafx.geom.Path2D.<init>, javafx.scene.canvas.GraphicsContext$State.<init>, java.util.LinkedList.<init>
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.coords, javafx.scene.canvas.GraphicsContext.polybuf, javafx.scene.canvas.GraphicsContext.theCanvas, javafx.scene.canvas.GraphicsContext.path, javafx.scene.canvas.GraphicsContext.pathDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.sun.javafx.sg.prism.GrowableDataBuffer getBuffer() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.canvas.Canvas.getBuffer
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.theCanvas
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void markPathDirty() {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.pathDirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writePath(byte arg0) {
        // Байткод инструкций: 62
        // Вызовы методов: javafx.scene.canvas.GraphicsContext.updateTransform, javafx.scene.canvas.GraphicsContext.getBuffer, com.sun.javafx.sg.prism.GrowableDataBuffer.putByte, com.sun.javafx.geom.Path2D.getPathIterator, com.sun.javafx.geom.PathIterator.isDone и другие...
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.pathDirty, javafx.scene.canvas.GraphicsContext.path, javafx.scene.canvas.GraphicsContext.coords, javafx.scene.canvas.GraphicsContext.pgtype, javafx.scene.canvas.GraphicsContext.numsegs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writePaint(javafx.scene.paint.Paint arg0, byte arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.canvas.GraphicsContext.getBuffer, com.sun.javafx.sg.prism.GrowableDataBuffer.putByte, com.sun.javafx.tk.Toolkit.getPaintAccessor, com.sun.javafx.tk.Toolkit$PaintAccessor.getPlatformPaint, com.sun.javafx.sg.prism.GrowableDataBuffer.putObject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeArcType(javafx.scene.shape.ArcType arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: javafx.scene.shape.ArcType.ordinal, javafx.scene.canvas.GraphicsContext.writeParam
        // Доступ к полям: javafx.scene.canvas.GraphicsContext$2.$SwitchMap$javafx$scene$shape$ArcType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeRectParams(com.sun.javafx.sg.prism.GrowableDataBuffer arg0, double arg1, double arg2, double arg3, double arg4, byte arg5) {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.javafx.sg.prism.GrowableDataBuffer.putByte, com.sun.javafx.sg.prism.GrowableDataBuffer.putFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeOp4(double arg0, double arg1, double arg2, double arg3, byte arg4) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.canvas.GraphicsContext.updateTransform, javafx.scene.canvas.GraphicsContext.getBuffer, javafx.scene.canvas.GraphicsContext.writeRectParams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeOp6(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, byte arg6) {
        // Байткод инструкций: 33
        // Вызовы методов: javafx.scene.canvas.GraphicsContext.updateTransform, javafx.scene.canvas.GraphicsContext.getBuffer, com.sun.javafx.sg.prism.GrowableDataBuffer.putByte, com.sun.javafx.sg.prism.GrowableDataBuffer.putFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void flushPolyBuf(com.sun.javafx.sg.prism.GrowableDataBuffer arg0, float[] arg1, int arg2, byte arg3) {
        // Байткод инструкций: 38
        // Вызовы методов: com.sun.javafx.geom.transform.Affine2D.transform, com.sun.javafx.sg.prism.GrowableDataBuffer.putByte, com.sun.javafx.sg.prism.GrowableDataBuffer.putFloat
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writePoly(double[] arg0, double[] arg1, int arg2, boolean arg3, byte arg4) {
        // Байткод инструкций: 85
        // Вызовы методов: javafx.scene.canvas.GraphicsContext.getBuffer, com.sun.javafx.sg.prism.GrowableDataBuffer.putByte, javafx.scene.canvas.GraphicsContext.flushPolyBuf, javafx.scene.canvas.GraphicsContext.updateTransform, javafx.scene.canvas.GraphicsContext.markPathDirty и другие...
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.polybuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeImage(javafx.scene.image.Image arg0, double arg1, double arg2, double arg3, double arg4) {
        // Байткод инструкций: 35
        // Вызовы методов: javafx.scene.image.Image.getProgress, com.sun.javafx.tk.Toolkit.getImageAccessor, com.sun.javafx.tk.Toolkit$ImageAccessor.getPlatformImage, javafx.scene.canvas.GraphicsContext.updateTransform, javafx.scene.canvas.GraphicsContext.getBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeImage(javafx.scene.image.Image arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8) {
        // Байткод инструкций: 51
        // Вызовы методов: javafx.scene.image.Image.getProgress, com.sun.javafx.tk.Toolkit.getImageAccessor, com.sun.javafx.tk.Toolkit$ImageAccessor.getPlatformImage, javafx.scene.canvas.GraphicsContext.updateTransform, javafx.scene.canvas.GraphicsContext.getBuffer и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeText(java.lang.String arg0, double arg1, double arg2, double arg3, byte arg4) {
        // Байткод инструкций: 40
        // Вызовы методов: javafx.scene.canvas.GraphicsContext.updateTransform, javafx.scene.canvas.GraphicsContext.getBuffer, com.sun.javafx.sg.prism.GrowableDataBuffer.putByte, com.sun.javafx.sg.prism.GrowableDataBuffer.putFloat, javafx.scene.canvas.Canvas.getEffectiveNodeOrientation
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.theCanvas, javafx.geometry.NodeOrientation.RIGHT_TO_LEFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void writeParam(double arg0, byte arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.scene.canvas.GraphicsContext.getBuffer, com.sun.javafx.sg.prism.GrowableDataBuffer.putByte, com.sun.javafx.sg.prism.GrowableDataBuffer.putFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeParam(byte arg0, byte arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.scene.canvas.GraphicsContext.getBuffer, com.sun.javafx.sg.prism.GrowableDataBuffer.putByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void updateTransform() {
        // Байткод инструкций: 50
        // Вызовы методов: javafx.scene.canvas.GraphicsContext.getBuffer, com.sun.javafx.sg.prism.GrowableDataBuffer.putByte, com.sun.javafx.geom.transform.Affine2D.getMxx, com.sun.javafx.sg.prism.GrowableDataBuffer.putDouble, com.sun.javafx.geom.transform.Affine2D.getMxy
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.txdirty, javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void updateDimensions() {
        // Байткод инструкций: 19
        // Вызовы методов: javafx.scene.canvas.GraphicsContext.getBuffer, com.sun.javafx.sg.prism.GrowableDataBuffer.putByte, javafx.scene.canvas.Canvas.getWidth, com.sun.javafx.sg.prism.GrowableDataBuffer.putFloat, javafx.scene.canvas.Canvas.getHeight
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.theCanvas
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void reset() {
        // Байткод инструкций: 67
        // Вызовы методов: javafx.scene.canvas.GraphicsContext.getBuffer, com.sun.javafx.sg.prism.GrowableDataBuffer.writeValuePosition, javafx.scene.canvas.Canvas.isRendererFallingBehind, com.sun.javafx.sg.prism.GrowableDataBuffer.reset, com.sun.javafx.sg.prism.GrowableDataBuffer.putByte и другие...
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.theCanvas, javafx.scene.canvas.GraphicsContext.txdirty, javafx.scene.canvas.GraphicsContext.pathDirty, javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.numClipPaths
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void resetIfCovers(javafx.scene.paint.Paint arg0, double arg1, double arg2, double arg3, double arg4) {
        // Байткод инструкций: 82
        // Вызовы методов: com.sun.javafx.geom.transform.Affine2D.isTranslateOrIdentity, com.sun.javafx.geom.transform.Affine2D.getMxt, com.sun.javafx.geom.transform.Affine2D.getMyt, javafx.scene.canvas.Canvas.getWidth, javafx.scene.canvas.Canvas.getHeight и другие...
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.transform, javafx.scene.canvas.GraphicsContext.theCanvas, javafx.scene.canvas.GraphicsContext$State.blendop, javafx.scene.effect.BlendMode.SRC_OVER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.scene.canvas.Canvas getCanvas() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.theCanvas
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void save() {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.scene.canvas.GraphicsContext$State.copy, java.util.LinkedList.push
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.stateStack, javafx.scene.canvas.GraphicsContext.curState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void restore() {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.LinkedList.isEmpty, java.util.LinkedList.pop, javafx.scene.canvas.GraphicsContext$State.restore
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.stateStack, javafx.scene.canvas.GraphicsContext.txdirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void translate(double arg0, double arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.javafx.geom.transform.Affine2D.translate
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.transform, javafx.scene.canvas.GraphicsContext.txdirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void scale(double arg0, double arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.javafx.geom.transform.Affine2D.scale
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.transform, javafx.scene.canvas.GraphicsContext.txdirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void rotate(double arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Math.toRadians, com.sun.javafx.geom.transform.Affine2D.rotate
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.transform, javafx.scene.canvas.GraphicsContext.txdirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void transform(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.javafx.geom.transform.Affine2D.concatenate
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.transform, javafx.scene.canvas.GraphicsContext.txdirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void transform(javafx.scene.transform.Affine arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: javafx.scene.transform.Affine.getMxx, javafx.scene.transform.Affine.getMxy, javafx.scene.transform.Affine.getTx, javafx.scene.transform.Affine.getMyx, javafx.scene.transform.Affine.getMyy
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.transform, javafx.scene.canvas.GraphicsContext.txdirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setTransform(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.javafx.geom.transform.Affine2D.setTransform
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.transform, javafx.scene.canvas.GraphicsContext.txdirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setTransform(javafx.scene.transform.Affine arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: javafx.scene.transform.Affine.getMxx, javafx.scene.transform.Affine.getMyx, javafx.scene.transform.Affine.getMxy, javafx.scene.transform.Affine.getMyy, javafx.scene.transform.Affine.getTx
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.transform, javafx.scene.canvas.GraphicsContext.txdirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.scene.transform.Affine getTransform(javafx.scene.transform.Affine arg0) {
        // Байткод инструкций: 63
        // Вызовы методов: javafx.scene.transform.Affine.<init>, com.sun.javafx.geom.transform.Affine2D.getMxx, javafx.scene.transform.Affine.setMxx, com.sun.javafx.geom.transform.Affine2D.getMxy, javafx.scene.transform.Affine.setMxy и другие...
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.scene.transform.Affine getTransform() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.canvas.GraphicsContext.getTransform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setGlobalAlpha(double arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: javafx.scene.canvas.GraphicsContext.writeParam
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.globalAlpha
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double getGlobalAlpha() {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.globalAlpha
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public void setGlobalBlendMode(javafx.scene.effect.BlendMode arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: javafx.scene.canvas.GraphicsContext.getBuffer, com.sun.javafx.sg.prism.GrowableDataBuffer.putByte, com.sun.scenario.effect.EffectHelper.getToolkitBlendMode, com.sun.javafx.sg.prism.GrowableDataBuffer.putObject
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.blendop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.scene.effect.BlendMode getGlobalBlendMode() {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.blendop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setFill(javafx.scene.paint.Paint arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: javafx.scene.canvas.GraphicsContext.writePaint
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.fill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.scene.paint.Paint getFill() {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.fill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setStroke(javafx.scene.paint.Paint arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: javafx.scene.canvas.GraphicsContext.writePaint
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.stroke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.scene.paint.Paint getStroke() {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.stroke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setLineWidth(double arg0) {
        // Байткод инструкций: 24
        // Числовые константы: Infinity
        // Вызовы методов: javafx.scene.canvas.GraphicsContext.writeParam
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.linewidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double getLineWidth() {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.linewidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public void setLineCap(javafx.scene.shape.StrokeLineCap arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: javafx.scene.shape.StrokeLineCap.ordinal, javafx.scene.canvas.GraphicsContext.writeParam
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.linecap, javafx.scene.canvas.GraphicsContext$2.$SwitchMap$javafx$scene$shape$StrokeLineCap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.scene.shape.StrokeLineCap getLineCap() {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.linecap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setLineJoin(javafx.scene.shape.StrokeLineJoin arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: javafx.scene.shape.StrokeLineJoin.ordinal, javafx.scene.canvas.GraphicsContext.writeParam
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.linejoin, javafx.scene.canvas.GraphicsContext$2.$SwitchMap$javafx$scene$shape$StrokeLineJoin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.scene.shape.StrokeLineJoin getLineJoin() {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.linejoin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setMiterLimit(double arg0) {
        // Байткод инструкций: 24
        // Числовые константы: Infinity
        // Вызовы методов: javafx.scene.canvas.GraphicsContext.writeParam
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.miterlimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double getMiterLimit() {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.miterlimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public void setLineDashes(double[] arg0) {
        // Байткод инструкций: 110
        // Числовые константы: Infinity
        // Вызовы методов: java.util.Arrays.copyOf, java.lang.System.arraycopy, javafx.scene.canvas.GraphicsContext.getBuffer, com.sun.javafx.sg.prism.GrowableDataBuffer.putByte, com.sun.javafx.sg.prism.GrowableDataBuffer.putObject и другие...
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.dashes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double[] getLineDashes() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Arrays.copyOf
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.dashes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setLineDashOffset(double arg0) {
        // Байткод инструкций: 18
        // Числовые константы: -Infinity, Infinity
        // Вызовы методов: javafx.scene.canvas.GraphicsContext.writeParam
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.dashOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double getLineDashOffset() {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.dashOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public void setFont(javafx.scene.text.Font arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: javafx.scene.canvas.GraphicsContext.getBuffer, com.sun.javafx.sg.prism.GrowableDataBuffer.putByte, com.sun.javafx.scene.text.FontHelper.getNativeFont, com.sun.javafx.sg.prism.GrowableDataBuffer.putObject
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.font
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.scene.text.Font getFont() {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.font
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setFontSmoothingType(javafx.scene.text.FontSmoothingType arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: javafx.scene.text.FontSmoothingType.ordinal, javafx.scene.canvas.GraphicsContext.writeParam
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.fontsmoothing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.scene.text.FontSmoothingType getFontSmoothingType() {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.fontsmoothing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setTextAlign(javafx.scene.text.TextAlignment arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: javafx.scene.text.TextAlignment.ordinal, javafx.scene.canvas.GraphicsContext.writeParam
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.textalign, javafx.scene.canvas.GraphicsContext$2.$SwitchMap$javafx$scene$text$TextAlignment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.scene.text.TextAlignment getTextAlign() {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.textalign
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setTextBaseline(javafx.geometry.VPos arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: javafx.geometry.VPos.ordinal, javafx.scene.canvas.GraphicsContext.writeParam
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.textbaseline, javafx.scene.canvas.GraphicsContext$2.$SwitchMap$javafx$geometry$VPos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.geometry.VPos getTextBaseline() {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.textbaseline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void fillText(java.lang.String arg0, double arg1, double arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.canvas.GraphicsContext.writeText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void strokeText(java.lang.String arg0, double arg1, double arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.canvas.GraphicsContext.writeText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fillText(java.lang.String arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.canvas.GraphicsContext.writeText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void strokeText(java.lang.String arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.scene.canvas.GraphicsContext.writeText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setFillRule(javafx.scene.shape.FillRule arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: javafx.scene.canvas.GraphicsContext.writeParam
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.fillRule, javafx.scene.shape.FillRule.EVEN_ODD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.scene.shape.FillRule getFillRule() {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.fillRule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setImageSmoothing(boolean arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: javafx.scene.canvas.GraphicsContext.getBuffer, com.sun.javafx.sg.prism.GrowableDataBuffer.putByte, com.sun.javafx.sg.prism.GrowableDataBuffer.putBoolean
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.imageSmoothing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isImageSmoothing() {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.imageSmoothing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void beginPath() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.geom.Path2D.reset, javafx.scene.canvas.GraphicsContext.markPathDirty
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.path
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void moveTo(double arg0, double arg1) {
        // Байткод инструкций: 37
        // Вызовы методов: com.sun.javafx.geom.transform.Affine2D.transform, com.sun.javafx.geom.Path2D.moveTo, javafx.scene.canvas.GraphicsContext.markPathDirty
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.coords, javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.transform, javafx.scene.canvas.GraphicsContext.path
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void lineTo(double arg0, double arg1) {
        // Байткод инструкций: 53
        // Вызовы методов: com.sun.javafx.geom.transform.Affine2D.transform, com.sun.javafx.geom.Path2D.getNumCommands, com.sun.javafx.geom.Path2D.moveTo, com.sun.javafx.geom.Path2D.lineTo, javafx.scene.canvas.GraphicsContext.markPathDirty и другие...
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.coords, javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.transform, javafx.scene.canvas.GraphicsContext.path
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void quadraticCurveTo(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 73
        // Вызовы методов: com.sun.javafx.geom.transform.Affine2D.transform, com.sun.javafx.geom.Path2D.getNumCommands, com.sun.javafx.geom.Path2D.moveTo, com.sun.javafx.geom.Path2D.quadTo, javafx.scene.canvas.GraphicsContext.markPathDirty и другие...
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.coords, javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.transform, javafx.scene.canvas.GraphicsContext.path
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void bezierCurveTo(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 93
        // Вызовы методов: com.sun.javafx.geom.transform.Affine2D.transform, com.sun.javafx.geom.Path2D.getNumCommands, com.sun.javafx.geom.Path2D.moveTo, com.sun.javafx.geom.Path2D.curveTo, javafx.scene.canvas.GraphicsContext.markPathDirty и другие...
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.coords, javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.transform, javafx.scene.canvas.GraphicsContext.path
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void arcTo(double arg0, double arg1, double arg2, double arg3, double arg4) {
        // Байткод инструкций: 33
        // Вызовы методов: com.sun.javafx.geom.Path2D.getNumCommands, javafx.scene.canvas.GraphicsContext.moveTo, javafx.scene.canvas.GraphicsContext.lineTo, javafx.scene.canvas.GraphicsContext.tryArcTo
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.path
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static double lenSq(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 16
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private boolean tryArcTo(float arg0, float arg1, float arg2, float arg3, float arg4) {
        // Байткод инструкций: 520
        // Числовые константы: 2.0, 2.0, 2.0, 2.0, 2.0 и еще 4
        // Вызовы методов: com.sun.javafx.geom.transform.Affine2D.isTranslateOrIdentity, com.sun.javafx.geom.Path2D.getCurrentX, com.sun.javafx.geom.transform.Affine2D.getMxt, com.sun.javafx.geom.Path2D.getCurrentY, com.sun.javafx.geom.transform.Affine2D.getMyt и другие...
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.transform, javafx.scene.canvas.GraphicsContext.path, javafx.scene.canvas.GraphicsContext.coords
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void arc(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 37
        // Числовые константы: 2.0, 2.0
        // Вызовы методов: com.sun.javafx.geom.Arc2D.<init>, com.sun.javafx.geom.Arc2D.getPathIterator, com.sun.javafx.geom.Path2D.append, javafx.scene.canvas.GraphicsContext.markPathDirty
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.path, javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void rect(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 129
        // Вызовы методов: com.sun.javafx.geom.transform.Affine2D.deltaTransform, com.sun.javafx.geom.transform.Affine2D.getMxt, com.sun.javafx.geom.transform.Affine2D.getMyt, com.sun.javafx.geom.Path2D.moveTo, com.sun.javafx.geom.Path2D.lineTo и другие...
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.coords, javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.transform, javafx.scene.canvas.GraphicsContext.path
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void appendSVGPath(java.lang.String arg0) {
        // Байткод инструкций: 158
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, com.sun.javafx.geom.Path2D.getNumCommands, com.sun.javafx.geom.Path2D.<init>, com.sun.javafx.geom.transform.Affine2D.isTranslateOrIdentity и другие...
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.path, javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.transform, javafx.scene.canvas.GraphicsContext.coords
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void closePath() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.geom.Path2D.getNumCommands, com.sun.javafx.geom.Path2D.closePath, javafx.scene.canvas.GraphicsContext.markPathDirty
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.path
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fill() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.canvas.GraphicsContext.writePath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void stroke() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.canvas.GraphicsContext.writePath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clip() {
        // Байткод инструкций: 27
        // Вызовы методов: com.sun.javafx.geom.Path2D.<init>, java.util.LinkedList.addLast, javafx.scene.canvas.GraphicsContext.getBuffer, com.sun.javafx.sg.prism.GrowableDataBuffer.putByte, com.sun.javafx.sg.prism.GrowableDataBuffer.putObject
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.path, javafx.scene.canvas.GraphicsContext.clipStack, javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.numClipPaths
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isPointInPath(double arg0, double arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.geom.Path2D.contains
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.path
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clearRect(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 24
        // Вызовы методов: javafx.scene.canvas.GraphicsContext.resetIfCovers, javafx.scene.canvas.GraphicsContext.writeOp4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fillRect(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 26
        // Вызовы методов: javafx.scene.canvas.GraphicsContext.resetIfCovers, javafx.scene.canvas.GraphicsContext.writeOp4
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.fill
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void strokeRect(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 18
        // Вызовы методов: javafx.scene.canvas.GraphicsContext.writeOp4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fillOval(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 17
        // Вызовы методов: javafx.scene.canvas.GraphicsContext.writeOp4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void strokeOval(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 18
        // Вызовы методов: javafx.scene.canvas.GraphicsContext.writeOp4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fillArc(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, javafx.scene.shape.ArcType arg6) {
        // Байткод инструкций: 24
        // Вызовы методов: javafx.scene.canvas.GraphicsContext.writeArcType, javafx.scene.canvas.GraphicsContext.writeOp6
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void strokeArc(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, javafx.scene.shape.ArcType arg6) {
        // Байткод инструкций: 24
        // Вызовы методов: javafx.scene.canvas.GraphicsContext.writeArcType, javafx.scene.canvas.GraphicsContext.writeOp6
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fillRoundRect(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 19
        // Вызовы методов: javafx.scene.canvas.GraphicsContext.writeOp6
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void strokeRoundRect(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 19
        // Вызовы методов: javafx.scene.canvas.GraphicsContext.writeOp6
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void strokeLine(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.canvas.GraphicsContext.writeOp4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fillPolygon(double[] arg0, double[] arg1, int arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.canvas.GraphicsContext.writePoly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void strokePolygon(double[] arg0, double[] arg1, int arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.canvas.GraphicsContext.writePoly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void strokePolyline(double[] arg0, double[] arg1, int arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.canvas.GraphicsContext.writePoly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawImage(javafx.scene.image.Image arg0, double arg1, double arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: javafx.scene.image.Image.getWidth, javafx.scene.image.Image.getHeight, javafx.scene.canvas.GraphicsContext.writeImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawImage(javafx.scene.image.Image arg0, double arg1, double arg2, double arg3, double arg4) {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.scene.canvas.GraphicsContext.writeImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void drawImage(javafx.scene.image.Image arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.scene.canvas.GraphicsContext.writeImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.scene.image.PixelWriter getPixelWriter() {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.canvas.GraphicsContext$1.<init>
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.writer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setEffect(javafx.scene.effect.Effect arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: javafx.scene.canvas.GraphicsContext.getBuffer, com.sun.javafx.sg.prism.GrowableDataBuffer.putByte, com.sun.javafx.sg.prism.GrowableDataBuffer.putObject, com.sun.scenario.effect.EffectHelper.copy, com.sun.scenario.effect.EffectHelper.sync
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.effect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.scene.effect.Effect getEffect(javafx.scene.effect.Effect arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.scenario.effect.EffectHelper.copy
        // Доступ к полям: javafx.scene.canvas.GraphicsContext.curState, javafx.scene.canvas.GraphicsContext$State.effect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void applyEffect(javafx.scene.effect.Effect arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: javafx.scene.canvas.GraphicsContext.getBuffer, com.sun.javafx.sg.prism.GrowableDataBuffer.putByte, com.sun.scenario.effect.EffectHelper.copy, com.sun.scenario.effect.EffectHelper.sync, com.sun.scenario.effect.EffectHelper.getPeer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
