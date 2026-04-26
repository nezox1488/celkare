package com.sun.marlin;

// Декомпилировано с демаппингом из: com/sun/marlin/RendererStats.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class RendererStats implements com.sun.marlin.MarlinConst {

    // ========== ПОЛЯ ==========
    final java.lang.String name;
    final com.sun.marlin.stats.StatLong stat_cache_rowAA;
    final com.sun.marlin.stats.StatLong stat_cache_rowAAChunk;
    final com.sun.marlin.stats.StatLong stat_cache_tiles;
    final com.sun.marlin.stats.StatLong stat_rdr_addLine;
    final com.sun.marlin.stats.StatLong stat_rdr_addLine_skip;
    final com.sun.marlin.stats.StatLong stat_rdr_curveBreak;
    final com.sun.marlin.stats.StatLong stat_rdr_curveBreak_dec;
    final com.sun.marlin.stats.StatLong stat_rdr_curveBreak_inc;
    final com.sun.marlin.stats.StatLong stat_rdr_quadBreak;
    final com.sun.marlin.stats.StatLong stat_rdr_quadBreak_dec;
    final com.sun.marlin.stats.StatLong stat_rdr_edges;
    final com.sun.marlin.stats.StatLong stat_rdr_edges_count;
    final com.sun.marlin.stats.StatLong stat_rdr_edges_resizes;
    final com.sun.marlin.stats.StatLong stat_rdr_activeEdges;
    final com.sun.marlin.stats.StatLong stat_rdr_activeEdges_updates;
    final com.sun.marlin.stats.StatLong stat_rdr_activeEdges_adds;
    final com.sun.marlin.stats.StatLong stat_rdr_activeEdges_adds_high;
    final com.sun.marlin.stats.StatLong stat_rdr_crossings_updates;
    final com.sun.marlin.stats.StatLong stat_rdr_crossings_sorts;
    final com.sun.marlin.stats.StatLong stat_rdr_crossings_bsearch;
    final com.sun.marlin.stats.StatLong stat_rdr_crossings_msorts;
    final com.sun.marlin.stats.StatLong stat_str_polystack_curves;
    final com.sun.marlin.stats.StatLong stat_str_polystack_types;
    final com.sun.marlin.stats.StatLong stat_cpd_polystack_curves;
    final com.sun.marlin.stats.StatLong stat_cpd_polystack_types;
    final com.sun.marlin.stats.StatLong stat_pcf_idxstack_indices;
    final com.sun.marlin.stats.StatLong stat_array_dasher_dasher;
    final com.sun.marlin.stats.StatLong stat_array_dasher_firstSegmentsBuffer;
    final com.sun.marlin.stats.StatLong stat_array_marlincache_rowAAChunk;
    final com.sun.marlin.stats.StatLong stat_array_marlincache_touchedTile;
    final com.sun.marlin.stats.StatLong stat_array_renderer_alphaline;
    final com.sun.marlin.stats.StatLong stat_array_renderer_crossings;
    final com.sun.marlin.stats.StatLong stat_array_renderer_aux_crossings;
    final com.sun.marlin.stats.StatLong stat_array_renderer_edgeBuckets;
    final com.sun.marlin.stats.StatLong stat_array_renderer_edgeBucketCounts;
    final com.sun.marlin.stats.StatLong stat_array_renderer_edgePtrs;
    final com.sun.marlin.stats.StatLong stat_array_renderer_aux_edgePtrs;
    final com.sun.marlin.stats.StatLong stat_array_str_polystack_curves;
    final com.sun.marlin.stats.StatLong stat_array_str_polystack_types;
    final com.sun.marlin.stats.StatLong stat_array_cpd_polystack_curves;
    final com.sun.marlin.stats.StatLong stat_array_cpd_polystack_types;
    final com.sun.marlin.stats.StatLong stat_array_pcf_idxstack_indices;
    final com.sun.marlin.stats.Histogram hist_rdr_edges_count;
    final com.sun.marlin.stats.Histogram hist_rdr_crossings;
    final com.sun.marlin.stats.Histogram hist_rdr_crossings_ratio;
    final com.sun.marlin.stats.Histogram hist_rdr_crossings_adds;
    final com.sun.marlin.stats.Histogram hist_rdr_crossings_msorts;
    final com.sun.marlin.stats.Histogram hist_rdr_crossings_msorts_adds;
    final com.sun.marlin.stats.Histogram hist_str_polystack_curves;
    final com.sun.marlin.stats.Histogram hist_tile_generator_alpha;
    final com.sun.marlin.stats.Histogram hist_tile_generator_encoding;
    final com.sun.marlin.stats.Histogram hist_tile_generator_encoding_dist;
    final com.sun.marlin.stats.Histogram hist_tile_generator_encoding_ratio;
    final com.sun.marlin.stats.Histogram hist_tile_generator_encoding_runLen;
    final com.sun.marlin.stats.Histogram hist_cpd_polystack_curves;
    final com.sun.marlin.stats.Histogram hist_pcf_idxstack_indices;
    final com.sun.marlin.stats.StatLong[] statistics;
    final com.sun.marlin.stats.Monitor mon_pre_getAATileGenerator;
    final com.sun.marlin.stats.Monitor mon_rdr_addLine;
    final com.sun.marlin.stats.Monitor mon_rdr_endRendering;
    final com.sun.marlin.stats.Monitor mon_rdr_endRendering_Y;
    final com.sun.marlin.stats.Monitor mon_rdr_copyAARow;
    final com.sun.marlin.stats.Monitor mon_pipe_renderTiles;
    final com.sun.marlin.stats.Monitor mon_ptg_getAlpha;
    final com.sun.marlin.stats.Monitor mon_debug;
    final com.sun.marlin.stats.Monitor[] monitors;
    long totalOffHeapInitial;
    long totalOffHeap;
    long totalOffHeapMax;
    com.sun.marlin.ArrayCacheConst$CacheStats[] cacheStats;

    // ========== МЕТОДЫ ==========

    static com.sun.marlin.RendererStats createInstance(java.lang.Object arg0, java.lang.String arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.marlin.RendererStats.<init>, com.sun.marlin.RendererStats$RendererStatsHolder.getInstance, com.sun.marlin.RendererStats$RendererStatsHolder.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void dumpStats() {
        // Байткод инструкций: 2
        // Вызовы методов: com.sun.marlin.RendererStats$RendererStatsHolder.dumpStats
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private RendererStats(java.lang.String arg0) {
        // Байткод инструкций: 730
        // Строковые константы: "cache.rowAA", "cache.rowAAChunk", "cache.tiles" и еще 61
        // Вызовы методов: java.lang.Object.<init>, com.sun.marlin.stats.StatLong.<init>, com.sun.marlin.stats.Histogram.<init>, com.sun.marlin.stats.Monitor.<init> и другие...
        // Доступ к полям: com.sun.marlin.RendererStats.stat_cache_rowAA, com.sun.marlin.RendererStats.stat_cache_rowAAChunk, com.sun.marlin.RendererStats.stat_cache_tiles, com.sun.marlin.RendererStats.stat_rdr_addLine, com.sun.marlin.RendererStats.stat_rdr_addLine_skip
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void dump() {
        // Байткод инструкций: 94
        // Вызовы методов: com.sun.marlin.MarlinUtils.logInfo, com.sun.marlin.stats.StatLong.toString, com.sun.marlin.stats.StatLong.reset, com.sun.marlin.ArrayCacheConst$CacheStats.dumpStats, com.sun.marlin.ArrayCacheConst$CacheStats.getTotalInitialBytes и другие...
        // Доступ к полям: com.sun.marlin.RendererStats.name, com.sun.marlin.RendererStats.DO_STATS, com.sun.marlin.RendererStats.statistics, com.sun.marlin.stats.StatLong.count, com.sun.marlin.RendererStats.totalOffHeapInitial
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
