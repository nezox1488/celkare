package com.sun.prism.impl.shape;

// Декомпилировано с демаппингом из: com/sun/prism/impl/shape/DMarlinPrismUtils.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class DMarlinPrismUtils {

    // ========== ПОЛЯ ==========
    private static final boolean FORCE_NO_AA = 0;
    static final boolean DISABLE_2ND_STROKER_CLIPPING = 1;
    static final boolean DO_TRACE_PATH = 0;
    static final boolean DO_CLIP;
    static final boolean DO_CLIP_FILL = 1;
    static final boolean DO_CLIP_RUNTIME_ENABLE;
    static final float UPPER_BND = 1.7014117E38;
    static final float LOWER_BND = -1.7014117E38;

    // ========== МЕТОДЫ ==========

    private DMarlinPrismUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.sun.marlin.DPathConsumer2D initStroker(com.sun.marlin.RendererContext arg0, com.sun.prism.BasicStroke arg1, float arg2, com.sun.javafx.geom.transform.BaseTransform arg3, com.sun.marlin.DPathConsumer2D arg4) {
        // Байткод инструкций: 196
        // Вызовы методов: com.sun.prism.BasicStroke.getDashArray, com.sun.prism.BasicStroke.getDashPhase, com.sun.marlin.Dasher.copyDashArray, com.sun.javafx.geom.transform.BaseTransform.isIdentity, com.sun.javafx.geom.transform.BaseTransform.getMxx и другие...
        // Доступ к полям: com.sun.marlin.RendererContext.dasher, com.sun.marlin.RendererContext.transformerPC2D, com.sun.marlin.MarlinConst.USE_SIMPLIFIER, com.sun.marlin.RendererContext.simplifier, com.sun.marlin.RendererContext.stroker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean nearZero(double arg0) {
        // Байткод инструкций: 14
        // Числовые константы: 2.0
        // Вызовы методов: java.lang.Math.abs, java.lang.Math.ulp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static com.sun.marlin.DPathConsumer2D initRenderer(com.sun.marlin.RendererContext arg0, com.sun.prism.BasicStroke arg1, com.sun.javafx.geom.transform.BaseTransform arg2, com.sun.javafx.geom.Rectangle arg3, int arg4, com.sun.marlin.MarlinRenderer arg5) {
        // Байткод инструкций: 133
        // Числовые константы: 0.001, 0.001, 0.001, 0.001
        // Вызовы методов: com.sun.marlin.MarlinProperties.isDoClipAtRuntime, com.sun.marlin.MarlinRenderer.getOffsetX, com.sun.marlin.MarlinRenderer.getOffsetY, java.util.Arrays.toString, com.sun.marlin.MarlinUtils.logInfo и другие...
        // Доступ к полям: com.sun.prism.impl.shape.DMarlinPrismUtils.DO_CLIP, com.sun.prism.impl.shape.DMarlinPrismUtils.DO_CLIP_RUNTIME_ENABLE, com.sun.marlin.RendererContext.clipRect, com.sun.javafx.geom.Rectangle.y, com.sun.javafx.geom.Rectangle.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.marlin.MarlinRenderer setupRenderer(com.sun.marlin.RendererContext arg0, com.sun.javafx.geom.Shape arg1, com.sun.prism.BasicStroke arg2, com.sun.javafx.geom.transform.BaseTransform arg3, com.sun.javafx.geom.Rectangle arg4, boolean arg5) {
        // Байткод инструкций: 63
        // Вызовы методов: com.sun.javafx.geom.transform.BaseTransform.isIdentity, com.sun.marlin.RendererContext.getRendererNoAA, com.sun.javafx.geom.Path2D.getWindingRule, com.sun.prism.impl.shape.DMarlinPrismUtils.initRenderer, com.sun.prism.impl.shape.DMarlinPrismUtils.feedConsumer и другие...
        // Доступ к полям: com.sun.marlin.RendererContext.renderer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void strokeTo(com.sun.marlin.RendererContext arg0, com.sun.javafx.geom.Shape arg1, com.sun.prism.BasicStroke arg2, float arg3, com.sun.marlin.DPathConsumer2D arg4) {
        // Байткод инструкций: 26
        // Вызовы методов: com.sun.prism.impl.shape.DMarlinPrismUtils.initStroker, com.sun.prism.impl.shape.DMarlinPrismUtils.feedConsumer, com.sun.javafx.geom.Shape.getPathIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void feedConsumer(com.sun.marlin.RendererContext arg0, com.sun.javafx.geom.PathIterator arg1, com.sun.marlin.DPathConsumer2D arg2) {
        // Байткод инструкций: 355
        // Числовые константы: 1.7014117E38, -1.7014117E38, 1.7014117E38, -1.7014117E38, 1.7014117E38 и еще 23
        // Вызовы методов: com.sun.marlin.PathSimplifier.init, com.sun.javafx.geom.PathIterator.isDone, com.sun.javafx.geom.PathIterator.currentSegment, com.sun.marlin.DPathConsumer2D.moveTo, com.sun.marlin.DPathConsumer2D.lineTo и другие...
        // Доступ к полям: com.sun.marlin.MarlinConst.USE_PATH_SIMPLIFIER, com.sun.marlin.RendererContext.pathSimplifier, com.sun.marlin.RendererContext.dirty, com.sun.marlin.RendererContext.float6
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void feedConsumer(com.sun.marlin.RendererContext arg0, com.sun.javafx.geom.Path2D arg1, com.sun.javafx.geom.transform.BaseTransform arg2, com.sun.marlin.DPathConsumer2D arg3) {
        // Байткод инструкций: 523
        // Числовые константы: 1.7014117E38, -1.7014117E38, 1.7014117E38, -1.7014117E38, 1.7014117E38 и еще 23
        // Вызовы методов: com.sun.marlin.PathSimplifier.init, com.sun.javafx.geom.Path2D.getFloatCoordsNoClone, com.sun.javafx.geom.Path2D.getCommandsNoClone, com.sun.javafx.geom.Path2D.getNumCommands, com.sun.javafx.geom.transform.BaseTransform.transform и другие...
        // Доступ к полям: com.sun.marlin.MarlinConst.USE_PATH_SIMPLIFIER, com.sun.marlin.RendererContext.pathSimplifier, com.sun.marlin.RendererContext.dirty, com.sun.marlin.RendererContext.float6
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
