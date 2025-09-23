package furhatos.app.chatAgent.flow.how_are_you

import furhatos.nlu.EnumEntity
import furhatos.nlu.Intent
import furhatos.util.Language

class PositiveReactionIntent(
        val positiveExpressionEntity: PositiveExpressionEntity? = null,
        val negativeExpressionEntity: NegativeExpressionEntity? = null) : Intent() {
    override fun getExamples(lang: Language) = when (lang){
        Language.PORTUGUESE_BR -> listOf(
            "@positiveExpressionEntity",
            "não @negativeExpressionEntity",
            "não muito @negativeExpressionEntity"
        )
        else -> listOf(
                "@positiveExpressionEntity",
                "not @negativeExpressionEntity",
                "not too @negativeExpressionEntity"
        )
    }

    override fun getNegativeExamples(lang: Language) = when (lang) {
        Language.PORTUGUESE_BR -> listOf(
            "não @positiveExpressionEntity",
            "não muito @positiveExpressionEntity",
            "@negativeExpressionEntity"
        )
        else -> listOf(
                "not @positiveExpressionEntity",
                "@negativeExpressionEntity"
        )
    }
}

class PositiveExpressionEntity : EnumEntity() {
    override fun getEnum(lang: Language) = when (lang) {
        Language.PORTUGUESE_BR -> listOf(
            "ótimo:ótimo,grande",
            "bem:bem,tudo bem",
            "feliz:feliz,contente",
            "legal:legal,bacana",
            "fantástico:fantástico",
            "incrível:incrível",
            "bom:bom,melhor",
            "maravilhoso:maravilhoso,espantoso",
            "incrível",
            "excelente:excelente",
            "perfeito:perfeito",
            "fabuloso:fabuloso",
            "engraçado:engraçado,hilariante",
            "épico:épico",
            "amor:amor,adoro",
            "muito bem:muito bem",
            "realmente bem:muito bem,realmente bem",
            "animado:animado,empolgado",
            "surpreso:surpreso,admirado",
            "maneiro:legal,maneiro",
            "ótimo:ótimo,terrível",
            "alegre:alegre",
            "satisfeito:satisfeito",
            "encantado:encantado",
            "eufórico:eufórico",
            "exultante:exultante",
            "contente:contente",
            "alegre:alegre",
            "jubiloso:jubiloso",
            "vivaz:vivaz,cheio de vida",
            "feliz:feliz,contente",
            "radiante:radiante",
            "em paz:em paz,tranquilo",
            "agradável:agradável",
            "contente:contente",
            "empolgado:empolgado",
            "animado:animado,positivo",
            "abençoado:abençoado",
            "abençoado:abençoado,favorecido",
            "pleno:pleno,feliz",
            "despreocupado:despreocupado",
            "não posso reclamar:não posso reclamar,tá tudo bem",
            "encantado:encantado",
            "animadinho:animado,cheio de energia",
            "alegrinho:alegrinho,contente",
            "satisfeito:satisfeito",
            "festivo:festivo,convivente",
            "exultante:exultante",
            "alegre:alegre",
            "radiante:radiante,feliz",
            "grato:grato,satisfeito",
            "alegre:alegre,entusiasmado",
            "jovial:jovial",
            "rindo:rindo,dando risada",
            "leve:leve,tranquilo",
            "tá bonito:bonito,com boa aparência",
            "bem-humorado:bem-humorado",
            "nas nuvens:nas nuvens",
            "cheio de energia:cheio de energia",
            "animado:animado,disposto",
            "brincalhão:brincalhão",
            "brilhante:brilhante,cintilante",
            "ensolarado:ensolarado",
            "feliz da vida:feliz da vida",
            "pra cima:animado,positivo",
            "tudo certo:tudo certo,beleza",
            "esplêndido:esplêndido",
            "bonito:bonito,atraente"
        )
        else -> listOf(
            "great",
            "fine:fine,define",
            "happy",
            "nice",
            "fantastic",
            "awesome",
            "good:good,best",
            "amazing",
            "incredible",
            "excellent",
            "perfect",
            "fabulous",
            "hilarious",
            "epic",
            "love",
            "very well",
            "really well",
            "excited",
            "astonished",
            "cool",
            "terrific",
            "cheerful",
            "contented",
            "delighted",
            "ecstatic",
            "elated",
            "glad",
            "joyful",
            "joyous",
            "jubilant",
            "lively",
            "merry",
            "overjoyed",
            "peaceful",
            "pleasant",
            "pleased",
            "thrilled",
            "upbeat",
            "blessed",
            "blest",
            "blissful",
            "blithe",
            "can't complain",
            "captivated",
            "chipper",
            "chirpy",
            "content",
            "convivial",
            "exultant",
            "gay",
            "gleeful",
            "gratified",
            "intoxicated",
            "jolly",
            "laughing",
            "light",
            "looking good",
            "mirthful",
            "on cloud nine",
            "peppy",
            "perky",
            "playful",
            "sparkling",
            "sunny",
            "tickled",
            "up",
            "alright:alright, all right",
            "splendid",
            "good-looking"
        )
    }
}

class NegativeExpressionEntity : EnumEntity() {
    override fun getEnum(lang: Language) = when (lang) {
        Language.PORTUGUESE_BR -> listOf(
            "terrível:terrível,pavoroso",
            "ruim:ruim,péssimo,mal",
            "horrível:horrível",
            "péssimo:péssimo",
            "medonho:medonho,assustador",
            "atroz:atroz",
            "chocante:chocante,estarrecedor",
            "merda:merda,bosta",
            "uma droga:droga,uma droga",
            "lixo:lixo,porcaria",
            "irritante:irritante,chato",
            "inaceitável:inaceitável",
            "não profissional:não profissional,antiprofissional",
            "muito fraco:muito fraco,mal feito",
            "defeituoso:defeituoso,com defeito"
        )
        else -> listOf(
            "terrible:terrible,parable",
            "bad:bad,dad,worst",
            "horrible",
            "awful",
            "dreadful",
            "atrocious",
            "appalling",
            "shit",
            "sucks",
            "crap",
            "annoying",
            "unacceptable",
            "unprofessional",
            "too shabby",
            "flawed:flawed,flaws"
        )
    }
}
