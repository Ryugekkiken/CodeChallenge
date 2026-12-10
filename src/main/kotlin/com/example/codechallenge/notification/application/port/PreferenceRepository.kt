package com.example.codechallenge.notification.application.port

import com.example.codechallenge.notification.domain.Preference
import org.bson.types.ObjectId
import org.springframework.stereotype.Repository

@Repository
interface PreferenceRepository {
    fun isEnabled(userId: ObjectId, preferenceType: Preference): Boolean
    fun updatePreferenceState(preference: Preference, value: Boolean)
}