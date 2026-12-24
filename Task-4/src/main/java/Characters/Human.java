package Characters;
public class Human extends Hero
{
  public Human(String ras, int age, int lvl)
  {
    super(ras,age,lvl);
    setStrange(getIntelligence() + 10);
  }
}
