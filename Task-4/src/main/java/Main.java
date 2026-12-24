import Characters.*;
public class Main
{
  public static void main(String args[])
  {
    Hero persona1 = new Elf("Amneseaa",20,2);
    System.out.println(persona1.getIntelligence());
    persona1.showInfo();

    
    Hero persona2 = new Ogr("Karabeska",20,2);
    System.out.println(persona2.getAgility());
    persona2.showInfo();

    Hero persona3 = new Human("Barbariska", 40, 10);
    persona3.showInfo();


    persona1.attack(persona2);
  }
}
