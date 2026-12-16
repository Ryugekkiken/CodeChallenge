package com.example.codechallenge.config

import org.apache.kafka.clients.admin.NewTopic
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.kafka.config.TopicBuilder

@Configuration
class KafkaConfig {
    @Bean
    fun gameTopic(): NewTopic = TopicBuilder.name(Topics.GAME_TOPIC).partitions(3).replicas(1).build()

    @Bean
    fun socialTopic(): NewTopic = TopicBuilder.name(Topics.SOCIAL_TOPIC).partitions(3).replicas(1).build()
}