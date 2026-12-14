package com.example.codechallenge.notification.adapter.inbound

import com.example.codechallenge.notification.application.NotificationService
import org.bson.types.ObjectId
import org.springframework.http.HttpStatus
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/me/preferences")
class PreferencesController(private val notificationService: NotificationService) {

    @PutMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun update(@AuthenticationPrincipal userId: ObjectId, @RequestBody request: PreferencesRequest) =
        notificationService.setPreference(userId, request.type, request.enabled)
}