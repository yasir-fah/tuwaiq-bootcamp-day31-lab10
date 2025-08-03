package com.example.capstonewdatabase.Service;

import com.example.capstonewdatabase.Model.Merchant;
import com.example.capstonewdatabase.Model.User;
import com.example.capstonewdatabase.Respository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    private final ProductService productService;
    private final MerchantService merchantService;
    private final MerchantStockService merchantStockService;


    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

    public void addUser(User user){
        userRepository.save(user);
    }

    public boolean updateUser(Integer id, User user){
        User oldUser = userRepository.getById(id);

        if(oldUser.getId() == null){
            return false;
        }
        oldUser.setUsername(user.getUsername());
        oldUser.setPassword(user.getPassword());
        oldUser.setEmail(user.getEmail());
        oldUser.setRole(user.getRole());
        oldUser.setBalance(user.getBalance());
        userRepository.save(oldUser);
        return true;
    }

    public boolean deleteUser(Integer id){
        User oldUser = userRepository.getById(id);

        if(oldUser.getId() == null){
            return false;
        }

        userRepository.delete(oldUser);
        return true;
    }


    // 2nd endpoint (non-CRUD)
    public int buyProduct(Integer userId, Integer prodId, Integer merchantId, int quantity){
        User user = userRepository.getById(userId);

        boolean isProduct = productService.isProductExist(prodId);
        boolean isMerchant = merchantService.isMerchantExist(merchantId);
        boolean isAvailableStock;
        double price;

        if(user.getId() == null){
            return 1; // user not found
        }

        if(!isProduct){
            return 2; // product not found
        }

        if(!isMerchant){
            return 3; // merchant not found
        }

        price = productService.canBuy(prodId,quantity);
        if(user.getBalance() < price ){
            return 4; // not sufficient balance
        }




        isAvailableStock = merchantStockService.isAvailableStockDecrement(prodId,merchantId,quantity);
        if(isAvailableStock){
            user.setBalance(user.getBalance() - price);
            userRepository.save(user);
            return 6;
        }
        return 5;
    }



//=======================================================================================
    /// 3rd extra endpoint
    // this method to promote a regular user to a merchant by admin user
    public int promoteToMerchant(Integer adminId, Integer customerId){

        boolean isAdmin = userRepository.existsById(adminId);
        boolean isCustomer = userRepository.existsById(customerId);
        User user = userRepository.getById(customerId);

        if(!isAdmin){
            return 1; // admin not found
        }
        if(!isCustomer){
            return 2; // customer not found
        }


        if(!getUserRole(adminId).equalsIgnoreCase("admin")){
            return 3; // user not admin
        }

        if(!getUserRole(customerId).equalsIgnoreCase("customer")){
            return 4; // user not customer
        }


        Merchant merchant = new Merchant();
        merchant.setName(user.getUsername());
        merchantService.addMerchant(merchant);

        return 5; //customer converted successfully


    }

    public String getUserRole(Integer id){
        User user = userRepository.getById(id);
        return user.getRole();
    }
//=======================================================================================




    /// 4th extra endpoint
    // user want to log in with enter a valid password, and he got limited attempt within certain time.
    public String accountLoginAttempts(Integer userId, String password) {
        User user = userRepository.getById(userId);

        if (user.getId() == null) {
            return "1 not exist"; // user not found
        }

        if (user.isBlock()) {
            return "user blocked, can't login in right now";
        }

        // Password mismatch
        if (!user.getPassword().equals(password)) {
            LocalDateTime now = LocalDateTime.now();
            LocalDateTime firstAttempt = user.getFirstFailedAttempt();

            if (firstAttempt == null) {
                user.setFirstFailedAttempt(now);
                user.setLoginAttemptCounter(1);
            } else {
                Duration duration = Duration.between(firstAttempt, now);

                if (user.getLoginAttemptCounter() == 9) {
                    user.setLoginAttemptCounter(user.getLoginAttemptCounter() + 1);
                    userRepository.save(user);
                    return "warning... you have last attempt, after that you will be blocked";
                }

                if (user.getLoginAttemptCounter() >= 10 && duration.toMinutes() <= 3) {
                    user.setBlock(true);
                    userRepository.save(user);
                    return "too many failed attempts within 3 minutes. account is now locked.";
                }

                if (duration.toMinutes() > 3) {
                    user.setFirstFailedAttempt(now);
                    user.setLoginAttemptCounter(1);
                } else {
                    user.setLoginAttemptCounter(user.getLoginAttemptCounter() + 1);
                }
            }

            userRepository.save(user);
            return "Incorrect password, attempt " + user.getLoginAttemptCounter() + " of 10";
        }

        // Correct password
        user.setLoginAttemptCounter(0);
        user.setFirstFailedAttempt(null);
        userRepository.save(user);

        return "login successful, user is: " + user.getUsername();
    }



}
