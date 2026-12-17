package math;
 
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

class firstTaskTest
{
  @Test
  @DisplayName("Проверка firstTaskTest ( 2(An1+ An2 + An...)^2 )")
  void testSum3()
  {
    double results = Nations.firstTask(new ArrayList<>(List.of(3.45,42.14,53.0)));
    assertEquals(19439.9762,results,0.0000001); // При 3 45  42 14 и 53 0, firstTask должен вернуть 19439.9762 +- 0.0000001
  }
  @Test
  @DisplayName("Проверка firstTaskTest ( 2(An1+ An2 + An...)^2 ) с 8 значениями")
  void testSum8()
  {
    double results = Nations.firstTask(new ArrayList<>(List.of(5123.1,83566.214,214214.231,9999.7,935295.0,5235322.0,665.5776,1.0)));
    assertEquals(84089357500758.97,results, 0.00001);
  }
  @Test
  @DisplayName("Проверка firstTaskTest ( 2(An1+ An2 + An...)^2 ) с 12 значениями")
  void testSum12()
  {
    double results = Nations.firstTask(new ArrayList<>(List.of(423.1,5266.214,214214.231,9999.7,295.0,5235322.0,665.5776,1.0,9999.0,11231.1,10.22222,844.77)));
    assertEquals(60242257222003.98,results, 0.00001);
  }
} 
