# AnimalControleTecla

Projeto em Java que demonstra conceitos de **Programação Orientada a Objetos (POO)**, como herança, encapsulamento, classes abstratas e polimorfismo.

---

## Descrição

Este projeto simula o comportamento de diferentes animais (cachorro e gato) usando uma classe abstrata `Animal`.  
O usuário pode escolher o tipo de animal e executar ações como emitir som, comer, brincar e dormir.

---

## Estrutura do projeto

- `Animal` (classe abstrata): define propriedades comuns (`raca`, `idade`) e métodos (`comer()`, `brincar()`, `dormir()`), além do método abstrato `emitirSom()`.
- `Cachorro` e `Gato` (subclasses): implementam o método abstrato `emitirSom()` com sons específicos.
- `AnimalApp`: classe principal que contém o menu de interação com o usuário via terminal.

---

## Encapsulamento

Os atributos `raca` e `idade` são privados em `Animal` e acessados somente por métodos getters (`getRaca()`, `getIdade()`), garantindo o princípio de **encapsulamento** e proteção dos dados.

---

## Como rodar

1. Compile as classes:

```bash
javac daniele/OrientacaoObjetos/AnimalControleTecla/*.java
