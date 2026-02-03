import org.code.theater.*;
import org.code.media.*;

public class ThisYear extends Scene {

  // variables 
private String[] pictures;
private String[] captions = {
    "Breaking Bad",
    "Firefighter Training",
      
  };

 
  // constuctor
  public ThisYear() {
  pictures = FileReader.toStringArray("data2.txt");
     if (pictures == null) { 
     pictures = new String[0];
  }
  }
    public ThisYear(String[] pics) {
    pictures = pics;
  }

  /**
   *  drawScene method
   */
   public void drawScene() {
  drawTitle();
  showPictures();
  drawEnd();
}
// titlescreen for thisyear
    public void drawTitle() {
    clear("black");
    setTextHeight(30);
    setTextColor("white");
    drawText("my 2026 highlights (so far)", 50, 200);
    pause(2.0);
  }

 
  public void showPictures() {
    setTextHeight(28);
    setTextColor("white");

    for (int i = 0; i < pictures.length; i++) {
      clear("black");
      drawImage(pictures[i], 0, 0, 400, 400, 0.0);
      drawRectangle(0, 330, 400, 70);

      if (i % 2 == 0) {
        drawText(captions[i], 60, 370);
      } else {
        drawText(captions[i], 140, 370);
      }

      pause(2.5);
    }
  }

  /** draws ending screen */
  public void drawEnd() {
    clear("black");
    setTextHeight(30);
    setTextColor("white");
    drawText("thanks for watching ✋😐🤚", 60, 220);
    pause(2.0);
  }
 
}
