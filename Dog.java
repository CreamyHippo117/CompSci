public class Dog {
    private String name;
    private String ownerName;
    private int age;
    private int dogId;
    private String dogTag;
    private boolean stillInFacility;
    private static int dogsCreated = 0;

    public Dog(){
        this.name = name;
        this.ownerName = ownerName;
        this.age = age;
        this.dogId = dogId;
        this.dogTag = dogTag;
        this.stillInFacility = stillInFacility;
        dogsCreated++;
    }

    public String getName(){
        return name;
    }
    public String getOwnerName(){
        return ownerName;
    }
    public int getAge(){
        return age;
    }
    public int getDogId(){
        return dogId;
    }
    public String getDogTag(){
        return dogTag;
    }
    public boolean isStillInFacility(){
        return stillInFacility;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setAge(int age){
        this.age = age;
    }
    public void setDogTag(String dogTag){
        this.dogTag = dogTag;
    }
    public static int getDogsCreated() {
    return dogsCreated;
}
    public void setStillInFacility(boolean stillInFacility){
        this.stillInFacility = stillInFacility;
    }
    public Dog(String name, String ownerName, int age, int dogId) {
    dogsCreated++;
    this.name = name;
    this.ownerName = ownerName;
    this.age = age;

    this.dogId = PawesomeUtils.validateDogId(dogId);

    char dogChar = PawesomeUtils.generateDogChar(this.dogId);
    this.dogTag = PawesomeUtils.generateDogTag(this.dogId, dogChar);

    this.stillInFacility = true;
}

public void setDogId(int dogId) {
    this.dogId = PawesomeUtils.validateDogId(dogId);
    char dogChar = PawesomeUtils.generateDogChar(this.dogId);
    this.dogTag = PawesomeUtils.generateDogTag(this.dogId, dogChar);
}

public String toString() {
    String status;

    if (stillInFacility) {
        status = "is in the facility";
    } else {
        status = "has left the facility";
    }

    return name + " is " + age + " years old, owned by "
           + ownerName + ", " + status
           + ", with tag " + dogTag;
}
public boolean equals(Dog other){
    if (other == null){
        return false;
    }
    else if (this.name.equals(other.getName()) &&
    this.age == other.getAge() && this.ownerName.equals(other.getOwnerName())
     && this.getDogTag().equals(other.getDogTag())
       && this.isStillInFacility() == other.isStillInFacility()
    ){
        return true;
    }
    return false;
}

}
