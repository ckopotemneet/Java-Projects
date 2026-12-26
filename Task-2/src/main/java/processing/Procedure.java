package processing;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.*;

public class Procedure
{


  /* Создание динамического массива
     Принимает n кол-во элементов массива | i ожидает yes/y/k | получает сканер     
     Возвращает ArrayList заполненный случайными эллементами / пользователь вводит интерактивно
  */ 
  public static ArrayList<Double> createarraylist(int n, String i, Scanner sc )
  {
    ArrayList<Double> list = new ArrayList<>();
    if (i.equalsIgnoreCase("yes") || i.equalsIgnoreCase("y") || i.equalsIgnoreCase("k"))
    {
      double min = 0;
      double max = 100;
      System.out.println("Задать диапазон? (yes/no):");
      String answer = sc.next();

      if (answer.equalsIgnoreCase("yes"))
      {
        System.out.println("Нижняя граница диапазона:");
        min = sc.nextDouble();

        System.out.println("Верхняя граница диапазона:");
        max = sc.nextDouble();
      }

      
      try
      {
        list = randlist(list, n, min,max);
        
      }
      catch(IllegalArgumentException e)
      {
        System.out.println("Rand Error" + e.getMessage());
      }
    }   
    else
    {
      list = setlist(list, n, sc);
    }
  return list;
  }


  
          /*Mетод заполняет ArrayList случайными числами
            Получает на вход AL - list | n - кол-во элементов | Получает сканер | Получает верх(max) и ниж (min) границу диапазона случайных чисел
            вовзращает AL заполненный случайными числами 
          */
  public static ArrayList<Double> randlist(ArrayList<Double> list,int n,double min, double max)
  {
    if (min >= max)
    {
      throw new IllegalArgumentException("Нижняя граница >= верхней границы");
    }
    Random rand = new Random();
    for (int i = 0; i < n ; i ++)
    {
      list.add(min + rand.nextDouble() * (max - min));
    }
  return list; 
  }


  
        // Метод, где пользователь сам вводит значения элементов  массива list
        // Получает AL | n - кол-во элементов AL | Получает сканер
        // Возвращает заполненный пользователем AL 
  public static ArrayList<Double> setlist(ArrayList<Double> list, int n, Scanner sc)
  {
    for (int i = 0; i < n; i++)
    {
      System.out.print("Введите " + (i+1) + " элемент массива");
      list.add(sc.nextDouble());
    }
  return list;
  }



      //Публичный метод, ничего не возвращает, выводит на экран по n элементов
      // Получает AL | n - получает длинну переноса каретки
      // Ничего не возвращает, выводит массив на экрн 
  public static void showMassive(ArrayList<Double> list,int n)
  {
    for (int i = 0; i < list.size() ; i++)
    {
      if (i % n == 0)
      {
        System.out.printf("\n%.2f ", list.get(i));
      }
      else
      {   
        System.out.printf("%.2f ",list.get(i));
      }
    }
  }


