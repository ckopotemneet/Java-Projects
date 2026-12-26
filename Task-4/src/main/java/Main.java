import Characters.*;
public class Main
{
  public static void main(String args[])
  {

    // Создание объектов дочерних классов через ссылку родительского класса
    // Эльф Амнезия
    Hero persona1 = new Elf("Amneseaa",20,2);
    System.out.println(persona1.getIntelligence());
    persona1.showInfo();
    System.out.println("\n\n");




    // Огр Карабеска
    Hero persona2 = new Ogr("Karabeska",20,2);
    System.out.println(persona2.getAgility());
    persona2.showInfo();
    System.out.println("\n\n");



      //Теперь попробуем вызвать метод humanSkillOne - из Human.java <- он является дочерним классом Hero.java
      // 1.Hero persona3 = new Human(...);
      // 2.persona3.humanSkillOne(); 
      //Через ссылку Hero вызвать humanSkillOne нельзя, так как этого метода нет в родительском классе, поэтому, мы вынуждены создавать
      // Human, а не Hero, чтобы пользоваться его умениями, чтобы это исправить нужно привести ссылку (см.ниже)
    // Человек Барбариска
    Human persona3 = new Human("Barbariska", 40, 10);
    persona3.showInfo();
    persona3.humanSkillOne();
    System.out.println("\n\n");




    // Взаимодействие объектов эльф атакует огра
    persona1.attack(persona2);
    System.out.println("\n\n");




    // Вызов уникального метода через дочерний тип
    Elf elf = new Elf("Kyoto", 100, 5);
    elf.elfSkillOne();
    System.out.println(elf.getAgility());
    System.out.println("\n\n");
    




    Hero persona4 = new Elf("Telemazer", 20, 3);
    if (persona4 instanceof Elf) // Проверяем действительно ли объект является эльфом
    {
      Elf elf2 = (Elf) persona4; // Приводим ссылку Hero к типу Elf
      elf2.elfSkillOne();
      System.out.println(elf2.getAgility());
    }




    
    // Создаём массив объектов разных дочерних классов
     System.out.println("Динамический полиморфизм");
     Hero[] heroes = {
                     new Elf("MachoMan", 100, 10),
                     new Human("YolonaOss", 40, 10),
                     new Ogr("Mavour", 50, 10)
                     };
     for (int i = 0; i < heroes.length; i++)
     {
       heroes[i].showInfo();
       System.out.println();
     }  
  }
}
