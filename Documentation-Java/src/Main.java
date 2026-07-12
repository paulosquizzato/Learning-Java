public class Main {

    public static void main(String[] args) {

        // 1. Variáveis:
        // * Inteiros:
        byte valorByte = 1; // Números bem pequenos (de -128 a 127).
        short valorShort = 1;// Números pequenos (de -32.768 a 32.767).
        int valorInt = 1; // O mais comum para inteiros. Vai até ~2 bilhões.
        long valorLong = 1L; // Números gigantescos. Obrigatório colocar um 'L' no final do valor.

        // * Decimais:
        float valorFloat = 1F; // Precisão simples. Obrigatório colocar um 'F' no final.
        double valorDouble = 1.00; // O padrão para números decimais. Precisão dupla (muito mais preciso).

        // * Outros:
        boolean valorBoolean = true; // Apenas dois valores possíveis: true (verdadeiro) ou false (falso).
        char valorChar = 'A'; // Guarda apenas um caractere/letra. Usa aspas simples.

        // * Tipo Referência (Objetos):
        String valorString = "Hello World!"; // Não é um tipo primitivo, é uma Classe (um objeto). Guarda textos complexos e usa aspas duplas.

        // (Obs.) Boas Práticas sobre variáveis:
        // + Inicie com letra minúscula: O nome deve começar com letra minúscula. Se tiver mais de uma palavra, as palavras seguintes começam com maiúscula.
        // + Seja Semântico: Dê nomes que revelem a intenção da variável. Evite usar x, y, a, b (a menos que seja um contador de loop muito simples).
        // + Constantes (Valores que nunca mudam): Devem ser escritas totalmente em MAIÚSCULAS e separadas por underline (_). Usa-se a palavra-chave final.

        // * Conversões de Tipos (Casting):
        // a) Conversão Implícita (Alargamento / Widening): Acontece automaticamente quando você coloca um valor de um tipo menor num tipo maior (não há risco de perder informação).
        int numeroInteiro = 10;
        double numeroDecimal = numeroInteiro; // O Java aceita e transforma em 10.0 automaticamente.

        // b) Conversão Explícita (Estreitamento / Casting): Acontece quando você tenta colocar um tipo maior dentro de um tipo menor. Como há risco de perda de dados (ex: perder as casas decimais), o Java te obriga a confirmar que você quer fazer isso usando parênteses (tipo).
        double precoOriginal = 99.99;
        int precoArredondado = (int) precoOriginal; // O Java vai cortar o .99 e guardar apenas 99.

        // c) Conversão de Texto (String) para Números: Muito útil quando você recebe dados do usuário em formato de texto e precisa fazer cálculos.
        String textoNumero = "50";
        int numeroConvertido = Integer.parseInt(textoNumero); // Transforma o texto "50" no número 50.

        String textoDecimal = "4.5";
        double decimalConvertido = Double.parseDouble(textoDecimal); // Transforma em 4.5.

        // * Escopo de Variáveis: Onde a sua variável "vive" e pode ser usada depende de onde você a criou. A regra de ouro do Java é: A variável só existe dentro do bloco de chaves { } onde ela foi declarada.
        // a) Variáveis Locais: Criadas dentro de um método (ou dentro de um if/while). Elas nascem quando o método roda e morrem quando ele termina.
        // b) Variáveis de Escopo de Bloco: Se você criar uma variável dentro de um for ou if, ela não existirá fora dele.

        // 2. Estruturas de Condição:
        //
    }
}