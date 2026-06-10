# Práctica 1 - AERO-USAC

## Datos Generales

**Curso:** Introducción a la Programación y Computación 1

**Práctica:** Práctica 1 - AERO-USAC

**Grupo:** 25

### Integrantes

* Luis Arcángel García Ríos--------- Carnét: 202402098
* Alexander Rene Rodas-------------- Carnét: 202306668

---

# Descripción del Programa

AERO-USAC es un sistema desarrollado en Java que permite administrar los asientos de un avión mediante una interfaz de consola.

La cabina está representada mediante una matriz de 20 filas y 6 columnas, donde cada posición representa un asiento. El sistema permite vender boletos, mostrar la cabina, buscar asientos contiguos, realizar asignaciones automáticas y generar reportes del estado del vuelo.

---

# Funcionalidades Principales

## 1. Venta Individual

Permite al usuario seleccionar un asiento específico para realizar la compra de un boleto.

## 2. Búsqueda de Asientos Contiguos

Permite localizar dos asientos consecutivos disponibles dentro de una misma fila.

## 3. Asignación Automática

Asigna automáticamente un asiento disponible según la clase seleccionada.

## 4. Mostrar Cabina

Muestra el estado actual de todos los asientos del avión.

## 5. Reporte de Vuelo

Genera estadísticas sobre la ocupación e ingresos obtenidos.

---

# Estructuras Utilizadas

## Matriz de Cabina

La cabina se representa mediante una matriz bidimensional:

```java
static String[][] cabina = new String[20][6];
```

Cada fila representa una fila del avión y cada columna representa un asiento.

Distribución:

A B C || D E F

---

## Estados de los Asientos

| Estado | Significado |
| ------ | ----------- |
| L      | Libre       |
| X      | Ocupado     |
| B      | Bloqueado   |

---

# Porciones Importantes de Código

## Declaración de la Matriz

```java
static String[][] cabina = new String[20][6];
static int ingresos = 0;
```

## Inicialización de la Cabina

```java
public static void inicializarCabina() {
    for (int fila = 0; fila < 20; fila++) {
        for (int columna = 0; columna < 6; columna++) {
            cabina[fila][columna] = "L";
        }
    }
}
```

## Mostrar Cabina

```java
public static void mostrarCabina() {
    System.out.println("A B C || D E F");
}
```

## Validación de Zona VIP

```java
public static boolean esVIP(int fila) {
    return fila >= 0 && fila <= 4;
}
```

## Venta de Asientos VIP

```java
if (fila > 0)
    cabina[fila - 1][columna] = "B";

if (fila < 19)
    cabina[fila + 1][columna] = "B";
```

## Generación del Reporte

```java
System.out.println("Libres: " + libres);
System.out.println("Ocupados: " + ocupados);
System.out.println("Bloqueados: " + bloqueados);
System.out.println("Ingresos: $" + ingresos);
```

---

# Capturas de Funcionamiento

## Menú Principal


<img width="632" height="445" alt="IMG-20260610-WA0003" src="https://github.com/user-attachments/assets/f89fff7c-20e6-4d83-8740-944a3251810e" />

## Venta de Boleto

<img width="700" height="565" alt="IMG-20260610-WA0005" src="https://github.com/user-attachments/assets/38c1aaa0-b094-4e95-a099-21fa321bb7bc" />

## Mapa de Cabina

<img width="999" height="844" alt="IMG-20260610-WA0008" src="https://github.com/user-attachments/assets/ca9ec1df-b00a-4f97-9f2b-f29fceb6c266" />


## Reporte del Vuelo

<img width="683" height="754" alt="IMG-20260610-WA0010" src="https://github.com/user-attachments/assets/d97f8541-8ef8-4139-813b-3164429e7aed" />


---

# Evidencia de Commits

## Luis
LUISFER@DESKTOP-F87GRDB MINGW64 ~/Desktop/ejemplo1/IPC1V_Practica1_G25 (luis)
$ git log --oneline
070cb64 (HEAD -> luis, origin/luis) Ultimos ajustes de mi parte de la practica
fc918f1 Avances en detalles en lo requerido
780a53b Avances del 9 de junio
f384751 Implementacion de nuevas funciones en AERO-USAC
2b20316 Menu AERO-USAC implementado
1f3034c (origin/master, master) Inicializacion del proyecto en NetBeans

## Alex
alexr@AlexPC MINGW64 ~/OneDrive/Documentos/NetBeansProjects/IPC1V_Practica1_G25/src/ipc1v_practica1_g25 (alex)
$ git log --oneline
3161cf3 (HEAD -> alex, origin/alex) Update IPC1V_Practica1_G25.java
b3eb42a IPC1V_Practica1_G25_FINAL
2c1201b :wqMerge branch 'luis' into alex
070cb64 (origin/luis, luis) Ultimos ajustes de mi parte de la practica
fc918f1 Avances en detalles en lo requerido
780a53b Avances del 9 de junio
f384751 Implementacion de nuevas funciones en AERO-USAC
2b20316 Menu AERO-USAC implementado
3001c99 Update MATRIZ.java
3aacb0b MATRIZ COMPLETA
809da78 CABINA TERMINADA
4e4126c cabina main
1680486 cabina
77f94df cabina main
afd6af3 cabina
c418a64 cabina
25f9a43 Creacion de matriz de cabina y scanner
6beb5fb primer commit
51d4865 desde 0
8e27837 Merge branch 'alex' of https://github.com/Alexander-omg/IPC1V_Practica1_G25 into alex ~
---

# Aportes de los Integrantes

## Luis

* Implementación del menú principal.
* Visualización de la cabina.
* Búsqueda de asientos contiguos.
* Asignación automática.
* Reporte del vuelo.

## Alex

* Creación del proyecto.
* Implementación de la matriz de asientos.
* Conversión de asientos.
* Venta individual.
* Manejo de zona VIP y bloqueos.

---

# Herramientas Utilizadas

* Java JDK
* Apache NetBeans
* Git
* GitHub
* Markdown
* Consola de Java
