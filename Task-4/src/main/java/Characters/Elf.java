package Characters;
public class Elf extends Hero
{
  public Elf(String ras,int age, int lvl)
  {
    super(ras,age,lvl);
    setAgility(getAgility()+15);
  }

                //Переназначение метода
  @Override
  public void showInfo()
  {
    super.showInfo();
    System.out.println("Расса Эльф");
    System.out.println("Бонусная ловкость: 15 ед.");
  }

        //1 скилл Ельфа, даёт +5 ловкости
  public void elfSkillOne()
  {
    System.out.println("*Туманный шаг*");
    System.out.println("Ловкость увеличена на 5 ед");
    setAgility(getAgility() + 5);
  } 
}
