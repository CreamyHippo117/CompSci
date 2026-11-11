public class DogTester {
    public static void main(String[] args) {

        Dog dog = new Dog();

        System.out.println("Name: " + dog.getName());
        System.out.println("Owner: " + dog.getOwnerName());
        System.out.println("Age: " + dog.getAge());
        System.out.println("ID: " + dog.getDogId());
        System.out.println("Tag: " + dog.getDogTag());
        System.out.println("In facility: " + dog.isStillInFacility());

        // Setters
        dog.setName("Buddy");
        dog.setAge(4);
        dog.setDogTag("TEST");
        dog.setStillInFacility(true);

        System.out.println("Updated name: " + dog.getName());
        System.out.println("Updated age: " + dog.getAge());
        System.out.println("Updated tag: " + dog.getDogTag());
        System.out.println("Updated status: " + dog.isStillInFacility());

        // Tag generation
        System.out.println("Tag letter: " +
            PawesomeUtils.generateDogChar(123));
        System.out.println("Generated tag: " +
            PawesomeUtils.generateDogTag(123, 'L'));

        // ID validation
        System.out.println("Valid ID: " +
            PawesomeUtils.validateDogId(123));
        System.out.println("Invalid ID replaced: " +
            PawesomeUtils.validateDogId(99));

        // Constructors
        Dog spot = new Dog("Spot", "Sandra", 1, 123);
        Dog rex = new Dog("Rex", "Ana", 3, 99);

        System.out.println("Spot: " + spot);
        System.out.println("Rex: " + rex);

        // Static counter
        System.out.println("Dogs created: " + Dog.getDogsCreated());
        Dog extra = new Dog();
        System.out.println("Dogs after another: " + Dog.getDogsCreated());

        // Change ID
        spot.setDogId(124);
        System.out.println("Updated ID: " + spot.getDogId());
        System.out.println("Updated tag: " + spot.getDogTag());

        spot.setDogId(99);
        System.out.println("Replaced invalid ID: " + spot.getDogId());

        // toString and equals
        Dog a = new Dog("Spot", "Sandra", 1, 123);
        Dog b = new Dog("Spot", "Sandra", 1, 123);

        System.out.println("toString: " + a.toString());
        System.out.println("Equal dogs: " + a.equals(b));
        System.out.println("Equals null: " + a.equals(null));

        // Tag validation
        System.out.println("Valid tag: " +
            PawesomeUtils.hasValidTag(a));

        a.setDogTag("123X");
        System.out.println("Invalid tag: " +
            PawesomeUtils.hasValidTag(a));

        System.out.println("Null dog tag: " +
            PawesomeUtils.hasValidTag(null));

        // Pickup
        System.out.println("Wrong owner: " +
            PawesomeUtils.pickup(b, "Paul"));
        System.out.println("Correct owner: " +
            PawesomeUtils.pickup(b, "Sandra"));
        System.out.println("Null dog: " +
            PawesomeUtils.pickup(null, "Sandra"));

        // Age conversions
        System.out.println("Human age: " +
            PawesomeUtils.convertAgeToHumanAge(rex));
        System.out.println("Dog years: " +
            PawesomeUtils.convertAgeToDogYears(30));

        // Stretch
        System.out.println("Has name: " +
            PawesomeUtils.hasName(a));
        System.out.println("Valid dog: " +
            PawesomeUtils.isValidDog(b));
    }
}