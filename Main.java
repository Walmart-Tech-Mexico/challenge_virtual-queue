import java.util.LinkedList;
import java.util.Queue;

public class Main {
    public static void main(String[] args) {
        // Reto para el desarrollador:
        // --1. Implementar la clase 'Person' con atributos 'name' (String), 'age' (int) y 'hasDisability' (boolean).
        // --2. Implementar la clase 'QueueManager' que gestione dos colas: 'priorityQueue' y 'regularQueue'.
        // --3. El método 'addPerson' debe añadir personas a la cola correcta según su edad (>= 60) o si tiene discapacidad.
        // --4. El método 'processQueue' debe atender primero a las personas en 'priorityQueue' y luego a las de 'regularQueue'.
        // --5. Crear instancias de 'Person' y añadirlas a la cola usando 'QueueManager'.
        // --6. Llamar a 'processQueue' para simular la atención.
        // --7. Imprimir en consola el estado de cada persona al ser añadida y atendida.

        // Pista: Usar las clases Queue y LinkedList de Java.

        System.out.println("Reto: Simulación de cola de atención prioritaria");

        // Ejemplo de uso (a completar por el desarrollador):
        Person person1 = new Person("Carlos", 23, false);
        Person person2 = new Person("Juan", 25, true);
        Person person3 = new Person("Maria", 60, false);
        Person person4 = new Person("Pedro", 65, true);
        
        QueueManager queueManager = new QueueManager();
        queueManager.addPerson("Persona 1", 30, false);
        queueManager.addPerson("Adulto Mayor 1", 70, false);

        queueManager.addPerson(person1);
        queueManager.addPerson(person2);
        queueManager.addPerson(person3);
        queueManager.addPerson(person4);

        queueManager.processQueue();
    }
}

// Implementar la clase Person aquí (reto)
class Person {
    private String name;
    private int age;
    private boolean hasDisability;

    public Person(String name, int age, boolean hasDisability) {
        this.name = name;
        this.age = age;
        this.hasDisability = hasDisability;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public boolean getDisability() {
        return hasDisability;
    }

    @Override
    public String toString() {
        return "Persona{" +
                "nombre='" + name + '\'' +
                ", edad=" + age +
                ", discapacitado=" + (hasDisability ? "Sí" : "No") +
                '}';
    }
}

// Implementar la clase QueueManager aquí (reto)

class QueueManager {
    private Queue<Person> priorityQueue;
    private Queue<Person> regularQueue;

    public QueueManager() {
        priorityQueue = new LinkedList<>();
        regularQueue = new LinkedList<>();
    }

    public void addPerson(Person person) {
        if (person.getAge() >= 60 || person.getDisability()) {
            priorityQueue.add(person);
            System.out.println("Añadida a la cola de atención prioritaria: " + person);
            return;
        }
        regularQueue.add(person);
        System.out.println("Añadida a la cola regular: " + person);
    }

    public void addPerson(String name, int age, boolean hasDisability) {
        Person person = new Person(name, age, hasDisability);
        addPerson(person);
    }


    public void processQueue() {
        while (!priorityQueue.isEmpty()) {
            Person person = priorityQueue.remove();
            System.out.println("Atendiendo: " + person);
        }

        while (!regularQueue.isEmpty()) {
            Person person = regularQueue.remove();
            System.out.println("Atendiendo: " + person);
        }
    }
}