# Central de Alertas

Este projeto mostra um exemplo do padrão Singleton em Java.

A ideia é que a Polícia, os Bombeiros e o SAMU utilizem a mesma central para registrar e consultar alertas.

## Por que utilizar Singleton?

Porque todos os órgãos precisam acessar o mesmo histórico de alertas.

Quando a Polícia registra uma ocorrência, por exemplo, os Bombeiros e o SAMU também conseguem visualizar essa informação.

## O que aconteceria se existisse uma central para cada órgão?

Cada órgão teria um histórico separado.

Isso poderia dificultar a comunicação, porque um alerta registrado pela Polícia não apareceria para os Bombeiros ou para o SAMU.

## A implementação é thread-safe?

Sim.

A instância é criada em um atributo static final, o que garante sua inicialização segura.

Os métodos enviarAlerta e getAlertas utilizam synchronized para evitar problemas quando várias threads acessarem a lista ao mesmo tempo.

Além disso, getAlertas devolve uma cópia da lista, protegendo o histórico original.

## Como executar

Para compilar:

javac *.java

Para executar:

java Main
