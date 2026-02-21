¿Para qué se utilizan los operadores lógicos en programación?

Los operadores lógicos se utilizan para tomar decisiones más completas dentro de un programa. Permiten combinar varias condiciones 
y evaluarlas al mismo tiempo, lo cual ayuda a que el programa determine situaciones más reales, como verificar si dos requisitos se 
cumplen, si al menos uno es verdadero, o si algo debe repetirse. Gracias a estos operadores, el programa puede decidir qué hacer en 
diferentes casos y seguir un camino u otro según las condiciones.

¿Por qué es importante declarar correctamente el tipo de dato de una variable?

Es importante declarar bien el tipo de dato porque cada tipo está diseñado para guardar un tipo específico de información. Cuando se 
usa el tipo correcto, se evita que el programa falle, muestre errores o dé resultados inesperados. Además, elegir el tipo adecuado hace 
que el programa sea más claro, más ordenado y más eficiente, ya que Java sabe exactamente cómo manejar cada valor.

Justificación Técnica
-Clasificación de Edad – ¿Por qué usé if–else?

Use if–else porque la clasificación requiere analizar rangos de edad, como “menor de 12”, “entre 12 y 17”, “entre 18 y 59” y “60 o más”. 
El switch no funciona con rangos, solo con valores exactos. Por eso, la mejor estructura para comparar intervalos es if–else, ya que permite 
revisar diferentes límites y decidir a qué grupo pertenece la edad ingresada.

-Día de la Semana – ¿Por qué use switch?
En este caso se utilizó switch porque el usuario ingresa un número exacto del 1 al 7, y cada número corresponde directamente a un día específico. 
Aquí no se trabajan rangos, sino valores exactos, y el switch resulta más limpio, directo y fácil de leer que varios if–else seguidos. Esta estructura 
encaja perfectamente con opciones fijas y definidas.

-Verificación de Acceso – ¿Por qué use while junto con if–else?
En la verificación de acceso use un ciclo while porque el programa debe pedir nuevamente el usuario y la contraseña si están incorrectos. Esto requiere 
repetir la acción hasta que las credenciales coincidan. Dentro del while se usó if–else para revisar tres situaciones: si el usuario y la contraseña son 
correctos, si solo la contraseña está mal o si el usuario no existe. El switch no sería útil aquí porque estas comparaciones no son valores fijos, sino 
verificaciones de texto que necesitan condiciones específicas.
