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

### Data Manipulation
We store data in 6 separate files:
- [appointment.csv](data/appointment.csv): Information for all scheduled appointments is stored here.
- [medicalRecord.txt](data/medicalRecord.txt): Stored here is patient information for past medications, current symptoms, and medical history
- [medication.csv](data/medication.csv): All prescribed medications for patients to take are stored here.
- [note.csv](data/note.csv): Notes that doctors send to patients for tips and recommendations are stored here.
- [payment.csv](data/payment.csv): Balances that patients need to pay are detailed here.
- [user.csv](data/user.csv): All general user information for patients and doctors are stored here.

Saving operations are run whenever any new data is created. All data changes are performed in the [DataHandler](src/main/java/edu/utsa/cs3443/easyconnect/model/DataHandler.java). This is also how files are loaded and controllers gain access to the model class information (like patients, doctors, medications, and appointments).

The [Session](src/main/java/edu/utsa/cs3443/easyconnect/controller/Session.java) object is what gets passed between controllers so different screens can access the same underlying data. It holds information for the current logged-in user and a single DataHandler object.

### Screen Navigation
The [SceneManager](src/main/java/edu/utsa/cs3443/easyconnect/controller/SceneManager.java) class handles all transitions between screens. It loads the FXML files and ensures all navigation is correct.

The [SideBarController](src/main/java/edu/utsa/cs3443/easyconnect/controller/SideBarController.java) is the main tool users traverse the app with. The side panel has buttons to load all of the different screens in the app. It works using the SceneManager. 

![Basic_Screen](src/main/resources/edu/utsa/cs3443/easyconnect/assets/img.png)

### Instructions for running
Our project has the following dependencies:
- JDK: 27.0.1 or later
- JavaFX: 21.0.6 or later
- Maven Compiler: 3.13.0 or later

To run EasyConnect:
1. Clone the repository
2. Install and apply required dependencies
3. Run the [EasyConnectApp](src\main\java\edu\utsa\cs3443\easyconnect\model\EasyConnectApp.java) class

### Known Issues
The Medical Record class and patient medical history input screen does not really work very well. 

### Contributors
Brendan DeFillippo, Braulio Pena, Christopher Chilek, Nicholas Ortiz
