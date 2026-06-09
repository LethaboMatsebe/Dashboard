package org.example.dashboard;


import javax.annotation.PostConstruct;
import javax.inject.Named;
import javax.enterprise.context.SessionScoped;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.io.Serializable;
import java.net.HttpURLConnection;
import java.net.URL;
import java.io.BufferedReader;
import java.util.stream.Collectors;
import java.io.InputStreamReader;
import org.example.dto.User;
import java.util.List;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;


@Named("dashboardBean")
@SessionScoped
public class DashboardBean implements Serializable {

    private static final long serialVersionUID = 1L;

    private static final Logger logger = LogManager.getLogger(DashboardBean.class);
    private List<User> users;


    @PostConstruct
    public void init() {
        refreshUsers();
    }



    public DashboardBean() {
        logger.info(">>> CDI WORKS: DashboardBean created <<<\n"+">>>>>>>>>>>>>>>>>>>>>>>>>>> DashboardBean initialized  <<<<<<<<<<<<<<<<<<<<<<<");
    }

    private String message = "Admin Dashboard";

    public String getMessage() {
        logger.info("<<<<<<<<<<<<<<<<<<<<<<< DashboardBean accessed >>>>>>>>>>>>>>>>>>>>>>>>>>>");
        return message;
    }

    public List<User> getUsers() {
        return users;
    }

    public void setUsers(List<User> users) {
        this.users = users;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String refresh() {
        logger.info("<<<<<<<<<<<<<<<<<<<<<<< DashboardBean ");
        message = "Refreshed at " + System.currentTimeMillis();
        return null;
    }

    private void refreshUsers() {
        try {
            URL url = new URL("http://localhost:8080/api/users"); // registration service endpoint
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            try (BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()))) {
                String json = in.lines().collect(Collectors.joining("\n"));
                ObjectMapper mapper = new ObjectMapper();
                users = mapper.readValue(json, new TypeReference<List<User>>() {});
            }
        } catch (Exception e) {
            message = "Error fetching users: " + e.getMessage();
        }


    }
    public String editUser(User user) {
        this.selectedUser = user;
        return "editUser"; // not "editUser.xhtml"
    }



    public String deleteUserById(Long id) {
        try {
            URL url = new URL("http://localhost:8080/api/users/" + id);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("DELETE");
            conn.getResponseCode(); // trigger request
            refreshUsers();
        } catch (Exception e) {
            message = "Error deleting user: " + e.getMessage();
        }
        return null;
    }


    private User selectedUser;

    public User getSelectedUser() { return selectedUser; }
    public void setSelectedUser(User selectedUser) { this.selectedUser = selectedUser; }



    public String saveUser() {
        try {
            URL url = new URL("http://localhost:8080/api/users/" + selectedUser.getId());
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("PUT");
            conn.setDoOutput(true);
            conn.setRequestProperty("Content-Type", "application/json");

            ObjectMapper mapper = new ObjectMapper();
            String json = mapper.writeValueAsString(selectedUser);
            conn.getOutputStream().write(json.getBytes());

            conn.getResponseCode();
            refreshUsers();
        } catch (Exception e) {
            message = "Error updating user: " + e.getMessage();
        }
        return "dashboard"; // navigate back
    }



}

