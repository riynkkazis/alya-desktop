package com.alya.desktop.tools.home

import com.alya.innertube.YouTube
import kotlinx.coroutines.runBlocking

/** Alya Project (C) 2026 · Licensed under GPL-3.0 */
fun main(): Unit = runBlocking {
    YouTube.visitorData().getOrNull()?.let { YouTube.visitorData = it }
    println("identity: ${YouTube.visitorData?.take(18)}…")

    YouTube.home().fold(
        onSuccess = { page ->
            println("${page.sections.size} sections")
            page.sections.take(10).forEach { s ->
                val kinds = s.items.groupingBy { it::class.simpleName }.eachCount()
                println("  \"${s.title}\"  ${s.items.size} items  $kinds")
            }
        },
        onFailure = { println("failed: ${it::class.simpleName}: ${it.message}") },
    )
}
