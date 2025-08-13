public class SpeedingFines extends Fine{

    super ( String names, String; speed);

    @Override
    public String getNames() {
        return names;
    }

    @Override
    public String getSpeed() {
        return super.getSpeed();
    }

    @Override
    public void PrintFine() {
        System.out.println("*********************" );
        System.out.println("Person: " + getNames());
        System.out.println("speed: " + getSpeed());
        }
    }

