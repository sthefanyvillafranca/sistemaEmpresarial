package repositorio;

import java.net.URI; // es fundamental para poder abrir y comunicarnos con servicios web (gestiona direcciones web)
import java.net.http.HttpClient; // xml?
import java.net.http.HttpRequest; // el que se dedica a enviar
import java.net.http.HttpResponse;  // el que se dedica a recibir (?)
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ConexionApi {

    /// / la ia me ayudo generando contenido del json partiendo de mis propios datos
    /// / yo creé los archivos en el htdocs
    /// / hay partes de este código que no entiendo por completo
    /// / la IA me ayudó cambiando a qué dirección pide y qué etiqueta busca.
    /// yo hice el recorrido por las capas servicio- controlador

    // el formato de la consola que
    // muestra esto que llama EL CONTROLADOR lo hizo la IA

    // Metodo estático para poder llamarlo directamente desde el Main sin crear objetos de esta clase.
    public static List<String> obtenerNombresPersonas() {
        // Declaramos todas las variables aquí arriba, ordenadas y fuera de los bloques de código (como me habéis pedido).
        String url;
        List<String> listaNombres;
        HttpClient client;
        HttpRequest request;
        HttpResponse<String> response;
        String jsonBody;
        Pattern pattern;
        Matcher matcher;
        String nombre;
        // no accceder a toda la api, si no a una parte de esa api. porque la open library tiene demasiados libros


        // Limpiamos el texto que introduce el usuario: quitamos espacios sobrantes, pasamos a minúsculas
        // y cambiamos los espacios por guiones bajos (_), que es el formato que exige la API de Open Library.
        url = "http://localhost/empresa/personas.json";

        // Inicializamos la lista donde iremos guardando los títulos que vayamos encontrando.
        listaNombres = new ArrayList<>();

        try {
            // 1. Creamos el cliente HTTP nativo (disponible desde Java 11, sin instalar nada externo).
            client = HttpClient.newHttpClient();

            // 2. Construimos la petición indicando la URL a la que queremos ir mediante un GET.
            request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();

            // 3. Enviamos la petición y nos quedamos esperando la respuesta del servidor en formato texto (String).
            response = client.send(request, HttpResponse.BodyHandlers.ofString());

            // Comprobamos si el servidor nos dice que todo ha ido bien (Código HTTP 200).
            if (response.statusCode() == 200) {
                jsonBody = response.body();

                // OJO AQUÍ: Usar expresiones regulares para leer JSON es un apaño didáctico
                // para no meter Maven ni Gson, pero recordad que en proyectos reales se usa una librería de mapeo.
                // Aquí buscamos la estructura exacta donde aparece la palabra "title" en el texto plano del JSON.
                pattern = Pattern.compile("\"nombre\"\\s*:\\s*\"([^\"]+)\"");
                matcher = pattern.matcher(jsonBody);

                // Recorremos todas las coincidencias que encuentre la expresión regular en el texto.
                while (matcher.find()) {
                    nombre = matcher.group(1);
                    // Comprobamos que el título no esté ya en la lista para evitar duplicados raros.
                    if (!listaNombres.contains(nombre)) {
                        listaNombres.add(nombre);
                    }
                }
            } else {
                // Si el servidor responde con un 404 u otro error, se lo avisamos al alumno por consola.
                System.out.println("No se pudo obtener información. Código HTTP: " + response.statusCode());
            }

        } catch (Exception e) {
            // Atrapamos cualquier fallo de red (sin conexión, URL mal escrita, etc.) para que el programa no reviente de golpe.
            System.err.println("Error de conexión o red: " + e.getMessage());
        }

        // Devolvemos la lista ya rellena (o vacía si no hubo resultados) hacia el Main.
        return listaNombres; //devuelve un listString
    }
}
