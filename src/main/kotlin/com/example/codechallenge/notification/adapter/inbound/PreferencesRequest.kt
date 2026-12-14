package com.example.codechallenge.notification.adapter.inbound

import com.example.codechallenge.notification.domain.PreferenceType

data class PreferencesRequest(
    val type: PreferenceType,
    val enabled: Boolean
)
