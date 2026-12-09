# Primer-lote-easy


# Ejercicio 1: Two Sum

## Idea del algoritmo

El problema pide encontrar dos numeros del arreglo que sumen el valor
`target`, y devolver sus posiciones.

Mi solucion prueba todas las parejas posibles hasta encontrar la que
suma `target`:

1. Con el primer ciclo voy eligiendo un numero, uno por uno (posicion `i`).
2. Con el segundo ciclo lo comparo con los numeros que estan despues
   de el (posicion `j`).
3. Si los dos suman `target`, devuelvo sus posiciones `[i, j]`.

El segundo ciclo empieza en `i + 1` para no usar el mismo numero dos
veces y para no repetir parejas.

## Evidencia

![Evidencia Two Sum](img/capturas/ejercicio-1.png)



# Ejercicio 2: Palindrome Number

## Idea del algoritmo

El problema pide saber si un numero entero se lee igual de izquierda
a derecha que de derecha a izquierda.

Mi solucion convierte el numero a texto y compara sus caracteres
desde los extremos hacia el centro:

1. Convierto el numero a texto.
2. Pongo un indice `i` al principio y otro `j` al final.
3. Si los caracteres en `i` y en `j` son distintos, no es palindromo
   y devuelvo `false`.
4. Si son iguales, acerco los indices hacia el centro y repito.
5. Si los indices se encuentran sin haber encontrado diferencias,
   devuelvo `true`.

Los numeros negativos nunca son palindromos, porque el signo `-` queda
al inicio y no coincide con el ultimo digito. El metodo lo detecta
solo, al comparar esos dos caracteres.

## Evidencia

![Evidencia Palindrome Number](img/capturas/ejercicio-2.png)



# Ejercicio 3: Roman to Integer

## Idea del algoritmo

El problema pide convertir un numero romano (texto) a un numero entero.

Normalmente los simbolos se suman de izquierda a derecha, pero cuando
un simbolo pequeno aparece antes de uno mas grande (como en `IV` o
`XC`), se resta. Mi solucion usa una sola regla para todos los casos:

1. Recorro el texto de izquierda a derecha.
2. Para cada simbolo obtengo su valor con un metodo auxiliar.
3. Si su valor es menor que el del simbolo siguiente, lo resto del
   total.
4. En cualquier otro caso, lo sumo al total.
5. Al terminar, devuelvo el total.

Con `MCMXCIV`: +1000, -100, +1000, -10, +100, -1, +5 = 1994.

## Evidencia

![Evidencia Roman to Integer](img/capturas/ejercicio-3.png)

![Evidencia Roman to Integer](img/capturas/ejercici0-3.png)


# Ejercicio 4: Longest Common Prefix

## Idea del algoritmo

El problema pide encontrar el prefijo (el inicio) que comparten todas
las palabras de un arreglo.

Mi solucion compara las palabras letra por letra, de izquierda a
derecha, usando la primera palabra como referencia:

1. Tomo la primera palabra y recorro sus letras por posicion.
2. Para cada posicion, reviso que todas las demas palabras tengan la
   misma letra en esa posicion.
3. Si alguna palabra tiene una letra distinta, o ya se termino,
   devuelvo la parte de la primera palabra que llevaba hasta antes de
   esa posicion.
4. Si ninguna posicion tuvo diferencias, devuelvo la primera palabra
   completa.

Con `["flower","flow","flight"]`, las tres coinciden en `f` y `l`,
pero en la tercera posicion `flight` tiene `i` y las otras `o`, por
eso el resultado es `"fl"`.

## Evidencia

![Evidencia Longest Common Prefix](img/capturas/ejercicio-4.png)


# Ejercicio 5: Valid Parentheses

## Idea del algoritmo

El problema pide saber si un texto formado solo por parentesis,
corchetes y llaves esta bien balanceado, es decir, que cada simbolo
que se abre se cierre con el mismo tipo y en el orden correcto.

Mi solucion borra las parejas pegadas hasta que ya no se pueda:

1. Borro del texto todas las parejas pegadas `()`, `[]` y `{}`.
2. Al borrarlas pueden aparecer parejas nuevas que antes estaban
   separadas, por ejemplo en `([])` se borra `[]` y queda `()`.
3. Repito el paso anterior mientras el texto siga cambiando.
4. Si al final el texto quedo vacio, es valido y devuelvo `true`.
   Si quedo algun simbolo, devuelvo `false`.

Con `([)]` no hay ninguna pareja pegada, no se borra nada y el texto
no queda vacio, por eso el resultado es `false`.

## Evidencia

![Evidencia Valid Parentheses](img/capturas/ejercicio-5.png)



# Ejercicio 6: Merge Two Sorted Lists

## Idea del algoritmo

El problema pide juntar dos listas enlazadas ordenadas en una sola
lista ordenada.

Mi solucion junta todos los valores, los ordena y construye una lista
nueva:

1. Recorro la primera lista y guardo cada valor en un ArrayList.
2. Recorro la segunda lista y guardo sus valores en el mismo ArrayList.
3. Ordeno el ArrayList de menor a mayor.
4. Construyo una lista enlazada nueva, creando un nodo por cada valor
   en ese orden. Uso un nodo inicial auxiliar para que todos los nodos
   se agreguen de la misma forma, y al final devuelvo el nodo que le
   sigue.

