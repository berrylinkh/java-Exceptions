package problem;

public class Problem {
    private String name;
    private String description;
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
//    defualt constructor
    problem(){}

    private String description;
    private ProblemType type;
    private boolean isSolved;

    public problem (String, ProblemType){
    }
    public problem (name:String, type:ProblemType){
    }
    public problem (){
    }
    public problem (String){
    }
    public problem (ProblemType){
    }

}
