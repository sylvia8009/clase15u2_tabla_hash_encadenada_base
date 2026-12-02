import java.util.Locale;

public class TablaHashEncadenada {
    private NodoHash[] tabla;
    private int capacidad;
    private int cantidadElementos;

    public TablaHashEncadenada(int capacidad) {
        this.capacidad = capacidad;
        this.tabla = new NodoHash[capacidad];
        this.cantidadElementos = 0;
    }

    public int calcularIndice(String clave) {
        int suma = 0;
        for (int i = 0; i < clave.length(); i++) {
            suma += clave.charAt(i);
        }
        return Math.abs(suma) % capacidad;
    }

    public void insertar(String clave, String valor) {
        int indice = calcularIndice(clave);
        NodoHash actual = tabla[indice];
        while (actual != null) {
            if (actual.clave.equals(clave)) {
                actual.valor = valor;
                return;
            }
            actual = actual.siguiente;
        }
        NodoHash nuevo = new NodoHash(clave, valor);
        nuevo.siguiente = tabla[indice];
        tabla[indice] = nuevo;
        cantidadElementos++;
    }

        // TODO 2: Busqueda en lista enlazada de la cubeta
    public String buscar(String clave) {
        int indice = calcularIndice(clave);
        NodoHash actual = tabla[indice];
        while (actual != null) {
            if (actual.clave.equals(clave)) {
                return actual.valor;
            }
            actual = actual.siguiente;
        }
        return null;
    }

    // TODO 3: Eliminacion reconectando nodos
    public boolean eliminar(String clave) {
        int indice = calcularIndice(clave);
        NodoHash actual = tabla[indice];
        NodoHash anterior = null;
        while (actual != null) {
            if (actual.clave.equals(clave)) {
                if (anterior == null) {
                    tabla[indice] = actual.siguiente;
                } else {
                    anterior.siguiente = actual.siguiente;
                }
                cantidadElementos--;
                return true;
            }
            anterior = actual;
            actual = actual.siguiente;
        }
        return false;
    }
    
    // TODO 4: Calculo del factor de carga lambda
    public double calcularFactorCarga() {
        return (double) cantidadElementos / capacidad;
    }

    public void mostrarTabla() {
        for (int i = 0; i < capacidad; i++) {
            StringBuilder sb = new StringBuilder("Cubeta [" + i + "] -> ");
            NodoHash actual = tabla[i];
            if (actual == null) {
                sb.append("vacia");
            } else {
                while (actual != null) {
                    sb.append("(").append(actual.clave).append(": ").append(actual.valor).append(")");
                    if (actual.siguiente != null) {
                        sb.append(" -> ");
                    }
                    actual = actual.siguiente;
                }
            }
            System.out.println(sb.toString());
        }
        System.out.println("Elementos: " + cantidadElementos + " | Factor de carga lambda: " + String.format(Locale.US, "%.2f", calcularFactorCarga()));
    }
}
