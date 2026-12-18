package info.metadude.kotlin.library.schedule.v2.serializers

import info.metadude.kotlin.library.schedule.v2.models.EventFlag

internal object EventFlagSerializer : StringEnumSerializer<EventFlag>("EventFlag") {

    override fun fromWire(value: String) = runCatching { EventFlag.valueOf(value) }
        .getOrDefault(EventFlag.UNKNOWN)

    override fun toWire(value: EventFlag) = value.name
}
