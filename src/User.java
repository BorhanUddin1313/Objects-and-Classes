public class User{
    private String name;
    private int age;
    private int creditNum;
    private String email;
    private boolean canVote;

    User(){
    }

    @Override
    public String toString(){
        return "name: "+name +
                "\nAge: " + age+
                "\nCredit card Number: " + creditNum +
                "\nEmail: " +email +
                "\nCan vote?: "+canVote;
    }

    User(String name, int age, int creditNum, String email){
        this.name=name;
        setAge(age);
        this.creditNum=creditNum;
        setEmail(email);
        this.canVote=(age>=18);
    }



    /// Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age){
        if(age<=0){
            throw new IllegalArgumentException("age can not be negative or 0");
        }
        this.age=age;
        this.canVote=(age>=18);
    }

    public void setCanVote(boolean canVote){
        this.canVote=canVote;
    }

    public void setCreditNum(int creditNum){
        this.creditNum=creditNum;
    }

    public void setEmail(String email){
        validateEmail(email);
        this.email=email;
    }

    private void validateEmail(String email) {
        if (email == null || email.equals(" ")) {
            throw new IllegalArgumentException("Not a the correct format");
        }
        if (!email.contains("@")) {
            throw new IllegalArgumentException("Not a the correct format");
        }
        if (!(email.contains(".com") || email.contains(".edu") || email.contains("gov"))) {
            throw new IllegalArgumentException("Not a the correct format");
        }
    }



    /// getters
    public boolean isCanVote(){return canVote;}

    public String getName(){return name;}

    public int getAge(){return age;}

    public int getCreditNum(){return creditNum;}

    public String getEmail(){return email;}







}
