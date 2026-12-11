public class Gato extends AnimalTamagotchi {

    public Gato(String nome) {
        super(nome, "Gato", 35, 70, 65);
    }

    @Override
    public void comer() {
        fome = limitarValor(fome - 20);
        energia = limitarValor(energia + 10);
        felicidade = limitarValor(felicidade + 15);
        System.out.println(nome + " come o petisco com calma e elegância.");
    }

    @Override
    public void dormir() {
        energia = limitarValor(energia + 35);
        fome = limitarValor(fome + 10);
        felicidade = limitarValor(felicidade + 5);
        System.out.println(nome + " dorme enrolado num canto silencioso.");
    }

    @Override
    public void brincar() {
        felicidade = limitarValor(felicidade + 20);
        energia = limitarValor(energia - 15);
        fome = limitarValor(fome + 10);
        System.out.println(nome + " caça um novelo de lã.");
    }

    @Override
    public String getArteAscii() {
        return " /\\_/\\\n" +
               "( o.o )\n" +
               " > ^ <";
    }
}