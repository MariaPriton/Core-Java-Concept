package KeyWord;

import java.util.Optional;


/*
*
* ✅ Why Use Optional?
Eliminates the need for explicit null checks.

Makes APIs more expressive (returning Optional<T> instead of T clarifies that the result may be absent).

Encourages functional-style programming with methods like map, filter, orElse, etc.*/



/*
*
* ⚡ Key Methods in Optional
Method	Purpose
isPresent()	Check if value exists
get()	Get value (unsafe if empty)
orElse(value)	Return value or default
orElseGet(supplier)	Lazy default value
orElseThrow()	Throw exception if empty
map()	Transform value if present
filter()	Apply condition
*/
public class OptionalDemo {
    public static void main(String[] args) {

        Optional<String> data = Optional.empty();
        data.get();
        // Example 1: Creating Optional
        Optional<String> name = Optional.of("Alice");
        Optional<String> emptyName = Optional.empty();

        // Example 2: Checking presence
        if (name.isPresent()) {
            System.out.println("Name: " + name.get());
        }

        // Example 3: Providing default value
        String result = emptyName.orElse("Default Name");
        System.out.println(result);

        // Example 4: Using map
        String upperCaseName = name.map(String::toUpperCase).orElse("No Name");
        System.out.println(upperCaseName);


        UserService service = new UserService();

        Optional<User> userOpt = service.findUserById(2);

        // Handle gracefully
        userOpt.ifPresentOrElse(
                user -> System.out.println("Found user: " + user.getName()),
                () -> System.out.println("User not found")
        );
    }
}




class User {
    String name;
    User(String name) { this.name = name; }
    public String getName() { return name; }
}

class UserService {
    public Optional<User> findUserById(int id) {
        if (id == 1) {
            return Optional.of(new User("Alice"));
        } else {
            return Optional.empty(); // No user found
        }
    }
}


