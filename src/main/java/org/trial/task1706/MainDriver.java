package org.trial.task1706;

public class MainDriver {
    public static void main(String[] args) {

        OurPresident expectedPresident = OurPresident.getOurPresident();
        OurPresident ourPresident = OurPresident.getOurPresident();
        System.out.println(expectedPresident == ourPresident);
    }

}
