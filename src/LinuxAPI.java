// Concrete Implementor

//This is a real implementation.
//It explains how to draw a window in Linux.

public class LinuxAPI implements DrawAPI {
    @Override
    public void drawWindow(String title) {
        System.out.println("Drawing window on Linux: " + title);
    }
}
