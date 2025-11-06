package TreinoPoo;

public class Main {
    public static void main(String[] args) {
       Caneta c1 = new Caneta();
       c1.carga = 100;
       c1.cor = "Azul";
       c1.modelo = "Bic";
       c1.tampada = true;
       c1.ponta = 0.5f;
       c1.rabiscar();
       c1.tampar();
       c1.status();

       Caneta c2 = new Caneta();
       c2.carga = 100;
       c2.modelo = "Bic";
       c2.tampada = false;
       c2.ponta = 0.5f;
       c2.cor = "Vermelho";
       c2.rabiscar();
       c2.tampar();
       c2.status();

    }
}
