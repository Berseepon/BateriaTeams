import java.time.*;
import java.util.*;
//La bateria de programas UwU
public class Main {

    // Denominaciones en centavos para el cambio
    public static long[] denominaciones = {100000, 50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50};
    public static String[] etiquetasDen = {"Billete de $1000", "Billete de $500", "Billete de $200", "Billete de $100", "Billete de $50", "Billete de $20", "Moneda de $10", "Moneda de $5", "Moneda de $2", "Moneda de $1", "Moneda de $0.50"};
    public static String[] nombresDeptos = {"Abarrotes", "Electronica", "Discos"};

    public static void main(String[] args) {

        // Variables
        Scanner lector = new Scanner(System.in);
        int op = 0;

        do {
            System.out.println("*****MENU PRINCIPAL*****");
            System.out.println("***1. Secuencia de Fibonacci***");
            System.out.println("***2. Arreglo aleatorio ordenado***");
            System.out.println("***3. Serie de Taylor***");
            System.out.println("***4. Edad vivida***");
            System.out.println("***5. Combinaciones de un numero***");
            System.out.println("***6. Sumatoria de numeros reales***");
            System.out.println("***7. Numeros perfectos e imperfectos***");
            System.out.println("***8. Medidas de tendencia central***");
            System.out.println("***9. Numeros unicos***");
            System.out.println("**10. Histograma de pesos***");
            System.out.println("**11. Caja de tienda departamental***");
            System.out.println("**12. Datos de alumnos***");
            System.out.println("**13. Rotacion de arreglo***");
            System.out.println("**14. Nomina de choferes***");
            System.out.println("***0. Salir");
            System.out.print("/*/*/*/*Seleccione una opcion: ");
            op = LeerEntero(lector);

            switch (op) {
                case 1:
                    Fibonacci(lector);
                    break;
                case 2:
                    ArregloOrdenado(lector);
                    break;
                case 3:
                    SerieTaylor(lector);
                    break;
                case 4:
                    EdadVivida(lector);
                    break;
                case 5:
                    Combinaciones(lector);
                    break;
                case 6:
                    SumatoriaReales(lector);
                    break;
                case 7:
                    NumerosPerfectos(lector);
                    break;
                case 8:
                    TendenciaCentral(lector);
                    break;
                case 9:
                    NumerosUnicos(lector);
                    break;
                case 10:
                    Histograma(lector);
                    break;
                case 11:
                    Caja(lector);
                    break;
                case 12:
                    DatosAlumnos(lector);
                    break;
                case 13:
                    RotarArreglo(lector);
                    break;
                case 14:
                    NominaChoferes(lector);
                    break;
                case 0:
                    System.out.println("Hasta luego :3");
                    break;
                default:
                    System.out.println("Opcion no valida");
                    break;
            }

        } while (op != 0);
    }

    // Lectura de un entero :3
    public static int LeerEntero(Scanner lector) {
        return Integer.parseInt(lector.nextLine().trim());
    }

    // Lectura de un real (:
    public static double LeerReal(Scanner lector) {
        return Double.parseDouble(lector.nextLine().trim());
    }

    // Revisa si un valor ya existe en los primeros tam elementos
    public static boolean Contiene(int[] arreglo, int tam, int valor) {
        for (int i = 0; i < tam; i++) {
            if (arreglo[i] == valor) {
                return true;
            }
        }
        return false;
    }

    // Cuenta cuantas veces aparece un num
    public static int Frecuencia(int[] arreglo, int tam, int valor) {
        int conteo = 0;
        for (int i = 0; i < tam; i++) {
            if (arreglo[i] == valor) {
                conteo++;
            }
        }
        return conteo;
    }

    // Regresa la suma de los divisores propios y compara con el numero
    public static boolean EsPerfecto(int num) {
        // Variables
        int suma = 0;

        for (int i = 1; i < num; i++) {
            if (num % i == 0) {
                suma = suma + i;
            }
        }
        return suma == num;
    }

