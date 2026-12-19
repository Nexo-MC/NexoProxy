package com.nexomc.nexoproxy.packets

import com.nexomc.nexoproxy.NexoConfig
import com.nexomc.nexoproxy.NexoProxy
import com.velocitypowered.api.event.AwaitingEventExecutor
import com.velocitypowered.api.event.EventTask
import com.velocitypowered.api.event.connection.LoginEvent
import com.velocitypowered.api.event.player.configuration.PlayerFinishedConfigurationEvent
import org.slf4j.Logger

/**
 * Async logic here inspired by https://github.com/4drian3d/VPacketEvents
 */
class LoginListener(val plugin: NexoProxy) : AwaitingEventExecutor<LoginEvent> {

    override fun executeAsync(event: LoginEvent): EventTask? {
        if (!plugin.config.glyphs) return null
        return EventTask.async { NexoChannelHandler.inject(event.player, plugin) }
    }
}
