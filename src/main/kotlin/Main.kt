package com.raellacerda.developer

import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.measureTime

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main(): Unit = runBlocking {
//    val job = launch {
//        delay(1000L.milliseconds)
//        println("Saved")
//    }
//
//   job.join()
//
//    println("Done")

    println(loadScreen())
    println(loadScreenTrap())


}

suspend fun findArticles(): List<String> {
    delay(1000L.milliseconds)
    return listOf("Article 1", "Article 2", "Article 3", "Article 4", "Article 5")
}

suspend fun profile(): String {
    delay(700L.milliseconds)
    return "Profile"
}

suspend fun loadScreen() = coroutineScope { // 1000 milliseconds
    val start = System.currentTimeMillis()
    val articles = async { findArticles() }
    val profile = async { profile() }
    articles.await()
    profile.await()
    val end = System.currentTimeMillis()
    (end - start).milliseconds.inWholeMilliseconds
}

suspend fun loadScreenTrap() = coroutineScope { // 1700 milliseconds
    // profile is waiting articles
    val start = System.currentTimeMillis()
    val articles = async { findArticles() }.await()
    val profile = async { profile() }.await()
    val end = System.currentTimeMillis()
    (end - start).milliseconds.inWholeMilliseconds
}