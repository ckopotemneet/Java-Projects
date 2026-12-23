public class BootsTest
{
  public static void main(String[] args)
  {
    Boots patient1 = new Boots();
    assert patient1.getSize() == 0;


    Boots patient2 = new Boots(44);
    assert patient2.getSize() == 44;

    patient1.setSize(41);
    assert patient1.getSize() == 41;



    assert patient2.toString().equals("Размер бутс-44");

    System.out.println("Тетсы пройдны");
  }
}
