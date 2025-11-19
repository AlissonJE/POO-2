public class POOS {

    private String nc;
    private String tit;
    private double sld;

    public POOS(String nc, String tit, double sld) {
        this.nc = nc;
        this.tit = tit;
        this.sld = sld;
    }

    public String getNc() {
        return nc;
    }

    public void setNc(String nc) {
        this.nc = nc;
    }

    public String getTit() {
        return tit;
    }

    public void setTit(String tit) {
        this.tit = tit;
    }

    public double getSld() {
        return sld;
    }

    public void setSld(double sld) {
        if (sld >= 0) {
            this.sld = sld;
        } else {
            System.out.println("El saldo no puede ser negativo.");
        }
    }

    public void depositar(double monto) {
        if (monto > 0) {
            sld += monto;
            System.out.println("Depósito exitoso. Nuevo saldo: " + sld);
        } else {
            System.out.println("El monto a depositar debe ser mayor que 0.");
        }
    }

    public void retirar(double monto) {
        if (monto <= 0) {
            System.out.println("El monto debe ser mayor que 0.");
        } else if (monto > sld) {
            System.out.println("Fondos insuficientes.");
        } else {
            sld -= monto;
            System.out.println("Retiro exitoso. Nuevo saldo: " + sld);
        }
    }

    public void mostrarDatos() {
        System.out.println("Información de la Cuenta ");
        System.out.println("Número de Cuenta: " + nc);
        System.out.println("Titular: " + tit);
        System.out.println("Saldo: " + sld);
    }
}