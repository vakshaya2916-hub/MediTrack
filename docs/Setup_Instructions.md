# MediTrack Setup Instructions

## 1. Install Java (JDK)

1. Go to:
   https://www.oracle.com/java/technologies/downloads/

2. Download JDK (Java 8 or 17 recommended)

3. Run the installer and follow steps:

    * Next → Next → Install → Finish

---

## 2. Verify Installation

Open Command Prompt / Terminal:

```
java -version
javac -version
```

### Expected Output:

```
java version "1.8.0_xxx"
javac 1.8.0_xxx
```

---

## 3. Set Environment Variables (Windows)

1. Search "Environment Variables"
2. Add:

    * JAVA_HOME → JDK path
      Example:

      ```
      C:\Program Files\Java\jdk1.8.0_xxx
      ```
3. Edit PATH:

   ```
   %JAVA_HOME%\bin
   ```

---

## 4. Project Setup in IntelliJ

1. Open IntelliJ IDEA
2. Click **Open → Select MediTrack Project**
3. Ensure `src` is marked as:

   ```
   Right Click → Mark Directory as → Sources Root
   ```

---

## 5. Add Program Argument

Go to:

```
Run → Edit Configurations
```

Add:

```
--loadData
```

---

## 6. Run Project

Click:

```
▶ Run Main
```

---

## 7. Required Files

Ensure:

```
patients.csv
doctors.csv
```

are present in project root.

---





