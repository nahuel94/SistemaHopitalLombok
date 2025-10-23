me podes hacer un resumen de porque no funciona el build de lombok en metodos constructores personalizados de clases con herencia y porque si funcionan en clase que no heredan

Perfecto 👌 — acá tenés un resumen claro y paso a paso para entender por qué @Builder de Lombok no funciona igual en clases con herencia que en clases simples:

🧱 1️⃣ En clases sin herencia → Sí funciona

Ejemplo:

@Builder
public class Departamento {
private final String nombre;
private Hospital hospital;

    private Departamento(String nombre, Hospital hospital) {
        this.nombre = nombre;
        this.hospital = hospital;
    }
}


✅ Por qué funciona:

Lombok analiza los constructores de la clase.

Detecta tu constructor personalizado Departamento(String, Hospital).

El builder que genera llama directamente a ese constructor.

Por eso, toda tu lógica dentro del constructor (validaciones, inicializaciones, etc.) sí se ejecuta cuando hacés .build().

➡️ En este caso, @Builder entiende perfectamente cómo construir el objeto porque no tiene que coordinar con una clase padre.

🧬 2️⃣ En clases con herencia → No funciona igual

Ejemplo:

@SuperBuilder
public class Paciente extends Persona {
private HistoriaClinica historiaClinica;

    public Paciente(String nombre, String apellido, String dni, ...) {
        super(nombre, apellido, dni, ...);
        this.historiaClinica = new HistoriaClinica(this);
    }
}


⚠️ Por qué NO funciona como esperás:

Cuando hay herencia, Lombok ya no puede usar directamente tu constructor personalizado, porque:

El builder debe construir también los campos de la superclase (Persona).

Lombok crea un builder jerárquico, con un PersonaBuilder y un PacienteBuilder.

Este builder no llama a tu constructor sino que crea la instancia vacía con new Paciente() y asigna los campos por reflexión o setters.

Por eso tu lógica del constructor (validaciones, inicialización de historiaClinica, etc.) nunca se ejecuta.

⚙️ 3️⃣ En resumen
Caso	Anotación	¿Llama a tu constructor personalizado?	Motivo
Clase simple (sin extends)	@Builder	✅ Sí	Lombok usa ese constructor directamente
Clase con herencia (extends)	@SuperBuilder	❌ No	Lombok usa su propio mecanismo jerárquico de build
Clase con herencia + build() sobrescrito	@SuperBuilder + método build() personalizado	✅ Sí	Podés ejecutar tu lógica manualmente al final
💡 4️⃣ Soluciones posibles

Si no hay herencia → usá @Builder y tus constructores funcionan sin problema.

Si hay herencia:

Usá @SuperBuilder y sobrescribí el método build() para ejecutar tu lógica (como crear HistoriaClinica o validar campos).

O bien, no uses builder y creá la instancia con new, si necesitás control total del flujo.

🧩 En una frase final:

@Builder solo llama a tu constructor cuando no hay herencia.

En clases con herencia, @SuperBuilder crea las instancias sin usar tu constructor, para poder construir tanto los campos de la superclase como los de la subclase, por eso tu lógica personalizada no se ejecuta automáticamente.