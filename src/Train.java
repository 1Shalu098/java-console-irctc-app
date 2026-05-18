public class Train {
    private int TrainId;
    private String TrainName;
    private String Source;
    private String Destination;
    private  int TotalSeats;
    private int AvailableSeats;

    public Train(int trainId, String trainName, String source, String destination, int totalSeats) {
        this.TrainId = trainId;
        this.TrainName = trainName;
        this.Source = source;
        this.Destination = destination;
        this.TotalSeats = totalSeats;

        // FIX
        this.AvailableSeats = totalSeats;
    }

    public int getTrainId() {
        return TrainId;
    }

    public void setTrainId(int trainId) {
        TrainId = trainId;
    }

    public String getTrainName() {
        return TrainName;
    }

    public void setTrainName(String trainName) {
        TrainName = trainName;
    }

    public String getSource() {
        return Source;
    }

    public void setSource(String source) {
        Source = source;
    }

    public String getDestination() {
        return Destination;
    }

    public void setDestination(String destination) {
        Destination = destination;
    }

    public int getTotalSeats() {
        return TotalSeats;
    }

    public void setTotalSeats(int totalSeats) {
        TotalSeats = totalSeats;
    }

    public int getAvailableSeats() {
        return AvailableSeats;
    }

    public void setAvailableSeats(int availableSeats) {
        AvailableSeats = availableSeats;
    }
    public boolean bookSets(int count){
        if(count<=AvailableSeats){
            AvailableSeats -= count;
            return true;
        }
        return false;
    }
    public void cancelSets (int count){
        AvailableSeats += count;
    }

    @Override
    public String toString() {
        String Train = "";
        return Train + "| "+TrainName+" | "+Source+" -> "+Destination+"Seats Availble:"+ AvailableSeats;
}

}
