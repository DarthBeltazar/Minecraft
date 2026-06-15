package Main;

import Display.Display;
import Functions3D.*;


public class Main {
    public static void main(String[] args) {
        Camera camera = new Camera(new float[]{120, 110, 120}, new float[]{0, -0.7f, -1f});
        Scene scene = new Scene(camera);
        Display display = new Display();
        WorldGenerator.generate();
        scene.updateMeshes();

        for(;;) {
            scene.render(display);
        }
    }
}