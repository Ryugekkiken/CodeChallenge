package com.example.codechallenge.notification.adapter.inbound

import com.example.codechallenge.notification.adapter.outbound.SseSender
import org.bson.types.ObjectId
import org.springframework.http.MediaType
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class NotificationStreamController(private val sseSender: SseSender) {

    @GetMapping("me/notifications/stream", produces = [MediaType.TEXT_EVENT_STREAM_VALUE])
    fun stream(@AuthenticationPrincipal userId: ObjectId) = sseSender.connect(userId)
}