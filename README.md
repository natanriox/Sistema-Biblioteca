# Sistema de Biblioteca (Java Core)

Projeto simples em Java core para praticar **POO, polimorfismo, exceções e manipulação de arquivos (.txt)** com arquitetura em camadas seguindo o padrão MVC.

---

## Objetivo

Simular um sistema básico de biblioteca onde é possível:

- Criar livros
- Emprestar livros
- Devolver livros
- Persistir dados em arquivo `.txt`
- Ler dados do arquivo e reconstruir objetos

---

## Arquitetura do Projeto

O projeto segue uma separação simples em camadas:

domain/      → regras de negócio (POO)\
repository/  → leitura e escrita de arquivos\
service/     → regras de uso do sistema\
test/        → execução e testes manuais.

###domain
Contém as entidades do sistema:

- `ItemBiblioteca` (classe abstrata)
- `Livro`
- `Disponibilidade` (enum)
- `EmprestarException`

Responsável por:
- Regras do objeto
- Estado (disponível / indisponível)
- Polimorfismo (`toFileString()`)

---

### repository
Responsável pela persistência em arquivo:

- `BibliotecaRepository`
- `ArquivoNaoExisteException`

Funções:
- Ler arquivo `.txt`
- Escrever arquivo `.txt`
- Converter texto → objetos
- Converter objetos → texto

---

### service
Camada de regras do sistema:

- `BibliotecaService`

Responsável por:
- Emprestar itens
- Devolver itens
- Coordenar repository + domain

---

### test
Execução manual do sistema:

- `BibliotecaTest`

Responsável por:
- Criar objetos
- Testar empréstimo/devolução
- Validar leitura e escrita
