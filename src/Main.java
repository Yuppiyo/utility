public class Main {

    public static void main(String[] args) {
        Book animalFarm = new Book("Animal Farm" ,  "George Orwell", 1945);
        System.out.println("animalFarm.title = " + animalFarm.getTitle());
        System.out.println("animalFarm.year = " + animalFarm.getYear());
        animalFarm.setYear(1946);
        System.out.println("animalFarm.getYear() = " + animalFarm.getYear());

        Author orwell = new Author("George", "Orwell");
        System.out.println("writer.name = " + orwell.getName());
        System.out.println("writer.surname = " + orwell.getSurname());

        Book idiot = new Book("idiot", "Fyodor Dostoevsky");
        idiot.setTitle("idiot");
        System.out.println("idiot.getTitle() = " + idiot.getTitle());
        idiot.setYear(1869);
        System.out.println("idiot.getYear()" + idiot.getYear());

        Author Dostoevsky = new Author("Feyodor" , "Dostoevsky");
        Dostoevsky.setName("Feyodor");
        System.out.println("author.getName() = " + Dostoevsky.getName());
        Dostoevsky.setSurname("Dostoevsky");
        System.out.println("author.getSurname()" + Dostoevsky.getSurname());
    }
}



