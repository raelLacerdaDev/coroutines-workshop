package com.raellacerda.developer

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext


/***
 *      UI THREAD REQUIRED? -> .MAIN
 *      BLOCKING API USED IN COROUTINE -> .IO
 *      CUSTOM PARALLELISM REQUIREMENTS -> LIMITED PARALLELISM
 *      ANYTHING ELSE -> .DEFAULT
 *
 *      IT'S IMPORTANT: A GENERAL SUSPEND FUNCTIOON SHOULD NOT BLOCK ITS CALLER'
 */

fun main() = runBlocking {


}



suspend fun readFile() = withContext(Dispatchers.IO) { // MANUALLY SWITCHING DISPATCHERS
    java.io.File("dados.txt").readText()
}

suspend fun calculate() : Long = withContext(Dispatchers.Default) {
    (1L..1_000_000L).sum()
}