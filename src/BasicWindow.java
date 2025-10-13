// Refined Abstraction

//This is a specific version of the window that adds a detail (title).
//But it doesn't draw itself—it delegates the work to the drawAPI.


public class BasicWindow extends Window{

    private String title;

    public BasicWindow(String title, DrawAPI drawAPI) {
        super(drawAPI);
        this.title = title;
    }

    @Override
    public void draw() {
        drawAPI.drawWindow(title);
    }
}
