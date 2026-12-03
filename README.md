# PetCareApp

Spring Boot aplikacija za upravljanje ljubimcima i njihovim aktivnostima.

## Tehnologije
- Java 17
- Spring Boot 3.5
- Spring Data JPA
- MySQL
- JSP + JSTL
- Maven

## Funkcionalnosti
- Registracija i prijava korisnika (sesijska autentifikacija)
- Dodavanje i pregled ljubimaca
- Evidencija aktivnosti po ljubimcu (kategorija, trajanje, opis)
- Modelovanje korisnika, uloga, poruka i prijateljstava

## Pokretanje lokalno

### Preduslovi
- Java 17
- Maven
- MySQL 8

### Koraci
1. Kreiraj bazu:
   ```sql
   CREATE DATABASE petcare_db;
