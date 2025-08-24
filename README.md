# Vendas Online

**Desafio Final do Bootcamp: Arquiteto(a) de Software**

`[DESF5 - Atividade do Desafio Final]`

## Descrição do Projeto

Este projeto é uma Prova de Conceito (POC) desenvolvida com o objetivo de demonstrar a implementação de um CRUD básico para a entidade Cliente, utilizando o padrão de arquitetura MVC.

Não foram implementados mecanismos de segurança, autenticação ou autorização, pois o foco está exclusivamente nas operações de criação, leitura, atualização e remoção de clientes. O projeto serve como base para estudos e validação de conceitos relacionados à estruturação de aplicações Java, fazendo parte da Pós de Arquitetura de Software da XP Education.


## Executando o projeto

**JAVA VERSION = 21**

```bash
# Instalar dependências e compilar o projeto
./mvnw clean install

# Executar a aplicação
./mvnw spring-boot:run
# ou
java -jar target/vendas-online-0.0.1-SNAPSHOT.jar

# O servidor estará disponível em http://localhost:8080
```

**OBS.:**

Foi deixada uma cópia do arquivo `vendas-online.jar` na raiz do projeto para facilitar a execução sem a necessidade de compilar o código-fonte.

```shell
java -jar vendas-online.jar
```


## Chamadas HTTP/REST

### Consultar todos os clientes

```bash
curl --request GET \
  --url http://localhost:8080/v1/clientes
```

### Consultar cliente por ID

```bash
curl --request GET \
  --url http://localhost:8080/v1/clientes/1
```

### Consultar Clientes por parte do Nome

```bash
url --request GET \
  --url 'http://localhost:8080/v1/clientes?nome=Cliente%20T'
```

### Consultar Quantidade de Clientes

```bash
curl --request GET \
  --url http://localhost:8080/v1/clientes/count
```

## Criar novo cliente

**Cliente One**
```bash
curl --request POST \
  --url http://localhost:8080/v1/clientes \
  --header 'Content-Type: application/json' \
  --data '{
    "nome": "Cliente One",
    "email": "cliente-one@email.com",
    "telefone": "(11) 9.9999-9991"
}'
```

**Cliente Two**
```bash
curl --request POST \
  --url http://localhost:8080/v1/clientes \
  --header 'Content-Type: application/json' \
  --data '{
    "nome": "Cliente Two",
    "email": "cliente-two@email.com",
    "telefone": "(11) 9.9999-9992"
}'
```

**Cliente Three**
```bash
curl --request POST \
  --url http://localhost:8080/v1/clientes \
  --header 'Content-Type: application/json' \
  --data '{
    "nome": "Cliente Three",
    "email": "cliente-three@email.com",
    "telefone": "(11) 9.9999-9993"
}'
```

### Atualizar cliente por ID

**Altera o Nome e o Telefone do Cliente One**

```bash
curl --request PUT \
  --url http://localhost:8080/v1/clientes/1 \
  --header 'Content-Type: application/json' \
  --data '{
    "id": 1,
    "nome": "Cliente One Alterado",
    "email": "cliente-one@email.com",
    "telefone": "(11) 9.9999-9910"
}'
```

**Atualizar Cliente One com e-mail já cadastrado**
- Regra de Negócio: Se um cliente tentar atualizar seu e-mail para um que já existe no sistema, o sistema deve retornar um erro informando que o e-mail já está em uso.

```bash
curl --request PUT \
  --url http://localhost:8080/v1/clientes/1 \
  --header 'Content-Type: application/json' \
  --data '{
    "id": 1,
    "nome": "Cliente One Altered",
    "email": "cliente-two@email.com",
    "telefone": "(11) 9.9999-9100"
}'
```

### Excluir Cliente

**Exclui Cliente One (id = 1)**

```bash
curl --request DELETE \
  --url http://localhost:8080/v1/clientes/1 \
  --header 'Content-Type: application/json'
```

---

## OpenAPI Definition

A documentação interativa da API está disponível em:
http://localhost:8080/swagger-ui/index.html