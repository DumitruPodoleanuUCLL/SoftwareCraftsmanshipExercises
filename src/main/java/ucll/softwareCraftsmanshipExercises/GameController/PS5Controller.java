package ucll.softwareCraftsmanshipExercises.GameController;

import ucll.softwareCraftsmanshipExercises.GameController.commands.Command;

public class PS5Controller {

    Command crossButtonCommand;
    Command circleButtonCommand;
    Command squareButtonCommand;
    Command triangleButtonCommand;

    public void setCrossButton(Command command) {
        this.crossButtonCommand = command;
    }

    public void setCircleButton(Command command) {
        this.circleButtonCommand = command;
    }

    public void setSquareButton(Command command) {
        this.squareButtonCommand = command;
    }

    public void setTriangleButton(Command command) {
        this.triangleButtonCommand = command;
    }

    public void pressCross() {
        crossButtonCommand.execute();
    }

    public void pressCircle() {
        circleButtonCommand.execute();
    }

    public void pressSquare() {
        squareButtonCommand.execute();
    }

    public void pressTriangle() {
        triangleButtonCommand.execute();
    }
}
