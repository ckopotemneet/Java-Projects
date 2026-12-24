package Characters;
public class Ogr extends Hero
{
  public Ogr(String name, int age, int lvl)  
  {
    super(name,age,lvl);
    setStrength(getStrength()+ 15);
  }

  @Override
  public void showInfo()
  {
    System.out.println("Расса Огр");
    System.out.println("Бонусные хар-ки: 15ed.Силы");
    super.showInfo();
  }


  public void ogrSkillOne()
  {
    System.out.println("*Обрыв повреждений*");
    setStrength(getStrength()+5);
  }
}
