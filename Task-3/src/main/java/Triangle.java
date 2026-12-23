//Класс Triangle предназначен для создания и обработки треугольников
public class Triangle
{

  //Параметры триангла
  private double a;
  private double b;
  private double c;
      // КОНСТРУКТОР
      //создаёт треугольник с заданными сторонами
      //Проверяет возможность существования треугольника
  public Triangle(double a,double b, double c)
  {
    checkTriangle(a, b, c);
    this.a = a;
    this.b =b;
    this.c=c;    
  }


    //Геттеры для конструктора
  public double getA()// Получаем a
  {                             
    return a;                     
  }
                                      
                                         
  public double getB() // Получаем b 
  {                                   
    return b;

  }
                                    
  
  public double getC() //Получаем c
  {
    return c;                  
  }                          




//сетеры зменяют значения сторон + Проверяют,чтобы длина стороны была больше нуля
// Выбрасывает исключения, если стороны <= 0
 public void setA(double a)  // Сетер a                                                    
 {                                                                                 
   if (a <= 0) throw new IllegalArgumentException("Сторона не может быть <= 0");     
   this.a =a;                                                                         
 }                                                                                      

 public void setB(double b)   // Сетер b                                                          
 {
   
   if (b <= 0) throw new IllegalArgumentException("Сторона не может быть <= 0");
   this.b =b;
 }                                                                                       

 public void setC(double c) //Сетер c
 {                                                                                  
   if (c <= 0) throw new IllegalArgumentException("Сторона не может быть <= 0");    
   this.c = c;                                                                    
 }                                                                             


   //Проверка на существование триангла
   // Выбрасывает исключение на некорректное значения трпеугольника
private void checkTriangle(double a, double b, double c)
{
  if (a <= 0 || b <= 0 || c <= 0 || a + b <= c || a + c <= b || b + c <= a)
  {
    throw new IllegalArgumentException("Некорректные стороны треугольника");
  }
}
                

//ПЕРИМЕТР
// Возвращает сумму трёх сторон
 public double perimeter()
 {
   return a+b+c;
 }

//ПЛОЩАДЬ
// По формуле Герона
 public double areaS()
 {
   double p = perimeter() /2;
   return Math.sqrt(p * (p-a) * (p-b) * (p-c)); 
 }

 
        // Сравнение площадей треугольников, метод обрабатывает объект слева от точки вызова и принимает объект типа Triangle
        // Возвращает true - в случае, если объект(триангл) слева больше триангла переданного в метод 
 public boolean comparisonS(Triangle other)
 {
   return this.areaS() > other.areaS();   
 }


 
      //Сравнение периметров 2 треугольников (принцип работы такой же как и с S)
 public boolean comparisonP(Triangle other)
 {
   return this.perimeter() > other.perimeter();
 }

}
                          
