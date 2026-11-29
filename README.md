# TodoApp
### Description
An Android app where users can track and manage their tasks.

### What you can do here
- add a task
- mark a task as done / undone
- delete a task
- see the counter "X out of Y done"

### Technologies
Kotlin, Jetpack Compose, State (mutableStateListOf, remember), LazyColumn

### Screenshots
![screen](screenshots/img.png)

![screen](screenshots/img_1.png)

### How to run
- Install Android Studio
- Clone the project using ```git clone https://github.com/fiyafarova/TodoApp.git```
- Open the project in Android Studio (File → Open, choose directory)
- Wait until Gradle Sync is finished
- Run using "Run" button

### What I learnt
- How to make compose redraw the parts of the screen using states.
- Why a val field can't be changed and how copy() helps
- How remember helps save values between recompositions
- When to use LazyColumn instead of Column
