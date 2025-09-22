package ticket.booking.services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import ticket.booking.entities.Train;
import ticket.booking.entities.User;
import ticket.booking.util.UserServiceUtil;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

public class UserBookingService {

    private User user;
    private static final String USERS_PATH = "app/src/main/java/ticket/booking/localDb/users.json";
    private static final ObjectMapper objectMapper = new ObjectMapper();
    private List<User> userList;

    public UserBookingService() throws IOException
    {

        // the below can be user.class as well if you wanted to deserialize data in the user file to class User
        // but we are mapping to list of users, so we need a type reference, which will help to resolve at run time to map every user in json to list of users
        loadUsers();
    }

    public UserBookingService(User user) throws IOException
    {
        this.user = user;

        File users = new File(USERS_PATH);
        // the below can be user.class as well if you wanted to deserialize data in the user file to class User
        // but we are mapping to list of users, so we need a type reference, which will help to resolve at run time to map every user in json to list of users
        loadUsers();

    }

    public void loadUsers() throws IOException
    {

        File users = new File(USERS_PATH);
        // the below can be user.class as well if you wanted to deserialize data in the user file to class User
        // but we are mapping to list of users, so we need a type reference, which will help to resolve at run time to map every user in json to list of users
        userList = objectMapper.readValue(users, new TypeReference<List<User>>() {

        });
    }



    public Boolean loginUser(){
        Optional<User> foundUser = userList.stream().filter(user1 -> {
            return user1.getName().equals(user.getName()) && UserServiceUtil.checkPassword(user.getPassword(), user1.getHashedPassword());
        }).findFirst();
        return foundUser.isPresent();
    }

    public Boolean signUp(User user1){
        try{
            userList.add(user1);
            saveUserListToFile();
            return Boolean.TRUE;
        }catch (IOException ex){
            return Boolean.FALSE;
        }
    }

    public void saveUserListToFile() throws IOException
    {
        File userFile = new File(USERS_PATH);
        objectMapper.writeValue(userFile,userList);

    }

    public void fetchBooking()
    {
        user.printTickets();
    }

    public Boolean cancelBooking(String tickedId)
    {
        return false;
    }
    //json -> object ( de serialize)
    // object -> json (serialize)

    public List<Train> getTrains(String src, String dest)
    {
        TrainService trainService = new TrainService();
        return trainService.searchTrains(src,dest);
    }


}
