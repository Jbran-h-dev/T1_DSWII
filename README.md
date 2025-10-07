# Sistema de Control de Planilla - EmpreTalent S.A.C.

## Descripción
Sistema para el control de planilla de empleados utilizando arquitectura Cliente-Servidor con Sockets TCP en Java.

## Características
- **Servidor**: Recibe objetos `Empleado`, calcula el sueldo neto y devuelve el resultado
- **Cliente**: Envía empleados al servidor y muestra los resultados procesados
- **Entidad Empleado**: Modelo serializable con DNI, nombre, sueldo bruto y factor de cambio

## Fórmula de Cálculo
```
SueldoNeto = SueldoBruto - Descuento + Bonificación
```

### Factor de Cambio:
- **true**: Aplica descuento del 10% (inasistencias)
- **false**: Aplica bonificación del 7% (excelencia laboral)

## Ejemplos Implementados

### Empleado 1: Jacinta Rockefeller
- DNI: 12345678
- Sueldo Bruto: S/ 2,500.00
- Factor: Descuento (true)
- **Sueldo Final: S/ 2,250.00**

### Empleado 2: Steven Choquehuanca
- DNI: 45678926
- Sueldo Bruto: S/ 1,900.00
- Factor: Bonificación (false)
- **Sueldo Final: S/ 2,033.00**

### Empleado 3: María González Pérez
- DNI: 87654321
- Sueldo Bruto: S/ 3,000.00
- Factor: Bonificación (false)
- **Sueldo Final: S/ 3,210.00**

## Cómo Ejecutar

### Opción 1: Usando NetBeans o IDE
1. **Iniciar el Servidor:**
   - Ejecutar la clase `Servidor.java`
   - El servidor quedará escuchando en el puerto 5000

2. **Iniciar el Cliente:**
   - Ejecutar la clase `Cliente.java`
   - Enviará automáticamente los 3 empleados de ejemplo

### Opción 2: Desde Terminal

#### Compilar el proyecto:
```bash
mvn clean compile
```

#### Terminal 1 - Ejecutar Servidor:
```bash
mvn exec:java -Dexec.mainClass="com.mycompany.el1.hacho.hacho.Servidor"
```

#### Terminal 2 - Ejecutar Cliente:
```bash
mvn exec:java -Dexec.mainClass="com.mycompany.el1.hacho.hacho.Cliente"
```

## Estructura del Proyecto
```
EL1-Hacho-Hacho/
├── src/main/java/com/mycompany/el1/hacho/hacho/
│   ├── Empleado.java      # Entidad del modelo (Serializable)
│   ├── Servidor.java      # Servidor TCP Socket
│   ├── Cliente.java       # Cliente TCP Socket
│   └── EL1HachoHacho.java # Clase principal original
├── pom.xml
└── README.md
```

## Tecnologías
- Java 21
- Maven
- Sockets TCP (java.net)
- Serialización de objetos (ObjectInputStream/ObjectOutputStream)

## Autor
Desarrollado para EmpreTalent S.A.C. - Área de RRHH

## Notas
- Puerto de comunicación: **5000**
- Protocolo: TCP/IP
- Red: LAN (localhost)
