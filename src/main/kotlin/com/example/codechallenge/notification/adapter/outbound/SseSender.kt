package com.example.codechallenge.notification.adapter.outbound

import com.example.codechallenge.notification.application.port.NotificationSender
import com.example.codechallenge.notification.domain.Notification
import org.bson.types.ObjectId
import org.springframework.stereotype.Component
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter
import java.util.concurrent.ConcurrentHashMap

@Component
class SseSender : NotificationSender {
    private val connections = ConcurrentHashMap<ObjectId, SseEmitter>()

    fun connect(userId: ObjectId): SseEmitter {
        val emitter = SseEmitter(30 * 60 * 1000L)
        connections.put(userId, emitter)?.complete()
        emitter.onCompletion { connections.remove(userId, emitter) }
        emitter.onTimeout { emitter.complete() }
        emitter.onError { connections.remove(userId, emitter) }
        emitter.send(SseEmitter.event().comment("connected"))
        return emitter
    }

    override fun send(notification: Notification) {
        val emitter = connections[notification.userId] ?: return
        try {
            emitter.send(SseEmitter.event().name("notification").data(notification.message))
        } catch (e: Exception) {
            connections.remove(notification.userId, emitter)
        }
    }
}