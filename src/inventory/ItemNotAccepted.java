
package inventory;

public class ItemNotAccepted extends Exception {

    private static final long serialVersionUID = 1L;

    public ItemNotAccepted(String message) {
        super(message);
    }
}
