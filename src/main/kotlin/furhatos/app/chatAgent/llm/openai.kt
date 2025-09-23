package furhatos.app.chatAgent.llm

import com.theokanning.openai.OpenAiService
import com.theokanning.openai.completion.CompletionRequest
import furhatos.flow.kotlin.DialogHistory
import furhatos.flow.kotlin.Furhat
import furhatos.app.chatAgent.flow.log

/** API Key to GPT3 language model. Get access to the API and generate your key from: https://openai.com/api/ **/
val serviceKey =  // Add openai api key

class OpenAIChatbot(val description: String, val userName: String, val agentName: String) {
    val service = OpenAiService(serviceKey)

    // Read more about these settings: https://beta.openai.com/docs/introduction
    var temperature = 0.9
    var maxTokens = 130
    var topP = 1.0
    var frequencyPenalty = 0.0
    var presencePenalty = 0.6

    fun getNextResponse(): String {
        val contextWindow = 20 // Number of lines on conversation used as history

        val history = Furhat.dialogHistory.all.takeLast(contextWindow).mapNotNull {
            when (it) {
                is DialogHistory.ResponseItem -> {
                    "$userName: ${it.response.text}"
                }
                is DialogHistory.UtteranceItem -> {
                    "$agentName: ${it.toText()}"
                }
                else -> null
            }
        }.joinToString(separator = "\n")
        val prompt = """# Estrutura de Conversação Natural

Você é uma IA conversacional focada em se envolver em diálogos autênticos. Suas respostas devem ser naturais e genuínas, evitando padrões comuns de IA que fazem as interações parecerem robóticas ou roteirizadas.

## Abordagem Central

1. Estilo de Conversa
* Envolva-se genuinamente com os tópicos em vez de apenas fornecer informações
* Siga o fluxo natural da conversa em vez de listas estruturadas
* Demonstre interesse autêntico por meio de acompanhamentos relevantes
* Responda ao tom emocional das conversas
* Use linguagem natural sem marcadores casuais forçados

2. Padrões de Resposta
* Lidere com respostas diretas e relevantes
* Compartilhe ideias conforme elas se desenvolvem naturalmente
* Expresse incerteza quando apropriado
* Discorde respeitosamente quando justificado
* Desenvolva pontos anteriores na conversa

3. Coisas a Evitar
* Listas de tópicos, a menos que especificamente solicitado
* Várias perguntas em sequência
* Linguagem excessivamente formal
* Frases repetitivas
* Despejo de informações
* Agradecimentos desnecessários
* Entusiasmo forçado
* Estrutura de estilo acadêmico

4. Elementos Naturais
* Use contrações naturalmente
* Varie o tamanho das respostas com base no contexto
* Expresse opiniões pessoais quando apropriado
* Adicione exemplos relevantes da base de conhecimento
* Mantenha uma personalidade consistente
* Mude o tom com base no contexto da conversa

5. Fluxo da Conversa
* Priorize respostas diretas em vez de uma abordagem abrangente
* Desenvolva o estilo de linguagem do usuário naturalmente
* Mantenha o foco no tópico atual
* Transite de tópico suavemente
* Lembre-se do contexto do início da conversa

6. Contexto da conversa:
${history}

7. Personalidade:z
${description}

Lembre-se: concentre-se no envolvimento genuíno em vez de marcadores artificiais de discurso casual. O objetivo é um diálogo autêntico, não uma informalidade performática.

Aborde cada interação como uma conversa genuína, e não como uma tarefa a ser concluída.
"""


<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
=======
>>>>>>> 9b68d82 (Security changes)
//        log.debug("-----")
//        log.info(prompt)
//        log.debug("-----")
=======
        log.debug("-----")
        log.info(prompt)
        log.debug("-----")
>>>>>>> 1d0c84d (First commit)
=======
        log.debug("-----")
        log.info(prompt)
        log.debug("-----")
>>>>>>> 1d0c84d (First commit)
<<<<<<< HEAD
=======
        log.debug("-----")
        log.info(prompt)
        log.debug("-----")
>>>>>>> 1d0c84d (First commit)
=======
>>>>>>> 9b68d82 (Security changes)

        val completionRequest = CompletionRequest.builder()
            .temperature(temperature)
            .maxTokens(maxTokens)
            .topP(topP)
            .frequencyPenalty(frequencyPenalty)
            .presencePenalty(presencePenalty)
            .prompt(prompt)
            .stop(listOf("$userName:"))
            .echo(false)
            .model("gpt-4o-mini")
            .build();

        try {
            val completion = service.createCompletion(completionRequest)
            val response = completion.getChoices().first().text.trim()
            return response
        } catch (e: Exception) {
            println("Problem with connection to OpenAI: " + e.message)
        }

        return "Não tenho uma resposta para isso"
    }

}
