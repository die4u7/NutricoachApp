package com.fit2081.jiaqi_liu_34422242_a1.data.network

data class GeminiResponse(
    val candidates: List<GeminiCandidate>
)

data class GeminiCandidate(
    val content: GeminiContent
)