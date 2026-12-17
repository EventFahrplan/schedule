package info.metadude.kotlin.library.schedule.v2.models

enum class EventFlag {

    /**
     * The speakers opted out of recording this event. A missing flag does not
     * mean the event will be recorded: that depends on [RoomFeatures.recording].
     */
    DO_NOT_RECORD,

    /**
     * Any flag this library does not know. Consumers ignore it.
     */
    UNKNOWN,
}
