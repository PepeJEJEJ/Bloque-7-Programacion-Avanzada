SI AQUI, HUBIERA UN ENLACE A UN GITHUB, EN ESE CASO, DALE AL ENLACE PA VER PORQUE EN TAL GITHUB A PARTE, PUEDO TENER HECHO TAREAS
---

# 📘 Tema 13 — Excepciones y Manejo Básico de Ficheros, Directorios y Archivos

Este documento resume de forma clara y organizada los contenidos del **Tema 13** del módulo de Programación, centrado en el manejo de **excepciones**, **ficheros**, **directorios** y **archivos** en Java.

---

## 🎯 Objetivos del Tema

- Conocer y gestionar excepciones.  
- Propagar excepciones.  
- Crear nuevas excepciones.  
- Leer información de ficheros de texto.  
- Almacenar información en ficheros de texto.  
- Crear y eliminar archivos y directorios.

---

# 1. 🧨 Excepciones

Las excepciones son **errores en tiempo de ejecución** que pueden provocar que un programa termine de forma abrupta.

> “Cuando se comete un error en tiempo de ejecución, el programa termina de forma abrupta…”

Ejemplos comunes:

- `ArithmeticException`
- `InputMismatchException`
- `IndexOutOfBoundsException`
- `FileNotFoundException`
- `IOException`

Todas las excepciones heredan de la clase `Exception`.

---

# 2. 🛡️ Control de Excepciones (try–catch)

El control de excepciones se realiza mediante:

```java
try {
    // Código susceptible de error
} catch (TipoDeExcepcion e) {
    // Manejo del error
}
```

Puntos clave:

- Un `try` puede tener **uno o varios catch**.  
- Se puede usar **multicatch**:  
  ```java
  catch (NullPointerException | ArithmeticException e)
  ```
- El bloque `finally` se ejecuta siempre.  
- Si ocurre una excepción, el código restante del `try` **no se ejecuta**.

---
# Ejemplos de Try-Catch

# 🧨 **1. Ejemplo básico de try–catch**
```java
try {
    int resultado = 10 / 0;   // Provoca ArithmeticException
    System.out.println(resultado);
} catch (ArithmeticException e) {
    System.out.println("Error: no se puede dividir entre cero.");
}
```

---

# 📥 **2. Capturar InputMismatchException**
```java
import java.util.Scanner;

Scanner sc = new Scanner(System.in);

try {
    System.out.print("Introduce un número: ");
    int n = sc.nextInt();   // Si escribes texto → excepción
    System.out.println("Has introducido: " + n);
} catch (InputMismatchException e) {
    System.out.println("Error: debes introducir un número entero.");
}
```

---

# 📦 **3. Capturar varias excepciones (multicatch)**
```java
try {
    int[] nums = {1, 2, 3};
    System.out.println(nums[5]);  // IndexOutOfBoundsException
} catch (NullPointerException | IndexOutOfBoundsException e) {
    System.out.println("Error: acceso inválido al array.");
}
```

---

# 📁 **4. Manejo de ficheros (FileNotFoundException)**
```java
import java.io.File;
import java.io.FileReader;

try {
    File f = new File("datos.txt");
    FileReader fr = new FileReader(f);   // Si no existe → FileNotFoundException
    System.out.println("Fichero abierto correctamente.");
} catch (FileNotFoundException e) {
    System.out.println("Error: el fichero no existe.");
}
```

---

# 🔁 **5. try–catch–finally**
```java
try {
    int x = Integer.parseInt("abc");  // NumberFormatException
} catch (NumberFormatException e) {
    System.out.println("Error: formato numérico incorrecto.");
} finally {
    System.out.println("Este bloque se ejecuta siempre.");
}
```

---

# 🚀 **6. Ejemplo completo con varios catch**
```java
try {
    String texto = null;
    System.out.println(texto.length());  // NullPointerException
} catch (NullPointerException e) {
    System.out.println("Error: la variable apunta a null.");
} catch (Exception e) {
    System.out.println("Error general: " + e.getMessage());
}
```
---
# 3. 🚀 Lanzar Excepciones (throw)

