# Preguntas teóricas — CentralPedidos

## 1. ¿Qué ocurriría si ejecutaras run() directamente en lugar de start()?

**Respuesta:** El trabajo se haría en el mismo hilo, sin crear otro. Con `start()`, se inicia otro hilo y ambos pueden trabajar a la vez.

## 2. ¿Qué efecto tendría hacer start() y join() de cada trabajador antes de iniciar el siguiente?

**Respuesta:** Cada trabajador terminaría antes de que empezara el siguiente. Trabajarían uno detrás de otro, en lugar de hacerlo al mismo tiempo.

## 3. ¿Por qué wait() debe comprobar su condición dentro de un while?

**Respuesta:** Porque al despertarse puede que todavía no se cumpla la condición para continuar. El `while` la vuelve a comprobar y, si hace falta, el hilo espera otra vez.

## 4. ¿Por qué se necesita un centinela por consumidor?

**Respuesta:** Porque cada consumidor necesita su propia señal para saber que debe terminar. Con un solo centinela, los demás podrían quedarse esperando.

## 5. ¿Qué puede pasar si el productor falla antes de introducir los centinelas?

**Respuesta:** Los consumidores podrían quedarse esperando pedidos que nunca llegarán. Por eso hay que detectar el fallo y detener correctamente a los consumidores.

## 6. ¿Por qué el consumidor que procesa más pedidos puede cambiar entre ejecuciones?

**Respuesta:** Porque los consumidores trabajan a la vez y no siempre avanzan al mismo ritmo. En cada ejecución, uno diferente puede acabar procesando más pedidos.
