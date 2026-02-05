class EmpleadoHora extends Empleado {
    private int hora;
    private double pagoHora;

    public EmpleadoHora(int hora, double pagoHora){
        this.hora = hora;
        this.pagoHora = pagoHora;
    }

    public int getHora(){
        return hora;
    }

    public double getPagoHora(){
        return pagoHora;
    }

    public void setHora(int hora){
        if(hora >= 0){
            this.hora = hora;
        }
    }

    public void setPagoHora(double pagoHora){
        if(pagoHora > 0){
            this.pagoHora = pagoHora;
        }
    }

    @Override
    public double calcularSalario(){
        return hora * pagoHora;
    }

}
