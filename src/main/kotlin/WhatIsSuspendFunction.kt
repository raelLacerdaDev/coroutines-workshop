package com.raellacerda.developer

import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.nanoseconds


suspend fun main() {
    coroutineScope {

        val job1 = launch {
            println("Job 1")
            delay(200.milliseconds)
            for (i in 1..10) {
                print("$i")
                print(" ")
            }
        }
        val job2 = launch {
            println("Job 2")

            for (i in 'a'..'d') {
                print("$i")
                print(" ")
            }
        }
        delay(200.milliseconds)
        delay(1.nanoseconds)
        job1.cancel()
    }
}





