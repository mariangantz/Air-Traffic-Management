# Bonus: Additional Feature - Aircraft Notification System

## Feature Description

To improve aircraft and runway management, we propose adding a **notification system** that sends a warning when an aircraft waits on the runway longer than a certain time. This system could help optimize air traffic flow and prevent delays.

### What does this feature do?
1. **Notification for Overdue Waiting Aircraft**: When an aircraft waits on the runway for longer than a predefined period (e.g., 10 minutes for takeoff and 15 minutes for landing), a notification message will be generated.
2. **Warning Messages**: These messages will be sent to a monitoring system (or simply written to a log file).

---

## 1. Implementation Details

### 1.1. The `NotificationSystem` Class

We will create a new class, **`NotificationSystem`**, which will manage notifications for aircraft.

#### Methods of the `NotificationSystem` class:
- **`checkWaitingTime`**: Checks the waiting time of an aircraft on the runway and generates a notification if the waiting time exceeds the limit.
- **`sendNotification`**: Sends the notification (in this case, writes it to a log file).

#### Example of functionality:
1. **CheckWaitingTime**:
    - The method will compare the current time with the time the aircraft was allocated to the runway.
    - If the waiting time exceeds the established threshold (e.g., 10 minutes), it will call `sendNotification`.
    
2. **SendNotification**:
    - The method will create a file or append a warning message to an existing file.

---

## 2. Additional Modifications in the `Runway` Class

Also, in the **`Runway`** class, we will add a method to allow calculating the waiting time for each aircraft on the runway.

#### The `calculateWaitTime` method:
- It will calculate the aircraft's waiting time on the runway, considering the last runway update and the aircraft's departure time.
- This method will be used by the notification system to determine if an alert should be generated.

---

## 3. Detailed Implementation Steps

1. **The `NotificationSystem` Class**:
    - We will need to add a log file or integrate an existing notification system.
    - We will create a constructor that receives a list of runways and periodically (or based on an event) checks if any aircraft exceeds the time limit.

2. **Modification of the `Runway` class**:
    - We will add the `calculateWaitTime` method, which will compute the time difference between the last runway update and the aircraft's desired time.
    - We will modify the `setUpdate` method to record the update time and help calculate waiting times.

3. **Integrating the functionality into `Execute`**:
    - Within the `runwayInfo` method, we will check if the aircraft waiting on the runway exceeds the time threshold.
    - If this happens, we will call `NotificationSystem` to send a notification.

---

## 4. Examples of Notification Messages

- "Alert: Aircraft OS786 is waiting on the runway for more than 10 minutes for takeoff."
- "Notification: Aircraft AB123 is waiting on the runway for more than 15 minutes for landing."

These notifications will help identify aircraft that might be delayed, allowing operators to take corrective measures.

---

## 5. Conclusion

By adding this notification system, the application will become more efficient in managing aircraft waiting times and will help prevent delays. The functionality is implemented by creating a new class (`NotificationSystem`), with two main methods (`checkWaitingTime` and `sendNotification`), as well as by modifying the `Runway` class to calculate the aircraft's waiting time.

---

## 6. Possible Extensions

- **Integration with a monitoring system**: Instead of writing notifications to a file, they could be sent to a real-time monitoring system.
- **Custom waiting time**: Users could modify the waiting time thresholds (e.g., 5 minutes for urgent aircraft, 15 minutes for regular aircraft).
- **Other types of notifications**: The possibility of extending the functionality to include notifications for other events (e.g., aircraft with low fuel).