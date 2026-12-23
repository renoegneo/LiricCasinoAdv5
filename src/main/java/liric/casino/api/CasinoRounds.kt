package liric.casino.api

import liric.casino.CasinoPlugin
import liric.casino.util.SchedulerUtil
import org.bukkit.Bukkit
import org.bukkit.entity.Player
import java.util.UUID

object CasinoRounds {
    const val SLOTS = "slots"
    const val ROULETTE = "roulette"
    const val BLACKJACK = "blackjack"
    const val SCRATCH = "scratch"
    const val RACING = "racing"

    fun report(
        plugin: CasinoPlugin,
        game: String,
        playerId: UUID,
        playerName: String,
        bet: Double,
        payout: Double
    ) {
        if (!bet.isFinite() || !payout.isFinite() || bet <= 0.0 || payout < 0.0) {
            plugin.logger.warning("Invalid casino round report: game=$game, bet=$bet, payout=$payout")
            return
        }

        val sendEvent = Runnable {
            try {
                CasinoRoundEvent(game, playerId, playerName, bet, payout).callEvent()
            } catch (exception: Exception) {
                plugin.logger.warning("Failed to report casino round for $game: ${exception.message}")
            }
        }

        try {
            if (Bukkit.isPrimaryThread()) {
                sendEvent.run()
            } else {
                SchedulerUtil.runGlobal(plugin, sendEvent)
            }
        } catch (exception: Exception) {
            plugin.logger.warning("Failed to schedule casino round report for $game: ${exception.message}")
        }
    }

    fun nameOf(uuid: UUID, online: Player?): String =
        online?.name ?: Bukkit.getOfflinePlayer(uuid).name ?: uuid.toString()
}
