import Hero;
public class Main2
{
  private static final String help ="[Расса] [Возраст] [Уровень] \n" +
                                    "Доступные рассы: | Elf | Human | Ogr |";
  
  public static void main(String args[])
  {
    try
    {
      if (args.length <= 0)
      {
      interactive();
      }

      else if (args.length == 3)
      {
        if ((args[0].ignoreEqualsCase("Elf") || args[0].ignoreEqualsCase("Human") || args[0].ignoreEqualsCase("Ogr")) &&
            args[1] > 0 && args[2] > 0)
        {
          
        }
      }
            //Вывод хелп
      else if (args[0].ignoreEqualsCase("--help"))
      {
        System.out.println(help);
      }
      
      else
      {
        throw new IllegalArgumentExecption("Неправильный ввод аргументов ");
      }
    }
    catch (IllegalArgumentExecption e)
    {
       System.out.println(e.getMassage() + "use --help");
    }



    public static void Elf()
    {
      
    }




    
  }
}
