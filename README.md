# Sistema de Clínica Veterinária

Projeto em **Java puro** (sem Spring Boot) com menu interativo no terminal, banco de dados **H2** e persistência usando **JPA** e **JDBC**.

## Integrantes da Dupla

- `Benicio (TADS)`
- `Valéria (SIS)`

## Tema e Problema Resolvido

O sistema simula o controle básico de uma **Clínica Veterinária**, permitindo cadastrar **Tutores**, vincular **Animais** (Cachorros e Gatos) e agendar/gerenciar **Consultas**.

## Estrutura do Projeto

- `src/main/java/com/clinica/model/` -> Classes de domínio (`Tutor`, `Animal`, `Cachorro`, `Gato`, `Consulta`)
- `src/main/java/com/clinica/repository/` -> Acesso ao banco H2 (`ConexaoBanco`, `TutorRepository` e `AnimalRepository` com **JPA**; `ConsultaRepository` com **JDBC**)
- `src/main/java/com/clinica/service/` -> Regras de negócio (`TutorService`, `AnimalService`, `ConsultaService`)
- `src/main/java/com/clinica/Main.java` -> Menu interativo no console

## Conceitos Aplicados

- **Encapsulamento**: atributos `private` com getters e setters em todas as classes de `model`.
- **Abstração**: `Animal` é uma classe `abstract` com métodos abstratos (`calcularValorConsulta()` e `getTipo()`).
- **Herança e Polimorfismo**: `Cachorro` e `Gato` herdam de `Animal` e calculam valores de consulta diferentes (`R$ 120,00` para cachorro e `R$ 100,00` para gato).
- **Relacionamentos**: 1 Tutor possui vários Animais; 1 Animal pode ter várias Consultas.
- **JPA + JDBC no H2**: `Tutor` e `Animal` usam JPA (`EntityManager`), enquanto `Consulta` usa JDBC puro (`PreparedStatement`, `ResultSet` e `JOIN`).

## Como Rodar

É necessário apenas ter **Java 17+** instalado (o Maven Wrapper já vem na pasta).

No Windows (PowerShell ou CMD):

```powershell
.\mvnw.cmd compile exec:java
```

No Linux / macOS:

```bash
chmod +x mvnw
./mvnw compile exec:java
```
