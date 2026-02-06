import java.util.Objects;
public class Main {

    public static void main(String[] args) {
        Author georgeOrwell = new Author("George", "Orwell");
        Book animalFarm = new Book("Animal Farm", georgeOrwell, 1945);
        System.out.println("animalFarm.title = " + animalFarm.getTitle());
        System.out.println("animalFarm.year = " + animalFarm.getYear());
        System.out.println("animalFarm.author = " + animalFarm.getAuthor().getName() + " " + animalFarm.getAuthor().getSurname());

        Author fyodorDostoevsky = new Author("Feyodor", "Dostoevsky");
        Book idiot = new Book("idiot", fyodorDostoevsky, 1869);
        System.out.println("idiotFarm.title = " + idiot.getTitle());
        System.out.println("idiot.year = " + idiot.getYear());
        System.out.println("idiot.author = " + idiot.getAuthor().getName() + " " + idiot.getAuthor().getSurname());
    }
}




