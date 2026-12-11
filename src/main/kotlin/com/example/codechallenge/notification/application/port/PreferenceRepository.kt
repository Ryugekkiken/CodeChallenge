package com.example.codechallenge.notification.application.port

import com.example.codechallenge.notification.domain.PreferenceType
import org.bson.types.ObjectId

interface PreferenceRepository {
    fun isEnabled(userId: ObjectId, preferenceType: PreferenceType): Boolean
    fun updatePreferenceState(userId: ObjectId, preferenceType: PreferenceType, enabled: Boolean)
}