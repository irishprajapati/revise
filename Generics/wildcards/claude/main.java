// package Generics.wildcards.claude;

// import java.util.ArrayList;
// import java.util.List;

// public class main {

//     void main() {
//         UserEntity e = new UserEntity(1, "Ram", "ram@test.com", "HASH1");
//         UserDto dto = new UserToDtoConverter().convert(e);
//         System.out.println(dto);

//     }

// }

// interface Converter<S, T> {

//     T convert(S source);

// }

// class UserEntity {

//     private final int id;
//     private final String name;
//     private final String email;
//     private final String passwordHash;

//     public UserEntity(String email, int id, String name, String passwordHash) {
//         this.email = email;
//         this.id = id;
//         this.name = name;
//         this.passwordHash = passwordHash;
//     }

//     public int getId() {
//         return id;
//     }

//     public String getName() {
//         return name;
//     }

//     public String getEmail() {
//         return email;
//     }

//     public String getPasswordHash() {
//         return passwordHash;
//     }

//     @Override
//     public String toString() {
//         StringBuilder sb = new StringBuilder();
//         sb.append("UserEntity[");
//         sb.append("id=").append(id);
//         sb.append(", name=").append(name);
//         sb.append(", email=").append(email);
//         sb.append(", passwordHash=").append(passwordHash);
//         sb.append(']');
//         return sb.toString();
//     }

// }

// class AdminEntity extends UserEntity {

//     public AdminEntity(String email, int id, String name, String passwordHash) {
//         super(email, id, name, passwordHash);
//     }

// }

// class UserDto {

//     private final String name;
//     private final String email;

//     public UserDto(String email, String name) {
//         this.email = email;
//         this.name = name;
//     }

//     public String getName() {
//         return name;
//     }

//     public String getEmail() {
//         return email;
//     }

//     @Override
//     public String toString() {
//         StringBuilder sb = new StringBuilder();
//         sb.append("UserDto[");
//         sb.append("name=").append(name);
//         sb.append(", email=").append(email);
//         sb.append(']');
//         return sb.toString();
//     }

// }

// class UserToDtoConverter implements Converter<UserEntity, UserDto> {

//     List<UserDto> userdtos = new ArrayList<>();
//     @Override 

// }
