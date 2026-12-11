public abstract class AnimalTamagotchi {
    protected String nome;
    protected String especie;
    protected int fome;
    protected int energia;
    protected int felicidade;

    public AnimalTamagotchi(String nome, String especie, int fome, int energia, int felicidade) {
        this.nome = nome;
        this.especie = especie;
        this.fome = limitarValor(fome);
        this.energia = limitarValor(energia);
        this.felicidade = limitarValor(felicidade);
    }

    protected int limitarValor(int valor) {
        if (valor < 0) {
            return 0;
        }
        if (valor > 100) {
            return 100;
        }
        return valor;
    }

    public String getNome() {
        return nome;
    }

    public String getEspecie() {
        return especie;
    }

    public abstract void comer();
    public abstract void dormir();
    public abstract void brincar();
    public abstract String getArteAscii();

    public void mostrar() {
        System.out.println(getArteAscii());
        System.out.println("Nome: " + nome + " (" + especie + ")");
        System.out.println("Fome: " + fome + "/100 | Energia: " + energia + "/100 | Felicidade: " + felicidade + "/100");
    }
}