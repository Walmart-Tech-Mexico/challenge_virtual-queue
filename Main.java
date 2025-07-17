public class Main {
    public static void main(String[] args) {
        // Reto para el desarrollador:
        // 1. Implementar la clase 'Person' con atributos 'name' (String), 'age' (int) y 'hasDisability' (boolean).
        // 2. Implementar la clase 'QueueManager' que gestione dos colas: 'priorityQueue' y 'regularQueue'.
        // 3. El método 'addPerson' debe añadir personas a la cola correcta según su edad (>= 60) o si tiene discapacidad.
        // 4. El método 'processQueue' debe atender primero a las personas en 'priorityQueue' y luego a las de 'regularQueue'.
        // 5. Crear instancias de 'Person' y añadirlas a la cola usando 'QueueManager'.
        // 6. Llamar a 'processQueue' para simular la atención.
        // 7. Imprimir en consola el estado de cada persona al ser añadida y atendida.

        // Pista: Usar las clases Queue y LinkedList de Java.

        System.out.println("Reto: Simulación de cola de atención prioritaria");

        // Ejemplo de uso (a completar por el desarrollador):
        QueueManager queueManager = new QueueManager();
        queueManager.addPerson("Persona 1", 30, false);
        queueManager.addPerson("Adulto Mayor 1", 70, false);
        queueManager.processQueue();
    }
}

// Implementar la clase Person aquí (reto)
class Person {
    private String name;
	private int age;
	private boolean hasDisability;

    public Person() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Person(String name, int age, boolean hasDisability) {
		super();
		this.name = name;
		this.age = age;
		this.hasDisability = hasDisability;
	}

    @Override
	public String toString() {
		return "Person [name=" + name + ", age=" + age + ", hasDisability=" + hasDisability + "]";
	}
	
    public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public boolean isHasDisability() {
		return hasDisability;
	}
	public void setHasDisability(boolean hasDisability) {
		this.hasDisability = hasDisability;
	}
}

// Implementar la clase QueueManager aquí (reto)

class QueueManager{
	Queue<priorityQueue> cola1 = new LinkedList<>();
	Queue<regularQueue> cola2 = new LinkedList<>();


    public void addPerson (String name, int age, boolean hasDisability) {
		Person persona1 = new Person(name, age, hasDisability);
		
		if(age >= 60 || hasDisability) {
			priorityQueue.add(persona1);
			System.out.println("Añadiendo a la cola prioritaria " + persona1);
		}else {
			regularQueue.add(persona1);
			System.out.println("Añadiendo a la cola regular " + persona1);
		}
	}
	public void processQueue () {
		while(!priorityQueue.isEmpty()) {
			Person persona1 = priorityQueue.poll();
			System.out.println("Desde la cola prioritaria ");
		}
		while(!regularQueue.isEmpty()) {
			Person persona1 = regularQueue.poll();
			System.out.println("Desde la cola regular ");
		}
	}
}