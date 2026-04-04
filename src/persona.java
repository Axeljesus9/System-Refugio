public class persona {
        private String user;
        private int id;
        private int edad;
         static int contadorRegistro=0;

    public persona(String persona, int edad){
        this.user=persona;
        this.edad=edad;
        contadorRegistro++;
        this.id=contadorRegistro;



    }
        @Override
        public String toString() {
            return String.format("nombre: %s | edad: %d | ID: %d", this.user,this.edad,this.id);
        }

    public String getUser() {
        return user;
    }


    public int getEdad() {
        return edad;
    }

    public int getId() {
        return id;
    }
}




