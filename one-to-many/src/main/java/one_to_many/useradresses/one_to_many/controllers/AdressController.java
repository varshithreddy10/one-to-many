package one_to_many.useradresses.one_to_many.controllers;

import one_to_many.useradresses.one_to_many.Entity.Adress;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/addresses")
public class AdressController {

    @Autowired
    private AddressService addressService;

    @PostMapping("/user/{userId}")
    public ResponseEntity<Adress> addAddressToUser(
            @PathVariable Long userId,
            @RequestBody Adress address) {
        return ResponseEntity.ok(addressService.addAddressToUser(userId, address));
    }

    @GetMapping("/getall/adresses")
    public List<Adress> getAllAddresses() {
        return addressService.getAllAddresses();
    }

    @GetMapping("/get/adressbyid/{id}")
    public Adress getAddressById(@PathVariable Long id)
    {
        return addressService.getAddressById(id);
    }

    @GetMapping("/get/adressbyUserid/{userid}")
    public List<Adress> getAddressByUserId(@PathVariable Long userid)
    {
        return addressService.getAddressByUserId(userid);
    }

    @PutMapping("update/adress/adress/{id}")
    public Adress updateAddress(@PathVariable Long id, @RequestBody Adress updatedAddress) {
        return addressService.updateAddress(id, updatedAddress);
    }

    @DeleteMapping("/delete/adress/byadressid/{id}")
    public ResponseEntity<String> deleteAddress(@PathVariable Long id) {
        addressService.deleteAddress(id);
        return ResponseEntity.ok("Address deleted successfully");
    }
}

