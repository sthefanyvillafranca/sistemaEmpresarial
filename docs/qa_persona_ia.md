/**
* NOTA DE QA: CRUD de Persona
* Probé el proyecto con una IA, sobre una copia de la base de datos.
* Para ver dónde estaban las grietas de lo que ya estaba creado
* y ahorrarme el input manual de algunas pruebas genéricas y avanzar 
* con el código. 
* 
* El código es mío y estas soluciones NO están aplicadas 
* porque no las hemos visto en clase
* 
* (Hay algunas sugerencias sobre mis fallos que no entiendo 
* completamente a qué se referería, y como no lo entendía,
* no lo apliqué y lo dejo para estudiarlo luego)
* 
* LO QUE FALLA CON COSAS QUE LA IA USÓ "PARA ROMPER" EL CÓDIGO:
* - O'Brien: da error y no se guarda.
* - x' -- x en un campo al modificar: cambia TODOS los empleados.
* - Una barra \ en un texto: se puede guardar mal.
* - Modificar una fila con NULL: el NULL pasa a ser el texto "null".
* - Campos vacíos: crea una persona sin datos.
* - Letras en un ID: muestra "null" en vez de un mensaje claro.
* - Ctrl+D en el menú de personas: bucle infinito.
*
* POSIBLES SOLUCIONES (NO APLICADAS)
* - Consultas parametrizadas (PreparedStatement), para la mayoría de los
*   problemas con comillas y barras.
* - Validar los datos antes de guardarlos.
* - Pedir confirmación antes de borrar.
*
* PENDIENTE: preguntar al profesor si puedo aplicarlas
* o qué son en algunos casos
  */