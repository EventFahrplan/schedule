package info.metadude.kotlin.library.schedule.v2.models

enum class EventFlag {

    /**
     * The speakers opted out of recording this event. A missing flag does not
     * mean the event will be recorded: that depends on [RoomFeatures.recording].
     */
    DO_NOT_RECORD,

    /**
     * The event is recorded. While by default a room has no recording, some speakers might bring
     * in their own recording equipment - independent of the video team of the conference.
     * If the recording finally makes it way to the conference's media library, then this flag is set.
     */
    RECORDED,

    /**
     * Any flag this library does not know. Consumers ignore it.
     */
    UNKNOWN,
}
