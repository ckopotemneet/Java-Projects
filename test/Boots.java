public class Boots
{
  private int size;

  //Конструктор
  public Boots(int size)
  {
    this.size = size;
  }


  public int getSize();
  {
    return size;
  }

  public void setSize(int size)
  {
    this.size = size;
  }



  public String toString()
  {
    return "Размер бутс-" + size;
  } 
}
