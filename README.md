# 🧮 Calculadora Web Spring Boot

## 📋 Descrição
Calculadora web funcional desenvolvida com Spring Boot, Thymeleaf e Java 17.

## 🚀 Funcionalidades
- ✅ **Operações matemáticas:** Soma, subtração, multiplicação, divisão, porcentagem
- ✅ **Interface web moderna:** Design responsivo com CSS
- ✅ **Tratamento de erros:** Divisão por zero, operadores inválidos
- ✅ **Validação:** Campos obrigatórios e tipos de dados
- ✅ **Spring Boot:** Controller, templates, configurações

## 🛠 Tecnologias
- **Java 17** - Linguagem principal
- **Spring Boot 3.2.5** - Framework web
- **Thymeleaf** - Template engine
- **Maven** - Gerenciador de dependências
- **HTML5/CSS3** - Frontend

## 🚀 Como executar

### Pré-requisitos
- Java 17 ou superior
- Maven 3.6+

### Passos
```bash
# Clonar repositório
git clone <url-do-repositorio>

# Entrar na pasta
cd calculadora-web

# Executar projeto
./mvnw spring-boot:run
```

### Acessar
- Abra navegador: http://localhost:8080

## 📁 Estrutura do Projeto
```
calculadora-web/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/CalculadoraWeb/Calc/
│   │   │       ├── CalcApplication.java      # Classe principal
│   │   │       └── CalculadoraController.java # Controller web
│   │   └── resources/
│   │       ├── application.properties      # Configurações
│   │       └── templates/
│   │           └── calculadora.html    # Interface web
│   └── test/
│       └── java/
│           └── com/CalculadoraWeb/Calc/
│               └── CalcApplicationTests.java
├── pom.xml                    # Dependências Maven
├── mvnw                       # Maven Wrapper
├── mvnw.cmd                    # Script Windows
└── README.md                   # Este arquivo
```

## 🎯 Endpoints

### GET `/`
- Retorna página principal da calculadora

### POST `/calcular`
- Recebe: num1, operator, num2
- Retorna: página com resultado do cálculo

## 📝 Licença
MIT License - Copyright (c) 2026

## 👨‍💻 Autor
Desenvolvido como projeto de estudos Java e Spring Boot
