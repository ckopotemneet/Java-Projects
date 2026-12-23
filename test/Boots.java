public class Boots
{
  private int size;

  //Конструктор
  public Boots(int size)
  {
    this.size = size;
  }
    //Если boots без параметров
  public Boots()
  {
    size = 0;
  }


      //гетер размера
  public int getSize()
  {
    return size;
  }

  
      // Сеттер размера
  public void setSize(int size)
  {
    this.size = size;
  }


      //To string метод
  public String toString()
  {
    return "Размер бутс-" + size;
  } 
}
