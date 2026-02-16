#Primates Sanctuary Manager
---------------------------------------------------------------

#Overview
---------------------------------------------------------------
The Primates Sanctuary Management System is designed to facilitate the daily operations of a primate sanctuary. 
This software allows sanctuary staff to admit new primates, search for existing primates, manage primate housing and health status and other attributes, list detail information of the primates.
All within an easy-to-use graphical user interface.

#Features
---------------------------------------------------------------
- Admit New Primates: Add new primates to the sanctuary with detailed information, such as species, favorite food, name, sex, size, weight, age, and health status.
- Search Functionality: Easily search for a primate by name, species and age.
- Update Information: Update the detailed information if needed.
- Medical Service: Quarantines a sick primate in isolation and provides medical treatment.
- Housing Management: Easily moves a primate from isolation to enclosure or vice versa.
- Data Display: View lists of primates within various sections of the sanctuary
- Interactive UI: Simple and intuitive graphical user interface for all functionalities.

#Classes and Interfaces
---------------------------------------------------------------
The system consists of the following classes and interfaces:
- `Primates`: An interface that defines the methods for accessing monkey attributes.
- `Monkey`: Implements Primates interface and Represents a monkey with its attributes and implements the `Primates` interface.
- `Species`: An enum that defines the different species of monkeys.
- `FavoriteFood`: An enum that defines the favorite foods of monkeys.
- `Sex`: An enum that defines the sex of monkeys.
- `Housing`: An interface that defines the common functionalities for any primate housing unit.
- `AbstractHousing`: Provides a template for housing units within a primate sanctuary and implements the `Housing` interface.
- `Enclosure`: Represents an enclosure thar manages groups of primates that belong to the same species.
- `Isolation`: Represents an isolation cage for a monkey.
- `Sanctuary`: Manages a sanctuary environment for primates, providing facilities for isolation and communal living through specific housing units.

#How to Run the Program?
---------------------------------------------------------------
Ensure Java Runtime Environment (JRE) is installed on your system.
Download the Primates.jar file from the res section.
Run the program by double-clicking the downloaded Primates.jar file

#How to Interact with the Program?
---------------------------------------------------------------
Use the main menu to navigate between different sections like "Create Monkey", "Modify Monkey Status", "Transfer Monkey" and "View List".
Follow on-screen prompts and dialogues to interact with various features.
Enter the required information in the text fields and use buttons to submit data or perform actions.

#Original Design and Changes
---------------------------------------------------------------
This is the initial design, with only basic functionalities. 
Over time, we've added comprehensive features and an improved user interface to enhance usability.

#Assumptions
---------------------------------------------------------------
- The system assumes that each primate has a unique name within the sanctuary.
- Data entered by the user is accurate and validated by sanctuary staff.
- Monkeys have to be placed into the isolations when first admitted.
- Sanctuary staff can provide medical attention to sick monkeys: sick monkeys will be moved to isolation to receive medical treatment.
- Sanctuary staff can move a monkey to its enclosure once quarantine or medical attention is completed and the monkey is no longer sick.
- The isolation housing unit has a default capacity of 20 monkeys.
- The enclosures housing unit has a default capacity for 8 species.
- A species-specific enclosure has no capacity limit.

#Limitations
---------------------------------------------------------------
The current version does not support networked operations or multi-user environments.
Data persistence is session-based and not yet linked to a database for future usage.

The application requires the following dependencies:
- Java Development Kit (JDK) 8 or above.
- Java Swing library for the graphical user interface.

#References
---------------------------------------------------------------
Contributions to the Primate Sanctuary Management System are welcome. 
If you find any bugs or have suggestions for improvements, please feel free to reach out to me @ wu.siw@northeastern.edu.