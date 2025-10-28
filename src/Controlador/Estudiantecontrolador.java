package Controlador;

import Modelo.Estudiante;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Estudiantecontrolador {
    private final String archivo;

    public Estudiantecontrolador(String archivo) {
        this.archivo = archivo;
        File f = new File(archivo);
        try {
            if (!f.exists()) f.createNewFile();
        } catch (IOException e) {
            System.err.println("no se pudo encontrar el archivo" + e.getMessage());
        }
    }
    public void agregar(Estudiante e){
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo, true))){
            bw.write(e.toCVS());
            bw.newLine();
        }catch (IOException ex){
            System.err.println("errror al guardar" + ex.getMessage());
        }
    } public List<Estudiante> listar() {
        List<Estudiante> lista = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))){
            String linea;
            while ((linea = br.readLine()) !=null){
                Estudiante e = Estudiante.fromCSV(linea);
                if (e!= null) lista.add(e);
            }
        }catch (IOException ex){
            System.err.println("error al leer" + ex.getMessage());
        }
        return lista;
    }
    public boolean actualizar(String nombrebuscado,  Estudiante nuevo){
        List<Estudiante> lista = listar();
        boolean encontrado = false;
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getNombre().equalsIgnoreCase(nombrebuscado)){
                lista.set(i,nuevo);
            }
            encontrado = true;
            break;
        }

        return encontrado && escribirTodos(lista);
    }
    public boolean eliminar(String nombreBuscado) {
        List<Estudiante> lista = listar();
        boolean encontrado = lista.removeIf(e -> e.getNombre().equalsIgnoreCase(nombreBuscado));
        return encontrado && escribirTodos(lista);
    }
    private boolean escribirTodos(List<Estudiante> lista) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo, false))) {
            for (Estudiante e : lista) {
                bw.write(e.toCVS());
                bw.newLine();
            }
            return true;
        } catch (IOException ex) {
            System.err.println("Error al escribir archivo: " + ex.getMessage());
            return false;
        }
    }
}