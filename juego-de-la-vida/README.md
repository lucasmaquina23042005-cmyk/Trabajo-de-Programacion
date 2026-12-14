# Juego de la Vida (POO, Java)

TPE de Programación 2 – TUDAI. Simula un tablero de n×m celdas cuyo comportamiento cambia según su estado actual.

## Compilar y ejecutar

Requiere JDK 11 o superior. Desde la carpeta del proyecto:

```bash
# Linux / macOS
javac -encoding UTF-8 -d out $(find src -name "*.java")

# Windows (cmd)
dir /s /b src\*.java > fuentes.txt
javac -encoding UTF-8 -d out @fuentes.txt
```

Ejecutar:

```bash
# Desde archivo, 10 generaciones, 300 ms entre pasos
java -cp out app.Main --archivo ejemplos/blinker.txt --generaciones 10 --intervalo 300

# Aleatorio 10x20, corre hasta estabilizarse (Ctrl+C para cortar)
java -cp out app.Main --aleatorio 10x20

# Solución extendida (estados Latente y Enferma), con semilla reproducible
java -cp out app.Main --archivo ejemplos/extendido.txt --extendido --generaciones 10 --semilla 42
```

| Opción | Descripción |
|---|---|
| `--archivo RUTA` | carga el estado inicial desde un archivo |
| `--aleatorio FxC` | genera un tablero aleatorio de F filas y C columnas |
| `--generaciones N` | cantidad de generaciones (si se omite, corre indefinidamente hasta estabilizarse) |
| `--intervalo MS` | pausa entre generaciones (por defecto 500) |
| `--extendido` | habilita Latente, Enferma y la regla de enfermedad |
| `--semilla N` | semilla para resultados reproducibles |

## Formato de archivo

Primera línea: `filas columnas`. Luego una línea por fila, un símbolo por celda.

| Símbolo | Estado |
|---|---|
| `.` | Muerta |
| `O` o `x` (minúscula) | Viva |
| `X` (mayúscula) | Latente (solo con `--extendido`) |
| `E` | Enferma (solo con `--extendido`) |

La `x` minúscula se acepta como "viva" por compatibilidad con el ejemplo del enunciado.
Al mostrar el tablero: `.` muerta, `O` viva, `X` latente, `E` enferma.
Ver `ejemplos/`.

## Diseño

Patrón principal: **State**. La `Celda` no tiene `if` sobre su estado: delega en un `EstadoCelda`.

| Paquete | Clase | Responsabilidad |
|---|---|---|
| `modelo` | `EstadoCelda` | contrato: `estaViva()`, `siguiente(vecinos)`, `simbolo()` |
| `modelo` | `Viva`, `Muerta` | reglas básicas del juego |
| `modelo` | `Celda` | guarda estado actual y próximo (dos fases: calcular / aplicar) |
| `modelo` | `Tablero` | grilla, cuenta vecinos, avanza generaciones, detecta "sin cambios" |
| `modelo` | `FabricaEstados`, `FabricaBasica` | los estados piden a la fábrica los estados a los que pasan (punto de extensión) |
| `modelo.ext` | `Latente`, `Enferma`, `VivaPropensa`, `FabricaConEnfermedad` | extensión, sin modificar ninguna clase anterior |
| `carga` | `RegistroEstados` | símbolo → estado (evita un `switch` que haya que modificar) |
| `carga` | `CargadorTablero`, `TableroDesdeArchivo`, `TableroAleatorio` | obtención del tablero inicial |
| `vista` | `VistaTablero`, `VistaConsola` | presentación (el modelo no usa `System.out`) |
| `control` | `Simulador` | ejecuta generaciones, intervalo, corte por estabilidad |
| `app` | `Main` | CLI y "cableado" de las clases concretas |
| `excepciones` | `JuegoVidaException` y subclases | errores de archivo, formato, símbolo desconocido y parámetros |

Pasaje de generación (`Tablero.siguienteGeneracion`): 1) cada celda calcula su próximo estado con el estado actual
de sus vecinos, 2) si ninguna cambia, se corta, 3) si alguna cambia, se actualizan todas.

### Por qué la enfermedad no modifica clases existentes

`Viva` y `Muerta` no hacen `new` de otros estados: piden `fabrica.viva()` / `fabrica.muerta()`.
`FabricaConEnfermedad` devuelve `VivaPropensa` (subclase de `Viva`) en `viva()`; así también las celdas
que **nacen** durante el juego pueden enfermarse. `VivaPropensa` tira el 25% y, si no se enferma,
delega en `super.siguiente()`.

## Cómo extender

**Nuevo estado** (por ejemplo `Zombi`): 1) crear una clase que implemente `EstadoCelda`;
2) registrarla en `Main.configurarExtendido`: `registro.registrar('Z', () -> new Zombi(fabrica), 1);`.
No se modifica ninguna otra clase.

**Nueva interfaz gráfica**: implementar `VistaTablero` (Swing/JavaFX) y usarla en lugar de `VistaConsola`.

**Nuevo formato de archivo u origen de datos**: implementar `CargadorTablero`.

## Decisiones

- Los bordes no son toroidales (fuera del tablero no hay vecinos).
- Un estado devuelve `this` cuando no cambia: así `Tablero` detecta cambios comparando referencias.
- El `Random` se inyecta, para poder reproducir simulaciones con `--semilla`.
