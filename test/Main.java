import java.util.ArrayList;
import java.util.Random;

public class Main
{
  public static void main(String[] args)
  {
    Boots link; //Ссылка создание 

    //Создание тапка
    Boots tapok = new Boots(42);

    link = tapok; // Присваиваивание ссылки




    
        //Классический массив из обектов ботинков
    Boots[] tapochki = new Boots[5];
    Random random = new Random();
    
    System.out.println("Классический массив");
    for (int i = 0; i < tapochki.length ; i++ )
    {
      tapochki[i] = new Boots(random.nextInt(10) + 35);
      System.out.println(tapochki[i]);
    }


    

      //Динамический массив (AL)
    ArrayList<Boots> list = new ArrayList<>(); // Создание массива ботинков

    System.out.println("\n\n\n\nДинамический массив");
    for(int i = 0; i < 5; i++)
    {
      list.add(new Boots(random.nextInt(10) + 35));
      System.out.println(list.get(i));
    }




      //Вывод линков

    System.out.println("LINk" +link);
    System.out.println("LINK" +tapok);

  
  }
}
