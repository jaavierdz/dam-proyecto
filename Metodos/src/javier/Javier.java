package javier;


/**
 * A ver si funciona que esa es otra
 */

public class Javier {
    private static String letra;

    public Javier(String letra) {
        this.letra = letra;
    }



    private static String cancion(int index) {
        switch(index) {
            case 1:
                letra = """
                        ¿Por qué seguimos jugando a los dados
                        Sabiendo que esto está cargado a tu lado?
                        ¿Por qué seguimos jugando a las cartas
                        Sabiendo que tienes un as bajo la manga?
                        ¿Y por qué vinimos bailando este tango
                        Si me caigo del piso sin poder acabarlo?
                        Eres mi nuevo vicio (oh-oh-oh-oh-oh, oh-oh)
                        
                        Auditoría: Morat
                        """;
                return letra;
            case 2:
                letra = """
                        Y puse tus recuerdos a remojo
                        Y flotan porque el agua está salada
                        Salada porque brotan de mis ojos
                        Lágrimas desordenadas
                        No pienses que estoy loco por vivir a mi manera
                        Voy a pasarme todo el día bebiendo y por la noche
                        Pegado a una botella
                        
                        Auditoría: Melendi
                        """;
                return letra;
            case 3:
                letra = """
                        ¿Cómo te atreves a volver? (Oh-oh)
                        A darle vida a lo que estaba muerto
                        La soledad me había tratado bien
                        Y no eres quien para exigir derechos
                        ¿Cómo te atreves a volver? (Oh-oh)
                        Y a tus cenizas convertir en fuego
                        Hoy mis mentiras veo caer
                        Que no es verdad que te olvidé
                        ¿Cómo te atreves a volver?
                        
                        Auditoría: Morat
                        """;
                return letra;
            case 4:
                letra = """
                        Ya no tienes que cuidarme porque yo
                        Siempre he sabido que tus besos matan
                        Que tus promesas riman con dolor
                        Que eres experta en robarle latidos a mi corazón
                        Y tú nunca juraste que saldría ileso
                        Ya no te atrevas a pedir perdón
                        Yo te confieso que no me arrepiento
                        Y aunque estoy sufriendo podría estar peor
                        
                        Auditoría: Morat
                        """;
                return letra;
            case 5:
                letra = """
                        Y esa Juana sin arco, ese Bill sin Gates
                        Aquella foto de aquel narco que viste de beige
                        Y esa cabaña en el lago
                        Sé lo que hicisteis el último verano
                        
                        Auditoría: Melendi
                        """;
                return letra;
            case 6:
                letra = """
                        Le pido a la luna
                        Que alumbre tu vida
                        La mía hace ya tiempo que yace encendida
                        Con lo que me cuesta
                        Querer sólo al ratos
                        Mejor no te quiero será más barato
                        Cansado de ser el triste violinista que está en tu tejado
                        Tocando pa' el inglés siempre desafinado
                        
                        Auditoría: Melendi
                        """;
                return letra;
            case 7:
                letra = """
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
                        
                        Auditoría: Fito y Fitipaldis
                        """;
                return letra;
            case 8:
                letra = """
                        Soldadito marinero conociste a una sirena
                        De esas que dicen "te quiero" si ven la cartera llena
                        Escogiste a la más guapa y a la menos buena
                        Sin saber como ha venido te ha cogido la tormenta
                        
                        Auditoría: Fito y Fitipaldis
                        """;
                return letra;
            case 9:
                letra = """
                        Nadie hará el camino sin suerte
                        Que aquí la pena en pedacitos se convierte
                        Guarda un mundo entero
                        Titiritero, no le hagas esperaaaaaaa
                        
                        Auditoría: Maldita Nerea
                        """;
                return letra;
            case 10:
                letra = """
                        Quiero ser tu medicina, tus silencios y tus gritos
                        Tu ladrón, tu policía, tu jardín con enanitos
                        Quiero ser la escoba que en tu vida barra la tristeza
                        Quiero ser tu incertidumbre y sobre todo tu certeza
                        
                        Auditoría: Melendi
                        """;
                return letra;
            case 11:
                letra = """
                        Ella es la mujer pantera que cruzó en patera las olas del mar
                        Y dio la vida entera por un segundo de libertad
                        Busca, pero nunca encuentra forma de escapar de aquella fortaleza
                        Y de aquella bruja que todo el mundo llama "madam"
                        Era sin duda la princesa en aquel bar
                        Y hoy es tan solo un recuerdo que olvidar
                        
                        Auditoría: Melendi
                        """;
                return letra;
            case 12:
                letra = """
                        Y la luna brindando por ellas
                        Las más bellas, las botellas
                        Y la noche pasando de todo
                        y los coches, picándose, quemando ruedas
                        Y en el barrio más disparos
                        Que en un espagueti western
                        Y los gatos más que pardos
                        Son celestes
                        
                        Auditoría: Melendi
                        """;
                return letra;
            case 13:
                letra = """
                        Voy caminando por la vida (Ila)
                        Sin pausa, pero sin prisa (Cha-cha-cha)
                        Procurando no haser ruido, ve'tio' con una sonrisa
                        Sin complejo' ni temore' canto rumba de colore'
                        Y el llorar no me hase daño siempre y cuando tú no llore', ay
                        (Ala) siempre y cuando tú no llore', ah-ay
                        
                        Auditoría: Melendi
                        """;
                return letra;
            case 14:
                letra = """
                        Tú subes como la marea
                        Yo bajo como la tensión
                        Pa' mí es como un rompecabezas
                        Lo que pa' ti cae de cajón
                        Yo tengo arrugas en el alma
                        Tú, piedras en el corazón
                        Mis sentimientos van en chándal
                        Y los tuyos visten de Dior
                        
                        Auditoría: Melendi
                        """;
                return letra;

            default:
                return "<Se ha intentado insertar una cancion y ha fallado>";
        }
    }

    public static String getLetra(int index) {
        return "\n" + cancion(index);
    }

}