import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import proyecto3.Tarea;


public class GestorTareas {

    private ExecutorService executor;
    private List<Tarea> tareas = new ArrayList<>();

    public GestorTareas(int numHilos) {
        executor = Executors.newFixedThreadPool(numHilos);
    }

    public void agregarTarea(Tarea tarea) {
        tareas.add(tarea);
        executor.submit(tarea);
    }

    public void pausarTodas() {
        for (Tarea t : tareas) {
            t.pausar();
        }
    }

    public void reanudarTodas() {
        for (Tarea t : tareas) {
            t.reanudar();
        }
    }

    public void cerrar() {
        executor.shutdown();
    }
}