    public static void Fibonacci(Scanner lector) {
        // Variables
        int n = 0, a = 1, b = 1, c = 0;
        boolean primero = true;

        System.out.println("***FIBONACCI***");
        System.out.print("Ingrese un numero entero positivo: ");
        n = LeerEntero(lector);

        System.out.print("La secuencia es: ");
        while (a <= n) {
            if (!primero) {
                System.out.print(", ");
            }
            System.out.print(a);
            primero = false;
            c = a + b;
            a = b;
            b = c;
        }
        System.out.println();
        System.out.println("*************************");
    }

    public static void ArregloOrdenado(Scanner lector) {
        // Variables
        int n = 0, menor = 0, indiceMenor = 0;
        int[] arreglo;
        int[] copia;

        System.out.println("***ARREGLO ORDENADO***");
        System.out.print("Ingrese n: ");
        n = LeerEntero(lector);

        arreglo = new int[n];
        Random azar = new Random();
        for (int i = 0; i < n; i++) {
            arreglo[i] = azar.nextInt(100) + 1;
        }

        // Buscar la posicion del menor antes de ordenar
        menor = arreglo[0];
        for (int i = 1; i < n; i++) {
            if (arreglo[i] < menor) {
                menor = arreglo[i];
                indiceMenor = i;
            }
        }

        copia = Arrays.copyOf(arreglo, n);
        Arrays.sort(copia);

        System.out.println("Arreglo original: " + Arrays.toString(arreglo));
        System.out.println("Arreglo ordenado: " + Arrays.toString(copia));
        System.out.println("El valor menor es " + menor + " y se encontro en el indice " + indiceMenor);
        System.out.println("*************************");
    }

    public static void SerieTaylor(Scanner lector) {
        // Variables
        double x = 0, termino = 1, suma = 0;
        int n = 0;

        System.out.println("***SERIE DE TAYLOR (e^x)***");
        System.out.print("Ingrese el valor de x: ");
        x = LeerReal(lector);
        System.out.print("Ingrese el numero de terminos: ");
        n = LeerEntero(lector);

        for (int k = 0; k <= n; k++) {
            // Cada termino sale del anterior: x^k / k!
            if (k > 0) {
                termino = termino * x / k;
            }
            suma = suma + termino;
        }

        System.out.println("Resultado de la serie: " + suma);
        System.out.println("Valor con Math.exp: " + Math.exp(x));
        System.out.println("*************************");
    }

    public static void EdadVivida(Scanner lector) {
        // Variables
        int año = 0, mes = 0, dia = 0, hora = 0, minuto = 0;
        Period periodo;
        Duration duracion;

        System.out.println("***EDAD VIVIDA***");
        System.out.print("Año de nacimiento: ");
        año = LeerEntero(lector);
        System.out.print("Mes de nacimiento: ");
        mes = LeerEntero(lector);
        System.out.print("Dia de nacimiento: ");
        dia = LeerEntero(lector);
        System.out.print("Hora de nacimiento (0-23): ");
        hora = LeerEntero(lector);
        System.out.print("Minuto de nacimiento: ");
        minuto = LeerEntero(lector);

        LocalDateTime nacimiento = LocalDateTime.of(año, mes, dia, hora, minuto);
        LocalDateTime ahora = LocalDateTime.now();

        // Anios, meses y dias completos
        periodo = Period.between(nacimiento.toLocalDate(), ahora.toLocalDate());
        if (nacimiento.plus(periodo).isAfter(ahora)) {
            periodo = Period.between(nacimiento.toLocalDate(), ahora.toLocalDate().minusDays(1));
        }

        duracion = Duration.between(nacimiento, ahora);

        System.out.println("Años: " + periodo.getYears());
        System.out.println("Meses: " + periodo.getMonths());
        System.out.println("Dias: " + periodo.getDays());
        System.out.println("Meses totales vividos: " + (periodo.getYears() * 12 + periodo.getMonths()));
        System.out.println("Semanas totales vividas: " + duracion.toDays() / 7);
        System.out.println("Dias totales vividos: " + duracion.toDays());
        System.out.println("Horas totales vividas: " + duracion.toHours());
        System.out.println("Minutos totales vividos: " + duracion.toMinutes());
        System.out.println("*************************");
    }

