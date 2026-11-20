package inventory;

public class SecurityKey extends Item {

    private static final long serialVersionUID = 1L;

    public SecurityKey() {
        super("Security Key");
    }

    @Override
    public void open() {
        System.out.println("You use the Security Key to unlock the Security Room.");
    }
}
