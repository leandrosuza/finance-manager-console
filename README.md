# Finance Manager 1.0.0

Aplicação de gerenciamento financeiro pessoal em **Java Core**, executada via terminal.

## Estado atual

- Menu inicial funcionando
- Estrutura de classes para cada operação (CadastrarReceita, CadastrarDespesa, ConsultarSaldo, ListarMovimentacoes)
- Cada opção imprime apenas o cabeçalho — funcionalidades ainda não implementadas

## Menu do sistema

```
============================
     FINANCE MANAGER
============================

1 - Cadastrar receita
2 - Cadastrar despesa
3 - Consultar saldo
4 - Listar movimentacoes
0 - Sair

Escolha uma opcao:
```

## Estrutura do projeto

```
finance-manager-1.0.0/
│
├── src/                  # código-fonte Java (.java)
│   ├── FinanceManager.java      # ponto de entrada + menu
│   ├── CadastrarReceita.java   # esqueleto
│   ├── CadastrarDespesa.java   # esqueleto
│   ├── ConsultarSaldo.java     # esqueleto
│   └── ListarMovimentacoes.java # esqueleto
│
├── bin/                  # bytecode compilado (.class)
├── docs/                 # documentação do código
└── README.md
```

## Como executar

Requisitos: **JDK 25+** instalado.

```powershell
cd finance-manager-1.0.0
"C:\Program Files\Java\jdk-25.0.5.1\bin\javac.exe" -d bin src/*.java
"C:\Program Files\Java\jdk-25.0.5.1\bin\java.exe" -cp bin FinanceManager
```

## Roadmap

| Versão | Foco |
|--------|------|
| **1.0.0** | Console — fundamentos de Java (menu + estrutura) |
| 2.0 | Persistência com PostgreSQL |
| 3.0 | API REST com Spring Boot |
| 4.0 | Segurança, validações e testes |
| 5.0 | Docker, deploy e monitoramento |
