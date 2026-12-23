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
    

    for (int i = 0; i < tapochki.length ; i++ )
    {
      tapochki[i] = new Boots(random.nextInt(10));
    }

      //Динамический массив (AL)
    ArrayList<Boots> list = new ArrayList<>(); // Создание массива ботинков
    for(int i = 0; i < 5; i++)
    {
      list.add(new Boots(random.nextInt(10)));
      System.out.println(list.get(i));
    }


      //Вывод

    System.out.println(link);
    System.out.println(tapok);

  
  }
}
