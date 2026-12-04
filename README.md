# OOP Lab (CS23322)

**Name:** Tharika sree R
**Register Number:** 2117250020477

Each `ExpN_...` folder is an Eclipse project with the program in `src/` and the outputs in `output/`.
Open any folder on GitHub to see its program followed by its outputs.

| No. | Experiment | Folder |
|----:|------------|--------|
| 1 | Sum of numbers from 1 to N | [Exp1_SumOfNumbers](Exp1_SumOfNumbers) |
| 2 | Prime number check | [Exp2_PrimeCheck](Exp2_PrimeCheck) |
| 3 | Fibonacci sequence using recursion | [Exp3_FibonacciRecursion](Exp3_FibonacciRecursion) |
| 4 | Classes and objects (Car) | [Exp4_ClassesAndObjects](Exp4_ClassesAndObjects) |
| 5 | Inheritance (Shape, Circle, Rectangle) | [Exp5_Inheritance](Exp5_Inheritance) |
| 6 | Banking system using interfaces | [Exp6_InterfaceBanking](Exp6_InterfaceBanking) |
| 7 | Exception handling (divide by zero) | [Exp7_ExceptionHandling](Exp7_ExceptionHandling) |
| 8 | Multithreaded race | [Exp8_MultithreadedRace](Exp8_MultithreadedRace) |
| 9 | Generic binary tree with DFS and BFS | [Exp9_GenericBinaryTree](Exp9_GenericBinaryTree) |
| 10 | Client server connection using sockets | [Exp10_SocketProgramming](Exp10_SocketProgramming) |
| 11 | MySQL database connectivity using JDBC | [Exp11_JDBC](Exp11_JDBC) |
| 12 | Multithreaded server using Java RMI | [Exp12_RMI](Exp12_RMI) |
| 13 | Temperature converter GUI (Swing) | [Exp13_TemperatureConverter](Exp13_TemperatureConverter) |
| 14 | Music player (JavaFX) | [Exp14_MediaPlayer](Exp14_MediaPlayer) |
| 15 | Real-time data visualization (JavaFX) | [Exp15_RealTimeDataVisualization](Exp15_RealTimeDataVisualization) |

---

## Running the experiments with Docker

Docker provides Java, JavaFX and MySQL, so nothing else has to be installed.

### 1. Install Docker Desktop

Download it from https://www.docker.com/products/docker-desktop and start it.

### 2. Download this repository

```
git clone https://github.com/eersakiraht/OOP-Lab.git
cd OOP-Lab
```

(Or use **Code → Download ZIP** on GitHub, extract it, and open a terminal in the extracted folder.)

### 3. Build once

```
docker compose build
```

The first build downloads Ubuntu, Java and MySQL, so it takes a few minutes. Later runs start in seconds.

### 4. Run any experiment

```
docker compose run --rm lab 1
```

Change the number to run another experiment (1 to 15). Run it without a number to see a menu:

```
docker compose run --rm lab
```

| Experiments | What happens |
|-------------|--------------|
| 1 – 9 | Runs in the terminal. Type the input and press Enter. |
| 10 | Starts the socket server, then connects two clients to it. |
| 11 | Connects to the MySQL database started by Docker (database `college`, table `Student`). |
| 12 | Starts the RMI server, then asks for the clients (example: `2`, then `C1 2000`, then `C2 1000`). |
| 13 – 15 | Opens the window in your browser at **http://localhost:6080** |

### GUI experiments (13, 14, 15)

1. Run the experiment, for example `docker compose run --rm lab 14`
2. Open **http://localhost:6080** in a browser
3. For the music player (14), click **Turn on sound** at the top of the page
4. To finish, close the program window or press **Ctrl + C** in the terminal

### When you are done

```
docker compose down
```

This stops the MySQL database that Docker started.
