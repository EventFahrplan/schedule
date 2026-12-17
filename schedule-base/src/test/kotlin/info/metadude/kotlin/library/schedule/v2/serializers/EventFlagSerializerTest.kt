package info.metadude.kotlin.library.schedule.v2.serializers

import com.google.common.truth.Truth.assertThat
import info.metadude.kotlin.library.schedule.ScheduleJson
import info.metadude.kotlin.library.schedule.v2.models.EventFlag
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.jsonPrimitive
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource
import org.junit.jupiter.params.provider.ValueSource

internal class EventFlagSerializerTest {

    private val json = ScheduleJson.create()

    @ParameterizedTest
    @EnumSource(EventFlag::class)
    fun `serialize returns corresponding string value`(value: EventFlag) {
        val expected = value.name
        val actual = json.encodeToJsonElement(EventFlagSerializer, value).jsonPrimitive.content
        assertThat(actual).isEqualTo(expected)
    }

    @ParameterizedTest
    @EnumSource(EventFlag::class)
    fun `deserialize returns corresponding EventFlag value`(expected: EventFlag) {
        val wire = expected.name
        val actual = json.decodeFromJsonElement(EventFlagSerializer, JsonPrimitive(wire))
        assertThat(actual).isEqualTo(expected)
    }

    @ParameterizedTest
    @ValueSource(strings = ["invalid", "", "do_not_record", "SOME_FUTURE_FLAG"])
    fun `deserialize maps unknown string to UNKNOWN`(wire: String) {
        val actual = json.decodeFromJsonElement(EventFlagSerializer, JsonPrimitive(wire))
        assertThat(actual).isEqualTo(EventFlag.UNKNOWN)
    }
}
