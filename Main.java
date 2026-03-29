import java.util.ArrayList;
import java.util.List;
import java.util.Date;

// ==========================================
// 1. JERARQUÍA DE LIBROS (HERENCIA)
// ==========================================
class Libro {
    protected String titulo;
    protected String autor;
    protected String genero;
    protected String isbn;
    protected boolean disponible;

    public Libro(String titulo, String autor, String genero, String isbn) {
        this.titulo = titulo;
        this.autor = autor;
        this.genero = genero;
        this.isbn = isbn;
        this.disponible = true;
    }

    public boolean consultarDisponibilidad() { return disponible; }
    public void marcarComoPrestado() { disponible = false; }
    public void marcarComoDisponible() { disponible = true; }
    public String getTitulo() { return titulo; }
}

class LibroDigital extends Libro {
    private String urlDescarga;
    public LibroDigital(String titulo, String autor, String genero, String isbn, String url) {
        super(titulo, autor, genero, isbn);
        this.urlDescarga = url;
    }
}

// ==========================================
// 2. JERARQUÍA DE USUARIOS (HERENCIA, POLIMORFISMO Y SOBRECARGA)
// ==========================================
abstract class Usuario {
    protected String nombre;
    protected String apellido;
    protected String numeroIdentificacion;
    protected List<Prestamo> listaPrestamos = new ArrayList<>();
    protected static int MAX_LIBROS = 3;

    public Usuario(String nombre, String apellido, String id) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.numeroIdentificacion = id;
    }

    public abstract boolean puedePrestar();

    public void agregarPrestamo(Prestamo p) {
        listaPrestamos.add(p);
        System.out.println("Préstamo estándar registrado para: " + nombre);
    }

    public void agregarPrestamo(Prestamo p, boolean prioridad) {
        listaPrestamos.add(p);
        if(prioridad) {
            System.out.println("Préstamo registrado con ALTA PRIORIDAD para: " + nombre);
        }
    }

    public void eliminarPrestamo(Prestamo p) {
        listaPrestamos.remove(p);
    }
}

class Estudiante extends Usuario {
    private String carrera;
    public Estudiante(String nombre, String apellido, String id, String carrera) {
        super(nombre, apellido, id);
        this.carrera = carrera;
    }
    @Override
    public boolean puedePrestar() {
        return listaPrestamos.size() < 3; 
    }
}

class Profesor extends Usuario {
    private String departamento;
    public Profesor(String nombre, String apellido, String id, String depto) {
        super(nombre, apellido, id);
        this.departamento = depto;
    }
    @Override
    public boolean puedePrestar() {
        return listaPrestamos.size() < 5;
    }
}

// ==========================================
// 3. CLASE PRÉSTAMO Y BIBLIOTECA
// ==========================================
class Prestamo {
    private Libro libro;
    private Usuario usuario;
    private Date fechaPrestamo;
    private boolean activo;

    public Prestamo(Libro libro, Usuario usuario) {
        this.libro = libro;
        this.usuario = usuario;
        this.fechaPrestamo = new Date();
        this.activo = true;
    }

    public void registrarDevolucion() {
        this.activo = false;
        libro.marcarComoDisponible();
    }
}

class Biblioteca {
    private List<Libro> listaLibros = new ArrayList<>();
    private List<Usuario> listaUsuarios = new ArrayList<>();

    public void registrarLibro(Libro libro) { listaLibros.add(libro); }
    public void registrarUsuario(Usuario usuario) { listaUsuarios.add(usuario); }

    public boolean realizarPrestamo(Usuario usuario, Libro libro) {
        if (libro.consultarDisponibilidad() && usuario.puedePrestar()) {
            Prestamo p = new Prestamo(libro, usuario);
            usuario.agregarPrestamo(p, true); // Usa la sobrecarga con prioridad
            libro.marcarComoPrestado();
            return true;
        }
        return false;
    }
}

// ==========================================
// 4. CLASE PRINCIPAL (Para que funcione el botón RUN)
// ==========================================
public class Main {
    public static void main(String[] args) {
        System.out.println("--- INICIANDO PRUEBA DE BIBLIOTECA ---");
        
        Biblioteca miBiblioteca = new Biblioteca();
        Libro libro1 = new LibroDigital("Cien años de soledad", "Gabo", "Novela", "123", "http://descarga.me");
        Usuario miProfe = new Profesor("Nidiam", "Fuentes", "12345", "Ingeniería");

        if(miBiblioteca.realizarPrestamo(miProfe, libro1)) {
            System.out.println("El sistema de la IUDigital funciona correctamente.");
        }
    }
}
