package se.dsve.menu;

import se.dsve.utils.InputHandler;

/**
 * Menyn med Adventure har flyttats ut till en egen klass
 */
public class AdventureMenu {
    public int show() {
        System.out.println("[1] - \uD83C\uDF33 Go to Forrest");
        System.out.println("[2] - \uD83C\uDFDE\uFE0F Go to Cave");
        System.out.println("[3] - \uD83C\uDFF0 Go to Castle");
        System.out.println("[4] - \uD83D\uDD25 Go to burning Hell");
        System.out.println("[0] - \uD83D\uDD19 Return to main menu");
        return InputHandler.getInt(0, 4);
    }
}
