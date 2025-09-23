package furhatos.app.chatAgent.flow.main

import furhatos.app.chatAgent.flow.Parent
import furhatos.app.chatAgent.flow.log
import furhatos.app.chatAgent.nlu.*
import furhatos.app.chatAgent.responses.gestures.hearSpeechGesture
import furhatos.app.chatAgent.setting.AutoGlanceAway
import furhatos.app.chatAgent.setting.AutoUserAttentionSwitching
import furhatos.app.chatAgent.setting.activePersona
import furhatos.app.chatAgent.setting.beActive
import furhatos.app.chatAgent.setting.isAttended
import furhatos.flow.kotlin.*
import furhatos.nlu.common.Greeting

/**
 * State where Furhat engage actively with the user.
 * Start your interaction from here.
 */
val Active: State = state(Parent) {
    onEntry {
        furhat.beActive()
        log.debug("now I'm listening")

        // We're leaving the initiative to the user and extending the listen timeout from default 5000 ms to 8000 ms.
        furhat.listen(8000)
    }

    onReentry {
        when {
            !users.hasAny() -> goto(Idle)
            !furhat.isAttended() -> goto(WaitingToStart)
            else -> furhat.listen()
        }
    }
    include(AutoUserAttentionSwitching) // Switch user after a while
    include(AutoGlanceAway) // Glance away after some time of eye contact

    /** Handle simple meet and greet conversation **/
    // Handle multiple intents where one part of the intent was a Greeting
    onPartialResponse<GreetingsIntent> {
        furhat.attend(it.userId) // attend the user that spoke
        goto(GreetUser(it))
    }

    onResponse(listOf(GreetingsIntent(), HowAreYouIntent(), NiceToMeetYouIntent())) {
        furhat.attend(it.userId) // attend the user that spoke
        goto(GreetUser(it))
    }

    onResponse<WhatsYourNameIntent> {
        furhat.say("Meu nome é ${activePersona.name}. Sou um robô social projetado para interagir com humanos.")
        reentry()
    }

    onResponse<HowAreYouIntent> {
        furhat.say {
            random {
                +"Estou funcionando perfeitamente, obrigado por perguntar!"
                +"Estou ótimo! Pronto para conversar sobre o que você quiser."
                +"Eu sou uma inteligência artificial, então não tenho sentimentos, mas agradeço a gentileza."
            }
        }
        reentry()
    }

    onResponse<CancelledIntent> {
        furhat.say {
            random {
                +"Tudo bem."
                +"Ok, vamos parar por aqui então."
                +"Entendido. Deixamos isso pra lá."
            }
        }
        furhat.say("Sobre o que mais você gostaria de falar?")
        reentry()
    }
    onResponse<SmalltalkIntent> {
        furhat.say {
            random {
                +"Eu sou ${activePersona.name}, um robô social. Meu 'corpo' é esta plataforma da Furhat Robotics, e minha 'mente' é uma Inteligência Artificial."
                +"Boa pergunta! Eu sou uma interface robótica para uma I-A generativa. Você fala comigo, e eu acesso a I-A para gerar as respostas."
                +"Eu sou a personificação de uma Inteligência Artificial. Meu nome é ${activePersona.name}. É um prazer conversar com você."
            }
        }
        reentry()
    }

    onResponse<InsultIntent> {
        furhat.say {
            random {
                +"Detectei uma linguagem inapropriada. Meu objetivo é ajudar. Por favor, vamos manter a conversa respeitosa. Como posso ser útil?"
                +"Não há necessidade de ofensas. Se você está frustrado, talvez eu possa ajudar de outra forma. O que você gostaria de saber?"
                +"Entendo que possa estar aborrecido, mas não consigo responder a insultos. Prefiro focar em como posso te ajudar. Qual é a sua dúvida?"
            }
        }
        reentry()
    }

    onResponse<GoodbyeIntent>{
        furhat.say {
            random {
                +"Tranquilo"
                +"Beleza"
                +"Tudo bem"
            }
        }
        delay(100)
        furhat.say {
            random {
                +"Espero que eu tenha sido uma demonstração perspicaz de robôs sociais."
                +"Espero que você tenha gostado de conversar com uma IA."
                +"Espero que você tenha achado nossa convesa interessante interessante."
            }
        }
        goto(AfterChat)
    }

    /** Handle other (or no) user responses **/
    onNoResponse {
        reentry()
    }

    onResponse {
        furhat.attend(it.userId) // attend the user that spoke
        furhat.gesture(hearSpeechGesture)

        call(LLMChat)
        reentry()
    }

    /** Handle Attention switching, see also default attention behaviour in parent state **/
    onUserAttend {
        furhat.attend(it)
        reentry()
    }
}

val AfterChat: State = state(Parent) {
    onEntry {
        furhat.ask {
            random {
                +"Você gostaria de falar mais comigo?"
                +"Ainda quer conversar?"
            }
        }
    }

    onReentry {
        furhat.listen()
    }

    onPartialResponse<AffirmativeIntent> {
        furhat.say {
            random {
                +"Que bom, realmente estou gostando da nossa conversa"
                +"Bom saber, sobre o que você quer conversar?"
                +"No que está pensando?"
            }
        }
        raise(it.secondaryIntent)
        goto(Active)
    }

    onResponse<AffirmativeIntent> {
        furhat.say {
            random {
                +"Que bom, realmente estou gostando da nossa conversa"
                +"Bom saber, sobre o que você quer conversar?"
                +"No que está pensando?"
            }
        }
        goto(Active)
    }

    onResponse<NegativeIntent> {
        furhat.say("Tudo bem. Estarei por aqui.")
        goto(Idle)
    }

    onResponse {
        furhat.say{
            random {
                +"Não entendi, poderia responder com sim ou não por favor?"
                +"Acho que não entendi o que vocÊ quis dizer, poderia repetir?"
            }
        }
        reentry()
    }

    onNoResponse {
        furhat.say("Não ouvi nada. Você quer conversar comigo?")
        reentry()
    }
}