package math;
import java.util.ArrayList;
import java.math.BigDecimal;


            // Обработка математической функции через ArrayList
            // Получает array Dobule
            // Вовзращает a*a (multiply)  FalueOf(2) <- создание числа типа BigDecimal  doubleValue - переводим bigDecimal в double
public class Nations
{
  public static double firstTask(ArrayList<Double> list)
  {
    BigDecimal a = BigDecimal.ZERO;
      for (int i = 0; i < list.size(); i++)
      {
        a = a.add(BigDecimal.valueOf(list.get(i)));
      }

  return a.multiply(a).multiply(BigDecimal.valueOf(2)).doubleValue(); 
  }


            // Обработка математической функции через классический массив
            // Получает array Dobule
            // Вовзращает a*a (multiply)  FalueOf(2) <- создание числа типа BigDecimal  doubleValue - переводим bigDecimal в double
  public static double firstTask(double[] array)
  {
    BigDecimal a = BigDecimal.ZERO;
    for (int i = 0; i < array.length; i++)
    {
      a = a.add(BigDecimal.valueOf(array[i]));
    }
    return a.multiply(a).multiply(BigDecimal.valueOf(2)).doubleValue();
  }
}



