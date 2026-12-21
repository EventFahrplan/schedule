# Schedule changelog

## NEXT

* Not published yet.

### Changes

* **New API:** Recognize `LIVESTREAM` references to web players in schedule v2 JSON.


## [v.3.2.0](https://github.com/EventFahrplan/schedule/releases/tag/v.3.2.0)

* Published: 2026-12-20

### Changes

* **New API:**
  * Support the `DO_NOT_RECORD` and `RECORDED` flags on events, set when the speakers opted out of recording resp. independent recording happens for an event (schedule v2, beta-2 schema).
  * Read `interpretations` separately from the languages spoken on stage in schedule v2 JSON.
    * Read conference links and recognize `INTERPRETATION` and `AUDIO_STREAM` references.
    * Read optional `languages` and `mimeType` on references.
* Prevent production tests from failing due to slow server response.


## [v.3.1.0](https://github.com/EventFahrplan/schedule/releases/tag/v.3.1.0)

* Published: 2026-11-13

### Changes

* `org.jetbrains.kotlinx:kotlinx-serialization-json:1.13.0`
  * Exceptions thrown by Json format are no longer wrapped into `JsonDecodingException`, see https://github.com/Kotlin/kotlinx.serialization/releases/tag/v1.13.0 and https://github.com/Kotlin/kotlinx.serialization/releases/tag/v1.12.0
* `com.squareup.okhttp3:okhttp:5.5.1`


## [v.3.0.0](https://github.com/EventFahrplan/schedule/releases/tag/v.3.0.0)

* Published: 2026-10-20

### Changes

* **New API:** Add support for schedule v2, based on beta-1 schema.
  * Add models and serializers in the `v2` packages. Unknown enum values are mapped to `UNKNOWN`.
  * Add `ScheduleService` and repository functions to fetch v2 schedules.
  * Schedule v1 is unchanged and can be used side by side.
* **Breaking change:** Build with JVM target 21.
* `com.squareup.okhttp3:okhttp:5.5.0`
* `org.jetbrains.kotlin:kotlin-gradle-plugin:2.4.21`
* `org.jetbrains.kotlinx:kotlinx-serialization-json:1.12.0`
* `org.jetbrains.kotlinx:kotlinx-coroutines-core:1.11.0`
* `org.threeten:threetenbp:1.7.5`
* Move inline JSON fixtures for schedule v1 into files.
* Restructure schedule v1 related files and classes to add schedule version 2.
* Fix showing exact line of failure in `ProductionApiTest`.


## [v.2.0.0](https://github.com/EventFahrplan/schedule/releases/tag/v.2.0.0)

* Published: 2026-05-27

### Changes

* **Breaking changes:**
  * Fix sending empty header fields to which the webserver responds with HTTP 400.
  * Support logging to be injected from app.
  * Skip events missing mandatory fields.


## [v.1.0.0](https://github.com/EventFahrplan/schedule/releases/tag/v.1.0.0)

* Published: 2026-04-05

### Changes

* This is the initial release. Have fun!
