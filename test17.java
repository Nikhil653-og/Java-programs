public class test17 {
    abstract class car{
        public void steer()
        {
            System.out.println("steering..");
        }
        public void openDoors()
        {
            System.out.println("Doors opened!");
        }
        abstract void gearshift();
    }
    class automatic_car extends car{
        @Override
        void gearshift() {
           System.out.println("P..R..N..D..S");
            
        }
    }
      class manual_car extends car{
        @Override
        void gearshift() {
           System.out.println("1..2..3..4..5..R");
            
        }
    }
}
