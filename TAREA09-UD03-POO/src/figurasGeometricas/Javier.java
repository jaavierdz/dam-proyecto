package figurasGeometricas;

import java.util.List;
import java.util.Random;

/*
    Hola Luisana si ves esta clase no la tomes en cuenta que es para hacer
    pruebas y ponerte las canciones que le da un toquecillo cuando estas corrigiendo
    He escogido las que mas me gustan del grande Melendi (asturiano de pura cepa)
    y una que le gusta mucho a mi madre que ha pasado mucho mucho tiempo entre asturianos
    (Asturias de Victor Manuel)
    Espero que te guste y si decides investigar esta clase me puedas decir algo para mejorarla
    O alguna cancion que poner en la lista
    (Y si, esta totalmente hecho por mi, sin usar IA)
 */

/**
 * Clase con útiles para mi. No es evaluable ok?
 * @author Javier Rodríguez-Alarcón - <a href="mailto:9602488@alumnos.ufv.es">9602488@alumnos.ufv.es</a>
 */
public class Javier {

    // colorcillos para el intelliJ
    private static final String CYAN = "\u001B[36m";
    private static final String AMARILLO = "\u001B[33m";
    private static final String RESET = "\u001B[0m";

    private static final Random RANDOM = new Random();
    private static int ultimoIndice = -1;

    // Me he estado leyendo la documentacion de java y los records son bastante interesantes
    private record Cancion(String titulo, String artista, String letra) {

        @Override
        public String toString() {
            return CYAN + "\n♪ ----------------------------------------- ♪\n"
                    + RESET + letra.strip() + "\n\n"
                    + AMARILLO + "Autoría: " + artista + " (" + titulo + ")"
                    + CYAN + "\n♪ ----------------------------------------- ♪" + RESET;
        }
    }

