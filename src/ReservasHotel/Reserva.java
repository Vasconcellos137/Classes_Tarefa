package ReservasHotel;

public class Reserva {
    private String estadia;
    private String chekcIn;
    private String checkOut;
    private int numPessoas;

    private Quarto numQuarto;
    private Hotel hotel;
    private Hospede hospede;

    public Reserva() {
    }

    public Hospede getHospede() {
        return hospede;
    }

    public void setHospede(Hospede hospede) {
        this.hospede = hospede;
    }

    public String getEstadia() {
        return estadia;
    }

    public void setEstadia(String estadia) {
        this.estadia = estadia;
    }

    public String getChekcIn() {
        return chekcIn;
    }

    public void setChekcIn(String chekcIn) {
        this.chekcIn = chekcIn;
    }

    public String getCheckOut() {
        return checkOut;
    }

    public void setCheckOut(String checkOut) {
        this.checkOut = checkOut;
    }

    public int getNumPessoas() {
        return numPessoas;
    }

    public void setNumPessoas(int numPessoas) {
        this.numPessoas = numPessoas;
    }

    public Quarto getNumQuarto() {
        return numQuarto;
    }

    public void setNumQuarto(Quarto numQuarto) {
        this.numQuarto = numQuarto;
    }

    public Hotel getHotel() {
        return hotel;
    }

    public void setHotel(Hotel hotel) {
        this.hotel = hotel;
    }

}
