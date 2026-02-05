class EmpleadoFijo extends Empleado{
        private double sarioMensual;

        public EmpleadoFijo(double sarioMensual){
            this.sarioMensual = sarioMensual;
        }
        
        public double getSalarioMensual(){
            return sarioMensual;
        }

        public void setSalarioMensual(){
            if(sarioMensual < 0){
                this.sarioMensual = sarioMensual;
            }
        }

        @Override
        public double calcularSalario(){
            return sarioMensual;
        }
    }
