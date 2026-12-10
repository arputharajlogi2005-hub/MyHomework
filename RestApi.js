function Inject(dependency) {
    return function (target) {
        target.prototype.logger = new dependency();
    };
}

class Logger {
    log(message) {
        console.log(message);
    }
}

@Inject(Logger)
class UserService {
    createUser(name) {
        console.log("User created: " + name);
        this.logger.log("User creation successful");
    }
}

const userService = new UserService();
userService.createUser("Raj");