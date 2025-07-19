import java.util.LinkedList;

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
        queueManager.addPerson("Persona1", 30, false);
        queueManager.addPerson("Adulto Mayor1", 70, false);
        queueManager.processQueue();
    }
}

// Implementar la clase Person aquí (reto)
class Person {

    String name;
    int age;
    boolean hasDisability;

    public Person(String name, int age, boolean hasDisability) {
        this.name = name;
        this.age = age;
        this.hasDisability = hasDisability;
    }

    @Override
    public String toString() {
        return "Name: " + name + ", Age: " + age + ", HasDisability: " + hasDisability;
    }
}

// Implementar la clase QueueManager aquí (reto)
class QueueManager {

    LinkedList<Person> priorityQueue = new LinkedList<>();
    LinkedList<Person> regularQueue = new LinkedList<>();

    public QueueManager() {
    }

    public void addPerson(String name, int age, boolean hasDisability) {
        Person person = new Person(name, age, hasDisability);

        if (person.age >= 60 || person.hasDisability) {
            System.out.println(person.name + " agregado a la fila de prioridad.");
            priorityQueue.offer(person);
        } else {
            System.out.println(person.name + " agregada a la fila regular.");
            regularQueue.offer(person);
        }
    }

    public void processQueue() {
        if(priorityQueue.isEmpty() && regularQueue.isEmpty()){
            System.out.println("La fila se encuentra vacía.");
        }
        while(!priorityQueue.isEmpty()){
            Person p = priorityQueue.poll();
            System.out.println("Persona atendida: " + p);
        }
        while(!regularQueue.isEmpty()){
            Person p = regularQueue.poll();
            System.out.println("Persona atendida: " + p);
        }
        System.out.println("No hay más personas por atender.");
    }
}
