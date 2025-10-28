package Modelo;

public class Estudiante {
    private String nombre;
    private int edad;
    private String carrera;
    private double promedio;

    public Estudiante(String nombre, int edad, String carrera, double promedio) {
        this.nombre = nombre;
        this.edad = edad;
        this.carrera = carrera;
        this.promedio = promedio;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public String getCarrera() {
        return carrera;
    }

    public double getPromedio() {
        return promedio;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    public void setPromedio(double promedio) {
        this.promedio = promedio;
    }

    public String toCVS() {
        return String.format("%s,%d,%s,%.2f", escape(nombre), edad, escape(carrera), promedio);
    }

    public static Estudiante fromCSV(String csvLine) {
        if (csvLine == null || csvLine.trim().isEmpty()) return null;
        String[] parts = csvLine.split(",", 4);
        if (parts.length < 4) return null;
        try {
            String nombre = unescape(parts[0].trim());
            int edad = Integer.parseInt(parts[1].trim());
            String carrera = unescape(parts[2].trim());
            double promedio = Double.parseDouble(parts[3].trim());
            return new Estudiante(nombre, edad, carrera, promedio);
        } catch (NumberFormatException ex) {
            return null;
        }
    }
    @Override
    public String toString() {
        return "Nombre: " + nombre + ", Edad: " + edad + ", Carrera: " + carrera + ", Promedio: " + promedio;
    }

    private static String escape(String s) { return s.replace(",", ";"); }
    private static String unescape(String s) { return s.replace(";", ","); }
}