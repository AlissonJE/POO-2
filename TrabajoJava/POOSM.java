public class POOSM {
    public static void main(String[] args) {

        POOS cuenta = new POOS("601", "Vannesa Marin", 650000);

        cuenta.mostrarDatos();
        cuenta.depositar(200000);
        cuenta.retirar(300000);
        
    }
}