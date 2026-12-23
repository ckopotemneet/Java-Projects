package Characters;
public class Elf extends Hero
{
  public Elf(String ras,int age, int lvl)
  {
    super(ras,age,lvl,15,20,10);
  }


  @Override
  public void showInfo()
  {
    super.showInfo();
    System.out.println("Расса Эльф");
    System.out.println("Бонусная ловкость: 10ед. | Бонусный интеллект : 5 ед.");
    System.out.println("Интеллект - "getInteligence());
    System.out.println("Ловкость: " + getAgility());
  } 
}
