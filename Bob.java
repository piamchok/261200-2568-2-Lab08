public class Bob implements Runnable {
    private Turtle turtle;

    public Bob(Turtle t) {
        this.turtle = t;
    }

    @Override
    public void run() {

        for (int j = 0; j < 4; j++) {
            turtle.forward(30);

            if (j < 3) {
                turtle.left(45);
                turtle.forward(25);
                turtle.backward(25);
                turtle.right(90);
                turtle.forward(25);
                turtle.backward(25);
                turtle.left(45);
            }
        }
    }
}