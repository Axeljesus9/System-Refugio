import java.util.Random;
import java.util.Scanner;

public class refugio {
    //estas varibales son de el conteo de personas
    private persona[] personas;
    private int conteo=0;
    private int limiteRefugio;
    private int randomLimite;
    private Boolean menu=false;
    //estas variables son de los metodo recursos
    private int limiteDocuments=3;
    private int limiteMedicina=3;
    private recursos[] recursosUser;
    private int cantidadMedicina=0;
    private String nombreMedicina;
    //Las variables son de alimentos
    private int limiteAlimento;
    private int limiteAlimentoRefugio=4;
    private int cantidadAlimento=0;
    //en esta parte se utilizara mas la clase de rcursos
    private float agua;
    private float limiteAgua;
    private float limiteAguaRefugio=100.00f;
    private recursos aguarefugio=new recursos("agua",(int) limiteAguaRefugio);


        public void personas(Scanner datoPersona) {
            System.out.println("DAME NOMBRE COMPLETO: ");
            String nombreUser = datoPersona.nextLine();
            System.out.println("DAME TU EDAD: ");
            int edadUser = Integer.parseInt(datoPersona.nextLine());
            personas [conteo] = new persona(nombreUser, edadUser);
            conteo++;



        }

    public void recursosUser(Scanner recursoUsuario){
        while(!menu){
            System.out.printf("""
                        Bienvenido Usuario, Muestrame tus Recursos Seleccionados:
                        1. Documentos
                        2. Medicinas
                        3. Alimentos
                        4. Agua
                        5. salir
                        """);
            int usuario=Integer.parseInt(recursoUsuario.nextLine());
            switch (usuario) {
                case 1 -> {
                    System.out.println("cuantos documentos salvaste, solo se aceptan 3");
                    int documentsUser = Integer.parseInt(recursoUsuario.nextLine());
                    if (documentsUser <= limiteDocuments) {
                        System.out.printf("""
                                Muestrame tus tres documentos: 
                                
                                1. Acta de Nacimiento
                                2. Curp
                                3. cartilla militar
                                4. Recetas medicas
                                5. pasaporte
                                6. receta de alergias
                                
                                """);
                        String[] docuemt =new String[documentsUser];
                        for (int documents = 0; documents < docuemt.length; documents++){
                            System.out.println("selecciona tus documentos "+(documents+1)+":");
                            docuemt[documents]=recursoUsuario.nextLine();
                            System.out.println(docuemt[documents]);

                        }

                    }else {
                        System.out.println("sobrepasaste los documentos");
                    }
                }
                case 2->{
                    System.out.println("Seleccione las medicinas que se requieran, dependiendo de su situacion," +
                            "se permiten 3 por persona");
                    int medicinasUsuario=Integer.parseInt(recursoUsuario.nextLine());
                    if(medicinasUsuario<=limiteMedicina){
                        System.out.printf("""
                                Estas Medicinas Estan Disponibles
                                1- Paracetamol 
                                2- Antihistamínico
                                3- Suero oral 
                                4- Vendas y gasas 
                                5- Antiséptico 
                                6- Adrenalina 
                                7- Insulina 
                                8- Inhalador 
                                """);
                        String [] medic =new String[medicinasUsuario ];
                        for(int medici=0;medici<medic.length; medici++){
                            System.out.println("Seleccione tus medicinas "+(medici+1)+" :");
                            medic[medici]=recursoUsuario.nextLine();
                            recursosUser[cantidadMedicina]=new recursos(medic[medici],1);
                            cantidadMedicina++;
                        }

                    }else {
                        System.out.println("Sobrepasaste el numero de medicina");
                    }
                }
                case 3->{
                    System.out.println("Selecciona el alimetno, solo se pueden 2 por personas por dia");
                    limiteAlimento=Integer.parseInt(recursoUsuario.nextLine());
                    if(limiteAlimento<=limiteAlimentoRefugio){
                        System.out.printf("""
                                1- latas de atun
                                2- frijoles
                                3- arroz
                                4- galleta o pan
                                5- barras energenitcas
                                6- leche en polvo 
                                7- fruta enlatada
                                8- carne roja 
                                9- pollo
                                """);
                        String []comi= new String[limiteAlimentoRefugio];
                        for (int alimento=0; alimento<comi.length;alimento++){
                            System.out.println("Seleccione tu alimento "+(alimento+1)+": ");
                            comi[alimento]=recursoUsuario.nextLine();
                            recursosUser[cantidadAlimento]=new recursos(comi[alimento],1);
                            cantidadAlimento++;


                        }

                    }else{
                        System.out.println("Los alimentos que solicitaste, superan el limite ");
                    }

                }
                case 4->{
                    System.out.println("Cuantos milimetros necesitas: ");
                    float cantidadAg=Float.parseFloat(recursoUsuario.nextLine());
                    if(aguarefugio.usar((int) cantidadAg)){
                        System.out.printf(personas[conteo-1].getUser()+"tomo"+cantidadAg+"litros");

                    }else{
                        System.out.println("no hay agua suficiente");
                    }


                }
                case 5->{
                    System.out.printf("muchas gracias");
                    menu=true;

                }
            }

        }
    }
    public  refugio(Scanner scanner){

        Random randomRefugio=new Random();
        randomLimite= randomRefugio.nextInt(4)+1;
        System.out.println(randomLimite);
        System.out.println("cuantas personas quieres en el refugio");
        limiteRefugio=scanner.nextInt();
        personas = new persona[limiteRefugio];
        recursosUser = new recursos[limiteRefugio * 3];
        if(limiteRefugio<=randomLimite){
            System.out.println("selecciona tus personas que quieres agregar");
            scanner.nextLine();
            for(int i =0; i<limiteRefugio;i++){
                personas(scanner);
                System.out.println(personas[i]);
            }
        }else {
            System.out.println("el refugio esta lleno");
        }

    }


}
