package MultiThreading;

public class EvenOdd {
    //one lock has to share
   Object object = new Object();
   int counter  = 1;
   int max  = 100;

    public static void main(String[] args)
    {
        //wait notify
        EvenOdd evenOdd = new EvenOdd();
        Thread evenThread = new Thread(() -> evenOdd.printEven());
        Thread oddThread = new Thread(() -> evenOdd.printOdd());

        evenThread.start();
        oddThread.start();
    }

    public void printEven()
    {
      synchronized (object)
      {
          while(counter < max)
          {
              if(counter % 2 != 0)
              {
                  try{
                      object.wait();
                  }catch (InterruptedException  e)
                  {
                      e.printStackTrace();
                  }
              }
              else {
                  System.out.println(Thread.currentThread().getName() + "even : " + counter);
                  counter++;
                  object.notifyAll();
              }
          }
          //if it is not even then wait and if it is even thread it completes and notify the other thread
      }

    }
    public  void printOdd()
    {
        synchronized (object)
        {
            while(counter < max)
            {
                if(counter % 2 == 0)
                {
                    try{
                        object.wait();
                    }catch (InterruptedException  e)
                    {
                        e.printStackTrace();
                    }
                }
                else {
                    System.out.println(Thread.currentThread().getName() + "odd : " + counter);
                    counter++;
                    object.notifyAll();
                }
            }
            //if it is not even then wait and if it is even thread it completes and notify the other thread
        }
    }

}
