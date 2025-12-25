package t3d;

import javax.swing.*;
import com.jogamp.opengl.*;
import com.jogamp.opengl.awt.GLCanvas;
import com.jogamp.opengl.util.FPSAnimator;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GLProfile profile = GLProfile.get(GLProfile.GL2);
            GLCapabilities capabilities = new GLCapabilities(profile);

            GLCanvas canvas = new GLCanvas(capabilities);
            TriangleRenderer renderer = new TriangleRenderer();
            canvas.addGLEventListener(renderer);
            canvas.addKeyListener(renderer);

            JFrame frame = new JFrame("Triangle 3D");
            frame.setSize(800, 600);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.getContentPane().add(canvas);
            frame.setVisible(true);

            canvas.requestFocusInWindow();

            FPSAnimator animator = new FPSAnimator(canvas, 60);
            animator.start();
        });
    }
}