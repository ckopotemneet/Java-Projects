package Characters;
public class Hero
{
  private String name;
  private int age;
  private int lvl;
  private int intelligence;
  private int agility;
  private int strength;

  public Hero(String name, int age, int lvl)
  {
    this.name = name;
    this.age = age;
    this.lvl = lvl;
    this.intelligence=10;
    this.agility= 10;
    this.strength=10;
  }

  public String getName()
  {
    return name;
  }

  public int getAge()
  {
    return age;
  }

  public int getLvl()
  {
    return lvl;
  }

  public int getIntelligence()
  {
    return intelligence;
  }

  public int getAgility()
  {
    return agility;
  }

  public int getStrength()
  {
    return strength;
  }






  public void setName(String name)
  {
    this.name = name;
  }

  public void setAge(int age)
  {
    this.age = age;
  }

  public void setLvl(int lvl)
  {
    this.lvl=lvl;
  }

  public void setIntelligence(int intelligence)
  {
    this.intelligence = intelligence;
  }

  public void setagility(int agility)
  {
    this.agility=agility;
  }

  public void setStrength(int strength)
  {
    this.strength=strength;
  }

  public void showInfo()
  {

    System.out.println("Имя персонажа - "+name);
    System.out.println("lvl -"+lvl);
    System.out.println("Возраст -"+ age);
    System.out.println("Сила - " + strength + " Ловскость - " + agility + " Интеллект - " + intelligence);
  }  
}
