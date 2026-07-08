# JustFlix-java-project
JustFlix - Series Streaming Management System
Project Overview
JustFlix is a Java-based console application designed to manage and display a catalog of TV series. The system provides a comprehensive interface for users to browse, search, add, update, and delete series entries, along with generating detailed reports and analytics on the collection.

Key Features
🔐 Authentication System
Secure Login: Username and password validation

Username Requirements: Must end with "@gmail.com"

Password Requirements:

Minimum 8 characters

At least 1 special character (!@#$%^&*())

Login Attempts: Maximum 5 attempts before lockout

📺 Series Management
View Series: Display all series in a numbered list

Series Details: View comprehensive information for each series

Search by ID: Quick lookup using series identifier (e.g., S01)

Add New Series: Create new entries with validation

Update Series: Modify existing series details

Delete Series: Remove series with confirmation

📊 Reporting & Analytics
Series Report: Comprehensive statistics including:

Total series count

Total episodes across all series

Total views and likes

Average engagement rate

Most liked and most viewed series

Distribution by age rating

💡 Data Display Features
Formatted Numbers: Automatic conversion (1.5K, 2.5M)

Engagement Rate: Percentage calculation for each series

Age Rating Distribution: Categorization by age restrictions

Technical Architecture
Technology Stack
Language: Java

Framework: Pure Java SE

Build Tool: Maven (implied by project structure)

Testing: JUnit 5 (Jupiter)


Core Components
1. JustFlixMain.java - Application Entry Point
java
public class JustFlixMain {
    public static void main(String[] args) {
        // Welcome message
        // Menu launch option
        // Login validation
        // Series menu display
    }
}
2. Login.java - Authentication Handler
Key Methods:

login(): Main authentication flow with attempt tracking

getValidUsername(): Username validation loop

getValidPassword(): Password validation loop

validateCredentials(): Credential verification

isValidUsernameFormat(): Email format validation

isValidPasswordFormat(): Password strength validation

Credentials:

Username: username@gmail.com

Password: password123#

3. Series.java - Data Model
Attributes:

seriesId: Unique identifier (S01, S02, etc.)

seriesName: Title of the series

seriesAge: Age restriction (16+, 18+, etc.)

numberOfEpisodes: Episode count

totalLikes: Like count

totalViews: View count

genre: Series genre (secondary constructor)

yearReleased: Release year (secondary constructor)

Constructors:

Primary: Full series details

Secondary: Title, genre, year (with default values)

Key Methods:

toString(): Formatted display with likes/views

formatLikes(): Converts numbers to K/M format

Getters and setters for all attributes

4. SeriesMenu.java - Main Interface
Data Management:

latestSeries: ArrayList of Series objects

seriesCount: Auto-incrementing counter for IDs

Menu Options:

View series details

Search series by ID

Add new series

Update existing series

Delete series

View series report

Refresh list

Logout

Exit application

Key Methods:

displayMenu(): Main menu loop

addNewSeries(): Create new series with validation

updateSeries(): Modify existing series

deleteSeries(): Remove series with confirmation

searchSeriesById(): Find series by ID

seriesReport(): Generate analytics report

generateSeriesId(): Auto-generate unique IDs

getValidAgeRestriction(): Validate age ratings (2-18)

formatNumber(): Format large numbers

calculateEngagementRate(): Calculate engagement percentage

Series Catalog (15 Series)
ID	Title	Age	Episodes	Likes	Views
S01	Teen Wolf	16+	22	2.5M	45M
S02	The SandMan	16+	12	3.5M	55M
S03	Shadow And Bone	13+	8	1.8M	35M
S04	Wolf Blood	18+	13	2.1M	38M
S05	Vampire Diaries	15+	24	2.2M	37M
S06	The Seven Deadly Sins	16+	14	1.9M	33M
S07	Teen Wolf 2	16+	24	2.6M	46M
S08	Lucifer	16+	16	2.5M	45M
S09	The Last Guardian	16+	14	3.1M	52M
S10	Lucifer Returns	18+	13	2.3M	39M
S11	The Originals	16+	12	1.7M	31M
S12	Legacy	16+	8	2.4M	41M
S13	Suits	14+	20	2.6M	52M
S14	Six Of Crows	16+	26	3.3M	56M
S15	Devil May Cry	14+	10	2.0M	36M
Testing Framework
JUnit 5 Test Suite
LoginTest.java
testValidCredentials(): Verify correct login

testInvalidUsername(): Reject invalid username

testInvalidPassword(): Reject invalid password

testUsernameValidation(): Validate email format

testPasswordValidation(): Validate password strength

SeriesMenuTest.java
TestSearchSeries(): Find series by ID

TestSearchSeries_SeriesNotFound(): Handle missing series

TestUpdateSeries(): Modify series details

TestDeleteSeries_SeriesNotFound(): Handle deletion errors

TestSeriesAgeRestriction_AgeValid(): Validate age inputs

TestSeriesAgeRestriction_SeriesAgeInvalid(): Handle invalid ages

SeriesTest.java
testSeriesCreation(): Verify object creation

testSeriesToString(): Test string formatting

testLikesFormatting(): Verify number formatting

testSettersAndGetters(): Test accessor methods

Installation & Setup
Prerequisites
Java Development Kit (JDK) 8 or higher

Maven (for dependency management)

JUnit 5 (for testing)

Git (for version control)

Quick Start
bash

# Navigate to project
cd JustFlix

# Compile the application
javac -d . src/main/java/com/mycompany/justflix/main/*.java

# Run the application
java com.mycompany.justflix.main.JustFlixMain
Using Maven
bash
# Build the project
mvn clean compile

# Run the application
mvn exec:java -Dexec.mainClass="com.mycompany.justflix.main.JustFlixMain"

# Run tests
mvn test
Usage Guide
Login Process
Enter username (must end with @gmail.com)

Enter password (min 8 chars, at least 1 special character)

5 login attempts allowed

Main Menu Navigation
text
=============================
       Latest Series Menu
=============================

15 Series Log
-------------------------------
1. ID: S01 | Teen Wolf (16+) | Episodes: 22 | 👁️ 45.0M | ❤️ 2.5M
2. ID: S02 | The SandMan (16+) | Episodes: 12 | 👁️ 55.0M | ❤️ 3.5M
...

Options:
1. View series details
2. Search series by ID
3. Add new series
4. Update existing series
5. Delete series
6. View series report
7. Refresh list
8. Logout
9. Exit Application
Adding a New Series
Select option 3 from main menu

Enter series name

Enter age restriction (2-18)

Enter number of episodes

Enter total views

Enter total likes

System generates unique ID

Updating a Series
Select option 4 from main menu

Enter series ID to update

Enter new values (press Enter to keep current)







Version: 1.0
Last Updated: august 2025
Framework: Java SE with JUnit 5 testing

