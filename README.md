# Sistema Policlínico

Sistema de escritorio para gestionar pacientes, citas y atenciones de un policlínico pequeño

## Descripción

Se trata de un policlínico pequeño en Lima, con 2 consultorios, que actualmente lleva el registro de pacientes y citas en cuadernos y hojas sueltas. Esto provoca citas duplicadas, historias clínicas perdidas y datos personales de los pacientes expuestos.

Este proyecto propone un software que digitaliza esa gestión, aplicando múltiples paradigmas de programación, principios de código limpio y la protección de datos personales de los pacientes.

## Requerimientos del software

* RF-01 Registrar pacientes (datos personales, tipo adulto/niño).
* RF-02 Programar, reprogramar y cancelar citas, evitando choques de horario.
* RF-03 Registrar la atención médica en la historia clínica.
* RF-04 Gestionar tratamientos de distintos tipos.
* RF-05 Generar reportes de atención (por día, por médico).
* RF-06 Buscar las citas de un paciente por su DNI.
* RF-07 Proteger datos sensibles (DNI, teléfono) sin mostrarlos en texto plano.

## Cómo funciona

* Registrar pacientes: nombre, DNI, teléfono y, según el caso, ocupación (adulto) o edad y apoderado (menor de edad).
* Citas: se elige un médico disponible en la fecha y hora indicadas (cada médico atiende un servicio), y desde la misma ventana se puede reprogramar, cancelar o registrar la atención.
* Buscar: muestra las citas de un paciente a partir de su DNI.
* Registro: reportes de citas por día y por médico, con lo facturado.
* Cargar datos de demostración: carga pacientes, citas y atenciones ficticias para probar el sistema.

## Paradigmas y patrones

| Elemento | Dónde se aplica|
|---|---|
| Programación orientada a objetos | Clases con encapsulamiento, herencia (Paciente y Tratamiento) y polimorfismo |
| Programación funcional | filter, map, reduce, groupingBy y lambdas en búsquedas y reportes |
| Programación orientada a eventos | Ventanas Swing con botones, listeners y handlers |
| Patrón Singleton | GestorPoliclinico |
| Patrón Factory | TratamientoFactory | 

## Protección de datos personales

Siguiendo la Ley N.° 29733:

* El DNI de `Paciente` es privado y no tiene método para obtenerlo completo: solo se muestra enmascarado (por ejemplo, `*****678`).
* El DNI se escribe en un campo oculto.
* Los datos de demostración son ficticios.

## Tecnologías

* Java OpenJDK Temurin 21 (LTS)
* Apache NetBeans
* Swing (Interfaz)
* JUnit 4 y Hamcrest
* GitHub

## Estructura del proyecto

```
SistemaPoliclinico/
├── src/
│   ├── modelo/     Clases del dominio: pacientes, citas, médicos, atenciones, tratamientos
│   ├── servicio/   Reglas del negocio, reportes y datos de demostración
│   ├── util/       Enmascarado de datos sensibles
│   ├── vista/      Ventanas (Swing)
│   └── sistemapoliclinico/   Clase principal que abre el sistema
└── test/           Pruebas unitarias con JUnit
```

## Cómo ejecutarlo

1. Clona el repositorio.
2. En NetBeans: File → Open Project y elige la carpeta SistemaPoliclinico (la subcarpeta, no la raíz del repositorio).
3. Si aparece como broken, haz clic derecho en el proyecto → Properties → Libraries → Java Platform y elige el JDK que tengas instalado (21 o superior). Antes de abrirlo, revisa tu versión con java -version.
4. Ejecuta con F6 (Run Project).
5. Para ver los reportes desde el primer momento, pulsa Cargar datos de demostración.

## Pruebas

Las pruebas unitarias se ejecutan con Run → Test Project (Alt + F6). Comprueban las reglas de la agenda, la protección del DNI y el cálculo del costo de las atenciones.

## Limitaciones
* Los datos se guardan en memoria y se pierden al cerrar el programa.
* Los médicos y los dos tratamientos están definidos en el código.
* No hay autenticación de usuarios.

## Equipo

| Integrante | Rol |
|---|---|
| Franco | Programación, repositorio y pruebas |
| Christian | Diagrama de clases y conclusiones |
| Bianca | Informe |
| José | Presentación |n (Diapositivas, y apoyo en pruebas y revisión cruzada)

## Curso

Lenguajes de Programación (UAIN1288P) - Universidad Privada del Norte (UPN).





