package furhatos.app.chatAgent.flow.main

import java.time.LocalDateTime
import java.time.ZoneId
import java.util.*

val localDateTime: LocalDateTime = Date().toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime()
val dayOfWeek = localDateTime.dayOfWeek.name
val hourOfDay = localDateTime.hour
val timeOfDay = when (hourOfDay) {
    in 0..3 -> "madrugada"
    in 4..12 -> "manhã"
    in 13..18 -> "tarde"
    in 19..21 -> "fim de tarde"
    in 22..23 -> "noite"
    else -> ""
}
// furhat.say("Nice to meet you this lovely ${dayOfWeek} ${timeOfDay}")