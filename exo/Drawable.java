public interface Drawable {
    default void draw() {
        System.out.print("Drawing shape ");
    }
}
