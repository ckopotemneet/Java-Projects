package Characters;
public class Ogr extends Hero
{
  public Ogr(String name, int age, int lvl)  
  {
    super(name,age,lvl);
    setStrength(getStrength()+ 15);
  }




   //Переопределяет метод родительского класса и выводит информацию о расе и бонусе
  @Override
  public void showInfo()
  {
    System.out.println("Расса Огр");
    System.out.println("Бонусные хар-ки: 15ed.Силы");
    super.showInfo();
  }

      // Первый скилл огра + 5 к силе
  public void ogrSkillOne()
  {
    System.out.println("*Обрыв повреждений*");
    setStrength(getStrength()+5);
  }
}
