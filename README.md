<div align='Center'>
    <h1><b>🗒Loan - Documentação do Projeto.</b></h1>
<br />
<br />
</div>

# 💻 Projeto Loan
## O que é o projeto?
Um serviço para realizar simulações de emprestimo com base na regra pmt

## Requisitos do Negócio:

Os principais objetivos do projeto são:

 - Simular um empréstimo com: valor do empréstimo, data de nascimento do cliente, prazo de pagamento em meses.

## Documentação Arquitetura e tecnologias.

https://docs.google.com/document/d/1KIuH14n0cviCMMORmnraVN6K2Rn4qZOcLQLdJlAdK80/edit?usp=sharing


## Documentação Api's - Curl.

-Metodo post simulation
 
curl --location 'http://localhost:8080/simulation' \
--header 'Content-Type: application/json' \
--data '{
  "valorDesejado": 1000.50,
  "prazoMeses": 12,
  "dataNascimento": "1993-09-29"
}'


-Metodo post em lote

curl --location 'http://localhost:8080/simulation/lote' \
--header 'Content-Type: application/json' \
--data '{
  "simulations": [
    {
      "valorDesejado": 1000.50,
      "prazoMeses": 12,
      "dataNascimento": "2025-09-29"
    }
  ]
}'


<br />

# ###########################################################
# 💻 Executar via dockerfile

### 1. Realizar o git clone

1.1 Baixar o projeto..
```
git clone https://github.com/allifhenrique/loan.git
```

1.2 Buildar e criar o pacote com o maven..
```
mvn clean package
```

1.3 Construir imagem..
```
docker build -t loan-app .
```

1.4 Executar o container..
```
docker run -p 8080:8080 loan-app
```

### Link do Swagger da API
```
http://localhost:8080/swagger-ui/index.html
```

### Observação

O serviço de notification está desativado, entretanto segue a evidência do teste realizao com sucesso

<img width="1100" height="510" alt="image" src="https://github.com/user-attachments/assets/faff4437-becc-4461-86b8-e01c08208a95" />

