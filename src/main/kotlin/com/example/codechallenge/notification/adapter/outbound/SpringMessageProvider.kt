package com.example.codechallenge.notification.adapter.outbound

import com.example.codechallenge.notification.application.port.MessageProvider
import org.springframework.context.MessageSource
import org.springframework.stereotype.Component
import java.util.Locale

@Component
class SpringMessageProvider(private val messageSource: MessageSource) : MessageProvider {
    override fun get(key: String, vararg args: Any): String = messageSource.getMessage(key, args, Locale.ENGLISH)
}