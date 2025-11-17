# Exercicio em andamento, aulas de testes automáticos. 
# super_carro 
Projeto Java que simula o funcionamento básico de um carro.

## Funcionalidades
- Ligar e desligar o carro
- Acelerar e frear
- Exibir o estado atual do carro
- Regras de negócio (velocidade máxima, não desligar em movimento, etc)

## Estrutura
- Código principal: `src/main/java/org/example/Carro.java`, `Main.java`
- Testes automatizados: `src/test/java/org/example/CarroTest.java`

## Como executar
1. Compile o projeto:
   ```
   mvn compile
   ```
2. Execute a classe principal:
   ```
   mvn exec:java -Dexec.mainClass="org.example.Main"
   ```

## Como rodar os testes
```
mvn test
```

## Requisitos
- Java 8+
- Maven

## Autor
- [regigomes](https://github.com/regigomes)

