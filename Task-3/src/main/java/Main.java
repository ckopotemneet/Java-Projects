import java.util.ArrayList;
import java.io.PrintWriter;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;
public class Main
{
  public static void main(String[] args) throws IOException
  {
    // Создание объекта 
    Triangle tripple = new Triangle(3,4,5);

    
     // Берем A
    System.out.println("A ="+tripple.getA());

    
    // В перменную temka - записываем периметр
    double temka = tripple.perimeter();
    System.out.println("Пермиетр ="+temka);

    
    // В переменную temka - записываем площадь
    temka = tripple.areaS();
    System.out.println("Площадь ="+temka);

    
    // Создаем ещё один треугольник
    Triangle telemazer = new Triangle(4,2,5);
    // Сравниваем треугольники
    if(tripple.comparisonP(telemazer))
    {
      System.out.println("Первый триангл > Второго триангла");
    }
    else
    {
      System.out.println("Первый триангл < Второго триангла");
    }


    
    // Создание массива объектов
    Triangle[] Triangles = new Triangle[3];
    Triangles[0] = new Triangle(19,23,17);
    Triangles[1] = new Triangle(14,9,10);
    Triangles[2] = new Triangle(13,6,8);
    System.out.println(Triangles[1].getA());

    for (int i = 0; i < Triangles.length; i++)
    {
      System.out.println("Треугольник№" +( i+1));
      System.out.println("Площадь:" + Triangles[i].areaS());
      System.out.println("Пермиетр:\n"+ Triangles[i].perimeter());
    }



          //Обработка ArrayList-а
    System.out.println("\n\n\n\n\n Обработка ArrayList");
    ArrayList<Triangle> list = new ArrayList<>();
    list.ensureCapacity(5); //заранее выделям внутреннюю память под определённое количество элементов
    list.add(new Triangle(3, 4, 5));
    list.add(new Triangle(5, 6, 7));
    list.add(new Triangle(8, 9, 10));
          // Обращаемся к объектам AL и получаем площадь + пермиетр
    System.out.println("Площадь первого: " + list.get(0).areaS());
    System.out.println("Периметр второго: " + list.get(1).perimeter());
    for (int i = 0; i < list.size(); i++)
    {
      System.out.println("треугольник №" + (i + 1));
      System.out.println("Площадь: " + list.get(i).areaS());
      System.out.println("Периметр: " + list.get(i).perimeter());
    }



          // Обработка записи и чтения (добровольцем служит AL выше)
                          // ЗАПИСЬ
    Scanner input = new Scanner(System.in); //-\
    System.out.println("название файла:");  //  --> Название файла в который записываем ABС треугольника через пробел
    String fileName = input.nextLine();     //-/

    PrintWriter writer = new PrintWriter(fileName);
    for (int i = 0; i < list.size(); i++)
    {
      writer.println(list.get(i).getA() + " "+ list.get(i).getB() + " "+ list.get(i).getC());
    }
    writer.close();


  
                         //Чтение из файла
    ArrayList<Triangle> loaded = new ArrayList<>(); //Новый AL
    System.out.println("Введите путь к файлу:"); 
    String fileWay = input.nextLine();  //Читаем путь
    
    Scanner scanner = new Scanner(new File(fileWay)); // Создаем сканер файла
    while (scanner.hasNextDouble())
    {
      double a = scanner.nextDouble();
      double b = scanner.nextDouble();
      double c = scanner.nextDouble();

      loaded.add(new Triangle(a, b, c));
    }
    scanner.close();

          //вывод прочитанных треугольников
    for (int i = 0; i < loaded.size(); i++)
    {
      System.out.println("Треугольник №" + (i + 1));
      System.out.println("Сторона A: " + loaded.get(i).getA());
      System.out.println("Сторона B: " + loaded.get(i).getB());
      System.out.println("Сторона C: " + loaded.get(i).getC());
      System.out.println("Периметр: " + loaded.get(i).perimeter());
      System.out.println("Площадь: " + loaded.get(i).areaS());
    }      
  }
}
