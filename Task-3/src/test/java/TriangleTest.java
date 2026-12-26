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

      Triangle c = new Triangle(6, 8, 10);
      Triangle d = new Triangle(3, 4, 5);
      assertTrue(c.comparisonP(d));
      assertFalse(d.comparisonP(c));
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

      Triangle c = new Triangle(6, 8, 10);
      Triangle d = new Triangle(3,4 , 5);

      assertTrue(c.comparisonS(d));
      assertFalse(d.comparisonS(c));
    }





	  @Test
    @DisplayName("Проверка сеттеров")
    public void testSetters()
    {
    Triangle triangle = new Triangle(3, 4, 5);
      triangle.setA(6);
      assertEquals(6, triangle.getA());
      
      triangle.setB(8);
      assertEquals(8, triangle.getB());

      triangle.setC(10);
      assertEquals(10, triangle.getC());
    }



 	  @Test
    @DisplayName("Сравнение периметров")
    public void testComparisonP()
    {
      Triangle first = new Triangle(3, 4, 5);
      Triangle second = new Triangle(5, 12, 13);

      assertTrue(second.comparisonP(first));
      assertFalse(first.comparisonP(second));
    }




    @Test
    @DisplayName("проверка создания треугольников")
    public void testCreate()
    {
      assertDoesNotThrow(   () -> new Triangle(3, 4, 5)   ); // Лямбда-функция - короткая запись действия, которое нужно выполнить без создания отдельного метода
      assertDoesNotThrow(() -> new Triangle(5, 12, 13));     // () - ничего не получаем на вход, ->  выполнить 
      assertDoesNotThrow(() -> new Triangle(7, 24, 25));
    }



    @Test
    @DisplayName("Проверка некорректных сторон")
    public void testInvalidTriangle()
    {
      assertThrows(IllegalArgumentException.class, () -> new Triangle(1, 2, 10));

      assertThrows(IllegalArgumentException.class,() -> new Triangle(0, 4, 5));

      assertThrows(IllegalArgumentException.class,() -> new Triangle(-3, 4, 5));

      assertThrows(IllegalArgumentException.class,() -> new Triangle(1, 1, 2));
    }   

}
