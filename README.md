## 1. The Vanishing Act
Spring Data JPA creates the repository code for us. By extending JpaRepository, we automatically get methods like save, delete, and findAll. Spring also manages the database transactions, so we do not need to write that code ourselves.

## 2. The Power of Annotations
Without @Service, Spring would not create or find the service. The application would fail at startup because the service could not be injected. Component scanning means Spring searches the project for classes marked with annotations like @Service and @Repository.

## 3. Constructor Injection vs. the new Keyword
Constructor injection lets Spring create and connect the objects. This makes the code easier to test and change. Using new connects classes too closely and prevents Spring from managing them.

## 4. Profiles vs. Manual Menus
Profiles choose the database using configuration instead of user input. This is safer because production passwords and settings do not need to appear in a menu. It also makes deployment more reliable and less likely to use the wrong database.