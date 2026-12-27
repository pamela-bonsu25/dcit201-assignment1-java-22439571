**Name:** Pamela Bonsu Saamah Osei  
**Student ID:** 22439571

### Question 4 Output
SENT [SMS] to 0244123456 | "Exam timetable is out." | Cost: GHS 0.05
SENT [SMS] to 0209876543 | "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA..." | Cost: GHS 0.10
SENT [Email] to student@ug.edu.gh | "Registration deadline reminder..." | Cost: GHS 0.00
SENT [Push] to tok_device_98765 | "New quiz uploaded to Sakai." | Cost: GHS 0.00
FAILED [SMS] Invalid recipient: 12345
FAILED [Email] Invalid recipient: invalid-email
FAILED [Push] Invalid recipient: tok_short
Total cost of valid notifications: GHS 0.15

--- Scheduling valid schedulable notifications ---
Scheduled SMS to 0244123456 for 2026-12-28 08:30
Scheduled SMS to 0209876543 for 2026-12-28 08:30
Scheduled Email to student@ug.edu.gh for 2026-12-28 08:30

### Question 4 – Abstraction
Compiler error when attempting `new Notification(...)`:
error: Notification is abstract; cannot be instantiated

Explanation: `Notification` is an `abstract` class with unimplemented abstract methods (`getChannel()`, `isValidRecipient()`, `getCost()`), so Java does not allow direct instantiation; concrete subclasses must be instantiated instead.

Why `Notification` is an abstract class while `Schedulable` is an interface: `Notification` holds shared state (`recipient`, `message`), constructor/getters, and common template behavior (`send()`), whereas `Schedulable` defines an optional scheduling capability implemented only by channels that support scheduling (`SmsNotification`, `EmailNotification`, but not `PushNotification`).w
## AI Disclosure
AI assistance (Gemini) was used to explain OOP concepts, review code structure, format documentation, and troubleshoot PowerShell and GitHub upload steps. All code was compiled, tested, and verified locally.
