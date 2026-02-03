import org.code.theater.*;
import org.code.media.*;

public class DataScene extends Scene {


  // variable
private String[] pictures;
  private String[] captions = {
    "Dodgers World Series",
    "Seattle Trip",
    "Breaking Bad",
    "Firefighter Training"
  };

  
  // constuctor
  public DataScene() {
   pictures = FileReader.toStringArray("pictures1.txt");
  }
// parameterized constructor
 public DataScene(String[] pics) {
    pictures = pics;
  }
 
  /**
   * drawScene method
   */
  public void drawScene() {
  drawTitle(); //title
    showPictures(); //pics
  }

  // title screen
    public void drawTitle() {
    clear("black");
    setTextHeight(50);
    setTextColor("white");
    drawText("my 2025 highlights", 200, 200);
    pause(2.0);
  }

    public void showPictures() {
    setTextHeight(30);
    setTextColor("white");

    for (int i = 0; i < pictures.length; i++) {
      clear("black");
      drawImage(pictures[i], 0, 0, 400, 400, 0.0);

      if (i % 2 == 0) {
        drawText(captions[i], 50, 360);
      } else {
        drawText(captions[i], 200, 360);
      }

      pause(2);
    }
  }
  }