Podemos lanzar excepciones manualmente:

```java
if (edad < 18) {
    throw new Exception("La persona ha de ser mayor de edad");
}
```

> “La instrucción throw solo puede lanzar una excepción a la vez.”

---

# 4. 🔁 Propagación de Excepciones (throws)

Un método puede **propagar** excepciones para que otro método las maneje:

```java
public static void metodoA() throws Exception {
    metodoB();
}
```

Puntos clave:

- Se usa la palabra clave `throws`.  
- Un método puede propagar **varias excepciones** separadas por comas.  
- Si un método propaga una excepción, quien lo llame debe manejarla con `try–catch`.

---

# 5. 🧩 Excepciones Propias

Se crean extendiendo `Exception`:

```java
class MiExcepcion extends Exception {
    public MiExcepcion(String mensaje) {
        super(mensaje);
    }
}
```

Características:

- Deben terminar en `Exception` por convención.  
- Se pueden lanzar con `throw`.  
- Se pueden propagar con `throws`.  
- Son clases completas y funcionales.

---

# 6. 📝 Documentación de Excepciones

Se documentan con `@throws`:

```java
/**
 * @throws ArithmeticException si el denominador es cero
 */
```

Pautas:

- Usar Javadoc.  
- Explicar cuándo ocurre la excepción.  
- Documentar excepciones verificadas y no verificadas.  
- Incluir ejemplos cuando sea necesario.

---

# 7. 📂 Clases de Acceso a Ficheros

Java proporciona clases en `java.io`:

| Operación | Clase |
|----------|--------|
| Abrir fichero | `File` |
| Leer caracteres | `FileReader` |
| Leer líneas | `BufferedReader` |
| Escribir caracteres | `FileWriter` |
| Escribir líneas | `PrintWriter` |
| Leer binarios | `FileInputStream`, `BufferedInputStream` |
| Escribir binarios | `FileOutputStream`, `BufferedOutputStream` |
| Acceso aleatorio | `RandomAccessFile` |

---

# 8. 📖 Lectura de Ficheros de Texto

Pasos:

1. Crear un objeto `File`.  
2. Crear un `FileReader`.  
3. Crear un `BufferedReader`.  
4. Leer con `readLine()`.  
5. Cerrar los flujos.

Ejemplo:

```java
while ((linea = br.readLine()) != null) {
    System.out.println(linea);
}
```

---

# 9. ✍️ Escritura de Ficheros de Texto

Pasos:

1. Crear `FileWriter`.  
2. Crear `PrintWriter`.  
3. Escribir con `println`.  
4. Cerrar los flujos.

Para añadir sin sobrescribir:

```java
new FileWriter("archivo.txt", true);
```

---

# 10. 📁 Directorios

### Crear directorio
```java
directorio.mkdir();
```

### Listar archivos
```java
File[] archivos = directorio.listFiles();
```

### Eliminar directorio
```java
directorio.delete();
```

---

# 11. 📄 Creación y Eliminación de Archivos

### Crear archivo
```java
archivo.createNewFile();
```

### Eliminar archivo
```java
archivo.delete();
```

### Con `Files` (NIO)
```java
Files.createFile(path);
Files.deleteIfExists(path);
```
---
Excepciones en Java**

