# 📚 Sistema de Biblioteca Cidadã

Projeto desenvolvido em **Java 21**, sem frameworks, para gerenciar o acervo e os empréstimos de uma biblioteca pública com recursos físicos e digitais.

---

## 🧠 Objetivo do Sistema

Simular o funcionamento da **Biblioteca Cidadã**, permitindo:

- Cadastro de usuários (Aluno, Servidor e Visitante);
- Cadastro de recursos do acervo (Livro, Revista, Mídia Digital);
- Controle de empréstimos e devoluções;
- Cálculo de multas por atraso;
- Relatórios de itens disponíveis, emprestados e atrasados;
- Testes manuais sem dependências externas.

---

## 🏗️ Pilares de Orientação a Objetos

| Pilar | Onde é implementado | Descrição |
|--------|----------------------|------------|
| **Encapsulamento** | Atributos privados + validações em setters (`Usuario`, `Livro`, `Recurso`). | Protege os dados e garante consistência. |
| **Herança e Polimorfismo** | `Usuario` → `Aluno`, `Servidor`, `Visitante`; `Recurso` → `Livro`, `Revista`, `MidiaDigital`. | Permite diferentes comportamentos com o mesmo método (`calcularMulta()`, `prazoDiasPadrao()`). |
| **Abstração** | Classes abstratas `Usuario` e `Recurso`; interface `Emprestavel`. | Modela conceitos genéricos sem permitir instanciação direta. |
| **Agregação** | `Biblioteca` contém listas de `Usuario`, `Recurso` e `Emprestimo`. | Esses objetos podem existir fora da biblioteca. |
| **Composição** | `Livro` contém `Capitulo`, que depende da existência do livro. | Um capítulo não existe sem o livro. |

---

## 🧩 Estrutura de Pacotes

br.recife.biblioteca
├── modelo → classes de domínio (Usuario, Recurso, Livro, etc.)
├── servico → classe Biblioteca (regras de negócio e agregação)
├── ui → interface de linha de comando (CLI)
└── testes → classe TesteManual (testes sem JUnit)

---

## ⚙️ Classes Principais

| Classe | Função |
|--------|---------|
| `Usuario` *(abstrata)* | Classe base de `Aluno`, `Servidor`, `Visitante`. Define prazos e fator de multa. |
| `Recurso` *(abstrata)* | Classe base de `Livro`, `Revista`, `MidiaDigital`. Define o método abstrato `calcularMulta()`. |
| `Livro` | Inclui composição com `Capitulo`. Multa: R$1,00/dia. |
| `Revista` | Tem carência de 2 dias antes de aplicar multa. |
| `MidiaDigital` | Multa reduzida (80% do valor normal). |
| `Biblioteca` | Gerencia listas de usuários, recursos e empréstimos (agregação). |
| `Emprestimo` | Controla data, devolução e cálculo de multa. |
| `BibliotecaCLI` | Interface de linha de comando (menu interativo). |
| `TesteManual` | Classe de testes manuais substituindo o JUnit. |

---

## 🖥️ Como Compilar e Executar

Certifique-se de estar no diretório raiz do projeto (onde está a pasta `src`).

### 🔹 1. Compilar todo o projeto
```bash
javac -d out $(find src -name "*.java")

## 🧪 Testes Manuais Implementados

A classe TesteManual.java realiza verificações automáticas no terminal, sem uso de bibliotecas externas.
Cada teste exibe o valor obtido e o esperado.

Nº	Teste	O que valida	Pilares
1️⃣	Prazo por tipo de usuário	Aluno, Servidor, Visitante têm prazos distintos	Herança / Polimorfismo
2️⃣	Cálculo de multa	Livro aplica R$1,00/dia de atraso	Polimorfismo
3️⃣	Composição Livro–Capitulo	Capítulos só existem dentro de um livro	Composição
4️⃣	Empréstimo e devolução	Verifica disponibilidade e fluxo de devolução	Agregação / Encapsulamento
5️⃣	Empréstimo duplicado	Lança exceção ao tentar emprestar item já emprestado	Encapsulamento / Regra de negócio


🧾 Exemplo de Saída Esperada

===== TESTES MANUAIS - BIBLIOTECA CIDADÃ =====

→ Teste 1: Prazos padrão por tipo de usuário
Aluno: 14 dias (esperado 14)
Servidor: 28 dias (esperado 28)
Visitante: 7 dias (esperado 7)

→ Teste 2: Multa para Livro com 5 dias de atraso = 5.0 (esperado 5.0)

→ Teste 3: Livro com capítulos
Capítulo 1: Introdução (20 páginas)
Capítulo 2: Encapsulamento (30 páginas)
Total de capítulos: 2 (esperado 2)

→ Teste 4: Empréstimo realizado
Recurso disponível após empréstimo? false (esperado false)
Recurso disponível após devolução? true (esperado true)

→ Teste 5: Empréstimo duplicado deve lançar exceção
✅ Exceção capturada corretamente: Recurso já emprestado!

===== FIM DOS TESTES =====

🧰 Tecnologias Utilizadas

☕ Java 21

💻 Compilação manual (javac/java)

🧩 Sem frameworks (somente bibliotecas padrão do Java SE)

📜 Decisões de Projeto

A classe Biblioteca utiliza agregação pois Usuario e Recurso têm ciclo de vida independente.

A classe Livro usa composição, pois Capitulo não existe fora do livro.

O sistema utiliza coleções (ArrayList) encapsuladas, garantindo segurança de dados.

A interface CLI (BibliotecaCLI) evita dependência de frameworks gráficos e foca na funcionalidade exigida.

Os testes manuais substituem o JUnit, mantendo a portabilidade e compatibilidade com o requisito "apenas Java SE".

📚 Autoria

Autores: Carlos Ramalho, Gustavo Portela, Rafael Mendes
Linguagem: Java 21
Instituição: Projeto desenvolvido conforme requisitos de POO – Biblioteca Cidadã