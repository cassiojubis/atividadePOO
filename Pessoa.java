public class Pessoa {

    protected String nome;
    protected int idade;

    public Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public void apresentar() {
        if (idade < 18) {
            System.out.println("eai cambada de corno du krai, me chamo " + nome +
                    ", minha idade é " + idade + " e eu sou top e o resto é sutiã");
        } else 
            {
            System.out.println("ola, me chamo " + nome +
                    ", minha idade é " + idade + " e eu trabalho com análise de desenvolvimento de sistemas");
            }
    }       
}
