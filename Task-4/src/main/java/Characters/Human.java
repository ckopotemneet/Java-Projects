package Characters;
public class Human extends Hero
{
  public Human(String ras, int age, int lvl)
  {
    super(ras,age,lvl,20,10,10);
  }

  public void lvlupbonus()
  {
    if (this.getAge() > 16) ;
  }
}
