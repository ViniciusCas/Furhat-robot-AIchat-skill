package furhatos.app.chatAgent.nlu

import furhatos.nlu.Intent
import furhatos.util.Language

/**
 * Define intents to match a user utterance and assign meaning to what they said.
 * Note that there are more intents available in the Asset Collection in furhat.libraries.standard.NluLib
 **/


class AffirmativeIntent : Intent() {
    override fun getExamples(lang: Language) = when (lang) {
        Language.PORTUGUESE_BR -> listOf(
            "sim", "claro", "com certeza", "quero", "quero sim", "pode ser",
            "ok", "tá bom", "beleza", "bora", "isso", "affirmativo"
        )
        else -> listOf(
            "yes", "of course", "for sure", "I want", "yes I do", "maybe",
            "ok", "fine", "great", "let's go", "that's it", "affirmative"
        )
    }
}

class NegativeIntent : Intent() {
    override fun getExamples(lang: Language) = when (lang) {
        Language.PORTUGUESE_BR -> listOf(
            "não", "nao", "não quero", "nao quero", "negativo", "prefiro não",
            "agora não", "não posso", "acho que não"
        )
        else -> listOf(
            "no", "I don't want", "I don't want", "negative", "I prefer not to",
            "not now", "I can't", "I don't think so"
        )
    }
}


class GoodbyeIntent : Intent() {
    override fun getExamples(lang: Language) = when (lang) {
        Language.PORTUGUESE_BR-> listOf(
            "tchau", "tchaú", "xau", "adeus",
            "até mais", "até logo", "até mais",
            "ate mais", "ate logo"
        )
        else -> listOf(
            "bye", "bye", "bye", "goodbye",
            "see you later", "see you later", "see you later",
            "see you later", "see you later"
        )
    }
}

class CancelledIntent : Intent() {
    override fun getExamples(lang: Language) = when (lang)  {
        Language.PORTUGUESE_BR -> listOf(
            "pare", "para", "chega",
            "pare de falar", "Não quero mais", "cancelar",
            "cancela", "deixa pra lá"
        )
        else -> listOf(
            "stop", "stop", "enough",
            "stop talking", "I don't want to anymore", "cancel",
            "cancel", "never mind"
        )
    }
}

class GreetingsIntent : Intent() {
    override fun getExamples(lang: Language) = when (lang) {
        Language.PORTUGUESE_BR -> listOf(
            "bom dia", "Boa tarde", "boa noite",
            "oi", "oie", "olá", "e aí", "eai",
            "tudo bem?", "opa"
        )
        else -> listOf(
            "Good morning", "Good afternoon", "Good evening",
            "Hi", "Hey", "Hello", "Hey", "Hey"
        )
    }
}

class RepeatIntent : Intent() {
    override fun getExamples(lang: Language) = when (lang) {
        Language.PORTUGUESE_BR -> listOf(
            "Pode repetir?", "Não entendi", "O que você disse?",
            "Repete por favor", "diga de novo", "não ouvi direito"
        )
        else -> listOf(
            "Can you repeat that?", "I didn't understand", "What did you say?",
            "Please repeat that", "Say it again", "I didn't hear you right."
        )
    }
}

class SmalltalkIntent : Intent() { // Intenção para perguntar sobre a natureza do robô
    override fun getExamples(lang: Language) = when (lang) {
        Language.PORTUGUESE_BR -> listOf(
            "O que você é?", "Você é um robô?", "Você é uma pessoa?",
            "Você é de verdade?", "Você é uma inteligência artificial?",
            "Estou falando com um robô?"
        )
        else -> listOf(
            "What are you?", "Are you a robot?", "Are you a person?",
            "Are you real?", "Are you an artificial intelligence?",
            "Am I talking to a robot?"
        )
    }
}

class InsultIntent : Intent() {
    override fun getExamples(lang: Language) = when (lang) {
        Language.PORTUGUESE_BR -> listOf(
            "Idiota", "Imbecil", "Burro", "Burra", "Filho da Puta", "Arrombado",
            "Arrombada", "Desgraçado", "Desgraçada", "Merda", "Porra", "Caralho",
            "Puta que Pariu", "Vai se foder", "Vai tomar no cu", "você é inútil", "que bosta"
        )
        else -> listOf(
            "Idiot", "Imbecile", "Dumb", "Dumb", "Son of a bitch", "Asshole",
            "Asshole", "Bastard", "Bastard", "Shit", "Damn", "Damn",
            "Holy shit", "Fuck you", "Fuck you", "You're useless", "What a piece of shit"
        )
    }
}

class WhatsYourNameIntent : Intent() {
    override fun getExamples(lang: Language) = when (lang) {
        Language.PORTUGUESE_BR -> listOf(
            "Qual é o seu nome?",
            "Como você se chama?",
            "Qual seu nome?",
            "Quem é você?",
            "Como te chamam?"
        )
        else -> listOf(
            "What's your name?",
            "What's your name?",
            "What's your name?",
            "Who are you?",
            "What's your name?"
        )
    }
}

class NiceToMeetYouIntent : Intent() {
    override fun getExamples(lang: Language) = when (lang) {
        Language.PORTUGUESE_BR -> listOf(
            "prazer em conhecê-lo",
            "prazer em conhecê-lo",
            "prazer em vê-lo",
            "prazer em conhecê-lo",
            "feliz em vê-lo",
            "muito prazer em finalmente conhecê-lo",
            "divertido te conhecer"
        )
        else -> listOf(
            "glad to meet you",
            "a pleasure to meet you",
            "nice to see you",
            "great to meet you",
            "happy to see you",
            "very nice to finally meet you",
            "fun to meet up with you"
        )
    }
}

class HowAreYouIntent : Intent() {
    override fun getExamples(lang: Language) = when (lang) {
        Language.PORTUGUESE_BR -> listOf(
            "como vai você",
            "como você está hoje",
            "e aí",
            "como vão as coisas com você",
            "como vão as coisas?",
            "como você está se sentindo",
            "como vai a vida",
            "o que está acontecendo com você"
        )
        else -> listOf(
            "how are you",
            "how are you doing today",
            "what's up",
            "how are things with you",
            "how's it going?",
            "how are you feeling",
            "how's life",
            "what's going on with you"
        )
    }
}

class HelpIntent : Intent() {
    override fun getExamples(lang: Language) = when (lang) {
        Language.PORTUGUESE_BR -> listOf(
            "Preciso de ajuda",
            "me ajude, por favor",
            "alguém pode me ajudar",
            "preciso de assistência"
        )
        else -> listOf(
            "I need help",
            "help me please",
            "can someone help me",
            "I need assistance"
        )
    }
}

class WhatIsThisIntent : Intent() {
    override fun getExamples(lang: Language) = when (lang) {
        Language.PORTUGUESE_BR -> listOf(
            "O que é isso?",
            "O que eu deveria dizer?",
            "O que eu deveria dizer?",
            "Não sei o que fazer?",
            "O que eu deveria fazer agora?",
            "Devo dizer alguma coisa?",
            "O que está acontecendo?",
            "O que está acontecendo aqui?",
            "Alguém pode me dizer o que está acontecendo?"
        )
        else ->listOf(
            "What is this",
            "what am I supposed to say",
            "what should I say",
            "I don't know what to do",
            "what am I supposed to do now",
            "should I say something",
            "what's going on",
            "what is happening here",
            "can someone tell me what is going on"
        )
    }
}