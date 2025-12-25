package t3d;

import com.jogamp.opengl.*;
import com.jogamp.opengl.glu.GLU;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class TriangleRenderer implements GLEventListener, KeyListener {

    private float rotX = 20;
    private float rotY = 30;
    private final GLU glu = new GLU();

    // Pole do przechowywania odniesienia do canvasa
    private GLAutoDrawable drawable;

    @Override
    public void init(GLAutoDrawable drawable) {
        this.drawable = drawable;  // zapamiętujemy drawable

        GL2 gl = drawable.getGL().getGL2();

        gl.glClearColor(0.1f, 0.3f, 0.6f, 1f);
        gl.glEnable(GL2.GL_DEPTH_TEST);

        gl.glEnable(GL2.GL_LIGHTING);
        gl.glEnable(GL2.GL_LIGHT0);
        gl.glEnable(GL2.GL_COLOR_MATERIAL);

        float[] lightPos = { 5f, 5f, 5f, 1f };
        gl.glLightfv(GL2.GL_LIGHT0, GL2.GL_POSITION, lightPos, 0);
    }

    @Override
    public void display(GLAutoDrawable drawable) {
        GL2 gl = drawable.getGL().getGL2();

        gl.glClear(GL2.GL_COLOR_BUFFER_BIT | GL2.GL_DEPTH_BUFFER_BIT);
        gl.glLoadIdentity();

        glu.gluLookAt(0, 0, 8, 0, 0, 0, 0, 1, 0);

        gl.glRotatef(rotX, 1, 0, 0);
        gl.glRotatef(rotY, 0, 1, 0);

        drawTetrahedron(gl);
    }

    private void drawTetrahedron(GL2 gl) {
        gl.glBegin(GL2.GL_TRIANGLES);

        // Ściana 1
        gl.glColor3f(1, 0, 0);
        gl.glNormal3f(0, 1, 1);
        gl.glVertex3f(0, 2, 0);
        gl.glVertex3f(-2, -2, 2);
        gl.glVertex3f(2, -2, 2);

        // Ściana 2
        gl.glColor3f(0, 1, 0);
        gl.glNormal3f(-1, 0, -1);
        gl.glVertex3f(0, 2, 0);
        gl.glVertex3f(2, -2, 2);
        gl.glVertex3f(0, -2, -2);

        // Ściana 3
        gl.glColor3f(0, 0, 1);
        gl.glNormal3f(1, 0, -1);
        gl.glVertex3f(0, 2, 0);
        gl.glVertex3f(0, -2, -2);
        gl.glVertex3f(-2, -2, 2);

        // Podstawa
        gl.glColor3f(1, 1, 0);
        gl.glNormal3f(0, -1, 0);
        gl.glVertex3f(-2, -2, 2);
        gl.glVertex3f(2, -2, 2);
        gl.glVertex3f(0, -2, -2);

        gl.glEnd();
    }

    @Override
    public void reshape(GLAutoDrawable drawable, int x, int y, int w, int h) {
        GL2 gl = drawable.getGL().getGL2();
        gl.glViewport(0, 0, w, h);

        gl.glMatrixMode(GL2.GL_PROJECTION);
        gl.glLoadIdentity();
        glu.gluPerspective(45, (float) w / h, 0.1, 100);

        gl.glMatrixMode(GL2.GL_MODELVIEW);
    }

    @Override
    public void dispose(GLAutoDrawable drawable) {}

    @Override
    public void keyPressed(KeyEvent e) {
        float s = 5f;
        int key = e.getKeyCode();

        switch (key) {
            case KeyEvent.VK_W, KeyEvent.VK_UP ->     rotX -= s;
            case KeyEvent.VK_S, KeyEvent.VK_DOWN ->   rotX += s;
            case KeyEvent.VK_A, KeyEvent.VK_LEFT ->   rotY -= s;
            case KeyEvent.VK_D, KeyEvent.VK_RIGHT ->  rotY += s;
        }

        // Natychmiastowe przerysowanie sceny
        if (drawable != null) {
            drawable.display();
        }
    }

    @Override public void keyReleased(KeyEvent e) {}
    @Override public void keyTyped(KeyEvent e) {}
}