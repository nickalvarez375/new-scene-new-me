import org.code.theater.*;

public class TheaterRunner {
  public static void main(String[] args) {

    // scene objects
    LastYear lastYear = new LastYear();
    ThisYear thisYear = new ThisYear();

    // calls the LastYear and ThisYear methods
    lastYear.drawScene();
    thisYear.drawScene();


   
    Theater.playScenes(lastYear, thisYear);
   
  }
}
