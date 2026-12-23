# Pet Care Management System

A modular Java CLI application built in IntelliJ IDEA to simulate clinical pet care workflows using Object-Oriented Programming (OOP), core data structures, and searching/sorting algorithms.

## Features

- **Add Pet (`src/PetCare/Main.java`)**: Register pets (`ID`, `Name`, `Species`, `Age`) into a linked list and index entries in a hash table.
- **View Services & Search Pet**: Display service categories and search registered pets by name using linear search.
- **Add Appointment & Activity**: Push activity notes to a stack, enqueue/dequeue appointments in a queue, and undo recent actions.
- **Billing & Rating**: Capture treatment fees and service ratings with quick sort and selection sort routines.
- **Clinic Map & Medicine Check**: Model connected clinic areas (`Reception`, `Consultation`, `Pharmacy`) with a graph and check medicine stock IDs via binary search.
- **Emergency Case**: Add emergency cases with severity levels and process the next highest-priority case.

## Project Structure

- `src/PetCare/Main.java` — Main `Scanner`-driven CLI loop and menu routing.
- `src/PetClass1/` — Category array, linear search, and pet linked list.
- `src/PetClass2/` — Activity stack, appointment queue, and bubble sort.
- `src/PetClass3/` — Selection sort.
- `src/PetClass4/` — Pet hash table and quick sort.
- `src/PetClass5/` — Binary search and clinic graph.
- `src/PetClass6/` — System status display and emergency priority queue.

## Setup & Run

1. Open the project in **IntelliJ IDEA**.
2. Build/Rebuild the project so all packages under `src/` compile cleanly.
3. Run `PetCare.Main` and follow the interactive menu prompts (`0` to exit).

## Repository Notes

- Do not commit credentials, API keys, or local database passwords.
