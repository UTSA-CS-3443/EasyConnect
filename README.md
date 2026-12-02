# EasyConnect
![Logo](src/main/resources/edu/utsa/cs3443/easyconnect/assets/Logo.png)
### Overview
EasyConnect is a JavaFX application built for clinics, with the goal of streamlining patient management and interactions between doctors and patients.

Some of the features EasyConnect provides include:

- A full appointment scheduling system for both patients and doctors.
- Patients can edit and view their medical history.
- Patients can view any current medications, along with doctor recommendations.
- Doctors can look up the information of any patient.
- Patients can pay off any outstanding balances they have in an easy way.
- A full calendar display showing upcoming and past appointments, including times and who it is scheduled with. This is for both patients and doctors.

The relationships between classes are detailed here:
![UML_DIAGRAM](src/main/resources/edu/utsa/cs3443/easyconnect/assets/FINAL_APProjectUML.png)

The main app is comprised of a side bar and a window for the different screens. The side bar serves as a navigation tool for moving between the screensfor patients and doctors. 

![Basic_Screen](src/main/resources/edu/utsa/cs3443/easyconnect/assets/img.png)

### Instructions for running
Our project has the following dependencies:
- JDK: 27.0.1 or later
- JavaFX: 21.0.6 or later

To run EasyConnect:
1. Clone the repository
2. Install and apply required dependencies
3. Run the [EasyConnectApp](src\main\java\edu\utsa\cs3443\easyconnect\model\EasyConnectApp.java) class

### Known Issues
The Medical Record class and patient medical history input screen does not really work very well. 

### Contributors
Brendan DeFillippo
Braulio Pena
Christopher Chilek
Nicholas Ortiz
