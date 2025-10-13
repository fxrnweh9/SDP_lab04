// Abstraction

//I divided the program into two independent hierarchies:
//
//Abstraction — Window and its descendants (BasicWindow);
//
//Implementation — DrawAPI and its concrete versions (LinuxAPI).


//This is an abstract class that:
//
//contains a reference to a DrawAPI object;
//
//doesn't know which API it is—Linux or something else;
//
//simply says, "I can draw, but I delegate the implementation to the drawAPI object."

public abstract class Window {

    protected DrawAPI drawAPI;

    public Window (DrawAPI drawAPI){
        this.drawAPI =  drawAPI;
    }

    public abstract void draw();
}
