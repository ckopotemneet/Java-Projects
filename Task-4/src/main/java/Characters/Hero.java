package Characters;


// Описание игрового героя
public class Hero
{
  private String name; // Имя персонажа
  private int age; // Возраст персонажа
  private int lvl;  //Лвл
  private int intelligence; // Интеллект
  private int agility;  // Ловкость
  private int strength;  // Сила
  private int hp;  // хп


      // Конструктор создаёт персонажа с заданным именем, возрастом и уровнем
  public Hero(String name, int age, int lvl)
  {
    this.name = name; 
    this.age = age;  
    this.lvl = lvl;

    // Начальные характеристики любого персонажа
    this.intelligence=10; 
    this.agility= 10; 
    this.strength=10;
    this.hp = 100 + lvl * 10 + (age / 10) * 5; // Базовое здоровье 100 + каждый уровень персонаж получает +10 здоровья + каждые 10 лет возраста получает +5 здоровья
  }




    // Геттеры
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





        //Сетеры нужны для безопасного изменения данных определённых данных. Контроль над тем, какие значения можно записывать в поле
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



        //Метод для вывода полной информации персонажа
  public void showInfo()
  {

    System.out.println("Имя персонажа - "+name);
    System.out.println("lvl -"+lvl);
    System.out.println("Возраст -"+ age);
    System.out.println("Сила - " + strength + " Ловскость - " + agility + " Интеллект - " + intelligence);
    System.out.println("Hp -" + hp);
  }


          // Метод атаки другого персонажа
          //
          // Получает enemy типа Hero
  public void attack(Hero enemy)
  {
    // Расчёт урона на основе характеристик атакующего
    int damage = 1 + getStrength() / 10 + getAgility() / 10 + getIntelligence() / 10; // Базовый урон 1 + все характеристики/10
    enemy.hp -= damage;  // Уменьшение хп
    if (enemy.hp <= 0)
    {
      enemy.hp = 0;
      System.out.println(enemy.getName() + "Погиб");
    }

    System.out.println(getName() + " атаковал " + enemy.getName());
    System.out.println("Осталось здоровья: " + enemy.hp);
    }
                
   
}
