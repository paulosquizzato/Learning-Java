public class Variaveis {
    // 1. Declare uma variável que guarde o nome de um monstro do seu RPG.
    String nomeMonstro = "O devorador de pelucias";

    // 2. Declare uma variável para a força do ataque dele (número inteiro) e outra para o multiplicador de dano crítico (número decimal, ex: 1.5).
    int forca = 10;
    double taxaCritica = 1.50;

    // 3. Calcule o dano total multiplicando a força pelo multiplicador crítico. (Dica: Você precisará lidar com a conversão de double para int se quiser salvar o resultado final em uma variável inteira chamada danoFinal).
    int danoFinal = (int) (forca * taxaCritica);

    //4. Imprima no console uma mensagem final parecida com esta, usando as variáveis:
    //"O monstro [Nome] atacou causando [Dano] de dano crítico!"
    String mensagem = "O monstro "+ nomeMonstro +" atacou causando "+ danoFinal +" de dano crítico!";
}