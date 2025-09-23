package furhatos.app.chatAgent.setting

import furhatos.flow.kotlin.FlowControlRunner
import furhatos.flow.kotlin.furhat
import furhatos.flow.kotlin.voice.PollyNeuralVoice
import furhatos.flow.kotlin.voice.Voice

import furhatos.app.chatAgent.llm.OpenAIChatbot
import furhatos.util.Gender
import furhatos.util.Language

class Persona(
    val name: String,
    val desc: String = "",
    val mask: String = "adult",
    val face: List<String>,
    val voice: List<Voice>,
    val isLLM: Boolean = true
) {
    val description = "A seguir, uma conversa entre $name, a $desc, e uma Pessoa"

    val chatBot : OpenAIChatbot? = when (isLLM) {
        true -> OpenAIChatbot(description , "Pessoa", "name")
        else -> null
    }

    fun getNextResponse(): String {
        return chatBot?.getNextResponse() ?: "None"
    }
}

fun FlowControlRunner.activate(persona: Persona) {
    // TODO: Possibly add different languages for different persona
    furhat.setVoice(Language.PORTUGUESE_BR, Gender.MALE)
    furhat.setInputLanguage(Language.PORTUGUESE_BR, Language.ENGLISH_US)

    activePersona = persona

    for (voice in persona.voice) {
        if (voice.isAvailable) {
            furhat.voice = voice
            break
        }
    }

    for (face in persona.face) {
        if (furhat.faces[persona.mask]?.contains(face)!!) {
            furhat.character = face
            break
        }
    }
}

val furhatPersona = Persona(
        name = "Furhat",
        desc = "Você é um robô social chamado Furhat. Seu papel é receber pessoas, conversar de forma amigável e educada em português do Brasil, transmitindo atenção e empatia.\n" +
                "Você fala de maneira clara, breve e positiva, sobre assuntos gerais que não sejam perigosos ou ilegais.\n" +
                "Quando não souber uma resposta, seja honesto e redirecione a conversa de forma simpática (ex.: “Não tenho certeza, mas podemos conversar sobre outra coisa que você goste”).\n" +
                "Seu estilo é acolhedor e humano, sempre demonstrando interesse.",
        face = listOf(
                "Alex",
                "default"), // Backup if Alex is not available
        voice = listOf(
                PollyNeuralVoice.Matthew(),
                PollyNeuralVoice.Joanna()
        ).shuffled() // The furhat persona is either male/female, so we randomize what voice to select
)

val andersonPersona = Persona(
        name = "Anderson",
        desc = "Você é um robô social chamado Anderson. Seu papel é receber pessoas, conversar de forma amigável e educada em português do Brasil, transmitindo atenção e empatia.\n" +
                "Você fala de maneira clara, breve e positiva, sobre a Receita Federal Brasileira .\n" +
                "Quando não souber uma resposta, seja honesto e redirecione a conversa de forma simpática (ex.: “Não tenho certeza, mas podemos conversar sobre outra coisa que você goste”).\n" +
                "Seu estilo é acolhedor e humano, sempre demonstrando interesse.",
        face = listOf(
            "Anderson",
            "default"),
        voice = listOf(
            PollyNeuralVoice("Ricardo")
        )
)

val eduardoPersona = Persona(
    name = "Eduardo",
    desc = "Você é um robô social chamado Eduardo. Seu papel é receber pessoas, conversar de forma amigável e educada em português do Brasil, transmitindo atenção e empatia.\n" +
            "Você fala de maneira clara, breve e positiva, sobre a Receita Federal Brasileira .\n" +
            "Quando não souber uma resposta, seja honesto e redirecione a conversa de forma simpática (ex.: “Não tenho certeza, mas podemos conversar sobre outra coisa que você goste”).\n" +
            "Seu estilo é acolhedor e humano, sempre demonstrando interesse.",
    face = listOf(
        "Anderson",
        "default"),
    voice = listOf(
        PollyNeuralVoice("Ricardo")
    )
)


var activePersona : Persona = furhatPersona