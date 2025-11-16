Questão 1:
Para o sistema de métricas de risco foi utilizado o padrão Strategy, pois ele permite trocar os algoritmos de forma dinâmica durante a execução sem que o cliente conheça detalhes internos. Cada cálculo (VaR, Expected Shortfall e Stress Testing) foi implementado como uma estratégia diferente, todas recebendo um contexto financeiro compartilhado. Isso garante flexibilidade, baixo acoplamento e facilita futuras extensões, seguindo também o princípio OCP do SOLID.

Questão 2:
Na integração com o sistema bancário legado foi aplicado o padrão Adapter, responsável por converter chamadas da interface moderna para o formato antigo baseado em HashMap, e também retornar os dados convertidos para o modelo atual, garantindo um fluxo bidirecional. O adaptador também lida com campos obrigatórios inexistentes no sistema novo e com a conversão dos códigos de moeda exigidos pelo legado. O Adapter foi escolhido porque resolve o problema de compatibilidade entre interfaces sem alterar o código existente.

Questão 3:
Para modelar os estados da usina nuclear, foi usado o padrão State, pois cada estado possui regras específicas e transições condicionadas que ficariam confusas em estruturas condicionais extensas. Com o State, cada estado encapsula sua própria lógica de validação de temperatura, pressão e radiação, além de controlar quais transições são permitidas. Isso evita ciclos perigosos, garante que a emergência só ocorra após o alerta vermelho e permite incluir o modo de manutenção sem afetar a lógica principal.

Questão 4:
No sistema de validação de NF-e, foi usada uma cadeia de validadores baseada no padrão Chain of Responsibility. Cada validador trata uma responsabilidade isolada e decide se passa ou não a execução para o próximo. Foi implementado também um circuit breaker que interrompe a cadeia após três falhas, além de rollback quando validadores alteram o documento, como o de banco de dados. O padrão foi escolhido por permitir flexibilidade, execução condicional e desacoplamento entre os validadores.
