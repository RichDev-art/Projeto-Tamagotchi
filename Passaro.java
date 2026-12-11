public class Passaro extends AnimalTamagotchi {

    public Passaro(String nome) {
        super(nome, "Passaro", 30, 75, 70);
    }

    @Override
    public void comer() {
        fome = limitarValor(fome - 18);
        energia = limitarValor(energia + 10);
        felicidade = limitarValor(felicidade + 10);
        System.out.println(nome + " bica sementes frescas.");
    }

    @Override
    public void dormir() {
        energia = limitarValor(energia + 25);
        fome = limitarValor(fome + 10);
        felicidade = limitarValor(felicidade + 5);
        System.out.println(nome + " descansa no poleiro de olhos fechados.");
    }

    @Override
    public void brincar() {
        felicidade = limitarValor(felicidade + 30);
        energia = limitarValor(energia - 20);
        fome = limitarValor(fome + 12);
        System.out.println(nome + " canta e dá pequenos voos pela sala!");
    }

    @Override
    public String getArteAscii() {
        return "   ___\n" +
               "  (o o)\n" +
               " (  v  )\n" +
               "--m---m--";
    }
}