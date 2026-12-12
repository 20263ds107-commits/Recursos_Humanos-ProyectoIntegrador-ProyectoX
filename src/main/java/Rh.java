/*
    Fecha de culminacion del proyecto: 11/12/2026
    Desrrolladores:
    Ruben Morales Villa
    Aaron Lopez Briones
    Fernando Gael Bernal Baron
    Jorge Arturo Solorzano Molina
    Luis Fernando Guizar Cortez
*/
import java.util.Scanner;


public class Rh {

    public static Scanner entrada = new Scanner(System.in);
    public static int counter=0;
    public static int[] id=new int[99999];
    public static String[] names=new String[id.length];
    public static String[] position=new String[id.length];
    public static String[] departament=new String[id.length];
    public static double[] salary=new double[id.length];
    public static double[] hours=new double[id.length];
    public static boolean[] status=new boolean[id.length];
    public static int[] doubleHours=new int[id.length];
    public static int[] tripleHours=new int[id.length];
    public static int[][] dayHours=new int[id.length][7];
    public static final String[] weekDays={"Lunes","Martes","Miercoles","Jueves","Viernes","Sabado","Domingo"};
    public static final int normalHoursPerDay=8;
    public static final int maxDoubleHours=9;
    public static final int daysForBonus=6;
    public static final double bonusPercent=0.05;
    public static final double retentionPercent=0.10;



    public static void main(String[] args) {
        String[] userAutorized = {"admin", "admin2"};
        String globalKey = "admin";



        //Personal Data


        if (login(userAutorized, globalKey)) {
            int optionMenu;
            do {
                menu();
                optionMenu = requestInt("Ingrese una opcion: ");
                switch (optionMenu) {

                    case 1:
                        Register();

                        break;

                    case 2:
                        ViewList();
                        break;

                    case 3:
                        int searchId=requestInt("Ingrese el Id del empleado que quiere buscar:");
                        int searchIndex=SearchEmpleoyed(searchId);
                        if (searchIndex!=-1){
                            ShowEmpleoyed(searchIndex);
                            ShowReceipt(searchIndex);
                        } else {
                            System.out.println("Empleado no encontrado");
                        }
                        break;

                    case 4:
                        int unregisterId=requestInt("Ingrese el Id del empleado que quiere dar de baja:");
                        Unregister(unregisterId);
                        break;

                    case 5:
                        int hoursId=requestInt("Ingrese el Id del empleado:");
                        RegisterHours(hoursId);
                        break;

                    case 6:
                        CalculatePayroll();
                        break;

                    case 0:
                        boolean exitConfirm= requestString("¿Esta seguro que quiere salir? si/no").equalsIgnoreCase("si");
                        if (!exitConfirm){
                            optionMenu=1;
                        }else {
                            System.out.println("Saliendo del sistema...");
                            ShowReport();
                        }


                        break;

                    default:
                        System.out.println("Opcion no valida");
                        break;

                }
            } while (optionMenu != 0);

        }
        entrada.close();

    }

    public static String requestString(String text) {
        System.out.print(text + " ");
        return entrada.nextLine();
    }

    public static double requestDouble(String text) {
        double value;
        try {
            System.out.print(text + " ");
            value = entrada.nextDouble();
            entrada.nextLine();
        } catch (Exception e) {
            System.out.println("Ingrese un valor numerico");
            throw new RuntimeException(e);
        }

        return value;
    }

    public static int requestInt(String text) {
        int value;
        try {
            System.out.print(text + " ");
            value = entrada.nextInt();
            entrada.nextLine();
        } catch (Exception e) {
            System.out.println("Ingrese un valor numerico");
            throw new RuntimeException(e);
        }

        return value;
    }

    public static boolean login(String[] user, String pass) {
        int intentos = 3;
        boolean userValidation = false;
        boolean passValidation= false;
        do {
            String userRequestName=requestString("Ingrese el usuario:");
            for (int i = 0; i < user.length; i++) {
                userValidation = userRequestName.equalsIgnoreCase(user[i]);
                if (userValidation){
                    i=user.length;
                }
            }
            passValidation=requestString("Ingrese la clave de acceso:").equals(pass);
            if ((userValidation) && (passValidation)) {
                System.out.println("Acceso concedido");
                intentos = 0;
                return true;
            } else {
                intentos -= 1;
                System.out.println((intentos) + " intentos restantes");
                if (intentos == 0) {
                    System.out.println("Acceso denegado");
                }
            }

        } while (intentos > 0);

        return false;
    }

