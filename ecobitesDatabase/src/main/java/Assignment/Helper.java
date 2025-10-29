package Assignment;

import javafx.scene.control.Button;
import javafx.scene.effect.DropShadow;
import javafx.scene.paint.Color;


public class Helper {
    public static Button createStyledButton(String text) {
        Button button = new Button(text);
        button.setStyle(StyleConstants.BUTTON_STYLE);

        DropShadow shadow = new DropShadow();
        shadow.setRadius(1);
        shadow.setOffsetX(3);
        shadow.setOffsetY(3);
        shadow.setColor(Color.BLACK);

        return button;
    }
}
