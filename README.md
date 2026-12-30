# 🛡️ Insurance Policy Management REST API

<p align="center">
  <img src="https://readme-typing-svg.demolab.com?font=Fira+Code&weight=700&size=25&duration=3000&pause=900&color=38BDF8&center=true&vCenter=true&width=750&lines=Insurance+Policy+Management;Spring+Boot+%7C+REST+API+%7C+Java;Building+Reliable+Backend+Applications" alt="Animated project title" />
</p>

<p align="center">
  <img src="https://capsule-render.vercel.app/api?type=rect&height=5&color=0:0F172A,50:2563EB,100:10B981" width="100%" alt="Decorative blue and green banner"/>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-Spring%20Boot-orange?style=for-the-badge&logo=springboot&logoColor=white" />
  <img src="https://img.shields.io/badge/Architecture-REST%20API-2563EB?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Domain-Insurance-0F766E?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Status-Learning%20Project-10B981?style=for-the-badge" />
</p>

## 📌 Project Overview

**Insurance Policy Management REST API** is a Spring Boot backend project focused on exposing REST endpoints for managing insurance policy records.

The controller provides operations to create policies, retrieve all policies, retrieve an individual policy by ID, update an existing policy, and delete a policy.

The project is part of my hands-on journey in Java backend development, where I am strengthening my understanding of REST API design and layered application structure.

## ✨ Implemented API Operations

- **Create Policy** – Accepts an insurance policy request.
- **Get All Policies** – Retrieves the available policy records.
- **Get Policy by ID** – Retrieves an individual policy using its ID.
- **Update Policy** – Sends updated policy data for a specified ID.
- **Delete Policy** – Deletes a policy using its ID.

## 🏗️ Application Architecture

The controller delegates policy operations to the `InsurancePolicyService`.

```mermaid
flowchart TD
    A["API Client / Postman"] --> B["InsuranceController"]
    B --> C["InsurancePolicyService"]
    C --> D["InsurancePolicyEntity"]
```

*This diagram represents the controller relationships confirmed by the supplied source. The internal service, repository, and persistence implementations have not yet been documented.*

## 🔌 REST API Endpoints

**Base URL:** `http://localhost:8431/insurance`

| HTTP Method | Endpoint | Operation |
|---|---|---|
| POST | `/insurance` | Create a policy |
| GET | `/insurance` | Retrieve all policies |
| GET | `/insurance/getPolicyById/{id}` | Retrieve policy by ID |
| PUT | `/insurance/updatePolicyById/{id}` | Update policy by ID |
| DELETE | `/insurance/deletePolicyById/{id}` | Delete policy by ID |

### API Examples

**1. Create a policy**

```http
POST http://localhost:8431/insurance
Content-Type: application/json
```

Request body: Provide a JSON object matching the fields defined in `InsurancePolicyEntity`.

**2. Retrieve all policies**

```http
GET http://localhost:8431/insurance
```

**3. Retrieve a policy by ID**

```http
GET http://localhost:8431/insurance/getPolicyById/1
```

**4. Update a policy**

```http
PUT http://localhost:8431/insurance/updatePolicyById/1
Content-Type: application/json
```

Request body: Provide the updated JSON representation of `InsurancePolicyEntity`.

**5. Delete a policy**

```http
DELETE http://localhost:8431/insurance/deletePolicyById/1
```

The controller returns a confirmation message containing the policy ID after invoking the delete service method.

> **Note:** Exact request and response JSON examples will be added after documenting the actual `InsurancePolicyEntity` fields.

## 🧰 Technology

- Java
- Spring Boot
- Spring Web / REST Controllers
- Spring Dependency Injection
- HTTP methods and request mapping
- Postman (API testing)

*The exact Java version, Spring Boot version, database, and persistence dependencies should be confirmed from the project configuration.*

## 📂 Project Structure

```text
insurance-policy-management/
└── src/
    └── main/
        └── java/
            └── com/msn/insurance_policy_management/
                ├── controller/
                │   └── InsuranceController.java
                ├── entity/
                │   └── InsurancePolicyEntity.java
                └── service/
                    └── InsurancePolicyService.java
```

*This is a partial structure based on the supplied controller imports and references. Additional implementation files may exist in the repository.*

## ⚙️ Running the Project

1. Clone the repository:

   ```bash
   git clone https://github.com/seshadrinaidu/insurance-policy-management.git
   ```

2. Open the project in IntelliJ IDEA or another Java IDE.

3. Check the project configuration and install the required Java and build-tool versions.

4. Configure the database connection if the application uses a database.

5. Run the Spring Boot application from its main application class.

6. Test the API endpoints using Postman.

7. Use the configured application port and base URL:

   ```text
   http://localhost:8431/insurance
   ```

## 🎯 Learning Outcomes

Through this project, I am practising:

- Designing RESTful CRUD endpoints.
- Using `@RestController` and `@RequestMapping`.
- Mapping HTTP methods with `@PostMapping`, `@GetMapping`, `@PutMapping`, and `@DeleteMapping`.
- Passing request data using `@RequestBody`.
- Extracting path variables using `@PathVariable`.
- Separating controller responsibilities from service operations.
- Working with Spring dependency injection.

## 🚀 Future Improvements

- Add request validation using Jakarta Bean Validation.
- Introduce centralized exception handling.
- Return appropriate HTTP status codes using `ResponseEntity`.
- Add pagination and sorting for policy records.
- Add policy-number and customer-based search operations.
- Introduce policy status and lifecycle management.
- Add authentication and role-based authorization.
- Add automated unit and integration tests.

## 👨‍💻 About Me

**Seshadri Naidu**  
MCA Graduate | Java Backend Developer

I am continuously building practical backend projects to strengthen my skills in Java, Spring Boot, REST APIs, SQL, and backend application development.

<p align="center">
  <a href="https://github.com/seshadrinaidu">
    <img src="https://img.shields.io/badge/GitHub-Profile-181717?style=for-the-badge&logo=github" />
  </a>
  <a href="https://www.linkedin.com/in/seshadrinaidu/">
    <img src="https://img.shields.io/badge/LinkedIn-Connect-0A66C2?style=for-the-badge&logo=linkedin" />
  </a>
</p>

<p align="center">
  <img src="https://capsule-render.vercel.app/api?type=waving&height=120&section=footer&color=0:0F172A,50:1D4ED8,100:059669" width="100%" alt="Decorative animated project footer"/>
</p>

<p align="center">
  <b>Building reliable APIs, one project at a time. 🚀</b>
</p>
