# TDD-Nadalete
Projeto escolar focado em Test-Driven Development (TDD). Implementação de regras de negócio guiadas por testes unitários e foco em alta cobertura de código.

## Estrutura do Projeto
O projeto utiliza o ecossistema **Java** com o gerenciador de pacotes e dependências **Maven**. Ele engloba a resolução de 3 exercícios focados na técnica de TDD (Test-Driven Development).

## Execução de Build e Testes

### Pré-requisitos
- **Java 17** ou superior
- **Maven** instalado na máquina

### Como rodar os testes
Para rodar a suíte de testes de todos os exercícios, abra o terminal na raiz do projeto (onde está o `pom.xml`) e execute:
```bash
mvn clean test
```

## Evidências de Cobertura de Código

A verificação de cobertura de código por testes foi configurada utilizando o plugin **JaCoCo**.

Para gerar e visualizar o relatório de cobertura:
1. No terminal, execute o comando:
```bash
mvn clean test jacoco:report
```
2. Após a execução com sucesso (BUILD SUCCESS), vá até o diretório `target/site/jacoco` gerado.
3. Abra o arquivo **`index.html`** no seu navegador de preferência.

![Relatório de Cobertura JaCoCo](./coverage-report.png)

> **Resultados Atuais**: A suíte cobre 100% das regras de negócio implementadas para os três exercícios:
> - **Ex 1 (Triângulo)**: Validação de todas as permutações e cenários de erros (isósceles, escaleno, equilátero, soma de lados menores/iguais, zeros e negativos).
> - **Ex 2 (Validador de Person)**: Validação de estrutura do nome, intervalo de idade, e-mail associado obrigatório e verificação de regex de formato do e-mail.
> - **Ex 3 (Calculadora de Salário)**: Validação de diferentes margens de desconto para DESENVOLVEDOR, DBA, TESTADOR e GERENTE em cenários com salários acima/iguais ou abaixo do limite da regra.