    public static void Combinaciones(Scanner lector) {
        // Variables
        String numero = "";
        int longitud = 0, total = 1, pos = 0;
        int[] digitos;
        int[] combinacion;

        System.out.println("***COMBINACIONES***");
        System.out.print("Ingrese un numero: ");
        numero = lector.nextLine().trim();
        longitud = numero.length();
        digitos = new int[longitud];
        combinacion = new int[longitud];

        for (int i = 0; i < longitud; i++) {
            digitos[i] = numero.charAt(i) - '0';
            total = total * (digitos[i] + 1);
        }

        // Encabezado con los digitos del numero
        for (int i = 0; i < longitud; i++) {
            System.out.print(digitos[i] + " ");
        }
        System.out.println();

        for (int c = 0; c < total; c++) {
            // Imprimir la combinacion actual
            for (int i = 0; i < longitud; i++) {
                System.out.print(combinacion[i] + " ");
            }
            System.out.println();

            // Avanzar a la siguiente combinacion
            pos = longitud - 1;
            combinacion[pos]++;
            while (pos > 0 && combinacion[pos] > digitos[pos]) {
                combinacion[pos] = 0;
                pos--;
                combinacion[pos]++;
            }
        }

        System.out.println("Total de combinaciones: " + total);
        System.out.println("*************************");
    }

    public static void SumatoriaReales(Scanner lector) {
        // Variables
        int n = 0;
        double suma = 0;

        System.out.println("***SUMATORIA***");
        System.out.print("Ingrese n: ");
        n = LeerEntero(lector);

        for (int k = 0; k <= n; k++) {
            suma = suma + (Math.pow(k + 1, 3) - Math.pow(k, 3));
        }

        System.out.println("El resultado de la sumatoria es: " + suma);
        System.out.println("*************************");
    }

    public static void NumerosPerfectos(Scanner lector) {
        // Variables
        int n = 0, numero = 0, cantPer = 0, cantImp = 0;
        int[] perfectos;
        int[] imperfectos;

        System.out.println("***NUMEROS PERFECTOS E IMPERFECTOS***");
        System.out.print("Ingrese n: ");
        n = LeerEntero(lector);

        perfectos = new int[n];
        imperfectos = new int[n];
        Random azar = new Random();

        for (int i = 0; i < n; i++) {
            numero = azar.nextInt(100) + 1;
            if (EsPerfecto(numero)) {
                if (!Contiene(perfectos, cantPer, numero)) {
                    perfectos[cantPer] = numero;
                    cantPer++;
                }
            } else {
                if (!Contiene(imperfectos, cantImp, numero)) {
                    imperfectos[cantImp] = numero;
                    cantImp++;
                }
            }
        }

        System.out.println("Perfectos: " + Arrays.toString(Arrays.copyOf(perfectos, cantPer)));
        System.out.println("Imperfectos: " + Arrays.toString(Arrays.copyOf(imperfectos, cantImp)));
        System.out.println("*************************");
    }

    public static void TendenciaCentral(Scanner lector) {
        // Variables
        int n = 0, suma = 0, maxFrec = 0, frec = 0;
        double media = 0, mediana = 0;
        int[] valores;
        int[] copia;

        System.out.println("***MEDIDAS DE TENDENCIA CENTRAL***");
        System.out.print("Cuantos valores va a ingresar: ");
        n = LeerEntero(lector);

        valores = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Valor " + (i + 1) + ": ");
            valores[i] = LeerEntero(lector);
            suma = suma + valores[i];
        }

        // Media
        media = (double) suma / n;

