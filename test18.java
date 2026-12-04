public class test18 {
    interface car{
        void playMusic();
        void openDoors();
        void gearshift();
    }
    static class manual_car implements car{
        public void playMusic()
        {
            System.out.println("Playing music");
        }
        public void openDoors()
        {
            System.out.println("Doors opened");
        }
        public void gearshift()
        {
             System.out.println("1..2..3..4..5..R");
        }
    }
    static class automatic_car implements car{
        public void playMusic()
        {
            System.out.println("Playing music");
        }
       public  void openDoors()
        {
            System.out.println("Doors opened");
        }
        public void gearshift()
        {
             System.out.println("P..R..N..D..S");
        }
    }
    public static void main(String[] args) {
        car nissan;
        nissan = new manual_car();
        nissan.gearshift();
    }
}
