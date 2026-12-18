package BasicProblemSolving.java;

class Encapsulation {
    private String name = "Sita";
    private int age = 25;

    public String getName(){
        return this.name;
    }
    public void setName(String name){
       if(name != null && !name.isEmpty()){
           this.name = name;
       }
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if(age > 0) {
            this.age = age;
        }
    }
}
