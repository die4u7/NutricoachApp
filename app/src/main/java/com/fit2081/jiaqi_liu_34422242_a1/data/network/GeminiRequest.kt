package com.fit2081.jiaqi_liu_34422242_a1.data.network
data class GeminiPart(val text: String)

data class GeminiContent(
    val parts: List<GeminiPart>
)

data class GeminiRequest(
    val contents: List<GeminiContent>
)