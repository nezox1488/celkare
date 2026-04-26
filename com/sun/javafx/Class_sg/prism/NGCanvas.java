package com.sun.javafx.sg.prism;

// Декомпилировано с демаппингом из: com/sun/javafx/sg/prism/NGCanvas.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class NGCanvas extends com.sun.javafx.sg.prism.NGNode {

    // ========== ПОЛЯ ==========
    public static final byte ATTR_BASE = 0;
    public static final byte GLOBAL_ALPHA = 0;
    public static final byte COMP_MODE = 1;
    public static final byte FILL_PAINT = 2;
    public static final byte STROKE_PAINT = 3;
    public static final byte LINE_WIDTH = 4;
    public static final byte LINE_CAP = 5;
    public static final byte LINE_JOIN = 6;
    public static final byte MITER_LIMIT = 7;
    public static final byte FONT = 8;
    public static final byte TEXT_ALIGN = 9;
    public static final byte TEXT_BASELINE = 10;
    public static final byte TRANSFORM = 11;
    public static final byte EFFECT = 12;
    public static final byte PUSH_CLIP = 13;
    public static final byte POP_CLIP = 14;
    public static final byte ARC_TYPE = 15;
    public static final byte FILL_RULE = 16;
    public static final byte DASH_ARRAY = 17;
    public static final byte DASH_OFFSET = 18;
    public static final byte FONT_SMOOTH = 19;
    public static final byte IMAGE_SMOOTH = 20;
    public static final byte OP_BASE = 25;
    public static final byte FILL_RECT = 25;
    public static final byte STROKE_RECT = 26;
    public static final byte CLEAR_RECT = 27;
    public static final byte STROKE_LINE = 28;
    public static final byte FILL_OVAL = 29;
    public static final byte STROKE_OVAL = 30;
    public static final byte FILL_ROUND_RECT = 31;
    public static final byte STROKE_ROUND_RECT = 32;
    public static final byte FILL_ARC = 33;
    public static final byte STROKE_ARC = 34;
    public static final byte FILL_TEXT = 35;
    public static final byte STROKE_TEXT = 36;
    public static final byte PATH_BASE = 40;
    public static final byte PATHSTART = 40;
    public static final byte MOVETO = 41;
    public static final byte LINETO = 42;
    public static final byte QUADTO = 43;
    public static final byte CUBICTO = 44;
    public static final byte CLOSEPATH = 45;
    public static final byte PATHEND = 46;
    public static final byte FILL_PATH = 47;
    public static final byte STROKE_PATH = 48;
    public static final byte IMG_BASE = 50;
    public static final byte DRAW_IMAGE = 50;
    public static final byte DRAW_SUBIMAGE = 51;
    public static final byte PUT_ARGB = 52;
    public static final byte PUT_ARGBPRE_BUF = 53;
    public static final byte FX_BASE = 60;
    public static final byte FX_APPLY_EFFECT = 60;
    public static final byte UTIL_BASE = 70;
    public static final byte RESET = 70;
    public static final byte SET_DIMS = 71;
    public static final byte CAP_BUTT = 0;
    public static final byte CAP_ROUND = 1;
    public static final byte CAP_SQUARE = 2;
    public static final byte JOIN_MITER = 0;
    public static final byte JOIN_ROUND = 1;
    public static final byte JOIN_BEVEL = 2;
    public static final byte ARC_OPEN = 0;
    public static final byte ARC_CHORD = 1;
    public static final byte ARC_PIE = 2;
    public static final byte SMOOTH_GRAY;
    public static final byte SMOOTH_LCD;
    public static final byte ALIGN_LEFT = 0;
    public static final byte ALIGN_CENTER = 1;
    public static final byte ALIGN_RIGHT = 2;
    public static final byte ALIGN_JUSTIFY = 3;
    public static final byte BASE_TOP = 0;
    public static final byte BASE_MIDDLE = 1;
    public static final byte BASE_ALPHABETIC = 2;
    public static final byte BASE_BOTTOM = 3;
    public static final byte FILL_RULE_NON_ZERO = 0;
    public static final byte FILL_RULE_EVEN_ODD = 1;
    private static com.sun.scenario.effect.Blend BLENDER;
    private com.sun.javafx.sg.prism.GrowableDataBuffer thebuf;
    private final float highestPixelScale;
    private int field130;
    private int field131;
    private int field128;
    private int field129;
    private com.sun.javafx.sg.prism.NGCanvas$RenderBuf field132;
    private com.sun.javafx.sg.prism.NGCanvas$RenderBuf temp;
    private com.sun.javafx.sg.prism.NGCanvas$RenderBuf clip;
    private float globalAlpha;
    private com.sun.scenario.effect.Blend$Mode blendmode;
    private com.sun.prism.paint.Paint fillPaint;
    private com.sun.prism.paint.Paint strokePaint;
    private float linewidth;
    private int linecap;
    private int linejoin;
    private float miterlimit;
    private double[] dashes;
    private float dashOffset;
    private com.sun.prism.BasicStroke stroke;
    private com.sun.javafx.geom.Path2D path;
    private com.sun.javafx.sg.prism.NGText ngtext;
    private com.sun.javafx.text.PrismTextLayout textLayout;
    private com.sun.javafx.font.PGFont pgfont;
    private int smoothing;
    private boolean imageSmoothing;
    private int align;
    private int baseline;
    private com.sun.javafx.geom.transform.Affine2D transform;
    private com.sun.javafx.geom.transform.Affine2D inverseTransform;
    private boolean inversedirty;
    private java.util.LinkedList clipStack;
    private int clipsRendered;
    private boolean clipIsRect;
    private com.sun.javafx.geom.Rectangle clipRect;
    private com.sun.scenario.effect.Effect effect;
    private int arctype;
    static float[] TEMP_COORDS;
    private static com.sun.javafx.geom.Arc2D TEMP_ARC;
    private static com.sun.javafx.geom.RectBounds TEMP_RECTBOUNDS;
    static final com.sun.javafx.geom.transform.Affine2D TEMP_PATH_TX;
    static final int[] numCoords;
    com.sun.javafx.geom.Shape untransformedPath;
    private static final float CLIPRECT_TOLERANCE = 0.00390625;
    private static final com.sun.javafx.geom.Rectangle TEMP_RECT;
    private static final int[] prcaps;
    private static final int[] prjoins;
    private static final int[] prbases;
    private static final com.sun.javafx.geom.transform.Affine2D TEMP_TX;

    // ========== МЕТОДЫ ==========

    public NGCanvas() {
        // Байткод инструкций: 92
        // Вызовы методов: com.sun.javafx.sg.prism.NGNode.<init>, com.sun.javafx.sg.prism.NGCanvas$1.<init>, com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.getScreenConfigurationAccessor, com.sun.javafx.tk.Toolkit.getScreens и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGCanvas.untransformedPath, com.sun.javafx.sg.prism.NGCanvas.highestPixelScale, com.sun.javafx.sg.prism.NGCanvas$InitType.PRESERVE_UPPER_LEFT, com.sun.javafx.sg.prism.NGCanvas.cv, com.sun.javafx.sg.prism.NGCanvas$InitType.CLEAR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void initAttributes() {
        // Байткод инструкций: 71
        // Числовые константы: 10.0
        // Вызовы методов: com.sun.javafx.geom.Path2D.setWindingRule, javafx.scene.text.Font.getDefault, com.sun.javafx.scene.text.FontHelper.getNativeFont, javafx.geometry.VPos.ordinal, com.sun.javafx.geom.transform.Affine2D.setToScale и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGCanvas.globalAlpha, com.sun.scenario.effect.Blend$Mode.SRC_OVER, com.sun.javafx.sg.prism.NGCanvas.blendmode, com.sun.prism.paint.Color.BLACK, com.sun.javafx.sg.prism.NGCanvas.fillPaint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.sun.javafx.geom.transform.Affine2D getInverseTransform() {
        // Байткод инструкций: 41
        // Вызовы методов: com.sun.javafx.geom.transform.Affine2D.<init>, com.sun.javafx.geom.transform.Affine2D.setTransform, com.sun.javafx.geom.transform.Affine2D.invert, com.sun.javafx.geom.transform.Affine2D.setToScale
        // Доступ к полям: com.sun.javafx.sg.prism.NGCanvas.inverseTransform, com.sun.javafx.sg.prism.NGCanvas.inversedirty, com.sun.javafx.sg.prism.NGCanvas.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean hasOverlappingContents() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static void shapebounds(com.sun.javafx.geom.Shape arg0, com.sun.javafx.geom.RectBounds arg1, com.sun.javafx.geom.transform.BaseTransform arg2) {
        // Байткод инструкций: 35
        // Числовые константы: Infinity, -Infinity
        // Вызовы методов: com.sun.javafx.geom.Shape.accumulate, com.sun.javafx.geom.RectBounds.setBounds
        // Доступ к полям: com.sun.javafx.sg.prism.NGCanvas.TEMP_COORDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void strokebounds(com.sun.prism.BasicStroke arg0, com.sun.javafx.geom.Shape arg1, com.sun.javafx.geom.RectBounds arg2, com.sun.javafx.geom.transform.BaseTransform arg3) {
        // Байткод инструкций: 36
        // Числовые константы: Infinity, -Infinity
        // Вызовы методов: com.sun.prism.BasicStroke.accumulateShapeBounds, com.sun.javafx.geom.RectBounds.setBounds
        // Доступ к полям: com.sun.javafx.sg.prism.NGCanvas.TEMP_COORDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void runOnRenderThread(java.lang.Runnable arg0) {
        // Байткод инструкций: 39
        // Строковые константы: "QuantumRenderer"
        // Вызовы методов: java.lang.Thread.currentThread, java.lang.Thread.getName, java.lang.String.startsWith, java.lang.Runnable.run, java.util.concurrent.FutureTask.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean printedCanvas(com.sun.prism.Graphics arg0) {
        // Байткод инструкций: 87
        // Вызовы методов: com.sun.prism.Graphics.getResourceFactory, com.sun.prism.ResourceFactory.isCompatibleTexture, com.sun.prism.RTTexture.getContentWidth, com.sun.prism.RTTexture.getContentHeight, com.sun.prism.ResourceFactory.createRTTexture и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGCanvas.cv, com.sun.javafx.sg.prism.NGCanvas$RenderBuf.tex, com.sun.prism.Texture$WrapMode.CLAMP_TO_ZERO, com.sun.prism.CompositeMode.SRC, com.sun.javafx.sg.prism.NGCanvas$RenderBuf.savedPixelData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void renderContent(com.sun.prism.Graphics arg0) {
        // Байткод инструкций: 79
        // Вызовы методов: com.sun.javafx.sg.prism.NGCanvas.printedCanvas, com.sun.javafx.sg.prism.NGCanvas.initCanvas, com.sun.javafx.sg.prism.NGCanvas.renderStream, com.sun.javafx.sg.prism.GrowableDataBuffer.returnBuffer, com.sun.prism.Graphics.drawTexture и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGCanvas.cv, com.sun.javafx.sg.prism.NGCanvas$RenderBuf.tex, com.sun.javafx.sg.prism.NGCanvas.thebuf, com.sun.javafx.sg.prism.NGCanvas.tw, com.sun.javafx.sg.prism.NGCanvas.highestPixelScale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void renderForcedContent(com.sun.prism.Graphics arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: com.sun.javafx.sg.prism.NGCanvas.initCanvas, com.sun.javafx.sg.prism.NGCanvas.renderStream, com.sun.javafx.sg.prism.GrowableDataBuffer.returnBuffer, com.sun.javafx.sg.prism.NGCanvas$RenderBuf.save
        // Доступ к полям: com.sun.javafx.sg.prism.NGCanvas.thebuf, com.sun.javafx.sg.prism.NGCanvas.cv, com.sun.javafx.sg.prism.NGCanvas$RenderBuf.tex, com.sun.javafx.sg.prism.NGCanvas.tw, com.sun.javafx.sg.prism.NGCanvas.th
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void initCanvas(com.sun.prism.Graphics arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: com.sun.javafx.sg.prism.NGCanvas$RenderBuf.dispose, com.sun.javafx.sg.prism.NGCanvas$RenderBuf.validate, com.sun.prism.RTTexture.contentsUseful, com.sun.prism.RTTexture.makePermanent, com.sun.prism.RTTexture.lock
        // Доступ к полям: com.sun.javafx.sg.prism.NGCanvas.tw, com.sun.javafx.sg.prism.NGCanvas.th, com.sun.javafx.sg.prism.NGCanvas.cv, com.sun.javafx.sg.prism.NGCanvas$RenderBuf.tex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void clearCanvas(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 32
        // Вызовы методов: com.sun.prism.Graphics.setCompositeMode, com.sun.prism.Graphics.setTransform, com.sun.prism.Graphics.fillQuad
        // Доступ к полям: com.sun.javafx.sg.prism.NGCanvas.cv, com.sun.javafx.sg.prism.NGCanvas$RenderBuf.g, com.sun.prism.CompositeMode.CLEAR, com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM, com.sun.prism.CompositeMode.SRC_OVER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void resetClip(boolean arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.javafx.sg.prism.NGCanvas$RenderBuf.dispose
        // Доступ к полям: com.sun.javafx.sg.prism.NGCanvas.clip, com.sun.javafx.sg.prism.NGCanvas.clipsRendered, com.sun.javafx.sg.prism.NGCanvas.clipIsRect, com.sun.javafx.sg.prism.NGCanvas.clipRect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean initClip() {
        // Байткод инструкций: 171
        // Числовые константы: 0.00390625
        // Вызовы методов: com.sun.javafx.sg.prism.NGCanvas$RenderBuf.validate, com.sun.prism.RTTexture.contentsUseful, com.sun.javafx.sg.prism.NGCanvas.resetClip, java.util.LinkedList.size, java.util.LinkedList.get и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGCanvas.clipIsRect, com.sun.javafx.sg.prism.NGCanvas.clip, com.sun.javafx.sg.prism.NGCanvas.cv, com.sun.javafx.sg.prism.NGCanvas$RenderBuf.g, com.sun.javafx.sg.prism.NGCanvas.tw
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void renderClip(com.sun.javafx.geom.Shape arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: com.sun.javafx.sg.prism.NGCanvas$RenderBuf.validate, com.sun.prism.Graphics.setPaint, com.sun.prism.Graphics.setTransform, com.sun.prism.Graphics.fill, com.sun.javafx.sg.prism.NGCanvas.blendAthruBintoC
        // Доступ к полям: com.sun.javafx.sg.prism.NGCanvas.temp, com.sun.javafx.sg.prism.NGCanvas.cv, com.sun.javafx.sg.prism.NGCanvas$RenderBuf.g, com.sun.javafx.sg.prism.NGCanvas.tw, com.sun.javafx.sg.prism.NGCanvas.th
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.sun.javafx.geom.Rectangle applyEffectOnAintoC(com.sun.scenario.effect.Effect arg0, com.sun.scenario.effect.Effect arg1, com.sun.javafx.geom.transform.BaseTransform arg2, com.sun.javafx.geom.Rectangle arg3, com.sun.prism.CompositeMode arg4, com.sun.javafx.sg.prism.NGCanvas$RenderBuf arg5) {
        // Байткод инструкций: 64
        // Вызовы методов: com.sun.prism.RTTexture.getAssociatedScreen, com.sun.scenario.effect.impl.prism.PrFilterContext.getInstance, com.sun.scenario.effect.Effect.filter, com.sun.scenario.effect.ImageData.getUntransformedBounds, com.sun.scenario.effect.ImageData.getUntransformedImage и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGCanvas$RenderBuf.tex, com.sun.javafx.sg.prism.NGCanvas$RenderBuf.g, com.sun.javafx.geom.Rectangle.x, com.sun.javafx.geom.Rectangle.y, com.sun.javafx.geom.Rectangle.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void blendAthruBintoC(com.sun.javafx.sg.prism.NGCanvas$RenderBuf arg0, com.sun.scenario.effect.Blend$Mode arg1, com.sun.javafx.sg.prism.NGCanvas$RenderBuf arg2, com.sun.javafx.geom.RectBounds arg3, com.sun.prism.CompositeMode arg4, com.sun.javafx.sg.prism.NGCanvas$RenderBuf arg5) {
        // Байткод инструкций: 33
        // Вызовы методов: com.sun.scenario.effect.Blend.setTopInput, com.sun.scenario.effect.Blend.setBottomInput, com.sun.scenario.effect.Blend.setMode, com.sun.javafx.geom.Rectangle.<init>, com.sun.javafx.sg.prism.NGCanvas.applyEffectOnAintoC
        // Доступ к полям: com.sun.javafx.sg.prism.NGCanvas.BLENDER, com.sun.javafx.sg.prism.NGCanvas$RenderBuf.input, com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setupFill(com.sun.prism.Graphics arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.prism.Graphics.setPaint
        // Доступ к полям: com.sun.javafx.sg.prism.NGCanvas.fillPaint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.sun.prism.BasicStroke getStroke() {
        // Байткод инструкций: 24
        // Вызовы методов: com.sun.prism.BasicStroke.<init>
        // Доступ к полям: com.sun.javafx.sg.prism.NGCanvas.stroke, com.sun.javafx.sg.prism.NGCanvas.linewidth, com.sun.javafx.sg.prism.NGCanvas.linecap, com.sun.javafx.sg.prism.NGCanvas.linejoin, com.sun.javafx.sg.prism.NGCanvas.miterlimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void setupStroke(com.sun.prism.Graphics arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.sg.prism.NGCanvas.getStroke, com.sun.prism.Graphics.setStroke, com.sun.prism.Graphics.setPaint
        // Доступ к полям: com.sun.javafx.sg.prism.NGCanvas.strokePaint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void renderStream(com.sun.javafx.sg.prism.GrowableDataBuffer arg0) {
        // Байткод инструкций: 981
        // Числовые константы: 255.0, 255.0, 255.0, 255.0
        // Вызовы методов: com.sun.javafx.sg.prism.GrowableDataBuffer.hasValues, com.sun.javafx.sg.prism.GrowableDataBuffer.getByte, com.sun.javafx.sg.prism.NGCanvas.initAttributes, com.sun.javafx.sg.prism.NGCanvas.clearCanvas, com.sun.javafx.sg.prism.GrowableDataBuffer.getFloat и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGCanvas.tw, com.sun.javafx.sg.prism.NGCanvas.cw, com.sun.javafx.sg.prism.NGCanvas.th, com.sun.javafx.sg.prism.NGCanvas.ch, com.sun.javafx.sg.prism.NGCanvas.highestPixelScale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handleRenderOp(int arg0, com.sun.javafx.sg.prism.GrowableDataBuffer arg1, com.sun.prism.Graphics arg2, com.sun.javafx.geom.RectBounds arg3) {
        // Байткод инструкций: 776
        // Числовые константы: -1.0
        // Вызовы методов: com.sun.javafx.sg.prism.NGCanvas.shapebounds, com.sun.javafx.sg.prism.NGCanvas.setupFill, com.sun.prism.Graphics.fill, com.sun.javafx.sg.prism.NGCanvas.getStroke, com.sun.javafx.sg.prism.NGCanvas.strokebounds и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGCanvas.path, com.sun.javafx.geom.transform.BaseTransform.IDENTITY_TRANSFORM, com.sun.javafx.sg.prism.NGCanvas.untransformedPath, com.sun.javafx.sg.prism.NGCanvas.transform, com.sun.prism.CompositeMode.CLEAR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void computeTextLayoutBounds(com.sun.javafx.geom.RectBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1, float arg2, float arg3, float arg4, int arg5) {
        // Байткод инструкций: 51
        // Вызовы методов: com.sun.javafx.text.PrismTextLayout.getBounds, com.sun.javafx.geom.transform.Affine2D.setTransform, com.sun.javafx.geom.transform.Affine2D.scale, com.sun.javafx.geom.transform.Affine2D.translate, com.sun.javafx.geom.transform.Affine2D.transform и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGCanvas.textLayout, com.sun.javafx.sg.prism.NGCanvas.TEMP_TX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void txBounds(com.sun.javafx.geom.RectBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 54
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.getType, com.sun.javafx.geom.transform.BaseTransform.getMxt, com.sun.javafx.geom.transform.BaseTransform.getMyt, com.sun.javafx.geom.RectBounds.getMinX, com.sun.javafx.geom.RectBounds.getMinY и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void inverseTxBounds(com.sun.javafx.geom.RectBounds arg0, com.sun.javafx.geom.transform.BaseTransform arg1) {
        // Байткод инструкций: 61
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.getType, com.sun.javafx.geom.transform.BaseTransform.getMxt, com.sun.javafx.geom.transform.BaseTransform.getMyt, com.sun.javafx.geom.RectBounds.getMinX, com.sun.javafx.geom.RectBounds.getMinY и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void updateBounds(float arg0, float arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Math.ceil, com.sun.javafx.sg.prism.NGCanvas.geometryChanged
        // Доступ к полям: com.sun.javafx.sg.prism.NGCanvas.highestPixelScale, com.sun.javafx.sg.prism.NGCanvas.tw, com.sun.javafx.sg.prism.NGCanvas.th
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean updateRendering(com.sun.javafx.sg.prism.GrowableDataBuffer arg0) {
        // Байткод инструкций: 58
        // Вызовы методов: com.sun.javafx.sg.prism.GrowableDataBuffer.isEmpty, com.sun.javafx.sg.prism.GrowableDataBuffer.returnBuffer, com.sun.javafx.sg.prism.GrowableDataBuffer.peekByte, com.sun.javafx.sg.prism.GrowableDataBuffer.append, com.sun.javafx.sg.prism.NGCanvas.geometryChanged и другие...
        // Доступ к полям: com.sun.javafx.sg.prism.NGCanvas.thebuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static void lambda$printedCanvas$0(com.sun.javafx.sg.prism.NGCanvas$PixelData arg0, com.sun.prism.RTTexture arg1, com.sun.prism.Graphics arg2, int arg3, int arg4) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.sg.prism.NGCanvas$PixelData.save, com.sun.javafx.sg.prism.NGCanvas$PixelData.restore
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