    public static void menu() {
        System.out.println("**************************************RECURSOS HUMANOS**************************************");
        System.out.println("1.-Registrar empleado");
        System.out.println("2.-Ver lista");
        System.out.println("3.-Buscar empleado");
        System.out.println("4.-Dar de baja");
        System.out.println("5.-Registrar horas");
        System.out.println("6.-Calcular nomina");
        System.out.println("0.-Salir");
    }

    //FUNCIONES DE Registros

    public static void Register(){
        int EmpleoyedId= requestInt("Id: ");
        boolean IdIsValid=true;
        if (counter>=id.length){
            System.out.println("Lista llena");
            IdIsValid=false;
        }else if (EmpleoyedId<1 || EmpleoyedId>9999 ){
            System.out.println("ID no valido");
            IdIsValid=false;
        }
        for (int i = 0; i < counter && IdIsValid; i++) {
            if (id[i] == EmpleoyedId) {

                System.out.println("ID ya existente");
                ShowEmpleoyed(i);
                if(requestString("¿Desea escribir los datos? (Si/No):").equalsIgnoreCase("si")){
                    i = counter;
                }else {
                    System.out.println("Sobre escritura cancelada");
                    IdIsValid = false;
                }

            }
        }
        if(IdIsValid) {
            String EmpleoyedName = requestString("Nombre: ");
            String EmpleoyedPosition = requestString("Posicion: ");
            String EmpleoyedDepartament = requestString("Departamento: ");

            if ((EmpleoyedName.equals("")) || (EmpleoyedPosition.equals("") || EmpleoyedDepartament.equals(""))) {
                System.out.println("No pueden existir campos vacios");
                IdIsValid = false;
            }else {

                double EmpleoyedSalary = requestDouble("Salario/hora: ");



                if (IdIsValid) {
                    id[counter] = EmpleoyedId;
                    names[counter] = EmpleoyedName;
                    position[counter] = EmpleoyedPosition;
                    departament[counter] = EmpleoyedDepartament;
                    salary[counter] = EmpleoyedSalary;
                    hours[counter] = 0;
                    status[counter]=true;
                    System.out.println("Registro exitoso");
                    counter++;
                }
            }
        }
    }

    public static void ViewList(){
        System.out.println("********************LISTA DE EMPLEADOS**********************");
        if (counter==0){
            System.out.println("No hay empleados registrados");
        }
        for (int i = 0; i < counter ; i++) {
            if (status[i]) {
                ShowEmpleoyedShort(i);
            }
        }
    }

    //FUNCIONES DE Busqueda

    //Regresa la posicion del empleado en los arreglos, o -1 si no existe
    public static int SearchEmpleoyed(int EmpleoyedId){
        int index=-1;
        for (int i = 0; i < counter; i++) {
            if (id[i]==EmpleoyedId){
                index=i;
                i=counter;
            }
        }
        return index;
    }

    public static void ShowEmpleoyedShort(int index){
        System.out.println("Id: "+id[index]);
        System.out.println("Nombre: "+names[index]);

        System.out.println();
    }

    public static void ShowEmpleoyed(int index){
        System.out.println("Id: "+id[index]);
        System.out.println("Nombre: "+names[index]);
        System.out.println("Posicion: "+position[index]);
        System.out.println("Departamento: "+departament[index]);
        System.out.println("Salario/hora: "+salary[index]);
        System.out.println("Horas registradas: "+hours[index]);
        System.out.println("Estado: "+status[index]);
        System.out.println();
    }

    //FUNCIONES DE Baja

    public static void Unregister(int EmpleoyedId){
        int index=SearchEmpleoyed(EmpleoyedId);
        if (index==-1){
            System.out.println("Empleado no encontrado");
        } else {

            status[index]=false;
            System.out.println("Empleado dado de baja");
        }
    }

    //FUNCIONES DE Horas

