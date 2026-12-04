package ru.yandex.praktikumchatapp.data

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.retryWhen
import kotlin.math.pow
import kotlin.time.Duration.Companion.milliseconds

class ChatRepository(
    private val api: ChatApi = ChatApi()
) {

    fun getReplyMessage(): Flow<String> {
        return api.getReply().retryWhen { _, attempt ->
            if (attempt < 5) {
                delay((500 * 2.0.pow(attempt.toDouble())).milliseconds)
                true
            } else {
                false
            }
        }
    }
}