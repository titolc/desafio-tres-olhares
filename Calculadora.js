/**
 * Implementação corrigida da função calcularResultado em JavaScript.
 * Padrões de melhoria aplicados:
 * 1. Conversão explícita de tipos (parseFloat) (Corrige B1 e B5).
 * 2. Validação de ausência e de faixa de notas (0 a 10) (Corrige B2, B3, B4).
 * 3. Condição de Aprovação Direta corrigida (>= 7).
 */
function calcularResultado(notaFinal, notaRecuperacao) {

    // Helper para validação de faixa
    const isNotaValida = (nota) => nota >= 0 && nota <= 10;
    
    // 1. CONVERSÃO E VALIDAÇÃO DE AUSÊNCIA DE NOTA FINAL
    // (Corrige B1: Ausência de conversão, e B2: Falta de validação de faixa)
    const final = parseFloat(notaFinal);

    if (isNaN(final) || !isNotaValida(final)) {
        return "Nota final inválida (deve ser um número entre 0 e 10)";
    }

    // 2. APROVAÇÃO DIRETA (Corrige comparação frouxa)
    if (final >= 7) {
        return "Aprovado";
    }

    // 3. RECUPERAÇÃO NECESSÁRIA
    
    // 4. CONVERSÃO E VALIDAÇÃO DA NOTA DE RECUPERAÇÃO
    const rec = parseFloat(notaRecuperacao);

    // O teste exploratório mostrou que se a nota de recuperação estiver ausente ou inválida (NaN/fora da faixa), 
    // o sistema não pode prosseguir.
    if (isNaN(rec) || !isNotaValida(rec)) {
        // Se a nota é exigida (final < 7), ela deve ser válida
        return "Nota de recuperação inválida ou ausente (deve ser um número entre 0 e 10)";
    }

    // 5. CÁLCULO DA MÉDIA (Agora com tipos numéricos, corrige B5)
    const media = (final + rec) / 2; 

    // 6. RESULTADO DA RECUPERAÇÃO
    if (media >= 6) {
        return "Aprovado na recuperação";
    } else {
        return "Reprovado";
    }
}

// --- TESTES CORRIGIDOS ---

console.log("--- TESTES CORRIGIDOS ---");
// Teste Limite 7.0 (Esperado: Aprovado)
console.log(`Nota 7.0: ${calcularResultado("7", "0")}`); 

// Teste Concatenação Crítica (Esperado: Reprovado, Média 5.5)
console.log(`Nota Rec. "6", "5": ${calcularResultado("6", "5")}`); 

// Teste com String (Esperado: Inválida)
console.log(`Nota Final "abc": ${calcularResultado("abc", "5")}`); 

// Teste Limite Superior (Esperado: Inválida)
console.log(`Nota Final 11.0: ${calcularResultado("11", "5")}`); 

// Teste de Ausência de Nota de Recuperação (Esperado: Inválida/Ausente)
console.log(`Rec. Ausente: ${calcularResultado("6", null)}`);