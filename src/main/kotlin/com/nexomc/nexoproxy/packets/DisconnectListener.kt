package com.nexomc.nexoproxy.packets

import com.nexomc.nexoproxy.NexoProxy
import com.nexomc.nexoproxy.glyphs.BedrockPlayers
import com.velocitypowered.api.event.AwaitingEventExecutor
import com.velocitypowered.api.event.EventTask
import com.velocitypowered.api.event.connection.DisconnectEvent

/**
 * Async logic here inspired by https://github.com/4drian3d/VPacketEvents
 */
class DisconnectListener(val plugin: NexoProxy) : AwaitingEventExecutor<DisconnectEvent> {

    override fun executeAsync(event: DisconnectEvent): EventTask? {
        BedrockPlayers.forget(event.player.uniqueId)
        return EventTask.async { NexoChannelHandler.uninject(event.player, plugin) }
    }
}
