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
      try
      {
        list = randlist(list, n, sc);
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
            Получает на вход AL - list | n - кол-во элементов | Получает сканер

            вовзращает AL заполненный случайными числами 
          */
  public static ArrayList<Double> randlist(ArrayList<Double> list,int n,Scanner sc)
  {
    System.out.println("нижняя граница диапзона:");
    Double min = sc.nextDouble();

    System.out.println("верхняя граница диапазона:");
    Double max = sc.nextDouble();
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
        // Метод, где пользователь сам вводит значения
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
  // Получает AL (list)
  // Ничего не возвращает, записывает AL в указанный фйл
 // public static void fileExport(ArrayList<Double> list) throws IOException
 // {
  //  System.out.print("Введите путь для сохранения файла(например -processingFiles/outputnumbers.txt) :" );
   // Scanner in = new Scanner(System.in);
   // String fileName = in.nextLine();
  //  FileWriter file = new FileWriter(fileName);
  //  file.write(list.toString());
  //  file.close();
 // }
// Запись ArrayList в текстовый файл по указанному пути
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
      //Метод записывает значения в бинарник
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

  
    //Метод считывает значения из бинарного файла
    // Ничего не получает, в ходе выполнения метода - запрашивает расположение файла, затем считывает bin Double
    // Возвращает AL list 
//  public static ArrayList<Double> outputBitFile() throws IOException
//  {
//    ArrayList<Double> list = new ArrayList<>();
//    
//    System.out.print("Введите путь к файлу(например -processingFiles/outputbinary.bin) :" );
//    Scanner ins = new Scanner(System.in);
//    String fileName = ins.nextLine();
//    try (DataInputStream in = new DataInputStream(new FileInputStream(fileName)))
//    {
//      while (true)
//      {
//        list.add(in.readDouble());
//      }
//    }
//    catch (EOFException e)
//    {
//      return list;
//    }
//  }
//}
// Запись ArrayList в бинарный файл по указанному пути
  public static void inputBitFile(ArrayList<Double> list, String fileName) throws IOException
  {
    try (DataOutputStream out = new DataOutputStream(new FileOutputStream(fileName)))
    {
      for (int i = 0; i < list.size(); i++)
      {
        out.writeDouble(list.get(i));
      }
    }
  }
