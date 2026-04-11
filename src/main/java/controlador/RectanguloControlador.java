/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import modelo.*;

public class RectanguloControlador {

    private Rectangulo rectangulo;

    public void crear(double x1, double y1, double x2, double y2) {
        rectangulo = new Rectangulo(new Punto(x1, y1), new Punto(x2, y2));
    }

    public double area() {
        return rectangulo.area();
    }

    public void mover(double dx, double dy) {
        rectangulo.mover(dx, dy);
    }

    public void escalar(double f) {
        rectangulo.escalar(f);
    }

    public boolean contiene(double x, double y) {
        return rectangulo.contiene(new Punto(x, y));
    }
public Rectangulo getRectangulo() {
    return rectangulo;
}

}