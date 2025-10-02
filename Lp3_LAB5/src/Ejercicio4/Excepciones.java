package Ejercicio4;

class InvalidParException extends Exception {
    public InvalidParException(String msg) {
        super(msg);
    }
}

class DuplicateParException extends Exception {
    public DuplicateParException(String msg) {
        super(msg);
    }
}

class ContenedorVacioException extends Exception {
    public ContenedorVacioException(String msg) {
        super(msg);
    }
}

class IndiceFueraDeRangoException extends Exception {
    public IndiceFueraDeRangoException(String msg) {
        super(msg);
    }
}
