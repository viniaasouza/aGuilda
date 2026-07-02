public class ArmaDeFogo {
    private int municao;

    public ArmaDeFogo(String nome){
        this.municao = 0;

    }

    public int getMunicao(){
        return this.municao;

    }

    public void setMunicao(int qtdBalas){
        if(qtdBalas < 0){
            this.municao = 0;
            System.out.println("A quantidade de balas não pode ser negativa");
        } else if(qtdBalas > 30){
            this.municao = 30; // Assuming 30 is the max capacity
            System.out.println("Munição excedeu a capacidade. Pente cheio.");
        } else {
            this.municao = qtdBalas;
        }
    }

}