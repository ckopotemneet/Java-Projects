package Characters;
public class Elf extends Hero
{
  public Elf(String ras,int age, int lvl)
  {
    super(ras,age,lvl);
    setAgility(getAgility()+15);
  }


  @Override
  public void showInfo()
  {
    super.showInfo();
    System.out.println("Расса Эльф");
    System.out.println("Бонусная ловкость: 15 ед.");
    System.out.println("Интеллект - " + getInteligence());
    System.out.println("Ловкость: " + getAgility());
  } 
}