    private static final List<Cancion> CANCIONES = List.of(
            new Cancion("Mi Nuevo Vicio", "Morat", """
                ¿Por qué seguimos jugando a los dados
                Sabiendo que esto está cargado a tu lado?
                ¿Por qué seguimos jugando a las cartas
                Sabiendo que tienes un as bajo la manga?
                ¿Y por qué vinimos bailando este tango
                Si me caigo del piso sin poder acabarlo?
                Eres mi nuevo vicio (oh-oh-oh-oh-oh, oh-oh)
                """),
            new Cancion("Lágrimas Desordenadas", "Melendi", """
                Y puse tus recuerdos a remojo
                Y flotan porque el agua está salada
                Salada porque brotan de mis ojos
                Lágrimas desordenadas
                No pienses que estoy loco por vivir a mi manera
                Voy a pasarme todo el día bebiendo y por la noche
                Pegado a una botella
                """),
            new Cancion("Cómo Te Atreves", "Morat", """
                ¿Cómo te atreves a volver? (Oh-oh)
                A darle vida a lo que estaba muerto
                La soledad me había tratado bien
                Y no eres quien para exigir derechos
                ¿Cómo te atreves a volver? (Oh-oh)
                Y a tus cenizas convertir en fuego
                Hoy mis mentiras veo caer
                Que no es verdad que te olvidé
                ¿Cómo te atreves a volver?
                """),
            new Cancion("Besos en Guerra", "Morat", """
                Ya no tienes que cuidarme porque yo
                Siempre he sabido que tus besos matan
                Que tus promesas riman con dolor
                Que eres experta en robarle latidos a mi corazón
                Y tú nunca juraste que saldría ileso
                Ya no te atrevas a pedir perdón
                Yo te confieso que no me arrepiento
                Y aunque estoy sufriendo podría estar peor
                """),
            new Cancion("Sé Lo Que Hicisteis", "Melendi", """
                Y esa Juana sin arco, ese Bill sin Gates
                Aquella foto de aquel narco que viste de beige
                Y esa cabaña en el lago
                Sé lo que hicisteis el último verano
                """),
            new Cancion("Un Violinista en Tu Tejado", "Melendi", """
                Le pido a la luna
                Que alumbre tu vida
                La mía hace ya tiempo que yace encendida
                Con lo que me cuesta
                Querer sólo al ratos
                Mejor no te quiero será más barato
                Cansado de ser el triste violinista que está en tu tejado
                Tocando pa' el inglés siempre desafinado
                """),
            new Cancion("La Casa por el Tejado", "Fito y Fitipaldis", """
                El colegio poco me enseñó
                Si es por esos libros, nunca aprendo
                A coger el cielo con las manos
                A reír y a llorar lo que te canto
                A coser mi alma rota
                A perder el miedo a quedar como un idiota
                Y a empezar la casa por el tejado
                A poder dormir, cuando tú no estás a mi lado
                Menos mal que fui un poco granuja
                Todo lo que sé, me lo enseñó una bruja
                """),
            new Cancion("Soldadito Marinero", "Fito y Fitipaldis", """
                Soldadito marinero conociste a una sirena
                De esas que dicen "te quiero" si ven la cartera llena
                Escogiste a la más guapa y a la menos buena
                Sin saber como ha venido te ha cogido la tormenta
                """),
            new Cancion("El Secreto de las Tortugas", "Maldita Nerea", """
                Nadie hará el camino sin suerte
                Que aquí la pena en pedacitos se convierte
                Guarda un mundo entero
                Titiritero, no le hagas esperaaaaaaa
                """),
            new Cancion("Tu Jardín con Enanitos", "Melendi", """
                Quiero ser tu medicina, tus silencios y tus gritos
                Tu ladrón, tu policía, tu jardín con enanitos
                Quiero ser la escoba que en tu vida barra la tristeza
                Quiero ser tu incertidumbre y sobre todo tu certeza
                """),
            new Cancion("Un recuerdo que olvidar", "Melendi", """
                Ella es la mujer pantera que cruzó en patera las olas del mar
                Y dio la vida entera por un segundo de libertad
                Busca, pero nunca encuentra forma de escapar de aquella fortaleza
                Y de aquella bruja que todo el mundo llama "madam"
                Era sin duda la princesa en aquel bar
                Y hoy es tan solo un recuerdo que olvidar
                """),
            new Cancion("Gatos Celestes", "Melendi", """
                Y la luna brindando por ellas
                Las más bellas, las botellas
                Y la noche pasando de todo
                y los coches, picándose, quemando ruedas
                Y en el barrio más disparos
                Que en un espagueti western
                Y los gatos más que pardos
                Son celestes
                """),
            new Cancion("Caminando por la Vida", "Melendi", """
                Voy caminando por la vida (Ila)
                Sin pausa, pero sin prisa (Cha-cha-cha)
                Procurando no haser ruido, ve'tio' con una sonrisa
                Sin complejo' ni temore' canto rumba de colore'
                Y el llorar no me hase daño siempre y cuando tú no llore', ay
                (Ala) siempre y cuando tú no llore', ah-ay
                """),
            new Cancion("Barbie de Extrarradio", "Melendi", """
                Tú subes como la marea
                Yo bajo como la tensión
                Pa' mí es como un rompecabezas
                Lo que pa' ti cae de cajón
                Yo tengo arrugas en el alma
                Tú, piedras en el corazón
                Mis sentimientos van en chándal
                Y los tuyos visten de Dior
                """),
            new Cancion("Asturias", "Melendi", """
                    Porque Asturias es mi patria
                    Y sincera es su bandera
                    Covadonga es la Santina
                    Más bonita...
                    ...Y es que tengo un sentimiento, esos que llevas tan adentro
                       Cuando más lejos estoy, más asturiano me siento
                       Fernando Alonso Primero, coronado Rey del viento
                       Cuando se sube en el buga tiene el mismo sentimiento
                    """),
            new Cancion("Asturias", "Victor Manuel", """
                    Sin verte, Asturias lejana
                    Hija de mi misma madre
                    Dos veces, dos, has tenido
                    Ocasión para jugarte
                    La vida en una partida
                    Y las dos te la jugaste
                    """),
            new Cancion("Ave María", "David Bisbal", """
                    Ave María, ¿cuándo serás mía?
                    Si me quisieras, todo te daría
                    Ave María, ¿cuándo serás mía?
                    Al mismo cielo yo te llevaría
                    """),
            new Cancion("Buleria", "David Bisbal", """
                    Bulería, bulería, tan dentro del alma mía
                    Es la sangre de la tierra en que nací
                    Bulería, bulería, más te quiero cada día
                    De ti vivo enamorado desde que te vi
                    """),
            new Cancion("Libre", "Nino Bravo", """
                    Libre, como el sol cuando amanece
                    Yo soy libre, como el mar
                    Libre, como el ave que escapó de su prisión
                    Y puede al fin volar
                    """),
            new Cancion("Un beso y una flor", "Nino Bravo", """
                    Al partir un beso y una flor
                    Un "te quiero", una caricia y un adiós
                    Es ligero equipaje
                    Para un tan largo viaje
                    Las penas pesan en el corazón
                    Más allá del mar habrá un lugar
                    Donde el sol cada mañana brille más
                    Forjarán mi destino
                    Las piedras del camino
                    Lo que nos es querido siempre queda atrás
                    """)
    );

    // Devuelve una aleatoria sin repetir la anterior
    public static String getRandomLetra() {
        int indice;
        do {
            indice = RANDOM.nextInt(CANCIONES.size());
        } while (indice == ultimoIndice && CANCIONES.size() > 1);

        ultimoIndice = indice;
        return CANCIONES.get(indice).toString();
    }

    // Sobrecarga (o overload) devuelve una aleatoria de un artista concreto
    public static String getRandomLetra(String artista) {
        List<Cancion> filtradas = CANCIONES.stream()
                .filter(c -> c.artista().equalsIgnoreCase(artista))
                .toList();

        if (filtradas.isEmpty()) {
            return "<No hay canciones de " + artista + " en la clase>";
        }
        return filtradas.get(RANDOM.nextInt(filtradas.size())).toString();
    }
}