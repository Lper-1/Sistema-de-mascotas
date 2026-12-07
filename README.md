En esta clase he hecho una clase abstracta llamada ANIMAL, que sirve de base para el perro, el gato, el pájaro, el pez y el hámster. 
Los atributos los he puesto privados y uso getters y setters para que no se puedan meter datos malos, como una edad negativa. 
El método hacerSonido() lo he dejado vacío porque cada animal suena distinto, pero dormir() es igual para todos. 
Al final, en el main, meto todos los animales en una lista, los recorro para que cada uno haga su sonido y duerma, y pruebo a cambiar la edad para ver que la validación funciona.

En esta clase he creado Gato, que hereda de ANIMAL usando extends. 
En el constructor recibo el nombre, la edad y el peso, y se los paso a la clase padre con super. 
Después he sobrescrito hacerSonido() con @Override para que el gato diga "¡Miau!". 
Uso getNombre() porque el atributo nombre es privado en ANIMAL. El método dormir() no lo he escrito porque ya lo hereda.

En esta clase he creado Hamster, que hereda de ANIMAL. 
Además del nombre, la edad y el peso, le he puesto un atributo propio, pesoAlmacenado, para la comida que guarda. 
Es privado y tiene su getter y su setter, y si alguien mete un número negativo, muestra un error y lo deja en 0. 
He sobrescrito hacerSonido() para que haga "¡Squeak squeak!" y también dormir(), porque el hámster duerme de día y por la noche no para. 
Por último, le he añadido métodos que solo tiene él: correrEnRueda(), almacenarComida(), que suma gramos si la cantidad es mayor que 0, y vaciarMejillas(), que deja la comida almacenada a 0.

En esta clase he creado Pajaro, que hereda de ANIMAL. 
En el constructor recibo el nombre, la edad y el peso, y se los paso a la clase padre con super. 
He sobrescrito hacerSonido() para que diga "¡Pío pío!" y también dormir(), para que en vez del mensaje general ponga que duerme en su nido.

En esta clase he creado Perro, que hereda de ANIMAL. 
En el constructor recibo el nombre, la edad y el peso, y se los paso a la clase padre con super. 
He sobrescrito hacerSonido() para que diga "¡Guau guau!". 
El método dormir() no lo he cambiado, así que usa el que hereda de ANIMAL.

En esta clase he creado Pez, que hereda de ANIMAL. 
Además del nombre, la edad y el peso, le he puesto un atributo propio, tipoAgua. 
Es privado y tiene su getter y su setter, que solo acepta "dulce" o "salada" (da igual si es en mayúsculas o minúsculas); si se pone otra cosa, muestra un error y asigna "dulce". 
He sobrescrito hacerSonido() para indicar que está en silencio bajo el agua y dormir() para que descanse flotando sin cerrar los ojos. 
También le he añadido dos métodos propios: nadar() y soltarBurbujas(), que con un for muestra tantas burbujas como le diga.
