package exceptions;

import main.Main;

public class TooManyInstancesException extends Exception {
    public TooManyInstancesException(String message) {
        super(message);
        Main.menuInputs.clear();
    }
}
