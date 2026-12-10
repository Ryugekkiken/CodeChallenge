package com.example.codechallenge.repository

import com.example.codechallenge.models.Preference
import org.bson.types.ObjectId
import org.springframework.stereotype.Repository

@Repository
interface PreferenceRepository {
    fun isEnabled(userId: ObjectId, preferenceType: Preference): Boolean
    fun updatePreferenceState(preference: Preference, value: Boolean)
}