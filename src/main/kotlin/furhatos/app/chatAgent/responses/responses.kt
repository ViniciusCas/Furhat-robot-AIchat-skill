package furhatos.app.chatAgent.nlu

import furhatos.app.chatAgent.flow.main.Idle
import furhatos.flow.kotlin.furhat
import furhatos.flow.kotlin.onResponse
import furhatos.flow.kotlin.partialState

/** Define universal commands and responses as partial states that can be included in a state. **/

val UniversalResponses = partialState {
    onResponse(listOf(HelpIntent(),WhatIsThisIntent())) {// Handle both HelpIntent and WhatIsThisIntent on the same trigger
        furhat.say {
                +"Me desculpe, "
            random {
                +"Não sei como responder a isso."
                +"Não sei o que dizer."
                +"Estou perdido."
                +"Não sei o que dizer a isso."
            }
        }
        goto(Idle)
    }
}