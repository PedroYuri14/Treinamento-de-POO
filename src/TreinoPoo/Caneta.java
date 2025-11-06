package TreinoPoo;
public class Caneta {
    String modelo;
    String cor;
    float ponta;
    int carga;
    boolean tampada;

    void status(){
        System.out.println("Modelo: " + this.modelo);
        System.out.println("Cor: " + this.cor);
        System.out.println("Ponta: " + this.ponta);
        System.out.println("Carga: " + this.carga);
        System.out.println("Tampada: " + this.tampada);
    }
    void rabiscar(){
        if(this.tampada){
            System.out.println("Erro!, A Caneta está tampada.");
        }
        else if(this.carga == 0){
            System.out.println("Não possui carga para rabiscar.!");
        }
        else{
            System.out.println("Rabiscando!");
        }
    }

    void tampar(){
        this.tampada = true;
    }

    void Destampar(){
        this.tampada = false;
    }
}