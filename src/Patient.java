public class Patient {
    private int id;
    private String name;
    private int birthYear;
    private double height; //cm
    private double weight;
    private String bloodGroup;
    private String phoneNumber;

    public Patient(int id, String name, int birthYear,
                   double height, double weight, String bloodGroup,
                   String phoneNumber){
        if(id > 0){
            this.id = id;
        }else{
            this.id = -1;
        }

        this.name = name;

        if(birthYear >= 1900 && birthYear <=2026){
            this.birthYear = birthYear;
        }else{
            this.birthYear = -1;
        }
        if(height >= 0 && height <= 300){
            this.height = height;
        }else{
            this.height = -1;
        }
        if(weight >= 0.5 && weight <= 500){
            this.weight = weight;
        }else{
            this.weight = -1;
        }
        this.bloodGroup = bloodGroup;
        this.phoneNumber = phoneNumber;
    }

    public int getId(){
        return this.id;
    }

    public String getName(){
        return this.name;
    }

    public int getBirthYear() {
        if(birthYear >= 1900 && birthYear <= 2026){
            return this.birthYear;
        }else{
            return -1;
        }
    }

    public double getHeight(){
        return this.height;
    }

    public double getWeight(){
        return this.weight;
    }

    public int getAge(int currentYear){
        if(currentYear > birthYear);
        return currentYear - birthYear;
    }

    public String getBloodGroup(){
        return this.bloodGroup;
    }

    public String getPhoneNumber(){
        return this.phoneNumber;
    }

    //BMI
    public double getBMI(){
        double heightInMeters = height / 100.0;
        return weight / (heightInMeters * heightInMeters);
    }

    public String getDetails(int currentYear) {
        return "Patient Name: " + name + "\n" +
                "Patient Age: " + getAge(currentYear) + "\n" +
                "Patient Height (cm): " + height + "\n" +
                "Patient Weight (kg): " + weight+ "\n" +
                "Blood Group: " + bloodGroup + "\n" +
                "Phone Number: " + phoneNumber;
    }
}
