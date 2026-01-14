//Gestor de rutas (lista doblemente enlazada)
class RouteManager<T> implements IContainer<T> {
    private Node<T> head;
    private Node<T> tail;
    private Node<T> current;

    public RouteManager() {
        head = null;
        tail = null;
        current = null;
    }

    @Override
    public void add(T element) {
        Node<T> newNode = new Node<>(element);

        if (head == null) {
            head = newNode;
            tail = newNode;
            current = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    @Override
    public boolean remove(T element) {
        Node<T> temp = head;

        while (temp != null) {
            if (temp.data.equals(element)) {
                // Desconectar nodo
                if (temp.prev != null) {
                    temp.prev.next = temp.next;
                } else {
                    head = temp.next; 
                }

                if (temp.next != null) {
                    temp.next.prev = temp.prev;
                } else {
                    tail = temp.prev; 
                }

                // Si era el current, movemos a uno seguro
                if (temp == current) {
                    current = (head != null) ? head : null;
                }

                return true;
            }
            temp = temp.next;
        }
        return false;
    }

    @Override
    public T get(String id) {
        return null; 
    }

    public void moveNext() {
        if (current != null && current.next != null) {
            current = current.next;
            System.out.println("Movido al siguiente punto");
        }
    }

    public void movePrev() {
        if (current != null && current.prev != null) {
            current = current.prev;
            System.out.println("Retorno a punto previo");
        }
    }

    public T getCurrent() {
        return (current != null) ? current.data : null;
    }
}