    public static void RegisterHours(int EmpleoyedId){
        int EmpleoyedHours;
        int index=SearchEmpleoyed(EmpleoyedId);
        boolean invalidHours=true;
        int extraHours=0;
        if (index==-1){
            System.out.println("Empleado no encontrado");
        } else {

            hours[index]=0;
            doubleHours[index]=0;
            tripleHours[index]=0;
            for (int i = 0; i < 7; i++) {
                invalidHours=true;
                while (invalidHours) {
                    EmpleoyedHours = requestInt("Ingrese horas trabajadas el " + weekDays[i] + ":");

                    if (EmpleoyedHours < 0 || EmpleoyedHours > 12) {
                        System.out.println("Horas no validas");
                        invalidHours = true;
                    } else {
                        dayHours[index][i] = EmpleoyedHours;
                        hours[index] += EmpleoyedHours;
                        if (EmpleoyedHours > normalHoursPerDay) {
                            extraHours += EmpleoyedHours - normalHoursPerDay;
                        }
                        invalidHours = false;
                    }
                }
            }
            //Las primeras 9 horas extra de la semana se pagan al doble y el resto al triple
            doubleHours[index]=Math.min(extraHours,maxDoubleHours);
            tripleHours[index]=extraHours-doubleHours[index];
            System.out.println("Horas registradas correctamente");
        }
    }

    public static int DaysWorked(int index){
        int days=0;
        for (int i = 0; i < 7; i++) {
            if (dayHours[index][i]>0){
                days++;
            }
        }
        return days;
    }

    public static double NormalHours(int index){
        return hours[index]-doubleHours[index]-tripleHours[index];
    }

    //FUNCIONES DE Nomina

    //Bono del 5%
    public static double CalculateBonus(int index){
        double bonus=0;
        if (DaysWorked(index)>=daysForBonus){
            bonus=salary[index]*NormalHours(index)*bonusPercent;
        }
        return bonus;
    }

    //Pago bruto
    public static double CalculatePay(int index){
        double normalPay=salary[index]*NormalHours(index);
        double doublePay=salary[index]*2*doubleHours[index];
        double triplePay=salary[index]*3*tripleHours[index];
        return normalPay+doublePay+triplePay+CalculateBonus(index);
    }

    public static double CalculateRetention(double pay){
        return pay*retentionPercent;
    }

    public static void ShowReceipt(int index){
        double pay=CalculatePay(index);
        double retention=CalculateRetention(pay);
        System.out.println("Id: "+id[index]+" | Nombre: "+names[index]+" | Salario/hora: "+salary[index]);
        for (int i = 0; i < 7; i++) {
            System.out.println("  "+weekDays[i]+": "+dayHours[index][i]+" horas");
        }
        System.out.println("  Horas totales: "+hours[index]);
        System.out.println("  Horas normales: "+NormalHours(index));
        System.out.println("  Horas extras (doble): "+doubleHours[index]);
        System.out.println("  Horas extras (triple): "+tripleHours[index]);
        System.out.println("  Bono 5% ("+DaysWorked(index)+" dias): "+CalculateBonus(index));
        System.out.println("  Pago bruto: "+pay);
        System.out.println("  Retencion 10%: "+retention);
        System.out.println("  Pago neto: "+(pay-retention));
        System.out.println();
    }

    public static void CalculatePayroll(){
        double totalPayroll=0;
        System.out.println("********************NOMINA**********************");
        if (counter==0){
            System.out.println("No hay empleados registrados");
        }
        for (int i = 0; i < counter; i++) {
            if (status[i]) {
                double pay=CalculatePay(i);
                double netPay=pay-CalculateRetention(pay);
                totalPayroll+=netPay;
                System.out.println("Id: "+id[i]+" | "+names[i]+" | Horas: "+hours[i]+" | Neto: "+netPay);
            }
        }
        System.out.println("Total de la nomina: "+totalPayroll);
        System.out.println();
    }



    //Reporte de cierre de sesion
    public static void ShowReport(){
        int activeEmpleoyeds=0;
        int inactiveEmpleoyeds=0;
        double totalHours=0;
        double totalPay=0;
        double totalRetention=0;
        System.out.println("********************REPORTE DE LA SESION**********************");
        for (int i = 0; i < counter; i++) {
            if (status[i]) {
                activeEmpleoyeds++;
                totalHours+=hours[i];
                totalPay+=CalculatePay(i);
            } else {
                inactiveEmpleoyeds++;
            }
        }
        totalRetention=CalculateRetention(totalPay);
        System.out.println("Empleados activos: "+activeEmpleoyeds+" | Dados de baja: "+inactiveEmpleoyeds);
        System.out.println("Horas: "+totalHours+" | Bruto: "+totalPay+" | Retencion: "+totalRetention+" | Neto: "+(totalPay-totalRetention));
        System.out.println();
    }





}
