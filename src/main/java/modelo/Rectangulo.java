/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public class Rectangulo extends Figura {

    private Punto p1, p2;

    public Rectangulo(Punto p1, Punto p2) {
        this.p1 = p1;
        this.p2 = p2;
    }

    @Override
    public double area() {
        return Math.abs((p2.getX() - p1.getX()) * (p2.getY() - p1.getY()));
    }

    
    public void escalar(double factor) {
        escalar(factor, factor);
    }

    public void escalar(double fx, double fy) {
        double nuevoX = p1.getX() + (p2.getX() - p1.getX()) * fx;
        double nuevoY = p1.getY() + (p2.getY() - p1.getY()) * fy;

        p2.setX(nuevoX);
        p2.setY(nuevoY);
    }

    public boolean contiene(Punto p) {
        double minX = Math.min(p1.getX(), p2.getX());
        double maxX = Math.max(p1.getX(), p2.getX());
        double minY = Math.min(p1.getY(), p2.getY());
        double maxY = Math.max(p1.getY(), p2.getY());

        return p.getX() >= minX && p.getX() <= maxX &&
               p.getY() >= minY && p.getY() <= maxY;
    }

    @Override
    public void mover(double dx, double dy) {
        if (dx != 0 && dy != 0) return; 

        p1.setX(p1.getX() + dx);
        p2.setX(p2.getX() + dx);
        p1.setY(p1.getY() + dy);
        p2.setY(p2.getY() + dy);
    }
    public Punto getP1() { return p1; }
public Punto getP2() { return p2; }


public String dibujarRectangulo(boolean relleno) {

    int base = (int) Math.abs(p2.getX() - p1.getX());
    int altura = (int) Math.abs(p2.getY() - p1.getY());

    String dibujo = "";

    for (int i = 0; i < altura; i++) {
        for (int j = 0; j < base; j++) {

            if (i == 0 || i == altura - 1 || j == 0 || j == base - 1 || relleno) {
                dibujo += "* ";
            } else {
                dibujo += "  ";
            }
        }
        dibujo += "\n";
    }

    return dibujo;
}
}