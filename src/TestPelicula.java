import java.util.*;

public class TestPelicula {

    public static void main(String[] args) {


        List<Pelicula> ListaPeliculas = new ArrayList<>();
        Set<Pelicula> SetPeliculas = new HashSet<>();
        Map<String, List<Pelicula>> MapaPorGenero = new HashMap<>();
        Set<Pelicula> SetOrdenadoPorNombre = new TreeSet<>(Comparator.comparing(Pelicula::getNombre));


        Pelicula p1 = new Pelicula("Avatar", "James Cameron", "Acción", 162, 2009, 7.9);
        Pelicula p2 = new Pelicula("Inception", "Christopher Nolan", "Ciencia Ficción", 148, 2010, 8.8);
        Pelicula p3 = new Pelicula("Matrix", "Wachowskis", "Acción", 136, 1999, 8.7);


        Pelicula p4 = new Pelicula("Interestelar", "Christopher Nolan", "Ciencia Ficción", 169);
        Pelicula p5 = new Pelicula("Origen", "Christopher Nolan");


        ListaPeliculas.add(p1);
        ListaPeliculas.add(p2);
        ListaPeliculas.add(p3);
        ListaPeliculas.add(p4);
        ListaPeliculas.add(p5);


        SetPeliculas.add(p1);
        SetPeliculas.add(p2);
        SetPeliculas.add(p3);
        SetPeliculas.add(p4);
        SetPeliculas.add(p5);

        SetPeliculas.add(new Pelicula("Avatar", "Otro Director", "Fantasía", 100, 2010, 6.0));



        for (Pelicula p : SetPeliculas) {
            String gen = p.getGenero();
            MapaPorGenero.computeIfAbsent(gen, k -> new ArrayList<>()).add(p);
        }


        System.out.println("--- LISTA COMPLETA ---");
        for (Pelicula p : ListaPeliculas) {
            System.out.println(p);
        }

        System.out.println("\n--- SET SIN REPETIDOS  ---");
        for (Pelicula p : SetPeliculas) {
            System.out.println(p);
        }

        System.out.println("\n--- MAPA POR GENERO ---");
        for (Map.Entry<String, List<Pelicula>> entry : MapaPorGenero.entrySet()) {
            System.out.println("genero: " + entry.getKey());
            for (Pelicula p : entry.getValue()) {
                System.out.println("  - " + p);
            }
        }


        String nombreABuscar = "Avatar";
        System.out.println("\n--- BUSQUEDA DE '" + nombreABuscar + "' ---");


        boolean encontradaEnLista = false;
        for (Pelicula p : ListaPeliculas) {
            if (p.getNombre().equalsIgnoreCase(nombreABuscar)) {
                System.out.println("Encontrada en lista: " + p);
                encontradaEnLista = true;
                break;
            }
        }
        if (!encontradaEnLista) System.out.println("No encontrada en lista");


        boolean encontradaEnSet = false;
        for (Pelicula p : SetPeliculas) {
            if (p.getNombre().equalsIgnoreCase(nombreABuscar)) {
                System.out.println("Encontrada en set: " + p);
                encontradaEnSet = true;
                break;
            }
        }
        if (!encontradaEnSet) System.out.println("No encontrada en set");


        boolean encontradaEnMap = false;
        for (List<Pelicula> listaDeGenero : MapaPorGenero.values()) {
            for (Pelicula p : listaDeGenero) {
                if (p.getNombre().equalsIgnoreCase(nombreABuscar)) {
                    System.out.println("Encontrada en mapa (Genero: " + p.getGenero() + "): " + p);
                    encontradaEnMap = true;
                    break;
                }
            }
            if (encontradaEnMap) break;
        }
        if (!encontradaEnMap) System.out.println("No encontrada en mapa");
        System.out.println("*********************************************");

        Scanner sc = new Scanner(System.in);
        String continuar;

        System.out.println("=== Registro Manual de Peliculas ===");

        do {
            System.out.print("Nombre: ");
            String nombre = sc.nextLine();

            System.out.print("Director: ");
            String director = sc.nextLine();

            System.out.print("Genero: ");
            String genero = sc.nextLine();

            System.out.print("Duracion en minutos: ");
            int duracion = sc.nextInt();

            System.out.print("Año: ");
            int anio = sc.nextInt();

            System.out.print("Rating: ");
            double rating = sc.nextDouble();
            sc.nextLine();

            Pelicula nueva = new Pelicula(nombre, director, genero, duracion, anio, rating);


            if (SetPeliculas.add(nueva)) {
                ListaPeliculas.add(nueva);
                System.out.println("Pelicula agregada");
            } else {
                System.out.println("Esa pelicula esta duplicada");
            }

            System.out.print("desea continuar? (s/n): ");
            continuar = sc.nextLine();

        } while (continuar.equalsIgnoreCase("s"));



        ListaPeliculas.sort(Comparator.comparingInt(Pelicula::getDuracion));

        MapaPorGenero.clear();
        for (Pelicula p : SetPeliculas) {
            String gen = p.getGenero();
            MapaPorGenero.computeIfAbsent(gen, k -> new ArrayList<>()).add(p);
        }

        System.out.println("\n--- LISTADO FINAL ORDENADO POR TIEMPO ---");
        for (Pelicula p : ListaPeliculas) {
            System.out.println(p);
        }





        SetOrdenadoPorNombre.addAll(SetPeliculas);
        System.out.println("\n--- SET ORDENADO ALFABETICAMENTE ---");
        for (Pelicula p : SetOrdenadoPorNombre) {
            System.out.println("- " + p.getNombre()+" "+p.getGenero()+" "+p.getDuracion()+" "+p.getAnioEstreno()+" "+p.getRating());
        }







        for (Pelicula p : SetPeliculas) {
            String gen = p.getGenero();
            if (!MapaPorGenero.containsKey(gen)) {
                MapaPorGenero.put(gen, new ArrayList<>());
            }
            MapaPorGenero.get(gen).add(p);
        }


        System.out.println("\n--- LISTADO FINAL ---");
        for (Pelicula p : SetPeliculas) {
            System.out.println(p);
        }

        System.out.println("\n--- AGRUPADAS POR GENERO ---");
        for (String g : MapaPorGenero.keySet()) {
            System.out.println(g + ": " + MapaPorGenero.get(g));
        }





    }
}