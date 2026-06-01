

# 🛸 GitHub Explorer — Android Client (Modern Cyberpunk Edition)

[![Kotlin](https://img.shields.io/badge/Kotlin-2.0.21-purple.svg?style=for-the-badge&logo=kotlin)](https://kotlinlang.org)
[![Compose](https://img.shields.io/badge/Compose-BOM_2024.12.01-blue.svg?style=for-the-badge&logo=jetpackcompose)](https://developer.android.com/jetpack/compose)
[![Koin](https://img.shields.io/badge/Koin-4.0.2-orange.svg?style=for-the-badge)](https://insert-koin.io)
[![Room](https://img.shields.io/badge/Room-2.6.1-green.svg?style=for-the-badge)](https://developer.android.com/training/data-storage/room)
[![Retrofit](https://img.shields.io/badge/Retrofit-2.11.0-red.svg?style=for-the-badge)](https://square.github.io/retrofit/)

Um cliente nativo do **GitHub** para Android completamente modernizado, construído com as melhores práticas de engenharia de software do ecossistema Android moderno. O aplicativo adota uma arquitetura limpa (**Clean Architecture**), injeção de dependência flexível com **Koin**, cache local offline-first com **Room**, e uma interface dinâmica e responsiva em **Jetpack Compose** com uma estética futurista **Cyberpunk Neon Dark Mode**.

> [!NOTE]
> Este projeto foi transformado de um scaffold vazio e antigo para um aplicativo móvel de alta performance, 100% reescrito em Kotlin com foco absoluto em modularidade, testabilidade e design premium.

---

## 📱 Demonstração de Uso

Veja o aplicativo em funcionamento, realizando uma busca rápida pelo usuário `kainan010`, visualizando o perfil completo (offline-first) e acessando os detalhes do repositório:


https://github.com/user-attachments/assets/b8652802-71a2-41c2-92a1-8d4dcd7d27ac





<p align="center">
  <img src="media/demo.gif" width="320" alt="Demonstração do GitHub Explorer" />
</p>

<!-- DICA: Se o seu arquivo for um vídeo .mp4 ao invés de um .gif, você pode descomentar o bloco abaixo e comentar o bloco do <img> acima: -->
<!--
<p align="center">
  <video src="media/demo.mp4" width="320" controls autoplay loop muted></video>
</p>
-->

---

## 🎨 Design & Estética: Cyberpunk Neon Dark Mode

O aplicativo foi projetado para impressionar visualmente, deixando de lado as cores genéricas e adotando uma paleta de cores futurista harmônica de alto contraste com micro-animações sutis de feedback de toque, carregamento e transições suaves.

| Elemento UI | Cor Nome | Hex | Utilização no App |
|:---|:---|:---|:---|
| **Fundo Principal** | Deep Space Navy | `#0A0E1A` | Telas de fundo e cartões profundos |
| **Destaque Primário** | Electric Cyan | `#00E5FF` | Links, botões de ação e bordas brilhantes |
| **Destaque Secundário** | Neon Purple | `#7C4DFF` | Gradientes secundários e status |
| **Destaque Terciário** | Matrix Green | `#00E676` | Linguagens de programação e sucesso |
| **Erros** | Neon Red | `#FF5252` | Mensagens de erro e alertas críticos |
| **Estrelas** | Neon Yellow | `#FFEA00` | Ícones de estrelas e contadores de reputação |

---

## ⚙️ Stack Tecnológica

O app utiliza a versão estável e mais atual de todas as bibliotecas recomendadas pelo Google e pela comunidade para 2026:

*   **Linguagem:** Kotlin 2.0.21 (com compilador K2 habilitado)
*   **Interface Gráfica (UI):** Jetpack Compose (BOM 2024.12.01) com Material 3
*   **Injeção de Dependências:** Koin BOM 4.0.2 (com suporte nativo a ViewModels Compose)
*   **Banco de Dados Local (Offline Cache):** Room 2.6.1 com suporte nativo a Kotlin Coroutines Flow e KSP
*   **Comunicação de Rede (API):** Retrofit 2.11.0 + OkHttp 4.12.0 + KotlinX Serialization (Parser JSON de alta performance)
*   **Carregamento de Imagens:** Coil 2.7.0 (carregamento de avatares com cache em disco e memória)
*   **Paginação:** Paging3 (para scroll infinito rápido e fluido na busca)
*   **Arquitetura:** Clean Architecture com MVVM + MVI (unidirecional data flow)
*   **Testes Unitários:** JUnit 5 + MockK + Turbine (para testes reativos de StateFlows)
*   **Gerenciamento de Build:** Gradle 8.11 com Version Catalog (`libs.versions.toml`)

---

## 📁 Estrutura de Arquivos e Módulos

O projeto segue um padrão arquitetural rígido baseado no **Clean Architecture**, dividindo o código por recursos (**Feature-driven architecture**) e separando claramente as preocupações de infraestrutura e negócio.

```
app/src/main/java/com/naniak/githubapi/
├── GithubApiApp.kt              # Classe Application (Inicializa o Koin)
├── MainActivity.kt              # Entrypoint único da Activity
├── navigation/
│   └── NavGraph.kt              # Grafo de Navegação (Search -> Profile -> RepoDetail)
├── core/
│   ├── database/                # Configurações do Room Database (Offline Local Cache)
│   │   ├── GithubDatabase.kt
│   │   ├── dao/ (UserDao, RepositoryDao)
│   │   └── entity/ (UserEntity, RepositoryEntity)
│   ├── di/                      # Definição e registro dos módulos do Koin
│   │   ├── AppModules.kt        # Módulo agregador
│   │   ├── DatabaseModule.kt    # Injeção de Room DAOs
│   │   ├── NetworkModule.kt     # Injeção de Retrofit e OkHttp
│   │   ├── RepositoryModule.kt  # Injeção de Repositórios (Interfaces e Impls)
│   │   ├── UseCaseModule.kt     # Injeção de Use Cases (Negócio)
│   │   └── ViewModelModule.kt   # Injeção de ViewModels via viewModelOf()
│   ├── network/                 # Interface e constantes de comunicação com a API do GitHub
│   │   ├── GitHubApi.kt         # Endpoints REST (Users, Details, Repos)
│   │   └── NetworkConstants.kt
│   ├── ui/                      # Tema e Componentes Reutilizáveis
│   │   ├── components/ (LoadingIndicator, ErrorMessage, CyberpunkCard)
│   │   └── theme/ (Color, Theme, Type) # Paleta Cyberpunk Neon
│   └── util/
│       └── Result.kt            # Wrapper para gerenciamento de estados (Success/Error/Loading)
└── feature/                     # Recursos do aplicativo isolados por tela
    ├── search/                  # Busca de usuários com Paging3, Debounce e Mappers
    ├── profile/                 # Exibição de Perfil Offline-First com dados locais persistidos
    └── repo_detail/             # Detalhes e estatísticas de repositório específico
```

---

## 📐 Fluxo de Dados e Navegação

O aplicativo adota um fluxo unidirecional de dados (UDF), onde cada tela é representada por uma máquina de estados no `ViewModel`, e a navegação gerencia o ciclo de vida de maneira segura e eficiente.

```mermaid
graph TD
    A["SearchScreen (Busca Usuários)"] -->|onUserClick| B["ProfileScreen (Detalhes + Repositórios)"]
    B -->|onRepoClick| C["RepoDetailScreen (Estatísticas do Repositório)"]
    B -->|Voltar| A
    C -->|Voltar| B

    style A fill:#0A0E1A,stroke:#00E5FF,stroke-width:2px,color:#fff
    style B fill:#0A0E1A,stroke:#7C4DFF,stroke-width:2px,color:#fff
    style C fill:#0A0E1A,stroke:#00E676,stroke-width:2px,color:#fff
```

### Arquitetura de Fluxo de Dados (MVVM + Clean Architecture)

```mermaid
sequenceDiagram
    participant UI as Jetpack Compose (UI)
    participant VM as ViewModel
    participant UC as UseCase
    participant Repo as Repository (Impl)
    participant Local as Room DB (Cache)
    participant Remote as GitHub API (Retrofit)

    UI->>VM: Solicita dados ou aciona ação
    VM->>UC: Executa Regra de Negócio
    UC->>Repo: Solicita Recurso
    Repo->>Local: Verifica dados em cache
    alt Cache Vazio ou Desatualizado
        Repo->>Remote: Busca novos dados (Network Request)
        Remote-->>Repo: Retorna DTO
        Repo->>Local: Salva dados no banco local (Room)
    end
    Local-->>Repo: Retorna Entidades
    Repo-->>UC: Retorna Domain Models
    UC-->>VM: Retorna UI Resource State
    VM-->>UI: Emite novo UI State (StateFlow)
```

---

## 🧪 Testes Unitários e Qualidade

O aplicativo possui uma suíte abrangente de **23 testes unitários**, cobrindo todas as regras de negócio críticas (`UseCases`), o gerenciamento de estados reativos das telas (`ViewModels`) e as conversões de dados (`Mappers`).

Os testes utilizam **JUnit 5**, **MockK** para mockar dependências e **Turbine** para testar fluxos de dados do Kotlin Coroutines `Flow` e `StateFlow`.

### Escopo de Cobertura de Testes:

*   **Search (Busca):**
    *   `SearchViewModelTest`: Garante o estado correto inicial, a ativação da busca quando a query muda, a limpeza do estado e o comportamento com lista vazia.
    *   `SearchUsersUseCaseTest`: Valida a query digitada, remove espaços em branco adicionais e garante a chamada correta ao repositório.
*   **Profile (Perfil & Detalhes):**
    *   `GetUserProfileUseCaseTest`: Garante tratamento de sucesso, tratamento de erro da API e validação de strings em branco.
    *   `ProfileViewModelTest`: Verifica se a tela emite corretamente os estados de `Loading`, `Success` com cache e `Error` em falhas de rede.
*   **Mappers (Conversores de Dados):**
    *   `UserMapperTest` & `RepositoryMapperTest`: Garantem integridade completa na conversão bidirecional entre DTOs da API, Entidades do Room e Modelos de Domínio, incluindo valores nulos.

---

## 🚀 Como Executar o Projeto

> [!IMPORTANT]
> Certifique-se de usar o **Android Studio Ladybug** (ou mais recente) com o JDK 17+ instalado em seu ambiente.

1.  **Clonar o Repositório:**
    ```bash
    git clone https://github.com/SEU_USUARIO/Github-API-main.git
    cd Github-API-main
    ```

2.  **Abrir no Android Studio:**
    *   Selecione `File -> Open` no menu do Android Studio.
    *   Navegue até a pasta clonada `Github-API-main` e clique em **OK**.
    *   Aguarde o Gradle sincronizar todas as dependências do `Version Catalog`.

3.  **Executar o Aplicativo:**
    *   Conecte um dispositivo físico Android ou crie um emulador.
    *   Clique no botão **Run** (ícone verde de play ▶️) no Android Studio.

4.  **Executar a Suíte de Testes:**
    *   Abra a aba de testes ou clique com o botão direito na pasta `src/test` e selecione **Run 'All Tests'**.
    *   Alternativamente, rode pelo terminal:
        ```bash
        ./gradlew test
        ```

---

## 🌟 Recursos Principais do App

*   **Busca em Tempo Real com Debounce:** Busca de usuários do GitHub à medida que você digita, com um delay inteligente de 500ms para evitar requisições desnecessárias na rede (evita Rate Limiting).
*   **Rolagem Infinita de Resultados (Paging3):** Resultados paginados eficientemente, consumindo o mínimo de memória e banda.
*   **Cache Offline Automático:** Se você visualizar o perfil e os repositórios de um usuário, essas informações são salvas localmente e estarão disponíveis mesmo sem conexão com a internet.
*   **Detalhes Avançados de Repositórios:** Visualização de estatísticas como contagem de estrelas (Stars), forks, watchers, linguagem predominante e links diretos para o GitHub.
*   **Tratamento Robusto de Erros:** Componentes de erro personalizados em estilo Neon com botões de "Tentar Novamente" (Retry) inteligentes.

---

## 🔮 Futuras Evoluções (Roadmap)

Embora o app esteja pronto para uso com produção, as seguintes funcionalidades são ótimas melhorias planejadas:
1.  **Toggle de Tema:** Adicionar suporte a Light Mode dinâmico respeitando as cores do sistema Material You.
2.  **Pull-to-refresh:** Adicionar o gesto de arrastar para atualizar nas telas de perfil e detalhes.
3.  **Favoritos:** Permitir salvar perfis ou repositórios específicos localmente como favoritos personalizados.
4.  **Integração CI/CD:** Adicionar GitHub Actions para rodar testes automatizados e compilação a cada novo Commit.

---

*Desenvolvido com 💜 para demonstrar arquitetura Android nativa moderna e design futurista.*
