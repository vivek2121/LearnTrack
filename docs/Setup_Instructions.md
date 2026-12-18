
# Java Setup Instructions

## JDK Version

JDK 17 or later.

## Verify Java Installation

Run the following commands:

```bash
java -version
javac -version
```

## Hello World Program

Create a file named HelloWorld.java.

```java
public class HelloWorld {

    public static void main(String[] args) {
        System.out.println("Hello World!");
    }
}
```

## Compile

```bash
javac HelloWorld.java
```

## Execute

```bash
java HelloWorld
```

Expected Output:

```text
Hello World!
```

## LearnTrack Execution

Compile:

```bash
mkdir out

javac -d out -sourcepath src \
src/com/airtribe/learntrack/ui/Main.java
```

Run:

```bash
java -cp out com.airtribe.learntrack.ui.Main
```
