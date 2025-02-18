# List implementations

We will be writing various implementations of the List ADT over the course of several days, as well as several linked list algorithms.

## Code to Write

You will fill in code in the following classes:
- `ArrayBasedList.java`
- `SinglyLinkedList.java`
- `DoublyLinkedList.java`
- `DoublyLinkedDequeue.java`
- `LinkedListAlgorithms.java`

## Unit Testing

To test the functionality of your code, type the following in the console and press enter:
```
gradle test
```

## Running Without Unit Testing

Sometimes a test won't pass, and you don't understand why. In these situations, it can be helpful to run the code without testing it.
Perhaps you want to add print statements to the code that output the values of variables for the sake of troubleshooting. There is a
`main` method inside of the class `ListMain.java` that is empty. You can add any code here that you want. In order to compile and run that main method in the terminal, execute this command:
```
bash run.bash
```
This command still uses `gradle`, so you'll see a message about the build succeeding before seeing any output from your
code. Of course, this assumes your code has no syntax errors and successfully compiles. It cannot run if it cannot compile.

## Saving your work

Changes to files in a GitHub codespace are saved within that codespace automatically, but they are not saved to your repository automatically. You will only be able to see the changes in the codespace itself and not within the associated repository, but codespaces eventually get deleted after being inactive for too long. To save your work permanently, you need to commit and push your changes using command line `git` commands. This will present a bit of a technical hurdle, but hopefully you will become used to it in time.

```
git add *
git commit -m "Updated code"
git push
```

If these three commands do not all succeed, then your code is not in the repository yet. If any of these commands give errors indicating that the code cannot be added, committed, or pushed, then let me know so that I can help.
