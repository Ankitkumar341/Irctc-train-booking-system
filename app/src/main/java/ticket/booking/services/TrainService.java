package ticket.booking.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import ticket.booking.entities.Train;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class TrainService {

    private List<Train> trainList ;
    private ObjectMapper objectMapper =new ObjectMapper();

    private static final String TRAIN_DB_PATH = "src/main/java/ticket/booking/localDb/trains.json";

    private String getTrainFilePath() {
        // Try to find the file in the current working directory structure
        String[] possiblePaths = {
            TRAIN_DB_PATH,  // Standard path
            "app/" + TRAIN_DB_PATH,  // If running from project root
            "../app/" + TRAIN_DB_PATH  // If running from build directory
        };
        
        for (String path : possiblePaths) {
            File file = new File(path);
            if (file.exists()) {
                return path;
            }
        }
        
        // Default to the first path
        return TRAIN_DB_PATH;
    }

    public TrainService() throws IOException {
        loadTrains();
    }

    private void loadTrains() throws IOException {
        String trainPath = getTrainFilePath();
        File trainFile = new File(trainPath);
        if (trainFile.exists()) {
            trainList = objectMapper.readValue(trainFile, new com.fasterxml.jackson.core.type.TypeReference<List<Train>>() {});
        } else {
            trainList = new java.util.ArrayList<>();
        }
    }

    public List<Train> searchTrain(String source, String destination){

        return trainList.stream().filter(train-> validTrain(train, source, destination)).collect(Collectors.toList());

    }

    public void addTrain( Train newTrain){
        //     // Check if a train with the same trainId already exists
        Optional<Train> existingTrain = trainList.stream()
                .filter(train -> train.getTrainId().equalsIgnoreCase(newTrain.getTrainId()))
                .findFirst();
         if(existingTrain.isPresent()){
             updateTrain(newTrain);
         }
         else {
             trainList.add(newTrain);
             saveTrainToFile();
         }
    }

    public void updateTrain (Train updatedTrain){
        OptionalInt index = IntStream.range(0, trainList.size())
                .filter(i-> trainList.get(i).getTrainId().equalsIgnoreCase(updatedTrain.getTrainId()))
                .findFirst();
        if (index.isPresent()) {
            // If found, replace the existing train with the updated one
            trainList.set(index.getAsInt(), updatedTrain);
            saveTrainToFile();
        }else {
            addTrain(updatedTrain);
        }
    }

    private void saveTrainToFile() {
        try {
            String trainPath = getTrainFilePath();
            File trainFile = new File(trainPath);
            
            // Ensure parent directories exist
            File parentDir = trainFile.getParentFile();
            if (parentDir != null && !parentDir.exists()) {
                parentDir.mkdirs();
            }
            
            objectMapper.writeValue(trainFile, trainList);
        }catch (IOException e){
            e.printStackTrace();
        }
    }


    private boolean validTrain(Train train, String source, String destination) {
        List<String> stationOrder = train.getStations();

        int sourceIndex = stationOrder.indexOf(source.toLowerCase());
        int destinationIndex = stationOrder.indexOf(destination.toLowerCase());

        return sourceIndex != -1 && destinationIndex != -1 && sourceIndex < destinationIndex;
    }


}
