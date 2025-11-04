package ucll.softwareCraftsmanshipExercises.GameController.commands;

import ucll.softwareCraftsmanshipExercises.GameController.Receiver;

public class CircleButtonCommand implements Command {
    private final Receiver receiver;

    public CircleButtonCommand(Receiver receiver) {
        this.receiver = receiver;
    }

    @Override
    public void execute() {
        receiver.actionCircle();
    }
}
