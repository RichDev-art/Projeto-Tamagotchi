public class Cachorro extends AnimalTamagotchi {

    public Cachorro(String nome) {
        super(nome, "Cachorro", 40, 80, 75);
    }

    @Override
    public void comer() {
        fome = limitarValor(fome - 25);
        energia = limitarValor(energia + 10);
        felicidade = limitarValor(felicidade + 10);
        System.out.println(nome + " devora a ração e abana o rabo!");
    }

    @Override
    public void dormir() {
        energia = limitarValor(energia + 30);
        fome = limitarValor(fome + 10);
        felicidade = limitarValor(felicidade - 5);
        System.out.println(nome + " tira uma soneca no tapete...");
    }

    @Override
    public void brincar() {
        felicidade = limitarValor(felicidade + 25);
        energia = limitarValor(energia - 20);
        fome = limitarValor(fome + 15);
        System.out.println(nome + " corre atrás da bolinha sem parar!");
    }

    @Override
    public String getArteAscii() {
        return " / \\__\n" +
               "(    @\\___\n" +
               " /         O\n" +
               "/   (_____/\n" +
               "/_____/   U";
    }
}