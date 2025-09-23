package furhatos.app.chatAgent.responses

import furhatos.flow.kotlin.Utterance
import furhatos.flow.kotlin.utterance
import furhatos.gestures.Gestures
import furhatos.util.Language

/**
 * Tip!
 * Define phrases elsewhere (here) to de-clutter the flow and keep all the dialogue in one place.
 * Useful for when creating multi-language skills, or skills with multiple personas with the same script.
 *
 * See furhatos.app.templateadvancedskill.responses.phrases for an example.
 * furhat.say(phrases.feelGoodUtterance)
 */

class Phrases {
    lateinit var lang: Language

    val Q_GoOnPowerBreak = when (lang) {
        Language.PORTUGUESE_BR -> listOf(
            "Você quer que eu tire uma soneca?",
            "Você quer que eu tire uma soneca?",
            "Está na hora de uma soneca?",
            "Devo fazer uma pequena pausa para descansar?"
        ).random()
        else -> listOf(
            "Did you want me to go on a power break?",
            "Do you want me to take a power nap? ",
            "Is it time for a power nap? ",
            "Should I take a short Power break?"
        ).random()
    }

    // random includes variance in phrasing without cluttering the flow.
    val Q_NapTimeOver = when (lang) {
        Language.PORTUGUESE_BR -> listOf(
            "Acabou a hora da soneca?",
            "Acabou a soneca?",
            "Acabou a hora da soneca?",
            "Já é hora de parar de tirar uma soneca?"
        ).random()
        else -> listOf(
            "Is nap time over?",
            "Is the nap over?",
            "Is the time for napping over?",
            "Is it time to stop napping?"
        ).random()
    }

    // Define complete and more complex utterances to get more variance and rich expressions without cluttering the flow.
    val A_feelGoodUtterance: Utterance = when (lang) {
        Language.PORTUGUESE_BR -> utterance {
            +"Eu me sinto"
            random {
                +"bem"
                +"muito bem"
            }
        }
        else -> utterance {
            +"I feel"
            random {
                +"good"
                +"pretty good"
            }
            +Gestures.BigSmile
        }
    }
}

val phrases = Phrases()