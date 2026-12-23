package liric.casino.api

import org.bukkit.event.Event
import org.bukkit.event.HandlerList
import java.util.UUID

/** Итог одного соло-раунда казино. */
class CasinoRoundEvent(
    val game: String,
    val playerId: UUID,
    val playerName: String,
    val bet: Double,
    val payout: Double
) : Event() {

    val net: Double get() = bet - payout

    override fun getHandlers(): HandlerList = HANDLER_LIST

    companion object {
        private val HANDLER_LIST = HandlerList()

        @JvmStatic
        fun getHandlerList(): HandlerList = HANDLER_LIST
    }
}
