package com.sun.marlin;

// Декомпилировано с демаппингом из: com/sun/marlin/RendererNoAA.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class RendererNoAA implements com.sun.marlin.MarlinRenderer, com.sun.marlin.MarlinConst {

    // ========== ПОЛЯ ==========
    static final boolean DISABLE_RENDER = 0;
    private static final int ALL_BUT_LSB = -2;
    private static final int ERR_STEP_MAX = 2147483647;
    private static final double POWER_2_TO_32 = 4.294967296E9;
    private static final double RDR_OFFSET_X = 0.5;
    private static final double RDR_OFFSET_Y = 0.5;
    public static final long OFF_CURX_OR = 0;
    public static final long OFF_ERROR;
    public static final long OFF_BUMP_X;
    public static final long OFF_BUMP_ERR;
    public static final long OFF_NEXT;
    public static final long OFF_YMAX;
    public static final int SIZEOF_EDGE_BYTES;
    private static final double CUB_DEC_ERR_SUBPIX;
    private static final double CUB_INC_ERR_SUBPIX;
    public static final double CUB_DEC_BND;
    public static final double CUB_INC_BND;
    public static final int CUB_COUNT_LG = 2;
    private static final int CUB_COUNT = 4;
    private static final int CUB_COUNT_2 = 16;
    private static final int CUB_COUNT_3 = 64;
    private static final double CUB_INV_COUNT = 0.25;
    private static final double CUB_INV_COUNT_2 = 0.0625;
    private static final double CUB_INV_COUNT_3 = 0.015625;
    private static final double QUAD_DEC_ERR_SUBPIX;
    public static final double QUAD_DEC_BND;
    private int[] crossings;
    private int[] aux_crossings;
    private int edgeCount;
    private int[] edgePtrs;
    private int[] aux_edgePtrs;
    private int activeEdgeMaxUsed;
    private final com.sun.marlin.IntArrayCache$Reference crossings_ref;
    private final com.sun.marlin.IntArrayCache$Reference edgePtrs_ref;
    private final com.sun.marlin.IntArrayCache$Reference aux_crossings_ref;
    private final com.sun.marlin.IntArrayCache$Reference aux_edgePtrs_ref;
    private int edgeMinY;
    private int edgeMaxY;
    private double edgeMinX;
    private double edgeMaxX;
    private final com.sun.marlin.OffHeapArray edges;
    private int[] edgeBuckets;
    private int[] edgeBucketCounts;
    private int buckets_minY;
    private int buckets_maxY;
    private final com.sun.marlin.IntArrayCache$Reference edgeBuckets_ref;
    private final com.sun.marlin.IntArrayCache$Reference edgeBucketCounts_ref;
    boolean useRLE;
    private int boundsMinX;
    private int boundsMinY;
    private int boundsMaxX;
    private int boundsMaxY;
    private int windingRule;
    private double field95;
    private double field96;
    private double sx0;
    private double sy0;
    final com.sun.marlin.RendererContext rdrCtx;
    private final com.sun.marlin.Curve curve;
    private int[] alphaLine;
    private final com.sun.marlin.IntArrayCache$Reference alphaLine_ref;
    private boolean enableBlkFlags;
    private boolean prevUseBlkFlags;
    private int[] blkFlags;
    private final com.sun.marlin.IntArrayCache$Reference blkFlags_ref;
    private int bbox_spminX;
    private int bbox_spmaxX;
    private int bbox_spminY;
    private int bbox_spmaxY;
    int bboxX0;
    int bboxX1;
    int bboxY0;
    int bboxY1;

    // ========== МЕТОДЫ ==========

    private void quadBreakIntoLinesAndAdd(double arg0, double arg1, com.sun.marlin.Curve arg2, double arg3, double arg4) {
        // Байткод инструкций: 131
        // Числовые константы: 4.0
        // Вызовы методов: java.lang.Math.abs, com.sun.marlin.stats.StatLong.add, com.sun.marlin.RendererNoAA.addLine и другие...
        // Доступ к полям: com.sun.marlin.Curve.dbx, com.sun.marlin.Curve.dby, com.sun.marlin.RendererNoAA.QUAD_DEC_BND, com.sun.marlin.RendererNoAA.DO_STATS, com.sun.marlin.RendererNoAA.rdrCtx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void curveBreakIntoLinesAndAdd(double arg0, double arg1, com.sun.marlin.Curve arg2, double arg3, double arg4) {
        // Байткод инструкций: 245
        // Числовые константы: 2.0, 0.015625, 2.0, 0.015625, 0.0625 и еще 19
        // Вызовы методов: java.lang.Math.abs, com.sun.marlin.stats.StatLong.add, com.sun.marlin.RendererNoAA.addLine и другие...
        // Доступ к полям: com.sun.marlin.Curve.dax, com.sun.marlin.Curve.day, com.sun.marlin.Curve.dbx, com.sun.marlin.Curve.dby, com.sun.marlin.Curve.ax
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void addLine(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 292
        // Числовые константы: 4.294967296E9, 2147483647, 4, 4, 4.294967296E9 и еще 3
        // Вызовы методов: com.sun.marlin.stats.StatLong.add, com.sun.marlin.FloatMath.ceil_int, com.sun.marlin.FloatMath.max, com.sun.marlin.FloatMath.min, com.sun.marlin.ArrayCacheConst.getNewLargeSize и другие...
        // Доступ к полям: com.sun.marlin.RendererNoAA.DO_STATS, com.sun.marlin.RendererNoAA.rdrCtx, com.sun.marlin.RendererContext.stats, com.sun.marlin.RendererStats.stat_rdr_addLine, com.sun.marlin.RendererNoAA.boundsMinY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    RendererNoAA(com.sun.marlin.RendererContext arg0) {
        // Байткод инструкций: 116
        // Числовые константы: 2147483647, -2147483648, Infinity, -Infinity
        // Вызовы методов: java.lang.Object.<init> и другие...
        // Доступ к полям: com.sun.marlin.RendererNoAA.edgeMinY, com.sun.marlin.RendererNoAA.edgeMaxY, com.sun.marlin.RendererNoAA.edgeMinX, com.sun.marlin.RendererNoAA.edgeMaxX, com.sun.marlin.RendererNoAA.useRLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.marlin.RendererNoAA init(int arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 101
        // Числовые константы: 2147483647, -2147483648, Infinity, -Infinity
        // Вызовы методов: com.sun.marlin.MarlinUtils.logInfo, com.sun.marlin.stats.StatLong.add, com.sun.marlin.IntArrayCache$Reference.getArray и другие...
        // Доступ к полям: com.sun.marlin.RendererNoAA.windingRule, com.sun.marlin.RendererNoAA.boundsMinX, com.sun.marlin.RendererNoAA.boundsMaxX, com.sun.marlin.RendererNoAA.boundsMinY, com.sun.marlin.RendererNoAA.boundsMaxY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void dispose() {
        // Байткод инструкций: 172
        // Числовые константы: 2147483647
        // Вызовы методов: com.sun.marlin.stats.StatLong.add, com.sun.marlin.stats.Histogram.add, com.sun.marlin.IntArrayCache$Reference.putArray, com.sun.marlin.OffHeapArray.resize и другие...
        // Доступ к полям: com.sun.marlin.RendererNoAA.DO_STATS, com.sun.marlin.RendererNoAA.rdrCtx, com.sun.marlin.RendererContext.stats, com.sun.marlin.RendererStats.stat_rdr_activeEdges, com.sun.marlin.RendererNoAA.activeEdgeMaxUsed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static double tosubpixx(double arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private static double tosubpixy(double arg0) {
        // Байткод инструкций: 4
        // Числовые константы: 0.5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public void moveTo(double arg0, double arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.marlin.RendererNoAA.closePath, com.sun.marlin.RendererNoAA.tosubpixx, com.sun.marlin.RendererNoAA.tosubpixy
        // Доступ к полям: com.sun.marlin.RendererNoAA.sx0, com.sun.marlin.RendererNoAA.sy0, com.sun.marlin.RendererNoAA.x0, com.sun.marlin.RendererNoAA.y0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void lineTo(double arg0, double arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.marlin.RendererNoAA.tosubpixx, com.sun.marlin.RendererNoAA.tosubpixy, com.sun.marlin.RendererNoAA.addLine
        // Доступ к полям: com.sun.marlin.RendererNoAA.x0, com.sun.marlin.RendererNoAA.y0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void curveTo(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 40
        // Вызовы методов: com.sun.marlin.RendererNoAA.tosubpixx, com.sun.marlin.RendererNoAA.tosubpixy, com.sun.marlin.Curve.set, com.sun.marlin.RendererNoAA.curveBreakIntoLinesAndAdd
        // Доступ к полям: com.sun.marlin.RendererNoAA.curve, com.sun.marlin.RendererNoAA.x0, com.sun.marlin.RendererNoAA.y0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void quadTo(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 36
        // Вызовы методов: com.sun.marlin.RendererNoAA.tosubpixx, com.sun.marlin.RendererNoAA.tosubpixy, com.sun.marlin.Curve.set, com.sun.marlin.RendererNoAA.quadBreakIntoLinesAndAdd
        // Доступ к полям: com.sun.marlin.RendererNoAA.curve, com.sun.marlin.RendererNoAA.x0, com.sun.marlin.RendererNoAA.y0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void closePath() {
        // Байткод инструкций: 33
        // Вызовы методов: com.sun.marlin.RendererNoAA.addLine
        // Доступ к полям: com.sun.marlin.RendererNoAA.x0, com.sun.marlin.RendererNoAA.sx0, com.sun.marlin.RendererNoAA.y0, com.sun.marlin.RendererNoAA.sy0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void pathDone() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.marlin.RendererNoAA.closePath, com.sun.marlin.RendererNoAA.endRendering
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void _endRendering(int arg0, int arg1, com.sun.marlin.MarlinAlphaConsumer arg2) {
        // Байткод инструкций: 1169
        // Числовые константы: 2147483647, -2147483648, -2147483648, 2147483647, -2147483648 и еще 4
        // Вызовы методов: com.sun.marlin.stats.StatLong.add, sun.misc.Unsafe.getInt, com.sun.marlin.IntArrayCache$Reference.widenArray, com.sun.marlin.IntArrayCache$Reference.putArray, com.sun.marlin.ArrayCacheConst.getNewSize и другие...
        // Доступ к полям: com.sun.marlin.RendererNoAA.bbox_spminX, com.sun.marlin.RendererNoAA.bbox_spmaxX, com.sun.marlin.RendererNoAA.windingRule, com.sun.marlin.RendererNoAA.alphaLine, com.sun.marlin.RendererNoAA.edges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void endRendering() {
        // Байткод инструкций: 180
        // Числовые константы: 2147483647, 0.5, 0.5
        // Вызовы методов: com.sun.marlin.FloatMath.ceil_int, com.sun.marlin.FloatMath.max, com.sun.marlin.FloatMath.min, com.sun.marlin.MarlinUtils.logInfo, com.sun.marlin.RendererNoAA.initConsumer и другие...
        // Доступ к полям: com.sun.marlin.RendererNoAA.edgeMinY, com.sun.marlin.RendererNoAA.edgeMinX, com.sun.marlin.RendererNoAA.boundsMinX, com.sun.marlin.RendererNoAA.edgeMaxX, com.sun.marlin.RendererNoAA.boundsMaxX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void initConsumer(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 42
        // Доступ к полям: com.sun.marlin.RendererNoAA.bboxX0, com.sun.marlin.RendererNoAA.bboxX1, com.sun.marlin.RendererNoAA.bboxY0, com.sun.marlin.RendererNoAA.bboxY1, com.sun.marlin.RendererNoAA.FORCE_NO_RLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void produceAlphas(com.sun.marlin.MarlinAlphaConsumer arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.sun.marlin.MarlinAlphaConsumer.setMaxAlpha, com.sun.marlin.MarlinAlphaConsumer.supportBlockFlags, com.sun.marlin.RendererNoAA._endRendering
        // Доступ к полям: com.sun.marlin.RendererNoAA.enableBlkFlags, com.sun.marlin.RendererNoAA.prevUseBlkFlags, com.sun.marlin.RendererNoAA.bbox_spminY, com.sun.marlin.RendererNoAA.bbox_spmaxY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void copyAARow(int[] arg0, int arg1, int arg2, int arg3, boolean arg4, com.sun.marlin.MarlinAlphaConsumer arg5) {
        // Байткод инструкций: 49
        // Вызовы методов: com.sun.marlin.stats.StatLong.add, com.sun.marlin.stats.Histogram.add, com.sun.marlin.MarlinAlphaConsumer.setAndClearRelativeAlphas
        // Доступ к полям: com.sun.marlin.RendererNoAA.DO_STATS, com.sun.marlin.RendererNoAA.rdrCtx, com.sun.marlin.RendererContext.stats, com.sun.marlin.RendererStats.stat_cache_rowAA, com.sun.marlin.RendererStats.hist_tile_generator_encoding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getOutpixMinX() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.marlin.RendererNoAA.bboxX0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getOutpixMaxX() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.marlin.RendererNoAA.bboxX1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getOutpixMinY() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.marlin.RendererNoAA.bboxY0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getOutpixMaxY() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.marlin.RendererNoAA.bboxY1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public double getOffsetX() {
        // Байткод инструкций: 2
        // Числовые константы: 0.5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getOffsetY() {
        // Байткод инструкций: 2
        // Числовые константы: 0.5
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public com.sun.marlin.MarlinRenderer init(int arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.marlin.RendererNoAA.init
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
