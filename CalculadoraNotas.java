/**
 * Implementação corrigida da CalculadoraNotas em Java.
 * Padrões de melhoria aplicados:
 * 1. Validação de Faixa (0 a 10) para notaFinal e notaRecuperacao.
 * 2. Condição de Aprovação Direta corrigida (>= 7).
 * 3. Cálculo da Média corrigido (divisor 2).
 * 4. Lógica de Aprovação/Reprovação unificada (>= 6).
 */
public class CalculadoraNotas {

    /**
     * Valida se uma nota está no intervalo [0, 10].
     */
    private static boolean isNotaValida(double nota) {
        return nota >= 0 && nota <= 10;
    }

    public static String calcularResultado(double notaFinal, Double notaRecuperacao) {

        // 1. VALIDAÇÃO DA NOTA FINAL (Corrige B1)
        if (!isNotaValida(notaFinal)) {
            return "Nota final inválida (deve ser entre 0 e 10)";
        }

        // 2. APROVAÇÃO DIRETA (Corrige B2: de > 7 para >= 7)
        if (notaFinal >= 7) {
            return "Aprovado";
        }

        // 3. RECUPERAÇÃO NECESSÁRIA
        if (notaRecuperacao == null) {
            // Tratamento mais claro, indicando que a nota é obrigatória nesta fase
            return "Recuperação necessária. Nota de recuperação não informada.";
        }

        // 4. VALIDAÇÃO DA NOTA DE RECUPERAÇÃO (Corrige B3)
        if (!isNotaValida(notaRecuperacao)) {
            return "Nota de recuperação inválida (deve ser entre 0 e 10)";
        }

        // 5. CÁLCULO DA MÉDIA (Corrige B4: divisor 3 para 2)
        double media = (notaFinal + notaRecuperacao) / 2.0;

        // 6. RESULTADO DA RECUPERAÇÃO (Corrige B5 e B6: usa >= 6 de forma unificada)
        if (media >= 6) {
            return "Aprovado na recuperação";
        } else {
            return "Reprovado";
        }
    }

    public static void main(String[] args) {
        System.out.println("--- TESTES CORRIGIDOS ---");
        // Teste B2 corrigido (7.0 deve aprovar)
        System.out.println("Nota 7.0 (Esperado: Aprovado) -> " + calcularResultado(7.0, null)); 
        // Teste B1/B3 corrigido (nota > 10 deve falhar)
        System.out.println("Nota 11.0 (Esperado: Inválida) -> " + calcularResultado(11.0, 5.0)); 
        // Teste B4 corrigido (6.0 + 8.0 / 2 = 7.0, Aprovado na recuperação)
        System.out.println("Rec. 6.0, 8.0 (Esperado: Aprovado na recuperação) -> " + calcularResultado(6.0, 8.0)); 
        // Teste Reprovado (5.0 + 6.0 / 2 = 5.5, Reprovado)
        System.out.println("Rec. 5.0, 6.0 (Esperado: Reprovado) -> " + calcularResultado(5.0, 6.0));
    }
}