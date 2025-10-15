public class App {
    public static void main(String[] args) {
        try{
            System.out.print("Elija un sabor (manzana, fresa o chocolate): ");
            String SaborTarta = System.console().readLine().toLowerCase();
            
            System.out.print("¿Quiere nata? (si o no): ");
            String nata = System.console().readLine().toLowerCase();

            System.out.print("Quiere ponerle un nombre (si o no): ");
            String nombre = System.console().readLine().toLowerCase();
            
            double precioTarta = 0.0;
            double añadirNata = 0.0;
            double personalizarNombre = 0.0;
            


        if(SaborTarta.equals("manzana")){
            precioTarta = 18.0;
        } else if( SaborTarta.equals("fresa")){
            precioTarta = 16.0;
        } else if(SaborTarta.equals("chocolate")){
            System.out.print("¿Que tipo de chocolate quieres? (blanco o negro): ");
            String tipoChocolate = System.console().readLine().toLowerCase();
            
            if(tipoChocolate.equals("negro")){
                precioTarta = 14.0;
            } else if(tipoChocolate.equals("blanco")) {
                precioTarta = 15.0;
            }else{
            System.out.println("Sabor de chocolate no escogido.");
            return;} 
            
        
        }
            if (nata.equals("si")){
                añadirNata = 2.5;
            } else if(nata.equals("no")){
                añadirNata = 0;
            }else{
                System.out.println("No me dijiste nada");
                return;
            }
           
            if(nombre.equals("si")){
                personalizarNombre = 2.75;
            }else if(nombre.equals("no")){
                personalizarNombre = 0;
            } else{
                System.out.println("No me has dicho ni si ni no.");
                return;
            }

            double total = precioTarta + añadirNata + personalizarNombre;

            System.out.printf("%-20s %10.2f €%n", "Tarta de "+ SaborTarta +": ", precioTarta);
            System.out.printf("%-20s %10.2f €%n", "Con nata: ", añadirNata);
            System.out.printf("%-20s %10.2f €%n", "Con nombre: ", personalizarNombre);
            System.out.printf("%-20s %10.2f €%n", "Total: ", total);
            

        
        
        
        
        }catch(NumberFormatException e){
            System.out.println("Mal introducido el nummero.");
        }catch(Exception e){
            System.out.println("Mal introducido.");
        }
    }
}


