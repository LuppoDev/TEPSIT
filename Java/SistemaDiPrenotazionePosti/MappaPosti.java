package Java.SistemaDiPrenotazionePosti;

public class MappaPosti {

    private Stato[][] mappa;

    public MappaPosti(int x, int y) {
        mappa = new Stato[x][y];
    }

    public boolean isPostoDisponibile(int x, int y) {
        return mappa[x][y] == Stato.FREE;
    }

    public void setPostoDisponibile(int x, int y) {
        mappa[x][y] = Stato.FREE;
    }

    public boolean isPostoOccupato(int x, int y) {
        return mappa[x][y] == Stato.PENDING;
    }

    public void setPostoOccupato(int x, int y) {
        mappa[x][y] = Stato.PENDING;
    }

    public boolean isPostoNonDisponibile(int x, int y) {
        return mappa[x][y] == Stato.OCCUPIED;
    }

    public void setPostoNonDisponibile(int x, int y) {
        mappa[x][y] = Stato.OCCUPIED;
    }
}
