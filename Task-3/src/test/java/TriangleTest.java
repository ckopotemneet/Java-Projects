import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;
public class TriangleTest
{

    @Test
    @DisplayName("Проверка геттера A")
    public void testGetA()
    {
      Triangle triangle = new Triangle(3, 4, 5);
      assertEquals(3, triangle.getA());
    }

    @Test
    @DisplayName("Проверка периметра")
    public void testPerimeter()
    {
      Triangle triangle = new Triangle(3, 4, 5);
      assertEquals(12, triangle.perimeter());
    }
    
    @Test
    @DisplayName("Проверка Плоазди")
    public void testArea()
    {
      Triangle triangle = new Triangle(3, 4, 5);
      assertEquals(6, triangle.areaS());
      Triangle triangle1 = new Triangle(5,12,13);
      assertEquals(30, triangle1.areaS());
      Triangle triangle2 = new Triangle(7,24,25);
      assertEquals(84, triangle2.areaS());
    }

    @Test
    @DisplayName("Проверка сравнивания")
    public void testComparisonS()  
    {
      Triangle first = new Triangle(3, 4, 5);
      Triangle second = new Triangle(5, 6, 7);
      assertTrue(second.comparisonS(first));

      Triangle a = new Triangle(5,12,13);
      Triangle b = new Triangle(7,24,25);
      assertFalse(a.comparisonS(b));
    }

}