## 🔹 ¿Qué es una excepción?
Una **excepción** es un error que ocurre **en tiempo de ejecución**, cuando el programa ya está funcionando.  
Permiten **evitar que el programa se cierre** y manejar el error de forma controlada.  
Ejemplos: división por cero, acceder fuera de un array, formato numérico incorrecto, archivo inexistente.  
  [github.com](https://github.com/MedacJaen/2t-bloque-7-programacion-avanzada-PepeJEJEJ)

### Diferencia clave:
- **Error** → Fallo grave del sistema. No se captura.
- **Exception** → Se puede capturar y manejar.

---

## 🔹 ¿Por qué son importantes?
Porque:
- No siempre podemos prever todos los errores.
- Separan la lógica del programa del manejo de errores.
- Evitan que el programa termine abruptamente.  
  [github.com](https://github.com/MedacJaen/2t-bloque-7-programacion-avanzada-PepeJEJEJ)

---

## 🔹 Manejo básico: `try – catch – finally`
Estructura fundamental:

- **try** → Código que puede fallar.  
- **catch** → Qué hacer si ocurre la excepción.  
- **finally** → Se ejecuta siempre (opcional).  
  [github.com](https://github.com/MedacJaen/2t-bloque-7-programacion-avanzada-PepeJEJEJ)

También podemos lanzar excepciones manualmente con **throw**.

---

## 🔹 Dónde gestionar la excepción
Dos opciones:

### ✔ Manejarla en el mismo sitio  
Con `try–catch`.

### ✔ Propagarla a otro método  
Con `throws` en la firma del método.  
  [github.com](https://github.com/MedacJaen/2t-bloque-7-programacion-avanzada-PepeJEJEJ)

---

## 🔹 Tipos de excepciones importantes
- **NumberFormatException**
- **ArithmeticException**
- **NullPointerException**
- **ArrayIndexOutOfBoundsException**
- **IllegalArgumentException**
- **IOException**
- **FileNotFoundException**
- **SocketException**  
  [github.com](https://github.com/MedacJaen/2t-bloque-7-programacion-avanzada-PepeJEJEJ)

---

## 🔹 Excepciones personalizadas
Se crean extendiendo `Exception` para definir errores propios del programa.  
  [github.com](https://github.com/MedacJaen/2t-bloque-7-programacion-avanzada-PepeJEJEJ)

---

# 🛠️ **Tema 15 — Depuración de Programas**

## 🔹 ¿Qué es depurar?
Es ejecutar un programa **paso a paso** para encontrar errores lógicos o de flujo.  
No son errores de compilación, sino errores de comportamiento.  
  [github.com](https://github.com/MedacJaen/2t-bloque-7-programacion-avanzada-PepeJEJEJ)

---

## 🔹 Herramientas de depuración
- Depurador del IDE (NetBeans, Eclipse, IntelliJ)
- Mensajes en consola (`System.out.println`)  
  [github.com](https://github.com/MedacJaen/2t-bloque-7-programacion-avanzada-PepeJEJEJ)

---

## 🔹 Técnicas de depuración
### ✔ Seguimiento de variables  
Permite ver cómo cambian los valores durante la ejecución.

### ✔ Análisis del flujo  
Comprueba qué partes del código se ejecutan realmente.

### ✔ Breakpoints  
Puntos donde el programa se detiene para inspeccionar el estado.  
  [github.com](https://github.com/MedacJaen/2t-bloque-7-programacion-avanzada-PepeJEJEJ)

---

# 🧱 **Tema 16 — Estructuras de Datos / Colecciones**

## 🔹 ¿Qué es una estructura de datos?
Una forma de organizar datos para acceder, buscar, insertar o eliminar de forma eficiente.  
  [github.com](https://github.com/MedacJaen/2t-bloque-7-programacion-avanzada-PepeJEJEJ)

---

## 🔹 Clasificación de colecciones en Java
| Tipo | Ejemplos | Para qué sirve |
|------|----------|----------------|
| **List** | ArrayList, LinkedList | Datos ordenados, acceso por índice |
| **Set** | HashSet, TreeSet | Datos sin duplicados |
| **Queue** | LinkedList, PriorityQueue | Orden FIFO |
| **Map** | HashMap, TreeMap | Clave → Valor |
  [github.com](https://github.com/MedacJaen/2t-bloque-7-programacion-avanzada-PepeJEJEJ)

---

## 🔹 Tipos genéricos y clases envolventes
Las colecciones **no aceptan tipos primitivos**, solo objetos.  
Por eso existen las **wrapper classes**:  
- int → Integer  
- double → Double  
- boolean → Boolean  
- char → Character  
…  
  [github.com](https://github.com/MedacJaen/2t-bloque-7-programacion-avanzada-PepeJEJEJ)

---

# 📌 **ArrayList**
Lista dinámica que permite:
- `add()`
- `get()`
- `remove()`
- `contains()`
- `size()`  
  [github.com](https://github.com/MedacJaen/2t-bloque-7-programacion-avanzada-PepeJEJEJ)

Características:
- Mantiene orden
- Permite duplicados
- Acceso por índice

---

# 📌 **HashMap**
Estructura clave–valor con métodos:
- `put()`
- `get()`
- `remove()`
- `containsKey()`
- `entrySet()`  
  [github.com](https://github.com/MedacJaen/2t-bloque-7-programacion-avanzada-PepeJEJEJ)

Características:
- Claves únicas
- Muy rápido para búsquedas
- No tiene índice

---

# 📌 **Iterator**
Sirve para recorrer colecciones que **no tienen índice**, como HashMap.  
Se usa así:

```
Iterator<Map.Entry<String, Integer>> it = mapa.entrySet().iterator();
while (it.hasNext()) {
    Map.Entry<String, Integer> e = it.next();
    System.out.println(e.getKey() + ": " + e.getValue());
}
```

  [github.com](https://github.com/MedacJaen/2t-bloque-7-programacion-avanzada-PepeJEJEJ)

---
Un **HashMap** en Java es una **estructura de datos clave‑valor**, extremadamente rápida y muy usada cuando necesitas **buscar datos por una clave** sin recorrer listas enteras.
---

# 🧠 **QUÉ ES UN HashMap**

Un `HashMap<K, V>`:

- Guarda **pares**:  
  **K = clave**  
  **V = valor**
- La clave **no se repite**.  
- El valor **sí puede repetirse**.
- La búsqueda es **muy rápida** (O(1) promedio).

Ejemplo mental:

```
"España" → "Madrid"
"Francia" → "París"
"Japón" → "Tokio"
```

---

# 🔧 **QUÉ HACE UN HashMap EN LA PRÁCTICA**

### ✔️ **1. Guardar datos por clave**
```java
HashMap<String, Integer> edades = new HashMap<>();
edades.put("Pepe", 20);
```

### ✔️ **2. Recuperar un valor usando la clave**
```java
edades.get("Pepe");  // devuelve 20
```

### ✔️ **3. Comprobar si existe una clave**
```java
edades.containsKey("Pepe"); // true
```

### ✔️ **4. Comprobar si existe un valor**
```java
edades.containsValue(20); // true
```

### ✔️ **5. Eliminar un elemento**
```java
edades.remove("Pepe");
```

### ✔️ **6. Saber cuántos elementos tiene**
```java
edades.size();
```

### ✔️ **7. Recorrerlo**
```java
for (String clave : edades.keySet()) {
    System.out.println(clave + " → " + edades.get(clave));
}
```

---

# ⚠️ **DETALLES IMPORTANTES**

### ❌ `get()` NO devuelve -1  
Si la clave NO existe:

```java
edades.get("Juan"); // devuelve null
```

### ❌ No mantiene orden  
Si necesitas orden → usa `LinkedHashMap`.

### ❌ No permite claves duplicadas  
Si haces:

```java
edades.put("Pepe", 20);
edades.put("Pepe", 30);
```

La segunda **sobrescribe** a la primera.

---

# 🎯 **RESUMEN ULTRA-CORTO**

| Método | Qué hace |
|--------|----------|
| `put(k, v)` | Inserta o reemplaza |
| `get(k)` | Devuelve el valor o `null` |
| `remove(k)` | Elimina por clave |
| `containsKey(k)` | ¿Existe la clave? |
| `containsValue(v)` | ¿Existe el valor? |
| `size()` | Número de elementos |
| `keySet()` | Todas las claves |
| `values()` | Todos los valores |

---
