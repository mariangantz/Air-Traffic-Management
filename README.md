# Project: Air Traffic Management

This project aims to administer aircraft flights and manage takeoff and landing runways. Aircraft are allocated to runways based on their type and desired takeoff or landing times, and runways can only be allocated under certain conditions. In this README, we will explain the design decisions and the choice of collections used in the implementation.

---

## 1. Project Description

The project is designed to manage aircraft on takeoff and landing runways. It handles the following operations:
- Allocating aircraft to runways, considering the aircraft type and runway availability.
- Updating takeoff and landing times.
- Managing the status of the runways.
- Writing information about aircraft and runways to an output file.

---

## 2. Choice of Collection Type

### 2.1. **Chosen Collection Type: `TreeSet`**

#### Reasons for the choice:
We chose **`TreeSet`** to store aircraft on runways for the following reasons:
- **Guaranteed Order**: `TreeSet` maintains elements in a natural order or an order specified by a custom comparator. In this project, we needed a specific order for aircraft based on their desired takeoff or landing time.
- **Performance**: Add, search, and remove operations are efficient (performed in logarithmic time), which is essential for a system that manipulates a variable number of aircraft.
- **Preventing Duplicates**: `TreeSet` ensures that there are no duplicates, which is necessary in a runway management system to prevent allocating the same aircraft to the same runway multiple times.

### 2.2. **Other Collections Used: `HashMap`**

We used **`HashMap`** to store information about runways and aircraft:
- **`HashMap` for runways**: Allows quick access to runways based on the runway ID. No order of runways is required, only fast access.
- **`HashMap` for aircraft**: Allows storing aircraft by flight ID, ensuring quick look-up.

---

## 3. Implementation Details

### 3.1. **Adding Aircraft to Runways**

Each aircraft is added to a runway only if its type corresponds to the runway type (takeoff or landing). If the aircraft type does not match the runway type, an exception will be thrown.

### 3.2. **Runway Allocation**

Runway allocation is performed based on the usage type (takeoff or landing). A **custom comparator** is used to order the aircraft, prioritizing urgent aircraft, followed by aircraft with the nearest desired takeoff or landing time.

### 3.3. **Writing Information to a File**

Information related to the status of runways and aircraft is written to a file using **`PrintWriter`**. Write operations are performed in append mode, to avoid overwriting previous data.

---

## 4. Conclusions

### 4.1. **Why `TreeSet`?**

We chose `TreeSet` because this collection type allows us to maintain a set order of elements (the aircraft) based on a comparator, while also ensuring that there are no duplicates. This behavior is essential for managing aircraft on runways, where order is very important, and the duplication of aircraft is not permitted.

### 4.2. **Why `HashMap`?**

We used `HashMap` to ensure fast access to runways and aircraft based on unique keys, specifically the runway ID and the flight ID, respectively. Since we do not need an order for these elements, `HashMap` is an optimal choice.

---