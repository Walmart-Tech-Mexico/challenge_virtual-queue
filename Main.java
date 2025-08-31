import java.util.LinkedList;
import java.util.Queue;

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
        queueManager.addPerson("Persona 2", 50, false);
        queueManager.addPerson("Persona 3", 59, false);
        queueManager.addPerson("Persona 4", 23, false);
        queueManager.addPerson("Persona 5", 21, false);
        queueManager.addPerson("Adulto Mayor 2", 80, false);

        queueManager.processQueue();
    }
}

// Implementar la clase Person aquí (reto)
class Person{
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

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", hasDisability=" + hasDisability +
                '}';
    }
}

//Implementar la clase QueueManager aquí (reto)
class QueueManager{
    private Queue<Person> priorityQueue;
    private Queue<Person> regularQueue;

    public QueueManager() {
        priorityQueue = new LinkedList<>();
        regularQueue = new LinkedList<>();
    }

    public void addPerson(String name,int age,boolean hasDisability) {
        Person person= new Person(name,age,hasDisability);
        boolean add = person.isHasDisability() || person.getAge() >= 60 ? priorityQueue.add(person) : regularQueue.add(person);
        if (add) {
            System.out.println(person.getName() + " has been added to the priority queue");
        } else {
            System.out.println(person.getName() + " has been added to the regular queue");
        }
    }

    public void processQueue() {
        while (!priorityQueue.isEmpty()) {
            System.out.println("Person is being attended to now: " + priorityQueue.poll());
        }
        while (!regularQueue.isEmpty()) {
            System.out.println("Person is being attended to now: " + regularQueue.poll());
        }

    }

    public Queue<Person> getPriorityQueue() {
        return priorityQueue;
    }



    public void setPriorityQueue(Queue<Person> priorityQueue) {
        this.priorityQueue = priorityQueue;
    }

    public Queue<Person> getRegularQueue() {
        return regularQueue;
    }

    public void setRegularQueue(Queue<Person> regularQueue) {
        this.regularQueue = regularQueue;
    }

}