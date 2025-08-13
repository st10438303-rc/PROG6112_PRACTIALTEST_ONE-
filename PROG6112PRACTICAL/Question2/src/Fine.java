public abstract class Fine implements iFine {
    public String names;
    public String speed;

    public Fine( String names, String Speed){
        this.names= names;
        this.speed = speed;
    }

    public String getNames() {
        return names;
    }
    public String getSpeed(){
        return speed;
    }

    @Override
    public void PrintFine() {

    }
}
