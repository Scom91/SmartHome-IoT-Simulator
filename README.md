# Simulator Smart Home IoT

## Prezentare Generală
O aplicație Java ușoară, orientată pe obiecte (OOP), care simulează un ecosistem Smart Home. Acest proiect servește ca un Minimum Viable Product (MVP) pentru a demonstra principiile de bază ale ingineriei software și o arhitectură curată a codului.

## Concepte Cheie OOP Demonstrate
* **Încapsulare:** Stările și proprietățile dispozitivelor sunt protejate folosind modificatorul de acces `private` și sunt expuse în siguranță prin metode *getters* și *setters*.
* **Moștenire:** Dispozitivele specifice (`SmartLight`, `SmartThermostat`) moștenesc atributele și comportamentele de bază de la clasa părinte `SmartDevice` folosind cuvântul cheie `extends`.
* **Polimorfism:** Hub-ul central gestionează uniform diferite tipuri de dispozitive în interiorul aceleiași structuri de date.
* **Structuri de Date:** Utilizează `ArrayList` din Java pentru a stoca, gestiona și itera dinamic prin dispozitivele conectate.

## Structura Proiectului
Proiectul este format din 5 clase principale:
1. `SmartDevice.java` - Clasa de bază care definește proprietățile comune (ID, nume, stare pornit/oprit).
2. `SmartLight.java` - O clasă copil care adaugă logica și validarea pentru controlul luminozității.
3. `SmartThermostat.java` - O clasă copil care adaugă setarea și validarea temperaturii țintă.
4. `HomeHub.java` - Managerul central care stochează dispozitivele într-un `ArrayList` și oferă controale generale (ex: `turnOffAll` - oprire generală).
5. `Main.java` - Punctul de start al programului, care inițializează hub-ul, fabrică dispozitivele și simulează interacțiunile utilizatorului.

## Cum se rulează
1. Descarcă (Clonează) repository-ul pe calculatorul tău.
2. Deschide proiectul în IntelliJ IDEA (sau orice alt program pentru Java).
3. Rulează fișierul `Main.java` pentru a vedea rezultatul simulării direct în consolă.
