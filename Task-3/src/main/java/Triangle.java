public class Triangle
{

  //Параметры триангла
  private double a;
  private double b;
  private double c;
  
  public Triangle(double a,double b, double c)
  {
    setA(a);
    setB(b);
    setC(c);
    if (a + b <= c || a + c <= b || b + c <= a)
    {
      throw new IllegalArgumentException("Такой треугольник не может существовать");
    }
  }


    
  public double getA()      // 
  {                            // 
    return a;                    // 
  }
                                     // 
                                        // 
  public double getB()                    //-> гетеры A B C 
  {                                    //
    return b;
  }
                                    //
  
  public double getC()            //   
  {
    return c;                  // 
  }                         // 



 public void setA(double a)
 {
   if (a <= 0) throw new IllegalArgumentException("Сторона не может быть <= 0");
   this.a =a;
 }

 public void setB(double b)
 {
   
   if (b <= 0) throw new IllegalArgumentException("Сторона не может быть <= 0");
   this.b =b;
 }

 public void setC(double c)
 {
   if (c <= 0) throw new IllegalArgumentException("Сторона не может быть <= 0");
   this.c = c;
 }




 public double perimeter()
 {
   return a+b+c;
 }


 public double areaS()
 {
   double p = perimeter() /2;
   return Math.sqrt(p * (p-a) * (p-b) * (p-c)); 
 }
}
                          
