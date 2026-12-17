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
                        "[txt] [путь_к_файлу] <k> -> чтение текстового файла\n" +
                        "Путь к файлу обязателен, k - необязательный аргумент (по умолчанию 5)\n"+
                        "[BIN] - Чтенине бинарника"+
                        "[BIN] [путь_к_файлу] [k] -> чтение бинарного файла\n";
                          
  public static void main(String[] args)
  {
    if (args.length == 0)
    {
      interactive();
    } //TXT обработка классических массивов
    else if (args[0].equalsIgnoreCase("txt"))
    {
    try
    {
      if (args.length < 2 || args.length > 3)
      {
        throw new IllegalArgumentException("Укажите путь к файлу и количество элементов в строке");
      }
        // args[1] — путь к входному файлу
        // args[2] — количество элементов в строке
      String fileName = args[1];
      int k = args.length == 3 ? Integer.parseInt(args[2]) : 5;
      if (k <= 0)
      {
        throw new IllegalArgumentException("Количество элементов в строке должно быть больше нуля");
      }
    //ArrayList<Double> list = Procedure.fileImport(fileName);
   // Procedure.showMassive(list, k);
      double[] array = Procedure.fileImportArray(fileName);
      Procedure.showMassive(array, k);
      System.out.printf("%nРезультат математической функции = %.2f%n",
      Nations.firstTask(array));
      }
      catch (IOException | IllegalArgumentException e)
      {
        System.out.println("Ошибка: " + e.getMessage());
      }
    }


    
            //Выводим help на экран
    else if(args[0].equalsIgnoreCase("--help"))
    {
      System.out.printf(HELP);
    }


      // обработка BIN ARGS
    else if (args[0].equalsIgnoreCase("BIN"))
    {
      try
      {
        if (args.length != 3)
        {
          throw new IllegalArgumentException("Укажите путь к бинарному файлу и колво элементов вывода");
        }
        String fileName = args[1];
        int k = Integer.parseInt(args[2]);
		    if (k <= 0)
        {
          throw new IllegalArgumentException("Количество элементов должно быть > нуля");
        }
        ArrayList<Double> list = Procedure.outputBitFile(fileName);
        Procedure.showMassive(list, k);
        System.out.printf("%nРезультат: %.2f%n", Nations.firstTask(list));
      }
      catch (IOException | IllegalArgumentException e)
      {
        System.out.println("Ошибка чтения бинарного файла: " + e.getMessage());
      }
    }      


        //Если не подходит не один из выше указанных аргументов, проверяем что пользователь ввёл не ерунду>подсказываем --help, если же всё корректно - идём обрабатывать аргументы
        // командной строки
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
     sc.nextLine();
     Procedure.showMassive(list,k);
     System.out.printf("%nРезультат математической функции - %.2f%n",Nations.firstTask(list));
     try
     {
       System.out.print("Введите путь для сохранения файла: ");
       String fileName = sc.nextLine();
       Procedure.fileExport(list, fileName);
     }
     catch(IOException e)
     {
       System.out.println("Ошибка записи" +e.getMessage());
     }
	     try
       {
         System.out.print("Введите путь для бинарного файла: ");
         String binaryName = sc.nextLine();
         Procedure.inputBitFile(list, binaryName);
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
          System.out.print("Введите путь для бинарного файла: ");
          String binaryName = sc.nextLine();
          Procedure.inputBitFile(list, binaryName);
          System.out.println("Бинарный файл успешно создан!");
        }
        catch (IOException e)
        {
          System.out.println("Ошибка записи: " + e.getMessage());
        } 
    }
}
