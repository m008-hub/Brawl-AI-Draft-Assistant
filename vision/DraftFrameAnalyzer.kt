package com.brawlaidraft.assistant.vision

import android.graphics.Bitmap

data class BrawlerRecommendation(
    val name: String,
    val scorePercent: Int,
    val reason: String
)

data class DraftUiState(
    val statusText: String = "Čekám na snímek obrazovky...",
    val detectedMap: String = "Neznámá mapa",
    val detectedMode: String = "Neznámý režim",
    val allies: List<String> = emptyList(),
    val enemies: List<String> = emptyList(),
    val bans: List<String> = emptyList(),
    val recommendations: List<BrawlerRecommendation> = emptyList(),
    val isMlModelLoaded: Boolean = false
)

interface DraftFrameAnalyzer {
    fun analyze(bitmap: Bitmap): DraftUiState
}

/**
 * Výchozí analyzátor před doplněním natrénovaného TFLite modelu.
 * Ověřuje, že MediaProjection dodává platné snímky.
 */
class StubDraftFrameAnalyzer : DraftFrameAnalyzer {
    private var frameCount = 0

    override fun analyze(bitmap: Bitmap): DraftUiState {
        frameCount++
        return DraftUiState(
            statusText = "Snímání aktivní • snímek #$frameCount (${bitmap.width}×${bitmap.height})",
            detectedMap = "Čeká na ML model",
            detectedMode = "Čeká na ML model",
            recommendations = listOf(
                BrawlerRecommendation("ML model není připojen", 0, "Doplň .tflite model a data")
            ),
            isMlModelLoaded = false
        )
    }
}
