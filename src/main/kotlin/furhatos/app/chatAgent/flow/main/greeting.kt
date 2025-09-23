package furhatos.app.chatAgent.flow.main

import furhatos.app.chatAgent.flow.Parent
import furhatos.app.chatAgent.flow.how_are_you.HowAreYou
import furhatos.app.chatAgent.nlu.*
import furhatos.app.chatAgent.setting.activePersona
import furhatos.app.chatAgent.setting.GazeAversion

import furhatos.flow.kotlin.*
import furhatos.gestures.Gestures
import furhatos.nlu.Response
import furhatos.util.Language
/**
 * Example state of a simple flow to greet a user.
 *
 */
// define the state as a function to be able to pass arguments to it
fun GreetUser(response: Response<*>? = null): State = state(Parent) {
    onEntry {
        if (response != null) raise(response) // raise any response that was passed on and handle the response here
        else furhat.listen() // or start a listen to collect a response in this state
    }
    // Handle partial responses where the user said a greeting and something else.
    onPartialResponse<GreetingsIntent> {
        furhat.say {
            random {
                +"Oi!"
                +"Olá!"
                +"Eaí!"
            }
        }
        furhat.say("Sou ${activePersona.name}, um robô social capaz de me comunicar " +
                "em português e responder perguntas!")

        // Raising the secondary intent will cause our triggers to handle the second part of the intent
        // Also raising the response (it) allows for acting on information in the response - e.g. what user spoke
        raise(it, it.secondaryIntent)
    }

    onResponse<GreetingsIntent> {
        furhat.say {
            random {
                +"Oi!"
                +"Olá!"
                +"Eaí!"
            }
        }
        goto(Active)
    }

    onResponse<HowAreYouIntent> {
        furhat.say {
            +"Eu me sinto"
            random {
                +"bem"
                +"muito bem"
            }
            Gestures.BigSmile
        }
        call(HowAreYou) // We'll return the pleasantries, but then end the conversation.
        goto(Active)
    }

    onResponse<NiceToMeetYouIntent> {
        furhat.say {
            random {
                +"É bom te conhecer também. "
                +"O prazer é meu."
                +"É bom ver você também."
            }
            +Gestures.BigSmile
        }
        call(HowAreYou) // We'll return the pleasantries, but then end the conversation.
        goto(Active)
    }

//    onResponse {
//        furhat.gesture(GazeAversion(2.0))
//        val response = call {
//            activePersona.getNextResponse()
//        } as String
//        furhat.say(response)
//        goto(Active)
//    }

    onNoResponse {
        goto(Active)
    }
}

/** Run this to test the intents of this state from the run terminal in IntelliJ. **/
fun main(args: Array<String>) {
    println("Type to test the intents of this state. (please ignore the initial error messages)")
    while (true) {
        println("Enter your user response...")
        val utterance = readLine()
        val results = GreetUser(null).getIntentClassifier(lang = Language.PORTUGUESE_BR).classify(utterance!!)
        if (results.isEmpty()) {
            println("No match")
        } else {
            results.forEach {
                println("Matched ${it.intents} with ${it.conf} confidence")
            }
        }
    }
}