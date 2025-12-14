# Projeto de Desenvolvimento de Aplicações Móveis: Gestor de Receitas (RecipeAppCA)

## 1. Introdução

Este documento descreve a implementação de uma aplicação móvel para a gestão de receitas culinárias, denominada **RecipeAppCA**. O projeto foi desenvolvido utilizando a linguagem **Kotlin** e o *framework* **Jetpack Compose** para a construção da interface de utilizador, seguindo rigorosamente os princípios da **Clean Architecture** e o padrão de design **Model-View-ViewModel (MVVM)**. O objetivo principal é demonstrar a aplicação de boas práticas de engenharia de software no desenvolvimento de uma aplicação Android funcional e escalável.

## 2. Arquitetura do Sistema

A arquitetura do sistema é baseada na **Clean Architecture**, que promove a separação de preocupações e a independência das camadas, facilitando a manutenção e os testes unitários.

### 2.1. Camada de Domínio (*Domain Layer*)

Esta camada contém a lógica de negócio central e é independente de qualquer tecnologia externa.

| Componente | Descrição |
| :--- | :--- |
| **Modelo (`Recipe`)** | Entidade principal que representa uma receita, contendo os atributos essenciais: `title`, `ingredients`, `instructions`, `timestamp` e `color`. |
| **Repositório (`RecipeRepository`)** | Interface que define os contratos para a manipulação de dados (CRUD), abstraindo a fonte de dados subjacente. |
| **Casos de Uso (`RecipeUseCases`)** | Implementam a lógica de negócio específica, como a adição, eliminação e recuperação de receitas, incluindo a validação de dados. |

### 2.2. Camada de Dados (*Data Layer*)

Responsável pela implementação dos contratos definidos na Camada de Domínio, lidando com a persistência de dados.

| Componente | Descrição |
| :--- | :--- |
| **Fonte de Dados (`RecipeDatabase`, `RecipeDao`)** | Utiliza a biblioteca **Room** para persistência local, definindo a base de dados (`recipes_db`) e o objeto de acesso a dados (DAO). |
| **Implementação do Repositório (`RecipeRepositoryImpl`)** | Conecta os Casos de Uso à fonte de dados, implementando a interface `RecipeRepository`. |

### 2.3. Camada de Apresentação (*Presentation Layer*)

Contém a interface de utilizador e a gestão do estado da aplicação.

| Componente | Descrição |
| :--- | :--- |
| **Ecrãs (`RecipesScreen`, `AddEditRecipeScreen`)** | Componentes de UI construídos com Jetpack Compose. |
| **View Models (`RecipesViewModel`, `AddEditRecipeViewModel`)** | Gerem o estado da UI, interagem com os Casos de Uso e expõem dados reativos através de **Kotlin Flow**. |

## 3. Funcionalidades Implementadas

A aplicação oferece as seguintes funcionalidades principais:

- **Criação e Edição de Receitas**: Formulário dedicado com campos para Título, Ingredientes e Instruções.
- **Validação de Dados**: Implementação de regras de negócio que garantem que o Título, Ingredientes e Instruções não podem estar vazios.
- **Organização**: Possibilidade de ordenar a lista de receitas por Título, Data de criação ou Cor, em ordem ascendente ou descendente.
- **Identificação Visual**: Atribuição de uma cor temática a cada receita para facilitar a categorização visual.
- **Gestão de Estado**: Utilização de `State` e `Flow` para uma gestão de estado reativa e eficiente.
- **Eliminação com Desfazer**: Funcionalidade de eliminação de receitas com a opção de reverter a ação (Undo) através de um *Snackbar*.

## 4. Tema Visual e Experiência do Utilizador

Foi aplicado um tema visual coeso e apelativo, focado no contexto culinário, utilizando o **Material Design 3**.

| Elemento | Descrição |
| :--- | :--- |
| **Paleta de Cores** | Cores primárias vibrantes (Laranja, Verde Limão, Coral) para simular um ambiente de cozinha. |
| **Modo Claro/Escuro** | Suporte para temas claro (fundo Creme) e escuro (fundo Castanho Escuro). |
| **Layout** | O ecrã de edição foi otimizado com três campos de texto e *scroll* vertical para melhor usabilidade em dispositivos móveis. |

## 5. Tecnologias e Dependências

O projeto utiliza as seguintes tecnologias chave:

- **Linguagem**: Kotlin
- **UI**: Jetpack Compose
- **Arquitetura**: Clean Architecture, MVVM
- **Persistência**: Room Database
- **Assincronismo**: Kotlin Coroutines e Flow
- **Injeção de Dependências**: Hilt (Dagger)
- **Navegação**: Compose Navigation

## 6. Estrutura do Projeto

A estrutura de pacotes reflete a Clean Architecture, com a feature principal encapsulada em `feature_recipe`:

```
RecipeAppCA/
└── app/
    └── src/
        └── main/
            └── java/ipca/com/recipeappca/
                ├── di/
                ├── feature_recipe/
                │   ├── data/
                │   ├── domain/
                │   └── presentation/
                └── ui/theme/
```

## 7. Requisitos e Execução

Para compilar e executar o projeto:

- **Requisitos**: Android Studio Hedgehog+, Kotlin 1.9+, Android SDK 24+.
- **Instruções**: Abrir o projeto no Android Studio, aguardar a sincronização do Gradle e executar no emulador ou dispositivo físico.
