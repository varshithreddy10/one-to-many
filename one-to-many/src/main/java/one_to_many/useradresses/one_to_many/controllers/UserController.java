package one_to_many.useradresses.one_to_many.controllers;

import one_to_many.useradresses.one_to_many.Entity.User;
import one_to_many.useradresses.one_to_many.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/createuser")
    public ResponseEntity<User> createUser(@RequestBody User user) {
        return ResponseEntity.ok(userService.createUser(user));
    }

    @GetMapping("/dockertest")
    public String destdocker()
    {
        String message = " i am varshith this is my first docker image using the docker compose";

        return message;
    }

    @GetMapping("/getall/users")
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/getbyid/{userid}")
    public User getUserById(@PathVariable Long userid) {
        return userService.getUserById(userid);
    }

    @PutMapping("/update/user/{userid}")
    public User updateUser(@PathVariable Long userid, @RequestBody User updatedUser) {
        return userService.updateUser(userid, updatedUser);
    }

    @DeleteMapping("/delete/userby/id/{userid}")
    public ResponseEntity<String> deleteUser(@PathVariable Long userid) {
        userService.deleteUser(userid);
        return ResponseEntity.ok("User deleted successfully");
    }
}

