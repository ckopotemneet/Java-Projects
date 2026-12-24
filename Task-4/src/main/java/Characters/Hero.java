package Characters;
public class Hero
{
  private String name;
  private int age;
  private int lvl;
  private int intelligence;
  private int agility;
  private int strength;
  private int hp;

  public Hero(String name, int age, int lvl)
  {
    this.name = name;
    this.age = age;
    this.lvl = lvl;
    this.intelligence=10;
    this.agility= 10;
    this.strength=10;
    this.hp = 100 + lvl * 10 + (age / 10) * 5; // Базовое здоровье 100 + каждый уровень персонаж получает +10 здоровья + каждые 10 лет возраста получает +5 здоровья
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

  public void setAgility(int agility)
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
    System.out.println("Hp -" + hp);
  }



  public void attack(Hero enemy)
  {
    int damage = 1 + getStrength() / 10 + getAgility() / 10 + getIntelligence() / 10;
    enemy.hp -= damage;
    if (enemy.hp < 0)
    {
      enemy.hp = 0;
    }

    System.out.println(getName() + " атаковал " + enemy.getName());
    System.out.println("Осталось здоровья: " + enemy.hp);
    }
                
   
}
