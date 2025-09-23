package furhatos.app.chatAgent.flow.main

import furhatos.app.chatAgent.flow.*
import furhatos.flow.kotlin.*
import furhatos.app.chatAgent.flow.Parent
import furhatos.app.chatAgent.nlu.*
import furhatos.nlu.common.Greeting
import furhatos.app.chatAgent.setting.activePersona
import furhatos.app.chatAgent.setting.GazeAversion

val LLMChat = state(Parent) {
    onEntry {
        delay(300)
        Furhat.dialogHistory.clear()
        reentry()
    }

    onReentry {
        furhat.listen()
    }

    onResponse {
        furhat.gesture(GazeAversion(2.0))
        val response = call {
            activePersona.getNextResponse()
        } as String
        furhat.say(response)
        reentry()
    }

        onNoResponse {
            reentry()
        }
    }
    
