import java.util.Scanner;

public class Calificaciones {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int estudiante=5;
        int nota=4;
        double[][] matriz = new double[estudiante][nota];
        System.out.println("======Ingreso de notas======");

        System.out.println("Lista de estudiantes:"
        +"\n1.Roman Arango."
        +"\n2.Miguel Ortiz."
        +"\n3.Juan Rodriguez"
        +"\n4.Andres Camilo"
        +"\n5.Sara Camila");

        System.out.println("Ingrese los valores de las notas del estudiante");
        for (int i = 0; i < estudiante; i++) {
            for (int j = 0; j < nota; j++) {
                System.out.print("Ingrese la nota: [" + (j+1) + "] para el estudiante: [" + (i+1) + "]: ");
                matriz[i][j] = sc.nextDouble();
            }
        }

        System.out.println("======Promedio estudiantes======");
        String ap1="";
        String ap2="";
        String ap3="";
        String ap4="";
        String ap5="";
       
        
        for(int i=0;i<estudiante;i++){
            double suma = 0;
            for(int j=0;j<nota;j++){
                suma+= matriz[i][j];

            }
            double promedioestudiante=suma/nota;
            promedioestudiante=(promedioestudiante*100)/100;
            System.out.println("El promedio del estudiante "+(i+1)+" es: "+promedioestudiante );
            if(i==0){
                if(promedioestudiante<3){
                ap1="reprobo";
            }else if(promedioestudiante>3){
                ap1="aprobo";
            }}
            if(i==1){
                if(promedioestudiante<3){
                ap2="reprobo";
            }else if(promedioestudiante>3){
                ap2="aprobo";
            }}
            if(i==2){
                if(promedioestudiante<3){
                ap3="reprobo";
            }else if(promedioestudiante>3){
                ap3="aprobo";
            }}
            if(i==3){
                if(promedioestudiante<3){
                ap4="reprobo";
            }else if(promedioestudiante>3){
                ap4="aprobo";
            }}
            if(i==4){
                if(promedioestudiante<3){
                ap5="reprobo";
            }else if(promedioestudiante>3){
                ap5="aprobo";
            }}
        }

            
            
           
    
     

        System.out.println("======Promedio por evaluacion======");

        for(int j=0;j<nota;j++){
            double suma=0;
            for(int i=0;i<estudiante;i++){
                suma += matriz[i][j];

            }
            double promedio = suma/estudiante;
            promedio =(promedio*100)/100;
            System.out.println("El promedio de la evaluacion "+(j+1)+" es:"+promedio);

        }

        System.out.println("======Mejor Promedio======");
        double mejorPromedio= 0;
        int estudiantemejor= 0;
        double promedio =0;

        for(int i=0;i<estudiante;i++){
            for(int j=0;j<nota;j++){
                mejorPromedio+=matriz[i][j];

            }
            promedio = mejorPromedio / nota;
            if(promedio>mejorPromedio){
                estudiantemejor = i;
            }
            promedio = (promedio*100)/100;
                     

        } 
        System.out.println("El mejor promedio de estudiante es: "+(estudiantemejor+1)+" con un promedio de: "+(promedio/nota));
        
        
        System.out.println("======Resultados finales======");    
        
        System.out.println("| Estudiante | Eval1 | Eval2 | Eval3 | Eval4 | Estado |"
        +"\n| Roman Arango |"+matriz[0][0]+" |"+matriz[0][1]+"|"+matriz[0][2]+"|"+matriz[0][3]+" |"+ap1+"  |"
        +"\n| Miguel Ortiz |"+matriz[1][0]+" |"+matriz[1][1]+"|"+matriz[1][2]+"|"+matriz[1][3]+" |"+ap2+"  |"
        +"\n| Juan Rodriguez |"+matriz[2][0]+" |"+matriz[2][1]+"|"+matriz[2][2]+"|"+matriz[2][3]+" |"+ap3+"  |"
        +"\n| Andres Camilo |"+matriz[3][0]+" |"+matriz[3][1]+"|"+matriz[3][2]+"|"+matriz[3][3]+" |"+ap4+" |"
        +"\n| Sara Camila |"+matriz[4][0]+" |"+matriz[4][1]+"|"+matriz[4][2]+"|"+matriz[4][3]+" | "+ap5+"|");
        
    }

        

    }

