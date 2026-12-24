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

    // Огр Карабеска
    Hero persona2 = new Ogr("Karabeska",20,2);
    System.out.println(persona2.getAgility());
    persona2.showInfo();

    
    // Человек Барбариска
    Hero persona3 = new Human("Barbariska", 40, 10);
    persona3.showInfo();
    persona3.humanSkillOne(); //Через ссылку Hero вызвать humanSkillOne нельзя, так как этого метода нет в родительском классе



    // Взаимодействие объектов эльф атакует огра
    persona1.attack(persona2);


    // Вызов уникального метода через дочерний тип
    Elf elf = new Elf("Kyoto", 100, 5);
    elf.elfSkillOne();
    
  }
}