        // Mediana
        copia = Arrays.copyOf(valores, n);
        Arrays.sort(copia);
        if (n % 2 == 0) {
            mediana = (copia[n / 2 - 1] + copia[n / 2]) / 2.0;
        } else {
            mediana = copia[n / 2];
        }

        // Moda: frecuencia maxima
        for (int i = 0; i < n; i++) {
            frec = Frecuencia(valores, n, valores[i]);
            if (frec > maxFrec) {
                maxFrec = frec;
            }
        }

        System.out.println("Media: " + media);
        System.out.println("Mediana: " + mediana);
        if (maxFrec == 1) {
            System.out.println("Moda: no hay moda");
        } else {
            System.out.print("Moda: ");
            for (int i = 0; i < n; i++) {
                // Imprime cada valor solo una vez
                if (Frecuencia(valores, n, valores[i]) == maxFrec && Frecuencia(Arrays.copyOf(valores, i), i, valores[i]) == 0) {
                    System.out.print(valores[i] + " ");
                }
            }
            System.out.println();
        }
        System.out.println("*************************");
    }

    public static void NumerosUnicos(Scanner lector) {
        // Variables
        int n = 0, valor = 0, cant = 0;
        int[] unicos;

        System.out.println("***NUMEROS UNICOS***");
        System.out.print("Cuantos valores va a ingresar: ");
        n = LeerEntero(lector);

        unicos = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Valor " + (i + 1) + ": ");
            valor = LeerEntero(lector);
            if (!Contiene(unicos, cant, valor)) {
                unicos[cant] = valor;
                cant++;
            }
        }

        System.out.println("Numeros unicos: " + Arrays.toString(Arrays.copyOf(unicos, cant)));
        System.out.println("*************************");
    }

    public static void Histograma(Scanner lector) {
        // Variables
        int n = 0, peso = 0;
        int[] conteo = new int[91];

        System.out.println("***HISTOGRAMA DE PESOS***");
        System.out.print("Cuantos alumnos hay: ");
        n = LeerEntero(lector);

        for (int i = 0; i < n; i++) {
            System.out.print("Peso del alumno " + (i + 1) + " (10-100 kg): ");
            peso = LeerEntero(lector);
            conteo[peso - 10]++;
        }

        System.out.println("Peso\tNumero de alumnos");
        for (int i = 0; i < conteo.length; i++) {
            if (conteo[i] > 0) {
                System.out.print((i + 10) + "\t");
                for (int j = 0; j < conteo[i]; j++) {
                    System.out.print("*");
                }
                System.out.println();
            }
        }
        System.out.println("*************************");
    }
        public static double CalcularSubtotal(int[] carrito, int cant, double[] precios) {
        // Variables
        double subtotal = 0;

        for (int i = 0; i < cant; i++) {
            subtotal = subtotal + precios[carrito[i]];
        }
        return subtotal;
    }

    public static void Caja(Scanner lector) {
        // Variables
        String[] codigos = new String[100];
        String[] descripciones = new String[100];
        double[] precios = new double[100];
        int[] deptoProducto = new int[100];
        int[] carrito = new int[100];
        double[] ventasDepto = new double[nombresDeptos.length];
        int cantCatalogo = 0, cantCarrito = 0, opcion = 0, indice = -1, pos = 0, depto = 0;
        String codigo = "", descripcion = "";
        double precio = 0, subtotal = 0, pago = 0, totalDia = 0;
        long totalCent = 0, pagoCent = 0, cambio = 0, restante = 0, cuantos = 0;

        do {
            System.out.println("***CAJA***");
            System.out.println("1. Registrar producto");
            System.out.println("2. Ver subtotal");
            System.out.println("3. Cancelar producto");
            System.out.println("4. Cobrar cuenta");
            System.out.println("5. Cerrar dia y ver reporte");
            System.out.print("Seleccione una opcion: ");
            opcion = LeerEntero(lector);

            switch (opcion) {
                case 1:
                    System.out.print("Codigo del producto: ");
                    codigo = lector.nextLine().trim();
                    indice = -1;
                    for (int i = 0; i < cantCatalogo; i++) {
                        if (codigos[i].equals(codigo)) {
                            indice = i;
                        }
                    }
                    // Si el producto no existe, el cajero captura sus datos
                    if (indice == -1) {
                        System.out.print("Descripcion: ");
                        descripcion = lector.nextLine();
                        for (int i = 0; i < nombresDeptos.length; i++) {
                            System.out.println((i + 1) + ". " + nombresDeptos[i]);
                        }
                        System.out.print("Numero de departamento: ");
                        depto = LeerEntero(lector) - 1;
                        System.out.print("Precio: ");
                        precio = LeerReal(lector);

                        codigos[cantCatalogo] = codigo;
                        descripciones[cantCatalogo] = descripcion;
                        precios[cantCatalogo] = precio;
                        deptoProducto[cantCatalogo] = depto;
                        indice = cantCatalogo;
                        cantCatalogo++;
                    }
                    carrito[cantCarrito] = indice;
                    cantCarrito++;
                    System.out.println(descripciones[indice] + " | " + nombresDeptos[deptoProducto[indice]] + " | $" + precios[indice]);
                    break;
                case 2:
                    subtotal = CalcularSubtotal(carrito, cantCarrito, precios);
                    System.out.println("Subtotal: $" + subtotal);
                    break;
                case 3:
                    if (cantCarrito == 0) {
                        System.out.println("No hay productos en la cuenta");
                    } else {
                        for (int i = 0; i < cantCarrito; i++) {
                            System.out.println((i + 1) + ". " + descripciones[carrito[i]]);
                        }
                        System.out.print("Numero del producto a cancelar: ");
                        pos = LeerEntero(lector) - 1;
                        if (pos >= 0 && pos < cantCarrito) {
                            for (int i = pos; i < cantCarrito - 1; i++) {
                                carrito[i] = carrito[i + 1];
                            }
                            cantCarrito--;
                            System.out.println("Producto cancelado");
                        } else {
                            System.out.println("Numero no valido");
                        }
                    }
                    break;
                case 4:
                    subtotal = CalcularSubtotal(carrito, cantCarrito, precios);
                    totalCent = Math.round(subtotal * 100);
                    System.out.println("Total a pagar: $" + subtotal);
                    System.out.print("Con cuanto paga el cliente: ");
                    pago = LeerReal(lector);
                    pagoCent = Math.round(pago * 100);

                    if (pagoCent < totalCent) {
                        System.out.println("Pago insuficiente");
                    } else {
                        // Guardar ventas por departamento
                        for (int i = 0; i < cantCarrito; i++) {
                            ventasDepto[deptoProducto[carrito[i]]] = ventasDepto[deptoProducto[carrito[i]]] + precios[carrito[i]];
                        }
                        totalDia = totalDia + subtotal;

                        // Desglose del cambio con el minimo de billetes y monedas
                        cambio = pagoCent - totalCent;
                        restante = cambio;
                        System.out.println("Cambio: $" + cambio / 100.0);
                        for (int i = 0; i < denominaciones.length; i++) {
                            cuantos = restante / denominaciones[i];
                            if (cuantos > 0) {
                                System.out.println(etiquetasDen[i] + " x " + cuantos);
                            }
                            restante = restante % denominaciones[i];
                        }
                        cantCarrito = 0;
                    }
                    break;
                case 5:
                    System.out.println("***REPORTE DE VENTAS POR DEPARTAMENTO***");
                    for (int i = 0; i < nombresDeptos.length; i++) {
                        System.out.println(nombresDeptos[i] + ": $" + ventasDepto[i]);
                    }
                    System.out.println("Total del dia: $" + totalDia);
                    System.out.println("*************************");
                    break;
                default:
                    System.out.println("Opcion no valida");
                    break;
            }

        } while (opcion != 5);
    }

    public static void DatosAlumnos(Scanner lector) {
        // Variables
        String[] nombres = new String[10];
        int[] edades = new int[10];
        int mayor = 0, menor = 0, suma = 0;
        double promedio = 0;

        System.out.println("***DATOS DE ALUMNOS***");
        for (int i = 0; i < 10; i++) {
            System.out.print("Nombre del alumno " + (i + 1) + ": ");
            nombres[i] = lector.nextLine();
            System.out.print("Edad: ");
            edades[i] = LeerEntero(lector);
            suma = suma + edades[i];
        }

        for (int i = 1; i < 10; i++) {
            if (edades[i] > edades[mayor]) {
                mayor = i;
            }
            if (edades[i] < edades[menor]) {
                menor = i;
            }
        }

        promedio = (double) suma / 10;

        System.out.println("Alumno de mayor edad: " + nombres[mayor] + " (" + edades[mayor] + ")");
        System.out.println("Alumno de menor edad: " + nombres[menor] + " (" + edades[menor] + ")");
        System.out.println("Promedio de edad: " + promedio);
        System.out.println("*************************");
    }

    public static void RotarArreglo(Scanner lector) {
        // Variables
        int n = 0;
        int[] arreglo;
        int[] rotado;

        System.out.println("***ROTACION DE ARREGLO***");
        System.out.print("Ingrese n: ");
        n = LeerEntero(lector);

        arreglo = new int[n];
        rotado = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Elemento " + (i + 1) + ": ");
            arreglo[i] = LeerEntero(lector);
        }

        // Cada elemento pasa a la siguiente posicion y el ultimo vuelve al inicio
        for (int i = 0; i < n; i++) {
            rotado[(i + 1) % n] = arreglo[i];
        }

        System.out.println("Arreglo original: " + Arrays.toString(arreglo));
        System.out.println("Arreglo rotado: " + Arrays.toString(rotado));
        System.out.println("*************************");
    }

    public static void NominaChoferes(Scanner lector) {
        // Variables
        int choferes = 5, dias = 6, mayorLunes = 0;
        String[] nombres = new String[choferes];
        int[][] horas = new int[choferes][dias];
        double[] tarifa = new double[choferes];
        int[] totalHoras = new int[choferes];
        double[] sueldo = new double[choferes];
        double pagoTotal = 0;

        System.out.println("***NOMINA DE CHOFERES***");
        for (int i = 0; i < choferes; i++) {
            System.out.print("Nombre del chofer " + (i + 1) + ": ");
            nombres[i] = lector.nextLine();
            for (int d = 0; d < dias; d++) {
                System.out.print("Horas del dia " + (d + 1) + ": ");
                horas[i][d] = LeerEntero(lector);
            }
            System.out.print("Sueldo por hora: ");
            tarifa[i] = LeerReal(lector);
        }

        // a) Total de horas por semana, b) sueldo semanal y c) total de la empresa
        for (int i = 0; i < choferes; i++) {
            for (int d = 0; d < dias; d++) {
                totalHoras[i] = totalHoras[i] + horas[i][d];
            }
            sueldo[i] = totalHoras[i] * tarifa[i];
            pagoTotal = pagoTotal + sueldo[i];
        }

        // d) Chofer con mas horas el lunes
        for (int i = 1; i < choferes; i++) {
            if (horas[i][0] > horas[mayorLunes][0]) {
                mayorLunes = i;
            }
        }

        // e) Reporte
        System.out.println("***REPORTE***");
        for (int i = 0; i < choferes; i++) {
            System.out.println(nombres[i] + " | Horas semana: " + totalHoras[i] + " | Sueldo semanal: $" + sueldo[i]);
        }
        System.out.println("Total que pagara la empresa: $" + pagoTotal);
        System.out.println("Chofer que mas horas labora el lunes: " + nombres[mayorLunes] + " (" + horas[mayorLunes][0] + " horas)");
        System.out.println("*************************");
    }
}