package one_to_many.useradresses.one_to_many.controllers;

import one_to_many.useradresses.one_to_many.Entity.Adress;
import one_to_many.useradresses.one_to_many.Entity.User;
import one_to_many.useradresses.one_to_many.repositories.AddressRepository;
import one_to_many.useradresses.one_to_many.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.amqp.RabbitConnectionDetails;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AddressService {

    @Autowired
    private AddressRepository addressRepository;

    @Autowired
    private UserRepository userRepository;

    // Add new address to user
    public Adress addAddressToUser(Long userId, Adress address) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        address.setUser(user);
        return addressRepository.save(address);
    }

    // Get all addresses
    public List<Adress> getAllAddresses() {
        return addressRepository.findAll();
    }

    // Get address by ID
    public Adress getAddressById(Long id) {
        return addressRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Address not found"));
    }

    // Update address
    public Adress updateAddress(Long id, Adress updatedAddress) {
        Adress existing = getAddressById(id);
        existing.setStreet(updatedAddress.getStreet());
        existing.setCity(updatedAddress.getCity());
        existing.setState(updatedAddress.getState());
        existing.setPincode(updatedAddress.getPincode());
        return addressRepository.save(existing);
    }

    // Delete address
    public void deleteAddress(Long id) {
        addressRepository.deleteById(id);
    }

    public List<Adress> getAddressByUserId(Long userid)
    {
        Optional<User> user = userRepository.findById(userid);
        List<Adress> allAdresses = addressRepository.findByUser(user.get());
        return allAdresses;
    }
}

