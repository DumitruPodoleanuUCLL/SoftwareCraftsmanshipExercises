package ucll.softwareCraftsmanshipExercises.GameController.commands;

import ucll.softwareCraftsmanshipExercises.GameController.Receiver;

public class TriangleButtonCommand implements Command {
    private final Receiver receiver;

    public TriangleButtonCommand(Receiver receiver) {
        this.receiver = receiver;
    }

    @Override
    public void execute() {
        receiver.actionTriangle();
    }
}
