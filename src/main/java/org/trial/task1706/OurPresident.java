package org.trial.task1706;

public class OurPresident {
    private static OurPresident president;

    static {
        synchronized (OurPresident.class) {
            try {
                if (president == null) {
                    president = new OurPresident();
                }
            } catch (Exception e) {
                throw new RuntimeException();
            }
        }
    }

    private OurPresident() {

    }

    public static OurPresident getOurPresident() {
        return president;
    }
}