Si las dos listas estan vacias, el ArrayList queda vacio y se devuelve
null, que es una lista vacia.

## Clases utilizadas

- ArrayList (java.util): es una lista que crece sola, a diferencia de
  un arreglo normal que tiene tamano fijo. La use porque no sabia de
  antemano cuantos valores iba a juntar entre las dos listas. Con
  add() agrego un valor al final y con get(i) leo el de la posicion i.
- Collections (java.util): es una clase con herramientas para trabajar
  con colecciones. Use su metodo sort() para ordenar los valores de
  menor a mayor.

## Evidencia

![Evidencia Merge Two Sorted Lists](img/capturas/ejercicio-6.png)

![Evidencia Merge Two Sorted Lists](img/capturas/ejercici0-6.png)


# Ejercicio 7: Remove Element

## Idea del algoritmo

El problema pide quitar de un arreglo todas las apariciones de un
valor, dejando los demas numeros al inicio del mismo arreglo, y
devolver cuantos quedaron.

Mi solucion aparta los numeros que se quedan y luego los regresa al
inicio del arreglo:

1. Creo un arreglo temporal del mismo tamano que el original.
2. Recorro el arreglo original y copio al temporal solo los numeros
   que son distintos del valor a quitar. Voy contando cuantos copie
   con la variable k.
3. Copio de regreso esos k numeros a las primeras posiciones del
   arreglo original.
4. Devuelvo k.

Con `[3,2,2,3]` y valor 3, el temporal queda con `2, 2`, se copian de
regreso al inicio y se devuelve 2.

## Evidencia

![Evidencia Remove Element](img/capturas/ejercicio-7.png)


# Ejercicio 8: Plus One

## Idea del algoritmo

El problema pide sumarle 1 a un numero grande guardado dentro de un
arreglo, un digito por posicion, y devolver el resultado tambien como
arreglo.

Mi solucion hace la suma como se hace a mano, con llevada:

1. Empiezo con una variable llevada igual a 1, que es el 1 que se
   quiere sumar.
2. Recorro el arreglo de derecha a izquierda.
3. En cada posicion sumo el digito mas la llevada. Si la suma es 10,
   escribo 0 en esa posicion y la llevada sigue siendo 1. Si no,
   escribo la suma y la llevada pasa a ser 0.
4. Si al terminar todavia hay llevada de 1, significa que todos los
   digitos eran 9. Entonces creo un arreglo con un digito mas, pongo
   un 1 al inicio y copio los demas digitos, que ya son ceros.
5. Si no quedo llevada, devuelvo el mismo arreglo.

No convierto el arreglo a un numero porque puede tener hasta 100
digitos y no cabe en un int ni en un long.

Con `[9,9]`, los dos digitos se vuelven 0 con llevada 1, y se crea un
arreglo nuevo con resultado `[1,0,0]`.

## Evidencia

![Evidencia Plus One](img/capturas/ejercicio-8.png)
![Evidencia Plus One](img/capturas/ejercici0-8.png)



# Ejercicio 9: Add Binary

## Idea del algoritmo

El problema pide sumar dos numeros binarios escritos como texto y
devolver el resultado tambien como texto.

Mi solucion hace la suma a mano, con llevada, de derecha a izquierda:

1. Pongo un indice al final de cada texto y empiezo con el carreo
   de 0.
2. En cada vuelta calculo la suma de el carreo mas el digito de cada
   texto. Si uno de los textos ya se acabo, ese digito cuenta como 0.
   Para convertir un caracter a numero le resto el caracter '0'.
3. El digito que escribo es el residuo de dividir la suma entre 2, y
   el nuevo carreo es el resultado de dividirla entre 2.
4. Cada digito nuevo lo pongo al inicio del resultado, porque voy
   sumando de derecha a izquierda.
5. Repito mientras queden digitos en alguno de los textos o quede
   algun carreo.

No convierto los textos a numeros porque pueden tener hasta 10,000
digitos y no caben en un int ni en un long.

Con `"11"` y `"1"`: 1 + 1 = 2 se escribe 0 y llevo 1, luego 1 + 1 = 2
se escribe 0 y llevo 1, y al final se escribe el 1 de el carreo. El
resultado es `"100"`.

## Evidencia

![Evidencia Add Binary](img/capturas/ejercicio-9.png)
![Evidencia Add Binary](img/capturas/ejercici0-9.png)



# Ejercicio 10: Sqrt(x)

## Idea del algoritmo

El problema pide calcular la raiz cuadrada de un numero entero,
redondeada hacia abajo, sin usar funciones de potencia ni de raiz.

Mi solucion prueba los numeros uno por uno, empezando desde 0:

1. Empiezo con una variable i igual a 0.
2. Mientras el cuadrado del siguiente numero (i + 1) sea menor o
   igual que x, avanzo i en uno.
3. Cuando el cuadrado del siguiente numero ya se pasa de x, i es el
   numero entero mas grande cuyo cuadrado cabe en x, y lo devuelvo.

Uso la variable i de tipo long porque x puede ser muy grande y, al
multiplicar (i + 1) por (i + 1), el resultado podria pasarse del
maximo de un int y dar un valor negativo incorrecto.

Con `x = 8`: 1 cabe, 4 cabe, 9 ya se pasa de 8. Por eso el resultado
es 2.

## Evidencia

![Evidencia Sqrt](img/capturas/ejercicio-10.png)

