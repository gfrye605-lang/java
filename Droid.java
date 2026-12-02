package javfiles;

public class Droid {
  int batteryLevel;
  String name;
  public static void main(String[] args){
    Droid codey = new Droid("Codey");
    System.out.println(codey.toString());
    codey.performTask("Chores");
    codey.performTask("Dishes");
    System.out.println(codey.energyReport());
  }
  public Droid(String droidName){
    name = droidName;
    batteryLevel = 100;
  }
  public String toString(){
    return ("Hello, I'm the droid: " + name);
  }
  public void performTask(String task){
    System.out.println(name + " is performing task: " + task);
    batteryLevel -= 10;
  }
  public String energyReport() {
    return(name + " is at " + batteryLevel+ "%");
  }
}