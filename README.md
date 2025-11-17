# 📚 Sistema de Biblioteca Cidadã

Projeto desenvolvido em **Java 21**, sem frameworks, para gerenciar o acervo e os empréstimos de uma biblioteca pública com recursos físicos e digitais.

---
📚 Autoria

Autores: Carlos Alberto Ramalho-01585045
         Gustavo Portela-01604533
         Rafael Mendes-01604007
Linguagem: Java 21
Instituição: Projeto desenvolvido conforme requisitos de POO – Biblioteca Cidadã
Turma 6NA 
Matéria Paradigmas da Programação
Prof. Adilson da Silva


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
RUN JAVA na classe BibliotecaApp que contem nossa main function.


🧾 Exemplo de Saída Esperada

===== SIMULAÇÃO: BIBLIOTECA CIDADÃ =====

Usuários cadastrados:
 - Aluno - Carlos (111.222.333-44)
 - Servidor - Adilson (555.666.777-88)
 - Visitante - João (999.000.111-22)

Recursos cadastrados:
 - Java Moderno (2023) - Disponível | Autor: Autor Exemplo
 - Revista TI Hoje (2024) - Disponível | Edição: 5
 - Aprenda Java com Vídeos (2023) - Disponível | Arquivo: mp4 (500.0 MB)

Realizando empréstimo do livro para o aluno...
Empréstimo criado: Empréstimo ? Usuário: Carlos | Recurso: Java Moderno | Em: 2025-11-12 | Prevista: 2025-11-26 | Devolução: ?

Tentando emprestar o mesmo livro novamente (deve falhar):      
? Erro esperado: Recurso já emprestado!

Devolvendo o livro...
Livro devolvido. Disponibilidade: true

Realizando empréstimo de mídia digital para visitante...       
Empréstimo criado: Empréstimo ? Usuário: João | Recurso: Aprenda Java com Vídeos | Em: 2025-11-12 | Prevista: 2025-11-19 | Devolução: ?

Itens atualmente emprestados:
 - Aprenda Java com Vídeos (2023) - Emprestado | Arquivo: mp4 (500.0 MB)

Capítulos do livro 'Java Moderno':
   * Capítulo 1: Introdução (15 páginas)
   * Capítulo 2: POO em Java (20 páginas)
   * Capítulo 3: Coleções e Streams (25 páginas)

===== FIM DA SIMULAÇÃO =====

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

