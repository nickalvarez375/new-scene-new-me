import org.code.theater.*;
import org.code.media.*;

public class LastYear extends Scene {

  // variables
private String[] pictures;
  private String[] captions = {
    "Dodgers World Series",
    "Seattle Trip",
  };

  
  // constuctor
  public LastYear() {
   pictures = FileReader.toStringArray("data1.txt");
   if (pictures == null) { 
       pictures = new String[0];
  }
  }
// parameterized constructor
 public LastYear(String[] pics) {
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
    clear("white");
    setTextHeight(40);
    setTextColor("black");
    drawText("2025 highlights", 100, 200);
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


