<div align="center">
  <img alt="Nexus Home Logo" src="assets/logo-nexus.svg" width="500" >
</div>

<br/>

<p align="center">
  <img src="https://img.shields.io/badge/Backend-60%25-brightgreen" alt="Backend Status">
  <img src="https://img.shields.io/badge/Frontend-30%25-blue" alt="Frontend Status">
  <img src="https://img.shields.io/badge/Java-21-orange" alt="Java 21">
  <img src="https://img.shields.io/badge/Spring%20Boot-3.3.5-brightgreen" alt="Spring Boot">
  <img src="https://img.shields.io/badge/React-TypeScript-blue" alt="React">
  <img src="https://img.shields.io/badge/Docker-Ready-2496ED?logo=docker" alt="Docker">
  <img src="https://img.shields.io/badge/License-MIT-green" alt="License">

</p>

# Nexus Home - Versão 2.0


## Sobre o Projeto

O Nexus Home é um sistema de gestão desenvolvido para otimizar e unificar as rotinas de síndicos, administradores de condomínios e gestores de complexos residenciais focados em locação. A plataforma centraliza o controle operacional, financeiro e administrativo dessas propriedades em um único ambiente.

Sob a ótica da engenharia de software, o projeto estabelece uma separação estrita entre cliente e servidor, dividindo-se em aplicações distintas de Front-end e Back-end que se integram de forma stateless através de uma API RESTfull.

**Back-end**, a aplicação foi arquitetada sob o padrão de **Monolito Modular** aliado aos princípios da **Clean Architecture**. Essa abordagem garante que os diferentes domínios do sistema sejam encapsulados em módulos de alta coesão e baixo acoplamento dentro da mesma base de código. O uso da inversão de dependência permite que as regras de negócio centrais fiquem totalmente isoladas de detalhes de infraestrutura, como frameworks web e camadas de persistência de banco de dados, resultando em um sistema escalável e testável.

O **Front-end** opera de forma uma *Single Page Application (SPA)*. Sua responsabilidade é totalmente delegada à camada de apresentação (UI/UX), consumindo os *endpoints* do back-end de forma assíncrona para gerenciar o estado da aplicação e renderizar as interfaces para o usuário final sem a necessidade de recarregamento das páginas.

---

## Funcionalidades Principais
O sistema digitaliza o fluxo completo da administração condominial através de módulos perfeitamente integrados:

- **Gestão Financeira & Faturamento:** Criação de orçamentos, rateio automático de despesas, geração de boletos (avisos de débito) em lote e conciliação de recibos.
-  **Gestão de Pessoas (RH e Moradores):** Centralização de cadastros, separando de maneira inteligente Proprietários, Dependentes e Funcionários (com catálogo de funções).
- **Operacional & Almoxarifado:** Controle do estado de conservação de equipamentos e automação proativa (um robô noturno avisa o síndico por e-mail sobre itens que precisam de manutenção).
- **Livro de Ocorrências:** Registro digital de incidentes, infrações ou chamados, vinculados diretamente ao morador responsável.
- **Relatórios em PDF:** Emissão de balancetes, resumos financeiros e folhas de presença para assembleias em tempo real.

---

##  Tecnologias e Versões

**Backend:**
- **Linguagem:** Java `21`
- **Framework:** Spring Boot `3.3.5`
- **Segurança:** Spring Security com `JWT` 
- **Banco de Dados:** PostgreSQL `16-alpine` 
- **Migrações:** Flyway `11.7.2`
- **Relatórios:** JasperReports `6.21.3`

**Frontend:**
- **Linguagem:** TypeScript
- **Biblioteca:** React
- **Build Tool:** Vite

**Infraestrutura:**
- **Conteinerização:** Docker e Docker Compose

---
## Instruções de Instalação 


### 1. Pré-requisitos
- [Docker](https://docs.docker.com/get-docker/) instalado 


### 2. Passo a Passo
Clone o repositório para a sua máquina:

```bash
git clone https://github.com/Miguel-Cavalcanti-DEV/Nexus-home.git
```

Entre no diretorio:

```bash
cd nexus-home
```

### 3. Configuração das Variáveis de Ambiente
O sistema utiliza variáveis de ambiente para injetar credenciais de banco de dados, chaves de criptografia e configurações do servidor de e-mail de forma segura e desacoplada do código-fonte.

Na raiz do projeto, crie uma cópia do arquivo de template .env.example e a renomeie para .env:

```Bash
cp .env.example .env
```


Abra o arquivo `.env` recém-criado em seu editor de texto e preencha os valores de acordo com o seu ambiente. É estritamente necessário configurar:

- Banco de Dados: Defina uma senha segura para o banco PostgreSQL (POSTGRES_PASSWORD).


- Segurança JWT: Defina uma chave forte, com no mínimo 32 caracteres, para a assinatura dos tokens (JWT_SECRET).


- Servidor de E-mail (SMTP): Insira as credenciais do seu provedor (usuário e senha  de aplicativo) para que o sistema possa realizar o envio de notificações automatizadas.

- Configure o email e senha de administrador principal do sistema.

### 4. Compilação e Execução
Com o arquivo .env preenchido e salvo, inicie a infraestrutura executando o comando abaixo. O Docker Compose se encarregará de baixar as imagens, realizar a build do back-end e orquestrar os serviços:

```Bash
docker-compose up -d --build
```

### 5. Acessos e Setup Inicial
Após a subida dos contêineres, as interfaces poderão ser acessadas através dos seguintes endereços locais:

- Servidor (Backend):` http://localhost:8080

- Interface do Usuário (Front-end):` http://localhost:5173


