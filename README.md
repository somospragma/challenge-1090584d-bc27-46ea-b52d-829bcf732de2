# Desarrollo de un servicio webflux escalable y robusto

En un entorno de banca digital, el servicio de procesamiento de transacciones debe manejar múltiples flujos de entrada de varias ramas sin saturaciones. El servicio debe ser capaz de procesar al menos 10 000 transacciones por segundo con un tiempo de respuesta promedio de 50 milisegundos. Además, debe garantizar la idempotencia de las transacciones por número de operación y canal, asegurando que dos invocaciones con la misma clave produzcan un solo registro y devuelvan la misma respuesta dentro de una ventana de 24 horas. El servicio también debe emitir un evento al sistema de auditoría por cada transacción aceptada.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | Servicios robustos y escalables en webflux |
| **Nivel** | advanced-l2 |
| **Tipo** | practical |
| **Tiempo estimado** | 8 horas |

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Obtener el proyecto base funcional enviando el Código Base a un asistente de IA, que lo analizará, corregirá errores y generará un ZIP listo para usar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Asegúrate de tener instalado para ejecutar el proyecto: Un IDE o editor de código.
- Copia todo el contenido del campo **Código Base** de este reto — incluyendo el texto de instrucciones que aparece al inicio.
- Abre un asistente de IA (Claude en claude.ai, ChatGPT o Gemini — se recomienda Claude), pega el contenido copiado en el chat y envíalo.
- El asistente analizará los archivos, corregirá errores y generará un archivo ZIP descargable. Descárgalo y extráelo en la carpeta donde quieras trabajar.
- Verifica que el proyecto arranca sin errores.

**Entregable:** El proyecto compila/arranca sin errores.

<details>
<summary>Pistas de conocimiento</summary>

- Copia el Código Base completo incluyendo el texto de instrucciones al inicio — esas instrucciones le indican al asistente exactamente qué hacer con los archivos.
- Si el asistente no genera el ZIP automáticamente al terminar el análisis, escríbele: "genera el ZIP ahora".
- Si el proyecto tiene errores al arrancar, comparte el mensaje de error con el mismo asistente para que lo corrija.

</details>

### Fase 1: Configuración inicial del servicio

**Objetivo:** Establecer un servicio webflux básico que pueda recibir y procesar transacciones.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- Diseña un servicio webflux que acepte transacciones desde múltiples canales (web, móvil, API). El servicio debe persistir cada transacción con una clave de idempotencia y garantizar que dos invocaciones con la misma clave produzcan un solo registro y devuelvan la misma respuesta dentro de 24 horas.
- El servicio debe emitir un evento al sistema de auditoría por cada transacción aceptada.

**Entregable:** Servicio webflux básico que acepta transacciones desde múltiples canales y persiste cada transacción con idempotencia.

<details>
<summary>Pistas de conocimiento</summary>

- Considera cómo estructurar el servicio para manejar múltiples flujos de entrada sin saturaciones.
- Piensa en cómo garantizar la idempotencia de las transacciones.

</details>

### Fase 2: Optimización y escalabilidad

**Objetivo:** Optimizar el servicio para manejar al menos 10 000 transacciones por segundo con un tiempo de respuesta promedio de 50 milisegundos.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Optimiza el servicio para manejar al menos 10 000 transacciones por segundo con un tiempo de respuesta promedio de 50 milisegundos. Considera técnicas de escalabilidad y optimización.
- Asegúrate de que el servicio continúe garantizando la idempotencia de las transacciones y emitiendo eventos al sistema de auditoría.

**Entregable:** Servicio webflux optimizado que puede manejar al menos 10 000 transacciones por segundo con un tiempo de respuesta promedio de 50 milisegundos.

<details>
<summary>Pistas de conocimiento</summary>

- Investiga técnicas de escalabilidad y optimización para servicios webflux.
- Considera cómo manejar errores y edge cases en un entorno de alta carga.

</details>

### Fase 3: Resiliencia y recuperación

**Objetivo:** Implementar mecanismos de resiliencia y recuperación ante fallos en el servicio.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Implementa mecanismos de resiliencia y recuperación ante fallos en el servicio. Considera escenarios como timeouts del sistema de auditoría, respuestas 5xx del core bancario y pérdidas de conexión durante la escritura.
- Asegúrate de que el servicio continúe garantizando la idempotencia de las transacciones y emitiendo eventos al sistema de auditoría.

**Entregable:** Servicio webflux con mecanismos de resiliencia y recuperación ante fallos.

<details>
<summary>Pistas de conocimiento</summary>

- Investiga patrones de diseño para la resiliencia y recuperación en servicios distribuidos.
- Considera cómo comunicar los fallos y recuperaciones a las audiencias técnicas y de negocio.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué es un servicio webflux y cómo se diferencia de otros tipos de servicios?
- **paraQueSirve**: ¿Para qué sirve un servicio webflux en un entorno de banca digital?
- **comoSeUsa**: ¿Cómo se usa un servicio webflux para procesar transacciones en múltiples canales?
- **erroresComunes**: ¿Cuáles son los errores comunes al desarrollar un servicio webflux escalable y robusto?
- **queDecisionesImplica**: ¿Qué decisiones implica el desarrollo de un servicio webflux escalable y robusto?

## Criterios de Evaluacion

- Servicio webflux básico que acepta transacciones desde múltiples canales y persiste cada transacción con idempotencia.
- Servicio webflux optimizado que puede manejar al menos 10 000 transacciones por segundo con un tiempo de respuesta promedio de 50 milisegundos.
- Servicio webflux con mecanismos de resiliencia y recuperación ante fallos.

---

*Reto generado automaticamente por Challenge Generator - Pragma*
