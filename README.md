# 📝 To-Do List GUI

A modern and user-friendly **To-Do List desktop application** built using **Java Swing**.
The application allows users to create, edit, complete, delete, and organize tasks with priority levels, while also supporting dark mode and persistent task storage.

## ✨ Features

* ➕ Add new tasks
* ✏️ Edit existing tasks
* 🗑️ Delete tasks
* ☑️ Mark tasks as completed
* ⭐ Task priority levels:

    * 🟢 Low
    * 🟡 Medium
    * 🔴 High
* 📊 Displays remaining task count
* 💾 Automatically saves tasks locally
* 🔄 Loads saved tasks when the application starts
* 🌙 Dark mode / ☀️ Light mode
* 🎨 Custom font and modern user interface
* 📜 Scrollable task list
* ⚠️ Validation for empty tasks

## 📸 Screenshots

### ☀️ Light Mode
![img.png](img.png)

### 🌙 Dark Mode
![img_1.png](img_1.png)
## 🛠️ Technologies Used

* **Java**
* **Java Swing**
* **AWT**
* **Object Serialization**
* **IntelliJ IDEA**

## 📂 Project Structure

```text
ToDoList
│
├── src
│   ├── App.java
│   ├── ToDoListGui.java
│   ├── TaskComponent.java
│   ├── TaskData.java
│   └── CommonConstants.java
│
├── resource
│   └── LEMONMILK-Light.otf
│
└── tasks.dat
```

> `tasks.dat` is generated automatically by the application to store saved tasks and should generally be excluded from Git using `.gitignore`.

## 🚀 How to Run

1. Clone the repository:

```bash
git clone <your-repository-url>
```

2. Open the project in **IntelliJ IDEA**.

3. Make sure the custom font is available in:

```text
resource/LEMONMILK-Light.otf
```

4. Run:

```text
App.java
```

5. Start adding your tasks! 🚀

## 💾 Data Storage

Tasks are saved locally using Java's **Object Serialization** mechanism.

The application automatically creates:

```text
tasks.dat
```

This allows tasks to remain available even after closing and reopening the application.

## 🎨 UI

The application provides both:

* ☀️ **Light Mode**
* 🌙 **Dark Mode**

The interface includes custom fonts, task cards, priority indicators, completion states, and action buttons for editing and deleting tasks.

## 🔮 Future Improvements

Possible future features include:

* 📅 Due dates
* ⏰ Reminders
* 🔍 Task search
* 🏷️ Task categories
* 📈 Productivity statistics
* 🗄️ Database integration
* 🔃 Task sorting and filtering

## 👨‍💻 Author

**Surya Shekhar Bose**

Built as a Java Swing project to practice **Object-Oriented Programming, GUI development, event handling, and file-based data persistence**.

---

⭐ If you like the project, consider giving the repository a star!
