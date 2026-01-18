package software.ulpgc.imageviewer.architecture;

import javax.swing.Timer;

public class SlideShowCommand implements Command{
    private final ImagePresenter presenter;
    private Timer timer;
    private boolean running = false;

    public SlideShowCommand(ImagePresenter presenter) {
        this.presenter = presenter;
    }

    @Override
    public void execute() {
        if (running) {
            timer.stop();
        } else {
            timer = new Timer(2500, e -> presenter.show(presenter.image().next()));
            timer.start();
        }
        running = !running;
    }
}
