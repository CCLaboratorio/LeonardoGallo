package util;

/**
 * Coméntame
 *
 */
public interface List<E> {

    // Consultas
    /**
     * Coméntame
     */
    int size();

    /**
     * Coméntame
     */
    boolean isEmpty();

    /**
     * Coméntame
     */
    boolean contains(E element);

    /**
     * Coméntame
     */
    int indexOf(E element);

    /**
     * Coméntame
     */
    E get(int index);

    // Inserciones
    /**
     * Coméntame
     */
    void add(int index, E element);

    // Eliminaciones
    /**
     * Coméntame
     */
    E remove(int index);

    /**
     * Elimina todas las apariciones del elemento, es diferente al método que
     * aparece en la api.
     * COMPLETA EL COMENTARIO...
     */
    boolean remove(E element);

    // Modificación
    /**
     * Coméntame
     */
    E replace(int index, E element);

    // Limpieza
    /**
     * Coméntame
     */
    void clear();

}
