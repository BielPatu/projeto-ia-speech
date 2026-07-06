# Budgeting AI

Aplicação Spring Boot que combina IA com um fluxo simples de controle de despesas. A API recebe comandos em texto ou áudio, interpreta a intenção do usuário e executa operações reais como criar ou consultar transações financeiras.

## O que a aplicação faz

A aplicação permite:
- criar transações financeiras via endpoint REST;
- consultar transações por categoria;
- processar áudio e transformar em texto;
- usar um modelo de linguagem para interpretar comandos e acionar ferramentas da aplicação;
- responder ao usuário com uma resposta final, incluindo possibilidade de voz.

## Melhorias implementadas

A melhoria principal adicionada foi a validação antes de salvar uma transação:
- a descrição não pode ficar em branco;
- o valor deve ser maior que zero;
- a categoria é obrigatória.

Essa validação ajuda a evitar dados inconsistentes vindos de chamadas REST ou do fluxo com IA.

## Tecnologias usadas

- Java 25
- Spring Boot
- Spring AI
- OpenAI / modelos de IA
- Spring Data JPA
- Gradle

## Como executar

1. Configure a variável de ambiente com a chave da OpenAI:

```bash
export OPENAI_API_KEY=sua_chave_aqui
```

No Windows PowerShell:

```powershell
$env:OPENAI_API_KEY="sua_chave_aqui"
```

2. Execute a aplicação:

```bash
./gradlew bootRun
```

3. A API ficará disponível localmente em:

```text
http://localhost:8080
```

## Como testar o fluxo principal

### 1. Criar uma transação

```bash
curl -X POST http://localhost:8080/transactions \
  -H "Content-Type: application/json" \
  -d '{
    "description": "Supermercado",
    "category": "GROCERIES",
    "amount": 3500
  }'
```

### 2. Consultar por categoria

```bash
curl http://localhost:8080/transactions/GROCERIES
```

### 3. Testar o fluxo com IA e áudio

Envie um arquivo de áudio para o endpoint de transcrição/IA da aplicação, conforme o fluxo implementado no controller.

## O que aprendi durante o desafio

- Como integrar IA com uma aplicação real, em vez de usar a IA isoladamente.
- A importância de separar responsabilidades entre controllers, casos de uso e repositórios.
- Como tool calling pode conectar uma linguagem ao domínio da aplicação.
- Como validações simples melhoram bastante a qualidade dos dados e a robustez do sistema.
"# projeto-ia-speech" 
