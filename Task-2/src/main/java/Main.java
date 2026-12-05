import java.util.Scanner;
import java.util.ArrayList;
import processing.Procedure;
import math.Nations;
import java.io.IOException;
public class Main
{
  private static final String HELP =
                        "[n] [yes|no] [k] \n " +
                        "Программа умеет работать с элементами командной строки \n" +
                        "1(n) элеметом указывается кол-во элементов массива\n" +
                        "2(yes|no) элеметов указывается слово yes/no (без учета регистра)," +
                        "которое отвечает за заполнение массива случайными значениями\n" +
                        "3(k) элеметом указывается количесто символов, которое вы хотите увидеть\n" +
                        "+Extra значения\n" +
                        "[txt] <k> -> программа начнет считывать файл inputnumbers.txt\n" +
                        "Можно добавить вторым аргументом <k> - чтобы сразу указать по сколько символов в строке отображать вывод\n" +
                        "[txt] без <k> -> программа запросит значение\n" +
                        "[BIN] - Чтенине бинарника";
                          
  public static void main(String[] args)
  {
    if (args.length == 0)
    {
      interactive();
    }
    else if(args[0].equals("txt"))
    {
      try
      {
        if (args.length >= 2 && !args[1].isEmpty())
        {
          Procedure.showMassive(Procedure.fileImport(), Integer.parseInt(args[1]));
          System.out.printf("\nРезультат математической функции = %.2f",
          Nations.firstTask(Procedure.fileImport()));
        }
        else
        {
          System.out.print("Сколько значений в строке вы хотите увидеть?");
          Scanner sc = new Scanner(System.in);
          int k = sc.nextInt();

          Procedure.showMassive(Procedure.fileImport(), k);
          System.out.printf("%n", Nations.firstTask(Procedure.fileImport()));
        }
      }
      catch (IOException e)
      {
        System.out.println("Ошибка чтения: " + e.getMessage());
      }
    }
    
    
    else if(args[0].equalsIgnoreCase("--help"))
    {
      System.out.printf(HELP);
    }
    else if (args[0].equalsIgnoreCase("BIN"))
    {
      try
      {
        ArrayList<Double> list = Procedure.outputBitFile();
        Procedure.showMassive(list, 10);
        System.out.printf("%nРезультат: %.2f%n", Nations.firstTask(list));
      }
      catch (IOException e)
      {
        System.out.println("Ошибка чтения бинарного файла: " + e.getMessage());
      }
    }      
        
    else 
    {
      if (args.length < 3 || args.length > 3 || !(!args[0].isEmpty() && (args[1].equalsIgnoreCase("yes") || args[1].equalsIgnoreCase("no") || args[1].equalsIgnoreCase("y")
      || args[1].equalsIgnoreCase("n")) && args.length <= 3 ))
      {
        System.out.println("Некорректный ввод аргументов, используйте --help");
        return;
      }
      else
      {
        argsCom(args);
      }
    }
  }

    
    //Вызов программы без аргументов
    public static void interactive()
    {
     int n;
     String o;
     System.out.print("Введите n:");
     Scanner sc = new Scanner(System.in);
     n = sc.nextInt();
     sc.nextLine();
     System.out.print("Хотите чтобы массив заполнился случайными числами? [Yes/No]: ");
     o = sc.nextLine();
  
     ArrayList<Double> list = new ArrayList<>();
     list = Procedure.createarraylist(n,o,sc);
      
     System.out.print("Сколько значений в строке вы хотите увидеть? ");
     int k;
     k = sc.nextInt(); 
     Procedure.showMassive(list,k);
     System.out.printf("%nРезультат математической функции - %.2f%n",Nations.firstTask(list));
     try
     {
       Procedure.fileExport(list);
     }
     catch(IOException e)
     {
       System.out.println("Ошибка записи" +e.getMessage());
     }
	     try
       {
         Procedure.inputBitFile(list);
         System.out.println("Бинарный файл успешно создан!");
       }
       catch (IOException e)
       {
         System.out.println("Ошибка записи: " + e.getMessage());
       } 
    }

    //Обработка аргументов командной строки
    public static void argsCom(String[] args)
    {
      int n,k;
      String o;
      ArrayList<Double> list = new ArrayList<>();
      Scanner sc = new Scanner(System.in);
      n = Integer.parseInt(args[0]);
      o = args[1];
      k = Integer.parseInt(args[2]);
      list = Procedure.createarraylist(n,o,sc);
      Procedure.showMassive(list,k);   
      System.out.printf("%nРезультат математической функции - %.2f%n",Nations.firstTask(list));
        try
        {
          Procedure.inputBitFile(list);
          System.out.println("Бинарный файл успешно создан!");
        }
        catch (IOException e)
        {
          System.out.println("Ошибка записи: " + e.getMessage());
        } 
    }
}
