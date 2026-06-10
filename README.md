# Ultimate Bearing Capacity Calculator

A simple geotechnical engineering calculator built with **Java**, **Spring Boot**, and **Thymeleaf**.

The application estimates the **ultimate bearing capacity of a shallow strip footing** using a simplified Terzaghi bearing capacity equation.

This project combines civil engineering knowledge with web development, showing how an engineering calculation can be turned into a usable web application.

---

## Features

* Web form for entering soil and foundation parameters
* Calculates ultimate bearing capacity for a shallow strip footing
* Uses a simplified Terzaghi-style bearing capacity equation
* Server-side calculation using Java and Spring Boot
* Dynamic page rendering with Thymeleaf
* HTML input constraints for required and non-negative values
* Bilingual interface support for English and French
* Separated HTML, CSS, Java logic, and message files

---

## Formula Used

The calculator uses the following simplified equation:

```text
q_ult = cNc + γDfNq + 0.5γBNγ
```

Where:

| Symbol  | Meaning                                        |
| ------- | ---------------------------------------------- |
| `q_ult` | Ultimate bearing capacity                      |
| `c`     | Soil cohesion                                  |
| `Nc`    | Bearing capacity factor related to cohesion    |
| `γ`     | Unit weight of soil                            |
| `Df`    | Foundation depth                               |
| `Nq`    | Bearing capacity factor related to surcharge   |
| `B`     | Footing width                                  |
| `Nγ`    | Bearing capacity factor related to soil weight |

---

## Tech Stack

* Java 21
* Spring Boot
* Thymeleaf
* HTML
* CSS
* Maven

---

## Project Structure

```text
src/
├── main/
│   ├── java/
│   │   └── com/simon/geotechcalculator/
│   │       ├── BearingCapacityCalculator.java
│   │       ├── CalculatorController.java
│   │       ├── GeotechCalculatorApplication.java
│   │       └── LocaleConfig.java
│   └── resources/
│       ├── static/
│       │   └── css/
│       │       └── calculator.css
│       ├── templates/
│       │   └── calculator.html
│       ├── application.properties
│       ├── messages.properties
│       ├── messages_en.properties
│       └── messages_fr.properties
```

---

## How It Works

1. The user enters soil and foundation parameters into the calculator form.
2. The form submits the values to the `/calculate` route.
3. `CalculatorController` receives the input values.
4. `BearingCapacityCalculator` performs the bearing capacity calculation.
5. The result is added to the model and displayed on the calculator page.

---

## How to Run Locally

### 1. Clone the repository

```bash
git clone https://github.com/SimonChung2/ultimate-bearing-capacity-calculator.git
cd ultimate-bearing-capacity-calculator
```

### 2. Run the application

Using Maven Wrapper:

```bash
./mvnw spring-boot:run
```

On Windows PowerShell:

```powershell
.\mvnw spring-boot:run
```

### 3. Open the application

Go to:

```text
http://localhost:8080
```

---

## Example Inputs

| Input                         | Example Value |
| ----------------------------- | ------------: |
| Cohesion, `c`                 |        25 kPa |
| Bearing capacity factor, `Nc` |            30 |
| Unit weight, `γ`              |      18 kN/m³ |
| Foundation depth, `Df`        |         1.5 m |
| Bearing capacity factor, `Nq` |            18 |
| Footing width, `B`            |           2 m |
| Bearing capacity factor, `Nγ` |            22 |

---

## Language Support

The application includes English and French interface text using Spring message property files.

Users can switch between:

* English
* Français

---

## Project Purpose

This project was created as a portfolio project to demonstrate:

* Applying civil/geotechnical engineering concepts in a software application
* Building a Java Spring Boot web application
* Handling form input from users
* Performing backend engineering calculations
* Rendering dynamic results with Thymeleaf
* Organizing a small engineering-focused application with separate controller, calculation, styling, and localization files

---

## Future Improvements

Possible future additions:

* Add more detailed input validation using Spring validation annotations
* Add units directly beside each input field
* Add explanations or tooltips for each parameter
* Add support for different footing types
* Add support for additional bearing capacity equations
* Add calculation history
* Improve mobile responsiveness
* Add charts or visual output
* Deploy the application publicly

---

## Disclaimer

This calculator is intended for educational and portfolio purposes only.

It should not be used as a replacement for professional geotechnical engineering design, site investigation, local building codes, or engineering judgment.

---

## Author

**Simon Chung**

Civil Engineering graduate and web developer with experience in construction project engineering, quality control, documentation, and full-stack web development.
