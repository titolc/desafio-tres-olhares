Conclusão: Três Olhares Sobre um SoftwareEsta seção resume as descobertas feitas após a aplicação das três técnicas de teste nas implementações Java e JavaScript.

1. Qual técnica encontrou mais bugs?

O Teste de Caixa-Branca foi o mais eficaz na identificação da origem dos bugs (causas primárias), como a falha de coerção de tipo no JavaScript e o erro de cálculo (/ 3 em vez de / 2) no Java, pois exigiu uma análise linha por linha de todos os caminhos de decisão.

No entanto, o Teste Exploratório foi fundamental para expor a criticidade das falhas de validação, especialmente ao forçar a entrada de strings ("abc") e valores muito grandes, que o código não tratava, resultando em comportamentos inesperados (NaN, aceitação de notas $> 10$).

2. Qual técnica foi mais difícil de aplicar?

O Teste de Caixa-Branca foi considerado o mais difícil, pois requer:Compreensão total da estrutura interna do código.Criação de um conjunto de casos de teste que garantam a cobertura de 100% de todas as decisões lógicas (ifs e elses), o que demanda mais esforço e precisão técnica.

3. Em qual implementação (Java ou JS) encontraram mais problemas?

Encontramos problemas de lógica mais críticos no JavaScript, especialmente a falha de coerção de tipo que levou à concatenação de strings e ao cálculo de médias absurdas (como $34$). No Java, os bugs eram principalmente de limite (>, em vez de \geq) e de cálculo (/3), que são mais fáceis de corrigir.

4. O que aprenderam sobre a importância de testar com diferentes "olhares"?

O desafio demonstrou que nenhuma técnica de teste é suficiente isoladamente:

O Caixa-Preta define o que é esperado, garantindo que a funcionalidade básica do negócio funcione.

O Caixa-Branca garante a qualidade do código interno, verificando se cada linha de lógica está correta.

O Exploratório valida a robustez do sistema no mundo real, onde os usuários fornecem entradas inesperadas ou "maliciosas", expondo falhas de UX e segurança de validação que as outras técnicas podem negligenciar.