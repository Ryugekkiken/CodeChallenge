package com.example.codechallenge.notification.adapter.outbound

import com.example.codechallenge.notification.application.port.PreferenceRepository
import com.example.codechallenge.notification.domain.PreferenceType
import org.bson.types.ObjectId
import org.springframework.stereotype.Repository
import java.util.concurrent.ConcurrentHashMap

@Repository
class InMemoryPreferenceRepository : PreferenceRepository {
    private val disabled: MutableSet<Pair<ObjectId, PreferenceType>> = ConcurrentHashMap.newKeySet()

    override fun isEnabled(
        userId: ObjectId,
        preferenceType: PreferenceType
    ): Boolean = (userId to preferenceType) !in disabled

    override fun updatePreferenceState(
        userId: ObjectId,
        preferenceType: PreferenceType,
        enabled: Boolean
    ) {
        if (enabled)
            disabled.remove(userId to preferenceType)
        else
            disabled.add(userId to preferenceType)
    }
}