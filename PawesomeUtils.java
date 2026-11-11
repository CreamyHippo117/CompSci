public class PawesomeUtils {
    private static int dogsCreated = 0;
    public static char generateDogChar(int dogId){
        int sum = 0;

        sum  += (dogId / 100);
        sum += (dogId / 10) % 10;
        sum += (dogId % 10);

        int result = (sum % 10) + 70;
        char char1 = (char)result;
        return char1;
    }
    public static String generateDogTag(int dogId, char dogChar){
        String tag = dogId + "" + dogChar;
        return tag;
    }
    public static int validateDogId(int dogId){
        if (dogId >= 100 && dogId <= 999){
            return dogId;
        }
        else {
          return (int)(Math.random() * 900) + 100;
        }
    }
      public static boolean hasValidTag(Dog dog){
        if (dog == null){
            return false;
        }
    int id = dog.getDogId();
    char c = generateDogChar(id);
    String expectedTag = generateDogTag(id, c);
    return expectedTag.equals(dog.getDogTag());
}

public static String pickup(Dog dog, String person) {
    if (dog == null) {
        return "No dog to pick up";
    }

    if (person.equals(dog.getOwnerName())) {
        dog.setStillInFacility(false);
        return dog.getName() + " has left the facility";
    }

    return "Pickup denied: " + person
           + " is not the dog's owner.";
}
public static int convertAgeToHumanAge(Dog dog) {
    int age = dog.getAge();

    if (age == 1) {
        return 15;
    }

    if (age == 2) {
        return 24;
    }

    return 24 + (age - 2) * 5;
}

public static int convertAgeToDogYears(int humanYears) {
    if (humanYears <= 15) {
        return 1;
    }

    if (humanYears <= 24) {
        return 2;
    }

    return 2 + (humanYears - 24) / 5;
}

public static boolean hasName(Dog dog) {
    if (dog == null) {
        return false;
    }

    return dog.getName() != null
        && dog.getName().length() > 0;
}
public static boolean isValidDog(Dog dog) {
    if (dog == null) {
        return false;
    }

    return hasName(dog)
        && dog.getAge() >= 0
        && dog.getAge() <= 25
        && dog.getDogId() >= 100
        && dog.getDogId() <= 999
        && hasValidTag(dog);
}
}