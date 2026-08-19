import java.util.*;

public class SistemaBiblioteca {
    //Map catalogo = new HashMap<>();
    Map<String, Material> catalogo = new HashMap<>();
    Map<String, List<String>> listaEspera = new HashMap<>();
    Set<String> miembros = new HashSet<>();

    public void registrarMaterial(Material m){
        catalogo.put(m.getCodigo(), m);
    }

    public Material buscarMaterial(String codigo){
        return catalogo.get(codigo);
    }

    public void agregarEspera(String codigoMaterial, String usuario){
        List<String> lista = listaEspera.get(codigoMaterial);

        if(lista == null){
            lista = new ArrayList<>();
            listaEspera.put(codigoMaterial, lista);
        }

        lista.add(usuario);
    }

    public String siguienteEnEspera(String codigoMaterial){
        List<String> lista = listaEspera.get(codigoMaterial);

        if(lista != null && !lista.isEmpty()){
            String usuario = lista.remove(0);
            return usuario;
        }
        return "La lista esta vacía";
    }

    public boolean tieneMembresia(String usuario){

        if(miembros.contains(usuario)){
            return true;
        }

        return false;
    }

    public boolean registrarMiembro(String usuario){

        if(tieneMembresia(usuario)){
            return false;
        }

        miembros.add(usuario);
        return true;
    }

    public void mostrarCatalogo(){
        for(Map.Entry<String, Material> entrada : catalogo.entrySet()){
            System.out.println(entrada.getKey());
            Material material = entrada.getValue();
            material.mostrarInfo();
        }
    }
}