  // Запись в файл
  // Получает AL (list) и путь к файлу
  // Ничего не возвращает, записывает AL в указанный файл
  public static void fileExport(ArrayList<Double> list, String fileName) throws IOException
  {
    try (FileWriter file = new FileWriter(fileName))
    {
        file.write(list.toString());
    }
  }

  
  // Запись из файла
  // Ничего не получает, в процессе выполнения запрашивает расположение нужного файла, считывает и записывает в list
  // Возвращает AL list
  public static ArrayList<Double> fileImport() throws IOException
  {
    ArrayList<Double> list = new ArrayList<>();
    System.out.print("Введите путь к файлу(например -processingFiles/inputnumbers.txt) :" );
    Scanner in = new Scanner(System.in);
    String fileName = in.nextLine();
    Scanner sc = new Scanner(new File(fileName));
    while(sc.hasNextDouble())
    {
      list.add(sc.nextDouble());
    }
  sc.close();
  return list;
  }


  
      //Чтение текстового файла по указанному пути
      // Принимает путь файла fileName
      // Возвращает AL - заполненный значениям из файла
      // + выбрасывает сключения
      // выбрасывает исключение в случае нечислового значения + файл пуст 
  public static ArrayList<Double> fileImport(String fileName) throws IOException
  {
  ArrayList<Double> list = new ArrayList<>();
  try (Scanner sc = new Scanner(new File(fileName)))
  {
    while (sc.hasNext())
    {
      if (!sc.hasNextDouble())
      {
        throw new IllegalArgumentException("В файле обнаружено нечисловое значение");
      }
    list.add(sc.nextDouble());
    }
  }
  if (list.isEmpty())
  {
    throw new IllegalArgumentException("Файл пуст");
  }
  return list;
  }





  
      //Метод записывает значения в бинарник интерактивно, где пользователь должен будет указать путь
      // Получает AL list, затем записывает в указаный bin файл
      // Ничего не возвращает
  public static void inputBitFile(ArrayList<Double> list) throws IOException
  {
    System.out.print("Введите путь к файлу(например -processingFiles/outputbinary.bin) :" );
    Scanner ins = new Scanner(System.in);
    String fileName = ins.nextLine();
    try (DataOutputStream out = new DataOutputStream(new FileOutputStream(fileName)))
    {
      for (int i = 0; i < list.size(); i++)
      {
        out.writeDouble(list.get(i));
      }
    }
  }




  
          //Считываение данных из бинарника
          // Принимает путь файла fileName, затем проверят, выбрасывая исключения
          // возвращается AL - с значениями типа double
          // Исклчения - файл пуст . файл не найден
   public static ArrayList<Double> outputBitFile(String fileName) throws IOException
  {
    if (fileName == null || fileName.isBlank())
    {
      throw new IllegalArgumentException("Имя файла не может быть пустым");
    }
    File file = new File(fileName);
    if (!file.exists())
    {
      throw new FileNotFoundException("Файл не найден: " + fileName);
    }
    ArrayList<Double> list = new ArrayList<>();
    try (DataInputStream in = new DataInputStream(new FileInputStream(file)))
    {
      while (true)
      {
        list.add(in.readDouble());
      }
    }
    catch (EOFException e)
    {
        // Достигнут конец файла
    }
    if (list.isEmpty())
    {
      throw new IllegalArgumentException("Файл пуст");
    }
    return list;
  }




          // Запись данных в бинарник
          // Принимает путь файла fileName,принимает AL list - который нужно записать, затем проверят, выбрасывая исключения
          // Ничего не возвращает
  public static void inputBitFile(ArrayList<Double> list, String fileName) throws IOException
  {
    if (fileName == null || fileName.isBlank())
    {
      throw new IllegalArgumentException("Имя файла не может быть пустым");
    }
    try (DataOutputStream out = new DataOutputStream(new FileOutputStream(fileName)))
    {
      for (double value : list)
      {
        out.writeDouble(value);
      }
    }
  }
            // Обработка файла через классический массив
            // принимает путь к файлу filename
            // возвращает массив типа double
            // сделаны бросики исключений
  public static double[] fileImportArray(String fileName) throws IOException
  {
    if (fileName == null || fileName.isBlank())
    {
      throw new IllegalArgumentException("Имя файла не может быть пустым");
    }
    File file = new File(fileName);  
    if (!file.exists())
    {
      throw new FileNotFoundException("Файл не найден: " + fileName);
    }
    int count = 0;
    try (Scanner sc = new Scanner(file))
    {
        while (sc.hasNext())
        {
            if (!sc.hasNextDouble())
            {
              throw new IllegalArgumentException("Нечисловое значение в файле");
            }
            sc.nextDouble();
            count++;
        }
    }
    if (count == 0)
    {
      throw new IllegalArgumentException("Файл пуст");
    }
    double[] array = new double[count];
    try (Scanner sc = new Scanner(file))
    {
        for (int i = 0; i < count; i++)
        {
          array[i] = sc.nextDouble();
        }
    }
    return array;
  }


  
          //Вывод классического массива
          // принимает массив типа dble - array и колво элементов в строке n
          // ничего не возвращает
  public static void showMassive(double[] array, int n)
  {
    for (int i = 0; i < array.length; i++)
    {
      if (i % n == 0)
      {
        System.out.printf("\n%.2f ", array[i]);
      }
      else
      {
        System.out.printf("%.2f ", array[i]);
      }
    }
  }
}
