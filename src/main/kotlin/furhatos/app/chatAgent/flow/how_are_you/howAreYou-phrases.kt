package furhatos.app.chatAgent.flow.how_are_you

import furhatos.flow.kotlin.Utterance
import furhatos.flow.kotlin.utterance
import furhatos.gestures.Gestures

val phrases = HowAreYouPhrases()

class HowAreYouPhrases {
    val feelGood: String = listOf("bem", "muito bem").random()
    val feelGoodUtterance: Utterance
        get() = utterance {
            +"Me sinto"
            random {
                +"bem"
                +"muito bem"
            }
            +Gestures.BigSmile
        }
    val howAreYou: Utterance
        get() = utterance {
            random {
                // use prosody tag for emphasis
                +"Como vai <prosody rate='85%'>hoje?</prosody>"
                +"Como <prosody rate='85%'>você</prosody> está hoje?"
                +"Como <prosody rate='85%'>você</prosody> está se sentindo hoje?"
            }
        }

    fun gladYouFeelGood(positiveWord: String? = "good"): Utterance {
        if (positiveWord != null) {
            return utterance {
                random {
                    +"Estou feliz por escutar que você está $positiveWord"
                    +"Muito bom que você se sente $positiveWord"
                    +"É bom poder escutar isso"
                }
                delay(200)
            }
        } else {
            return utterance {
                +"Que bom ouvir isso."
            }
        }
    }

    val wellFeelingsAreComplex: Utterance
        get() = utterance {
            +Gestures.Thoughtful(0.6, 2.0)
            random {
                +"Bem, sentimentos são complexos."
                +"Bem, sentimentos podem ser complexos."
                +"Acho que sentimentos podem ser complexos."
            }
        }
}

