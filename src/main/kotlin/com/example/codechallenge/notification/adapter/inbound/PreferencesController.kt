package com.example.codechallenge.notification.adapter.inbound

import com.example.codechallenge.notification.application.NotificationService
import org.bson.types.ObjectId
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/users/{userId}/preferences")
class PreferencesController(private val notificationService: NotificationService) {

    @PutMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun update(@PathVariable userId: String, @RequestBody request: PreferencesRequest) =
        notificationService.setPreference(ObjectId(userId), request.type, request.enabled)
}