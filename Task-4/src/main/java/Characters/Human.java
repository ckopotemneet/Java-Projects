package Characters;
public class Human extends Hero
{
  public Human(String ras, int age, int lvl)
  {
    super(ras,age,lvl);
    setIntelligence(getIntelligence() + 10);
  }


    //Переопределяет метод родительского класса и выводит информацию о расе и бонусе
  @Override
  public void showInfo()
  {
    System.out.println("Расса - человек");
    System.out.println("Бонусные хар-ки - 10 интеллекта");
    super.showInfo();
  }



    //1 Скилл + 5 инты
  public void humanSkillOne()
  {
    System.out.println("*Убежище*");
    setIntelligence(getIntelligence() + 5);
  }
}
