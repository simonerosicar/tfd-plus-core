# TFD+ Core — Etapa 6 (refatoração SOLID)

Projeto Java (Maven, abre direto no NetBeans: *File > Open Project*) que reorganiza o sistema TFD+
separando **regras de negócio** da **interface Swing** e do **acesso a dados**.

## Pacotes (`com.tfd.plus`)
| Pacote | Responsabilidade |
|---|---|
| `modelo` | Entidades do domínio (sem Swing, JPA ou Spring) |
| `regra` | Uma regra de validação de paciente por classe (Strategy) |
| `servico` | Casos de uso: paciente, agendamento, abastecimento, auditoria |
| `repositorio` | Interfaces de persistência; `memoria` (testes) e `jdbc` (MySQL) |
| `desktop` | Telas Swing + controller; nenhuma regra de negócio |
| `teste` | Testes executados pelo `main()` |
| `excecao` | `RegraNegocioException` e `RepositorioException` |

## Como executar
* **Testes (sem banco e sem janela):** executar `com.tfd.plus.Main` (botão *Run* do NetBeans).
* **Sistema desktop com MySQL:** copiar `tfd.properties.example` para `tfd.properties`, preencher
  usuário e senha e executar `com.tfd.plus.desktop.AppDesktop`.

Sem Maven, também compila com: `javac -encoding UTF-8 -d out $(find src/main/java -name "*.java")`
e roda com `java -cp out com.tfd.plus.Main`.
